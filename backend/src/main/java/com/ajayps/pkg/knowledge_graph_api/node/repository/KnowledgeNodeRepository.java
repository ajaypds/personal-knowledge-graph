package com.ajayps.pkg.knowledge_graph_api.node.repository;

import com.ajayps.pkg.knowledge_graph_api.node.entity.KnowledgeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface KnowledgeNodeRepository extends Neo4jRepository<KnowledgeNode, UUID> {
}
