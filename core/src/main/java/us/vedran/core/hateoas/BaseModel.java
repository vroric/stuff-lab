package us.vedran.core.hateoas;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@SuperBuilder
@Getter
public abstract class BaseModel {
    private final List<Link> links = new ArrayList<>();

    public BaseModel link(Link link) {
        this.links.add(link);
        return this;
    }
}
