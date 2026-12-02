package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/** A reaction's input, output, catalyst, activator or inhibitor: the node it links, and its branch's points. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ReactionPart {
    private Long id;
    private List<Coordinate> points;

    /** @return the id of the node this part links */
    public Long getId() {
        return id;
    }

    /** @return the branch's points, or null */
    public List<Coordinate> getPoints() {
        return points;
    }
}
