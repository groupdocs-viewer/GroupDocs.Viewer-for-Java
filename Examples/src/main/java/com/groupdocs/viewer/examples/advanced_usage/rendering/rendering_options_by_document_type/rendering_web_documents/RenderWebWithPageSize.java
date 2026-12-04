package com.groupdocs.viewer.examples.advanced_usage.rendering.rendering_options_by_document_type.rendering_web_documents;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.examples.TestFiles;
import com.groupdocs.viewer.examples.Utils;
import com.groupdocs.viewer.options.PageSize;
import com.groupdocs.viewer.options.PdfViewOptions;

import java.nio.file.Path;

/**
 * This example demonstrates how to render a web document to PDF with a predefined page size.
 */
public class RenderWebWithPageSize {
    public static void run() {
        Path outputDirectory = Utils.getOutputDirectoryPath("RenderWebWithPageSize");
        Path outputFilePath = outputDirectory.resolve("output.pdf");

        try (Viewer viewer = new Viewer(TestFiles.SAMPLE_MHTML)) {
            PdfViewOptions viewOptions = new PdfViewOptions(outputFilePath);
            // Specify the page size.
            viewOptions.getWebDocumentOptions().setPageSize(PageSize.A3);
            viewer.view(viewOptions);
        }

        System.out.println("\nSource document rendered successfully.\nCheck output in " + outputDirectory);
    }
}
