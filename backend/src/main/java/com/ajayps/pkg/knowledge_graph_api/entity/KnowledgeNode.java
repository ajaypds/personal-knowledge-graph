package com.ajayps.pkg.knowledge_graph_api.entity;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Node("KnowledgeNode")
public class KnowledgeNode {

    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private Set<String> labels;
    private Map<String,String> metadata;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<KnowledgeRelationship> outgoingRelationships;

    @Relationship(type = "CONNECTED_TO")
    private List<KnowledgeRelationship> relationships = new ArrayList<>();

}