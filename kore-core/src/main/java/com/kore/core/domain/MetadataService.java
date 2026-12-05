package com.kore.core.domain;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.text.PDFTextStripper;

public class MetadataService {

  private final Logger logger = Logger.getLogger(
      MetadataService.class.getName());

  public MetadataService() {
  }

  public Map<String, Object> extract() {
    InputStream input = MetadataService.class
        .getClassLoader()
        .getResourceAsStream("tmp/plantilla_oficio_borrador.pdf");
    Map<String, Object> metadata = new HashMap<>();

    if (input == null) {
      throw new IllegalArgumentException("Resource not found");
    }

    try (PDDocument pdf = Loader.loadPDF(input.readAllBytes())) {
      PDDocumentInformation info = pdf.getDocumentInformation();

      metadata.put("Author", info.getAuthor());
      metadata.put("CreatedAt", info.getCreationDate());

    } catch (Exception e) {
      logger.warning("Error en la lectura del documento");
    }

    return metadata;
  }
}
