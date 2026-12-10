# Render Visio Diagrams as SVG for High Zoom — GroupDocs Viewer for Java

This repository demonstrates rendering Visio diagrams (VSDX) as scalable vector graphics (SVG) for high zoom using GroupDocs Viewer for Java. It provides quick VSDX rendering to SVG without needing a full Office installation, ideal for basic viewing scenarios requiring zoomable, resolution-independent output.

## Problem & Solution

Visio diagrams (VSDX) are vector-based, but many viewers rasterize them at low resolution, causing pixelation during zoom. GroupDocs Viewer for Java renders Visio diagrams to HTML with embedded SVG resources, preserving vector fidelity at any zoom level. This makes it ideal for web-based Visio viewers, dashboards, and documentation tools.

This example shows how to:
- Load a Visio diagram from local disk
- Configure rendering to HTML with embedded SVG resources
- Output files that support high zoom without quality loss

## How it works

```mermaid
flowchart LR
    A[visio-sample.vsdx] --> B[Viewer constructor with LoadOptions]
    B --> C[viewer.getFileInfo()]
    C --> D[HtmlViewOptions.forEmbeddedResources]
    D --> E[viewer.view(viewOptions)]
    E --> F[index.html + embedded SVG resources]
```

**Important:** GroupDocs Viewer renders Visio to HTML with embedded SVG graphics—not standalone `.svg` files. To extract raw SVG, parse the HTML output and extract `<svg>` elements manually.

## Topics covered

- Render Visio diagrams (VSDX) as scalable vector graphics (SVG) for high zoom.

## Prerequisites

- Java 8 or higher
- Maven 3.x
- A Visio diagram (VSDX) placed in `src/main/resources/input/`

## License

This example uses GroupDocs Viewer for Java. For full functionality, apply a temporary or permanent license:

- [Apply a temporary license](https://purchase.groupdocs.com/temporary-license)
- [Purchase a license](https://purchase.groupdocs.com/buy)

## Setup & Run

1. Clone the repository.
2. Place a sample `.vsdx` file at `src/main/resources/input/visio-sample.vsdx`.
3. Run:

```bash
mvn compile exec:java
```

Output will be saved to `src/main/resources/output/visio-svg-high-zoom/`. Open `index.html` in a browser to view with high zoom.

## FAQ

**Q: Does GroupDocs Viewer output standalone SVG files for Visio?**
A: No. It renders Visio diagrams to HTML with embedded SVG graphics. Standalone SVG extraction requires parsing the HTML output.

**Q: Why use HTML with embedded SVG instead of PNG/JPG?**
A: SVG preserves vector fidelity at any zoom level, making it ideal for high-resolution viewing, while raster formats (PNG/JPG) degrade quality when zoomed.

**Q: What if my Visio file is password-protected?**
A: Use `LoadOptions.setPassword(String)` before passing it to the `Viewer` constructor.

## Documentation

For more details, see the [official GroupDocs Viewer for Java documentation](https://docs.groupdocs.com/viewer/java/).
