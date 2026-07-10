package com.ajayps.pkg.knowledge_graph_api.relationship.entity;

import com.ajayps.pkg.knowledge_graph_api.node.entity.KnowledgeNode;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;
import java.time.LocalDateTime;

@RelationshipProperties
public class KnowledgeRelationship {

    @RelationshipId
    private Long id;

    private RelationshipType relationType;

    private String description;

    private Integer strength;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @TargetNode
    private KnowledgeNode target;

}
