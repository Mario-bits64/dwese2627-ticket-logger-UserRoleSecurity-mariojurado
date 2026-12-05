package org.iesalixar.daw2.dwese2627_ud04_examen.controllers;

import jakarta.validation.Valid;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.UserCreateDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.UserDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.UserDetailDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.UserUpdateDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Role;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.User;
import org.iesalixar.daw2.dwese2627_ud04_examen.mappers.UserMapper;
import org.iesalixar.daw2.dwese2627_ud04_examen.repositories.RoleRepository;
import org.iesalixar.daw2.dwese2627_ud04_examen.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Locale;
import java.util.Optional;

/**
 * Controlador que maneja las operaciones CRUD para la entidad {@link User}.
 */
@Controller
@RequestMapping("/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    // Política de caducidad de contraseña expresada en días.
    private static final int PASSWORD_EXPIRY_DAYS = 90;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;


    /**
     * Lista paginada de usuarios.
     *
     * @param pageable paginación/ordenación (page, size, sort) resuelta desde la URL
     * @param model    modelo para la vista
     * @param locale   locale para mensajes i18n
     * @return vista Thymeleaf del listado ({@code views/user/user-list})
     */
    @GetMapping
    public String listUsers(
            @PageableDefault(size = 10, sort = "email", direction = Sort.Direction.ASC) Pageable pageable,
            Model model,
            Locale locale) {

        logger.info("Listando usuarios page={}, size={}, sort={}",
                pageable.getPageNumber(), pageable.getPageSize(), pageable.getSort());

        try {
            Page<UserDTO> listUsersDTOs = userRepository.findAll(pageable).map(UserMapper::toDTO);

            logger.info("Se han cargado {} usuarios en la página {}.",
                    listUsersDTOs.getNumberOfElements(), listUsersDTOs.getNumber());

            model.addAttribute("page", listUsersDTOs);

            // Para mantener el sort actual en los enlaces de la vista.
            String sortParam = "email,asc";
            if (listUsersDTOs.getSort().isSorted()) {
                Sort.Order order = listUsersDTOs.getSort().iterator().next();
                sortParam = order.getProperty() + "," + order.getDirection().name().toLowerCase();
            }
            model.addAttribute("sortParam", sortParam);

        } catch (Exception e) {
            logger.error("Error al listar los usuarios: {}", e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.user-controller.list.error", null, locale);
            model.addAttribute("errorMessage", errorMessage);

            // Añadimos una página vacía para evitar errores en Thymeleaf.
            model.addAttribute("page", Page.empty(pageable));
            // Establecemos un parámetro de ordenación por defecto.
            model.addAttribute("sortParam", "email,asc");
        }

        return "views/user/user-list";
    }


    /**
     * Muestra el formulario para crear un nuevo usuario.
     *
     * @param model modelo para la vista
     * @param locale locale (no se usa aquí, pero lo dejamos por consistencia si luego quieres mensajes)
     * @return vista Thymeleaf del formulario ({@code views/user/user-form})
     */
    @GetMapping("/new")
    public String showNewForm(Model model, Locale locale) {
        logger.info("Mostrando formulario para nuevo usuario.");

        model.addAttribute("user", new UserCreateDTO());

        // Lista de roles para el <select multiple>
        model.addAttribute("allRoles", roleRepository.findAll());

        return "views/user/user-form";
    }


    /**
     * Muestra el formulario para editar un usuario existente.
     *
     * @param id     id del usuario a editar
     * @param model  modelo para la vista
     * @param ra     mensajes flash (si se redirige)
     * @param locale locale para i18n
     * @return formulario o redirect al listado si el usuario no existe / error
     */
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id,
                               Model model,
                               RedirectAttributes ra,
                               Locale locale) {

        logger.info("Mostrando formulario de edición para el usuario con ID {}", id);

        try {
            Optional<User> userOpt = userRepository.findById(id);

            if (userOpt.isEmpty()) {
                logger.warn("No se encontró el usuario con ID {}", id);
                String msg = messageSource.getMessage("msg.user-controller.edit.notfound", null, locale);
                ra.addFlashAttribute("errorMessage", msg);
                return "redirect:/users";
            }

            User user = userOpt.get();
            UserUpdateDTO userDTO = UserMapper.toUpdateDTO(user);

            model.addAttribute("user", userDTO);
            // Siempre enviar la lista de roles para el <select multiple>
            model.addAttribute("allRoles", roleRepository.findAll());

        } catch (Exception e) {
            logger.error("Error al obtener el usuario con ID {}: {}", id, e.getMessage(), e);
            String msg = messageSource.getMessage("msg.user-controller.edit.error", null, locale);
            ra.addFlashAttribute("errorMessage", msg);
            return "redirect:/users";
        }

        return "views/user/user-form";
    }


    /**
     * Inserta un nuevo usuario.
     * <p>
     * Si hay errores de validación, se vuelve a pintar el formulario y se recarga la lista de roles,
     * porque el {@code <select multiple>} necesita sus opciones.
     * </p>
     *
     * @param userDTO            datos del formulario
     * @param result             resultado de validación
     * @param model              modelo para re-pintar el formulario si hay errores
     * @param redirectAttributes mensajes flash
     * @param locale             locale para i18n
     * @return redirect al listado si OK o formulario/redirect si hay errores
     */
    @PostMapping("/insert")
    public String insertUser(@Valid @ModelAttribute("user") UserCreateDTO userDTO,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Insertando nuevo usuario con email {}", userDTO.getEmail());

        try {
            if (result.hasErrors()) {
                model.addAttribute("allRoles", roleRepository.findAll());
                return "views/user/user-form";
            }

            if (userRepository.existsByEmail(userDTO.getEmail())) {
                logger.warn("El email {} ya existe.", userDTO.getEmail());
                String errorMessage = messageSource.getMessage("msg.user-controller.insert.emailExist", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
                return "redirect:/users/new";
            }

            LocalDateTime lastPasswordChange = userDTO.getLastPasswordChange() != null
                    ? userDTO.getLastPasswordChange()
                    : LocalDateTime.now();
            userDTO.setLastPasswordChange(lastPasswordChange);
            userDTO.setPasswordExpiresAt(lastPasswordChange.plusDays(PASSWORD_EXPIRY_DAYS));

            HashSet<Role> roles = new HashSet<>(roleRepository.findAllByIdIn(userDTO.getRoleIds()));

            User user = UserMapper.toEntity(userDTO, roles);
            userRepository.save(user);
            logger.info("Usuario {} insertado con éxito.", userDTO.getEmail());

        } catch (Exception e) {
            logger.error("Error al insertar el usuario {}: {}", userDTO.getEmail(), e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.user-controller.insert.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
        }
        return "redirect:/users";
    }


    /**
     * Actualiza un usuario existente.
     * <p>
     * Si hay errores de validación y vuelves al formulario, debes recargar {@code allRoles}
     * (igual que en insert), porque el select necesita las opciones.
     * </p>
     *
     * @param userDTO            datos del formulario
     * @param result             resultado de validación
     * @param model              modelo para re-pintar el formulario si hay errores
     * @param redirectAttributes mensajes flash
     * @param locale             locale para i18n
     * @return redirect al listado si OK; redirect al edit si duplicado; redirect al listado si no existe
     */
    @PostMapping("/update")
    public String updateUser(@Valid @ModelAttribute("user") UserUpdateDTO userDTO,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Actualizando usuario con ID {}", userDTO.getId());

        try {
            if (result.hasErrors()) {
                model.addAttribute("allRoles", roleRepository.findAll());
                return "views/user/user-form";
            }

            if (userRepository.existsByEmailAndIdNot(userDTO.getEmail(), userDTO.getId())) {
                logger.warn("El email {} ya existe para otro usuario.", userDTO.getEmail());
                String errorMessage = messageSource.getMessage("msg.user-controller.update.emailExist", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
                return "redirect:/users/edit?id=" + userDTO.getId();
            }

            Optional<User> userOpt = userRepository.findById(userDTO.getId());
            if (userOpt.isEmpty()) {
                logger.warn("No se encontró el usuario con ID {}", userDTO.getId());
                String notFound = messageSource.getMessage("msg.user-controller.detail.notFound", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", notFound);
                return "redirect:/users";
            }

            LocalDateTime lastPasswordChange = userDTO.getLastPasswordChange() != null
                    ? userDTO.getLastPasswordChange()
                    : LocalDateTime.now();
            userDTO.setLastPasswordChange(lastPasswordChange);
            userDTO.setPasswordExpiresAt(lastPasswordChange.plusDays(PASSWORD_EXPIRY_DAYS));

            HashSet<Role> roles = new HashSet<>(roleRepository.findAllByIdIn(userDTO.getRoleIds()));

            User user = userOpt.get();
            UserMapper.copyToExistingEntity(userDTO, user, roles);
            userRepository.save(user);
            logger.info("Usuario con ID {} actualizado con éxito.", user.getId());

        } catch (Exception e) {
            logger.error("Error al actualizar el usuario con ID {}: {}", userDTO.getId(), e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.user-controller.update.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
        }
        return "redirect:/users";
    }


    /**
     * Elimina un usuario por id.
     *
     * @param id                 id del usuario
     * @param redirectAttributes mensajes flash
     * @param locale             locale para i18n
     * @return redirect al listado
     */
    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Eliminando usuario con ID {}", id);

        try {
            Optional<User> userOpt = userRepository.findById(id);
            if (userOpt.isEmpty()) {
                logger.warn("No se encontró el usuario con ID {}", id);
                String notFound = messageSource.getMessage("msg.user-controller.detail.notFound", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", notFound);
                return "redirect:/users";
            }

            userRepository.deleteById(id);
            logger.info("Usuario con ID {} eliminado con éxito.", id);

        } catch (Exception e) {
            logger.error("Error al eliminar el usuario con ID {}: {}", id, e.getMessage(), e);
            String errorMessage = messageSource.getMessage("msg.user-controller.delete.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", errorMessage);
        }
        return "redirect:/users";
    }


    /**
     * Muestra el detalle de un usuario específico.
     *
     * @param id                 id del usuario
     * @param model              modelo para la vista
     * @param redirectAttributes mensajes flash
     * @param locale             locale para i18n
     * @return vista de detalle o redirect al listado si no existe / error
     */
    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes,
                             Locale locale) {

        logger.info("Mostrando detalle del usuario con ID {}", id);

        try {
            Optional<User> userOpt = userRepository.findById(id);
            if (userOpt.isEmpty()) {
                logger.warn("No se encontró el usuario con ID {}", id);
                String msg = messageSource.getMessage("msg.user-controller.detail.notFound", null, locale);
                redirectAttributes.addFlashAttribute("errorMessage", msg);
                return "redirect:/users";
            }

            User user = userOpt.get();
            UserDetailDTO userDTO = UserMapper.toDetailDTO(user);
            model.addAttribute("user", userDTO);
            return "views/user/user-detail";

        } catch (Exception e) {
            logger.error("Error al obtener el detalle del usuario {}: {}", id, e.getMessage(), e);
            String msg = messageSource.getMessage("msg.user-controller.detail.error", null, locale);
            redirectAttributes.addFlashAttribute("errorMessage", msg);
            return "redirect:/users";
        }
    }
}
