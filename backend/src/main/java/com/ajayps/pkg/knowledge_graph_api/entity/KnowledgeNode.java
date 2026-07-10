package com.ajayps.pkg.knowledge_graph_api.entity.base;

import com.ajayps.pkg.knowledge_graph_api.entity.KnowledgeRelationship;
import com.ajayps.pkg.knowledge_graph_api.entity.NodeType;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Node("KnowledgeNode")
public class KnowledgeNode {

    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private Set<String> labels;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Relationship(type = "CONNECTED_TO")
    private List<KnowledgeRelationship> relationships = new ArrayList<>();

}