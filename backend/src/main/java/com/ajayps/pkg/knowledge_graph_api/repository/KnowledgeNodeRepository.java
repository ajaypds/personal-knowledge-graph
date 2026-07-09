package com.ajayps.pkg.knowledge_graph_api.repository;

import com.ajayps.pkg.knowledge_graph_api.entity.base.KnowledgeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnowledgeNodeRepository extends Neo4jRepository<KnowledgeNode, Long> {
}
