package us.vedran.users.hateoas;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import us.vedran.core.hateoas.Link;
import us.vedran.users.dto.User;

@Component
public class UserLinkInjector {
    public User inject(User user) {
        // self link
        user.link(link(user, "self", "GET"));
        // delete link
        user.link(link(user, "delete-user", "DELETE"));
        return user;
    }

    private Link link(User user, String rel, String method) {
        String href = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(user.getId())
                .toUri()
                .toString();
        return new Link(href, rel, method);
    }
}
