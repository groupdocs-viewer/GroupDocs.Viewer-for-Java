package com.groupdocs.viewer.examples.advanced_usage.rendering.rendering_options_by_document_type.rendering_email_messages;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.examples.TestFiles;
import com.groupdocs.viewer.examples.Utils;
import com.groupdocs.viewer.options.HtmlViewOptions;
import com.groupdocs.viewer.options.ViewInfoOptions;
import com.groupdocs.viewer.results.MailMessageViewInfo;
import com.groupdocs.viewer.results.ViewInfo;

import java.nio.file.Path;

public class GetMailMessageInfo {

    /**
     * This example demonstrates how to get mail message metadata
     * (From, Subject, Sent) before rendering an email message.
     */
    public static void run() {
        Path outputDirectory = Utils.getOutputDirectoryPath("GetMailMessageInfo");
        Path pageFilePathFormat = outputDirectory.resolve("page_{0}.html");

        try (Viewer viewer = new Viewer(TestFiles.SAMPLE_EML)) {
            ViewInfo generalInfo = viewer.getViewInfo(ViewInfoOptions.forHtmlView());
            MailMessageViewInfo mailMessageInfo = (MailMessageViewInfo) generalInfo;

            System.out.printf("From: %s; Subject: %s; Sent: %s.%n",
                    mailMessageInfo.getFrom(),
                    mailMessageInfo.getSubject(),
                    mailMessageInfo.getSent());

            HtmlViewOptions viewOptions = HtmlViewOptions.forEmbeddedResources(pageFilePathFormat);
            viewer.view(viewOptions);
        }

        System.out.println("\nSource document rendered successfully.\nCheck output in " + outputDirectory);
    }
}
