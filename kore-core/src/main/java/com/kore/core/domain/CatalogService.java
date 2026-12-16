package com.kore.core.domain;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CatalogService {

  private static final boolean IN_MEMORY = true;

  private final Logger logger = Logger.getLogger(this.getClass().getName());

  private Set<ResourceEntry> resources = new HashSet<>();

  public CatalogService(Set<ResourceEntry> resources) {
    this.resources = resources;
  }

  public Set<ResourceEntry> index() throws IOException {
    return resources;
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
          Instant.now());
      resources.add(resource);
      logger.log(Level.INFO, "Recurso almacenado correctamente", resource);
      return resourceId;
    } else {
      throw new RuntimeException("Only in memory service avaliable");
    }
  }

  public static CatalogService initialize() throws URISyntaxException {
    URI uri = CatalogService.class.getClassLoader().getResource("tmp").toURI();

    File root = new File(uri);

    if (!root.isDirectory()) {
      throw new RuntimeException("Root uri is not a directory");
    }

    Set<ResourceEntry> resources = new HashSet<>();

    // Obtener archivos dentro de subdirectorios
    /*
     * try (Stream<Path> files = Files.walk(directoryPath)) {
     * files.forEach(file -> System.out.println(file.getFileName()));
     * }
     */

    try {
      File[] files = root.listFiles();
      for (int i = 0; i < files.length; i++) {
        ResourceEntry resource = ResourceEntry.fromFile(files[i]);
        resources.add(resource);

      }
    } catch (Exception e) {
      throw new RuntimeException(e);
    }

    return new CatalogService(resources);
  }
}
