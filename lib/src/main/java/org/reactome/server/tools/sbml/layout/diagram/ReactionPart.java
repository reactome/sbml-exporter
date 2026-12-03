package org.reactome.server.tools.sbml.layout.diagram;

import java.util.List;

/** A reaction's input, output, catalyst, activator or inhibitor: the node it links, and its branch's points. */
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
