package us.vedran.users.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import us.vedran.users.dto.User;
import us.vedran.users.hateoas.UserLinkInjector;
import us.vedran.users.services.UserService;

import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UsersController {
    private final UserService userService;
    private final UserLinkInjector linkInjector;

    public UsersController(UserService userService, UserLinkInjector linkInjector) {
        this.userService = userService;
        this.linkInjector = linkInjector;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Page<User> getUsers(@PageableDefault(size = 5) Pageable pageable) {
        return userService.getUsers(pageable).map(linkInjector::inject);
    }

    @GetMapping("/{userId}")
    public Optional<User> getUser(@PathVariable String userId) {
        return userService.getUser(userId).map(linkInjector::inject);
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
    }
}
