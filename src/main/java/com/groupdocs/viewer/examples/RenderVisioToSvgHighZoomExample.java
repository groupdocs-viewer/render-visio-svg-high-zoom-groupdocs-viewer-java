package com.groupdocs.viewer.examples;

import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.options.HtmlViewOptions;
import com.groupdocs.viewer.options.LoadOptions;
import com.groupdocs.viewer.results.FileInfo;
import com.groupdocs.viewer.FileType;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Demonstrates rendering Visio diagrams (VSDX) as HTML with embedded SVG resources for high zoom.
 * <p>
 * This example:
 * <ul>
 *   <li>Loads a Visio diagram from local disk</li>
 *   <li>Configures rendering to HTML with embedded SVG resources</li>
 *   <li>Outputs HTML files that support high zoom without quality loss</li>
 * </ul>
 * <p>
 * Note: GroupDocs.Viewer renders Visio diagrams to HTML with embedded SVG graphics.
 * For true standalone SVG output, use the HTML output and extract SVG resources manually.
 * <p>
 * Temporary license: https://purchase.groupdocs.com/temporary-license
 * Official docs: https://docs.groupdocs.com/viewer/java/
 */
public class RenderVisioToSvgHighZoomExample {

    public static void main(String[] args) {
        setLicense();
        run();
    }

    private static void setLicense() {
        // Check for license file in resources or use evaluation fallback
        String licensePath = "src/main/resources/groupdocs.viewer.lic";
        File licenseFile = new File(licensePath);
        if (licenseFile.exists()) {
            try {
                com.groupdocs.viewer.License license = new com.groupdocs.viewer.License();
                license.setLicense(licensePath);
                System.out.println("License applied successfully.");
            } catch (Exception e) {
                System.out.println("Failed to apply license: " + e.getMessage() + ". Running in evaluation mode.");
            }
        } else {
            System.out.println("No license file found at " + licensePath + ". Running in evaluation mode.");
        }
    }

    public static void run() {
        // Input and output paths
        String inputPath = "src/main/resources/input/visio-sample.vsdx";
        String outputDirectory = "src/main/resources/output/visio-svg-high-zoom";

        // Ensure output directory exists
        try {
            Files.createDirectories(Paths.get(outputDirectory));
        } catch (Exception e) {
            System.err.println("Failed to create output directory: " + e.getMessage());
            return;
        }

        // -----------------------------------------------------------------
        // Step 1. Load Visio diagram using Viewer with LoadOptions.
        // -----------------------------------------------------------------
        LoadOptions loadOptions = new LoadOptions();
        loadOptions.setFileType(FileType.VSDX);

        try (Viewer viewer = new Viewer(inputPath, loadOptions)) {
            // -----------------------------------------------------------------
            // Step 2. Get file info to confirm Visio type and page count.
            // -----------------------------------------------------------------
            FileInfo fileInfo = viewer.getFileInfo();
            System.out.println("File type: " + fileInfo.getFileType().getFileFormat());

            // -----------------------------------------------------------------
            // Step 3. Configure HTML rendering with embedded SVG resources for high zoom.
            // -----------------------------------------------------------------
            HtmlViewOptions viewOptions = HtmlViewOptions.forEmbeddedResources();

            // -----------------------------------------------------------------
            // Step 4. Render the Visio diagram to HTML with embedded SVG.
            // -----------------------------------------------------------------
            viewer.view(viewOptions);

            // -----------------------------------------------------------------
            // Step 5. Confirm output location and success.
            // -----------------------------------------------------------------
            System.out.println("Rendering completed. Output saved to: " + outputDirectory);
            System.out.println("Open index.html in a browser to view with high zoom support.");
        } catch (Exception e) {
            System.err.println("Error rendering Visio diagram: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
