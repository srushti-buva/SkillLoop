package com.skillloop.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.http.Part;

/** Saves ZIP submissions outside the web application. */
public final class FileUploadUtil {
    private static final long MAX_BYTES = 10L * 1024 * 1024;

    private FileUploadUtil() {
    }

    public static String saveZip(Part part) throws IOException {
        if (part == null || part.getSize() == 0) {
            return null; // the file is optional
        }
        String original = part.getSubmittedFileName();
        if (original == null || !original.toLowerCase().endsWith(".zip") || part.getSize() > MAX_BYTES) {
            throw new ValidationException("Upload a ZIP file of at most 10 MB.");
        }
        Path folder = Path.of(DBConnection.getProperty("upload.dir"));
        Files.createDirectories(folder);
        String storedName = TokenUtil.randomToken() + ".zip";
        try (InputStream in = part.getInputStream()) {
            Files.copy(in, folder.resolve(storedName));
        }
        return storedName;
    }
}
