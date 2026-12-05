package com.kore.core.domain;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CatalogService {

  private static final boolean IN_MEMORY = true;

  private final Logger logger = Logger.getLogger(this.getClass().getName());

  private Map<ResourceId, ResourceEntry> resources = new HashMap<>();

  public List<ResourceEntry> index() {
    return resources.values().stream().toList();
  }

  public ResourceId store(UUID organizationId, String name, ResourceType type) {
    if (IN_MEMORY) {
      logger.info("Almacenando nuevo recurso al catalogo");
      ResourceId resourceId = ResourceId.generate();
      ResourceEntry resource = new ResourceEntry(
        resourceId,
        organizationId,
        name,
        type,
        Map.of(),
        Instant.now()
      );
      resources.put(resourceId, resource);
      logger.log(Level.INFO, "Recurso almacenado correctamente", resource);
      return resourceId;
    } else {
      throw new RuntimeException("Only in memory service avaliable");
    }
  }
}
