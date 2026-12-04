package com.groupdocs.viewer.examples.advanced_usage.rendering.rendering_options_by_document_type.rendering_web_documents;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.examples.TestFiles;
import com.groupdocs.viewer.examples.Utils;
import com.groupdocs.viewer.options.PdfViewOptions;

import java.nio.file.Path;

/**
 * This example demonstrates how to render a web document to PDF with custom page margins.
 */
public class RenderWebWithMargins {
    public static void run() {
        Path outputDirectory = Utils.getOutputDirectoryPath("RenderWebWithMargins");
        Path outputFilePath = outputDirectory.resolve("output.pdf");

        try (Viewer viewer = new Viewer(TestFiles.SAMPLE_MHTML)) {
            PdfViewOptions viewOptions = new PdfViewOptions(outputFilePath);
            // Specify the size of page margins in points.
            viewOptions.getWebDocumentOptions().setLeftMargin(40);
            viewOptions.getWebDocumentOptions().setRightMargin(40);
            viewOptions.getWebDocumentOptions().setTopMargin(40);
            viewOptions.getWebDocumentOptions().setBottomMargin(40);
            viewer.view(viewOptions);
        }

        System.out.println("\nSource document rendered successfully.\nCheck output in " + outputDirectory);
    }
}
