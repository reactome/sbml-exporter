package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** A point. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Coordinate {
    private Double x;
    private Double y;

    /** @return the x coordinate */
    public Double getX() {
        return x;
    }

    /** @return the y coordinate */
    public Double getY() {
        return y;
    }
}
