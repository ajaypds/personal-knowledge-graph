package com.ajayps.pkg.knowledge_graph_api.node.entity;

import lombok.*;
import org.springframework.data.neo4j.core.schema.*;

import java.time.LocalDateTime;
import java.util.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Node("KnowledgeNode")
public class KnowledgeNode {

    @Id
    @GeneratedValue(GeneratedValue.UUIDGenerator.class)
    private UUID id;

    @Property("title")
    private String title;

    @Property("description")
    private String description;

    @Property("labels")
    @Builder.Default
    private Set<String> labels = new HashSet<>();

    @Property("properties")
    @Builder.Default
    private Map<String,String> properties = new HashMap<>();

    @Property("createdAt")
    private LocalDateTime createdAt;

    @Property("updatedAt")
    private LocalDateTime updatedAt;

}