package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

/** A pathway's diagram file, {stId}.json. */
public final class Diagram {
    // Every class here is read through its fields, and a field the files carry and the layout does not
    // read is ignored, as diagram-reader's mapper ignored it.
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

    private String stableId;
    private Boolean forNormalDraw;
    private List<Node> nodes;
    private List<Note> notes;
    private List<Edge> edges;
    private List<Link> links;
    private List<Compartment> compartments;

    /**
     * Reads a diagram file's content.
     *
     * @param json the file's content
     * @return the diagram
     * @throws JsonProcessingException if the content is not a diagram's JSON
     */
    public static Diagram read(String json) throws JsonProcessingException {
        return MAPPER.readValue(json, Diagram.class);
    }

    /** @return the pathway's stable id */
    public String getStableId() {
        return stableId;
    }

    /** @return false for a disease diagram drawn over its normal pathway's, or null */
    public Boolean getForNormalDraw() {
        return forNormalDraw;
    }

    /** @return the nodes, or null */
    public List<Node> getNodes() {
        return nodes;
    }

    /** @return the notes, or null */
    public List<Note> getNotes() {
        return notes;
    }

    /** @return the edges (reactions), or null */
    public List<Edge> getEdges() {
        return edges;
    }

    /** @return the links, or null */
    public List<Link> getLinks() {
        return links;
    }

    /** @return the compartments, or null */
    public List<Compartment> getCompartments() {
        return compartments;
    }
}
