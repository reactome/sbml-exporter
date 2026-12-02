package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** What every object a diagram draws has. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class DiagramObject {
    private Long id;
    private Long reactomeId;
    private String displayName;
    private String renderableClass;
    private Coordinate position;
    private Boolean isDisease;

    /** @return the object's id, unique in its diagram */
    public Long getId() {
        return id;
    }

    /** @return the database id of what the object draws, or null */
    public Long getReactomeId() {
        return reactomeId;
    }

    /** @return the object's name */
    public String getDisplayName() {
        return displayName;
    }

    /** @return how the object is drawn ("Protein", "Reaction" and so on) */
    public String getRenderableClass() {
        return renderableClass;
    }

    /** @return the object's position, or null */
    public Coordinate getPosition() {
        return position;
    }

    /** @return whether the object is a disease object, or null */
    public Boolean getIsDisease() {
        return isDisease;
    }
}
