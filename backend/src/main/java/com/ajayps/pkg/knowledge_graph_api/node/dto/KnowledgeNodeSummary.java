package com.ajayps.pkg.knowledge_graph_api.node.dto;

import lombok.*;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KnowledgeNodeSummary {

    private UUID id;

    private String title;

    private Set<String> labels;

}
