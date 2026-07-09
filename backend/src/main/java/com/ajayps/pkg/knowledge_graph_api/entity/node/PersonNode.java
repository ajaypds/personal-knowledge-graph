package com.ajayps.pkg.knowledge_graph_api.entity.node;

import com.ajayps.pkg.knowledge_graph_api.entity.base.KnowledgeNode;
import org.springframework.data.neo4j.core.schema.Node;

@Node("PersonNode")
public class PersonNode extends KnowledgeNode {
}
