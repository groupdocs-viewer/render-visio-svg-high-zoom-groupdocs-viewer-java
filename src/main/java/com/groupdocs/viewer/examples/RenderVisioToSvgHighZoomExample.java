package com.groupdocs.viewer.examples;

import com.groupdocs.viewer.License;
import com.groupdocs.viewer.Viewer;
import com.groupdocs.viewer.options.HtmlViewOptions;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


/**
 * Demonstrates rendering a Visio diagram (VSDX) to HTML with embedded SVG resources for high zoom.
 * <p>
 * The example expects a Visio file (<code>sample.vsdx</code>) placed in the <code>resources/input/</code>
 * directory (project root). Rendered HTML pages with embedded SVG graphics are saved to
 * <code>resources/output/</code>. Vector SVG content keeps diagram quality at any zoom level.
 * </p>
 */
public class RenderVisioToSvgHighZoomExample {

    private static final String INPUT_FILE = "resources/input/sample.vsdx";
    private static final String OUTPUT_DIR = "resources/output/";
    private static final String LICENSE_FILE = "GroupDocs.Viewer.Java.lic";

    /**
     * Loads the GroupDocs Viewer license if the license file exists.
     * <p>
     * To get a temporary license, visit:
     * <a href="https://purchase.groupdocs.com/temporary-license/">https://purchase.groupdocs.com/temporary-license/</a>.
     * Place the downloaded <code>GroupDocs.Viewer.Java.lic</code> file in the project root directory.
     * Without a license the library works in evaluation mode with watermarks and other limitations.
     * </p>
     *
     * @param licensePath path to the license file relative to the project root
     */
    public static void loadLicense(String licensePath) {
        File licenseFile = new File(licensePath);
        if (licenseFile.exists()) {
            try {
                License license = new License();
                license.setLicense(licensePath);
                System.out.println("GroupDocs Viewer license loaded successfully.");
            } catch (Exception e) {
                System.err.println("Failed to load GroupDocs Viewer license: " + e.getMessage());
            }
        } else {
            System.out.println("License file not found at " + licensePath + ". Running in evaluation mode.");
        }
    }

    /**
     * Renders the Visio diagram to HTML with embedded SVG resources.
     * <p>
     * Visio drawings are vector-based. Rendering with {@link HtmlViewOptions#forEmbeddedResources}
     * produces HTML pages that embed SVG graphics, so zooming in a browser does not pixelate shapes.
     * HTML pages are saved with the pattern <code>page_{index}.html</code> inside the output directory.
     * </p>
     */
    public static void renderVisioToSvgHighZoom() {
        Path outDirPath = Paths.get(OUTPUT_DIR);
        try {
            if (!Files.exists(outDirPath)) {
                Files.createDirectories(outDirPath);
                System.out.println("Created output directory: " + outDirPath.toAbsolutePath());
            }
        } catch (Exception e) {
            System.err.println("Failed to create output directory: " + e.getMessage());
            return;
        }

        File inputFile = new File(INPUT_FILE);
        if (!inputFile.exists()) {
            System.err.println("Input file not found: " + INPUT_FILE);
            return;
        }

        Path pageFilePathFormat = outDirPath.resolve("page_{0}.html");

        try (Viewer viewer = new Viewer(INPUT_FILE)) {
            // Embedded resources keep SVG graphics inside each HTML page for resolution-independent zoom.
            HtmlViewOptions options = HtmlViewOptions.forEmbeddedResources(pageFilePathFormat);
            viewer.view(options);
            System.out.println("Document rendered successfully. Output saved to: " + outDirPath.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("Error during rendering: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Load license if available
        loadLicense(LICENSE_FILE);
        // Perform the rendering demonstration
        renderVisioToSvgHighZoom();
    }
}
