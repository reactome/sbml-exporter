package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** A straight part of a reaction's backbone. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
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
