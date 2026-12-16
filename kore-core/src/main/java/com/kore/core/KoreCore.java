package com.kore.core;

import com.kore.core.domain.CatalogService;
import com.kore.core.domain.MetadataService;
import com.kore.core.domain.ResourceType;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.UUID;

public class KoreCore {

  public static boolean APPLICATION_DEBUG_MODE = true;

  public static void main(String[] args) throws IOException, URISyntaxException {
    CatalogService service = CatalogService.initialize();
    System.out.println(service.index());
    service.store(UUID.randomUUID(), "Ventas 2026", ResourceType.DOCUMENT);
    System.out.println(service.index());

    MetadataService metadata = new MetadataService();
    metadata.extract();
    return;
  }
}
