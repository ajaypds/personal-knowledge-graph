package com.ajayps.pkg.knowledge_graph_api.node.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateKnowledgeNodeRequest {

    @NotBlank(message = "Title is required.")
    @Size(max = 200)
    private String title;

    @Size(max = 5000)
    private String description;

    @Builder.Default
    private Set<String> labels = new HashSet<>();

    @Builder.Default
    private Map<String, String> properties = new HashMap<>();

}
