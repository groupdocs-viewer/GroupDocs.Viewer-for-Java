package com.groupdocs.viewer.examples.advanced_usage.rendering.rendering_options_by_document_type.rendering_presentation_documents;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.examples.TestFiles;
import com.groupdocs.viewer.examples.Utils;
import com.groupdocs.viewer.options.HtmlViewOptions;

import java.nio.file.Path;

/**
 * This example demonstrates how to render a presentation to pure HTML/CSS markup
 * (without SVG) with both embedded and external resources.
 */
public class RenderToPureHtml {
    public static void run() {
        Path outputDirectory = Utils.getOutputDirectoryPath("RenderToPureHtml");

        String embeddedPathFormat = outputDirectory + "/slide_{0}_embedded.html";
        String externalPathFormat = outputDirectory + "/slide_{0}.html";
        String externalResourcePathFormat = outputDirectory + "/slide_{0}_{1}";

        HtmlViewOptions embeddedOptions = HtmlViewOptions.forEmbeddedResources(embeddedPathFormat);
        HtmlViewOptions externalOptions = HtmlViewOptions.forExternalResources(
                externalPathFormat,
                externalResourcePathFormat,
                externalResourcePathFormat);
        embeddedOptions.getPresentationOptions().setRenderToPureHtml(true);
        externalOptions.getPresentationOptions().setRenderToPureHtml(true);

        try (Viewer viewer = new Viewer(TestFiles.SAMPLE_PPTX)) {
            viewer.view(embeddedOptions);
            viewer.view(externalOptions);
        }

        System.out.println("\nSource document rendered successfully.\nCheck output in " + outputDirectory);
    }
}
