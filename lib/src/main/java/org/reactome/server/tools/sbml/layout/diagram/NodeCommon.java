package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** An object drawn as a box: a node, a note or a compartment. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class NodeCommon extends DiagramObject {
    private NodeProperties prop;

    /** @return the object's box */
    public NodeProperties getProp() {
        return prop;
    }
}
