package com.groupdocs.viewer.examples.advanced_usage.rendering.rendering_options_by_document_type.rendering_spreadsheets;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.examples.TestFiles;
import com.groupdocs.viewer.examples.Utils;
import com.groupdocs.viewer.options.PdfViewOptions;

import java.nio.file.Path;

/**
 * This example demonstrates how to set worksheet margins when converting a spreadsheet to PDF.
 */
public class SetWorksheetMargins {
    public static void run() {
        Path outputDirectory = Utils.getOutputDirectoryPath("SetWorksheetMargins");
        Path outputFilePath = outputDirectory.resolve("output.pdf");

        try (Viewer viewer = new Viewer(TestFiles.SAMPLE_INVOICE_XLSX)) {
            PdfViewOptions viewOptions = new PdfViewOptions(outputFilePath);

            // Set margins for worksheets in the output pdf pages
            viewOptions.getSpreadsheetOptions().setLeftMargin(0);
            viewOptions.getSpreadsheetOptions().setRightMargin(0.5);
            viewOptions.getSpreadsheetOptions().setTopMargin(1);
            viewOptions.getSpreadsheetOptions().setBottomMargin(-10); // set to default value

            viewer.view(viewOptions);
        }

        System.out.println("\nSource document rendered successfully.\nCheck output in " + outputDirectory);
    }
}
