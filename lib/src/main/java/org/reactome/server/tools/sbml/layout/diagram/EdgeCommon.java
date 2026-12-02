package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/** An object drawn as lines: a reaction (an edge) or a link. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class EdgeCommon extends DiagramObject {
    private List<Segment> segments;
    private List<ReactionPart> inputs;
    private List<ReactionPart> outputs;
    private List<ReactionPart> catalysts;
    private List<ReactionPart> inhibitors;
    private List<ReactionPart> activators;

    /** @return the backbone's segments, or null */
    public List<Segment> getSegments() {
        return segments;
    }

    /** @return the inputs, or null */
    public List<ReactionPart> getInputs() {
        return inputs;
    }

    /** @return the outputs, or null */
    public List<ReactionPart> getOutputs() {
        return outputs;
    }

    /** @return the catalysts, or null */
    public List<ReactionPart> getCatalysts() {
        return catalysts;
    }

    /** @return the inhibitors, or null */
    public List<ReactionPart> getInhibitors() {
        return inhibitors;
    }

    /** @return the activators, or null */
    public List<ReactionPart> getActivators() {
        return activators;
    }
}
