package org.reactome.server.tools.sbml.layout.diagram;

/** A straight part of a reaction's backbone. */
public final class Segment {
    private Coordinate from;
    private Coordinate to;

    /** @return where the segment starts */
    public Coordinate getFrom() {
        return from;
    }

    /** @return where the segment ends */
    public Coordinate getTo() {
        return to;
    }
}
