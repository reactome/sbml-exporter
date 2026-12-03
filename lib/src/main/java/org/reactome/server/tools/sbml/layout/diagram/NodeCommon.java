package org.reactome.server.tools.sbml.layout.diagram;

/** An object drawn as a box: a node, a note or a compartment. */
public abstract class NodeCommon extends DiagramObject {
    private NodeProperties prop;

    /** @return the object's box */
    public NodeProperties getProp() {
        return prop;
    }
}
