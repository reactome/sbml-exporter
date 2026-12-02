package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** A node's box. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class NodeProperties {
    private Double x;
    private Double y;
    private Double width;
    private Double height;

    /** @return the box's left */
    public Double getX() {
        return x;
    }

    /** @return the box's top */
    public Double getY() {
        return y;
    }

    /** @return the box's width */
    public Double getWidth() {
        return width;
    }

    /** @return the box's height */
    public Double getHeight() {
        return height;
    }
}
