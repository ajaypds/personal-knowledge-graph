package com.ajayps.pkg.knowledge_graph_api.node.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KnowledgeNodeResponse {

    private UUID id;

    private String title;

    private String description;

    private Set<String> labels;

    private Map<String, String> properties;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
