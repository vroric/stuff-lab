package us.vedran.users.dto;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import us.vedran.core.events.UserRole;
import us.vedran.core.hateoas.BaseModel;

@SuperBuilder
@Getter
public class User extends BaseModel {
    String id;
    String name;
    UserRole role;
}
