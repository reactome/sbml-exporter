package org.reactome.server.tools.sbml.layout.diagram;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

/** A pathway's diagram file, {stId}.json. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonIgnoreProperties(ignoreUnknown = true)
public final class Diagram {
    private static final ObjectMapper MAPPER =
            new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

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
