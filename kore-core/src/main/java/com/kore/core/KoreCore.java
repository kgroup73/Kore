package com.kore.core;

import com.kore.core.domain.CatalogService;
import com.kore.core.domain.MetadataService;
import com.kore.core.domain.ResourceType;
import java.util.UUID;

public class KoreCore {

  public static boolean APPLICATION_DEBUG_MODE = true;

  public static void main(String[] args) {
    CatalogService service = new CatalogService();
    service.index();
    service.store(UUID.randomUUID(), "Ventas 2026", ResourceType.DOCUMENT);

    MetadataService metadata = new MetadataService();
    metadata.extract();
    return;
  }
}
