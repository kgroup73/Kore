package com.kore.core.domain;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class CatalogService {

  private static final String ROOT_PATH = "kore-core/src/main/resources/tmp";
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

  public static CatalogService initialize() {
    Path directoryPath = Path.of(ROOT_PATH).toAbsolutePath().normalize();

    Set<ResourceEntry> resources = new HashSet<>();

    // Obtener archivos dentro de subdirectorios
    /*
     * try (Stream<Path> files = Files.walk(directoryPath)) {
     * files.forEach(file -> System.out.println(file.getFileName()));
     * }
     */

    try (Stream<Path> files = Files.list(directoryPath)) {
      files.forEach(path -> {
        ResourceEntry resource = ResourceEntry.fromFile(path.toFile());
        resources.add(resource);
      });
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    return new CatalogService(resources);
  }
}
