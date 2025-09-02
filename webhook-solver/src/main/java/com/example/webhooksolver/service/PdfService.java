package com.example.webhooksolver.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.RestTemplate;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PdfService {
    private final Logger log = LoggerFactory.getLogger(PdfService.class);
    private final RestTemplate rest = new RestTemplate();

    @Value("${app.download.dir:./downloads}")
    private String downloadDir;

    public Path downloadPdf(String url) throws IOException {
        // This tries a direct GET. For Google Drive share links we use the "uc?export=download&id=" form.
        log.info("Downloading PDF from URL: {}", url);
        byte[] data = rest.getForObject(url, byte[].class);

        Files.createDirectories(Paths.get(downloadDir));
        Path out = Paths.get(downloadDir, "question.pdf");
        try (OutputStream os = Files.newOutputStream(out)) {
            os.write(data);
        }
        return out;
    }

    public String extractText(Path pdfPath) throws IOException {
        try (PDDocument doc = PDDocument.load(pdfPath.toFile())) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(doc);
            return text == null ? "" : text;
        }
    }
}
