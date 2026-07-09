package com.ajayps.pkg.knowledge_graph_api.entity;

import com.ajayps.pkg.knowledge_graph_api.entity.base.KnowledgeNode;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;
import java.time.LocalDateTime;

@RelationshipProperties
public class KnowledgeRelationship {

    @RelationshipId
    private Long id;

    private RelationshipType relationType;

    private Integer weight;

    private String description;

    private LocalDateTime createdAt;

    @TargetNode
    private KnowledgeNode target;

}
