package org.vishal.document;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class DocumentEditor {
    private final List<String> documentElements = new ArrayList<String>();
    private String renderedDocument = "";

    public void addText(String data) {
        documentElements.add(data);
    }

    public void addImage(String path) {
        documentElements.add(path);
    }

    public String getRenderedDocument() {
        if (renderedDocument.isEmpty()) {
            StringBuilder result = new StringBuilder();
            for (String elem : documentElements) {
                if (elem.toLowerCase().endsWith(".jpg") || elem.toLowerCase().endsWith(".png")) {
                    result.append("[Image:").append(elem).append("]\n");
                } else {
                    result.append(elem).append("\n");
                }
            }
            renderedDocument = result.toString();
        }
        return renderedDocument;
    }

    public void saveToFile(String filename) {
       try (FileWriter writer = new FileWriter(filename)) {
           writer.write(renderedDocument);

       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
}
