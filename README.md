# GroupDocs Viewer Java – Render Visio as SVG for High Zoom

## Overview
This showcase project demonstrates how to use **GroupDocs Viewer** (Java) to render a Visio diagram (`.vsdx`) to HTML as **vector SVG** for high zoom. The key API call is `HtmlViewOptions.setForPrinting(true)`, which converts output pages to SVG so diagram quality stays sharp at any zoom level. It is a minimal, runnable Maven project that helps developers view Visio drawings without Microsoft Visio installed.

## Prerequisites
- **Java Development Kit (JDK) 8** or higher
- **Apache Maven** 3.5+ installed and added to your `PATH`
- An **Internet connection** for Maven to download dependencies

## License
GroupDocs Viewer requires a license file to work without evaluation limitations (watermarks, page limits, etc.).

1. **Obtain a temporary license** – Visit https://purchase.groupdocs.com/temporary-license/ to get a free 30‑day temporary license.
2. **Place the license file** – Save the downloaded `GroupDocs.Viewer.Java.lic` file in the **project root directory** (the same level where `pom.xml` resides).
3. **Without a license** – The library will run in evaluation mode which adds watermarks to rendered pages and may impose other restrictions.

## Project Structure
```
render-visio-svg-high-zoom-groupdocs-viewer-java/
│   pom.xml
│   README.md
│   GroupDocs.Viewer.Java.lic   (optional – place your license here)
│
├───src
│   └───main
│       └───java
│           └───com
│               └───groupdocs
│                   └───viewer
│                       └───examples
│                           └───RenderVisioToSvgHighZoomExample.java
│
├───resources
│   ├───input
│   │   └───sample.vsdx          (sample Visio diagram – replace with your own)
│   └───output                   (generated HTML pages with embedded SVG will be saved here)
```

## Setup & Run
1. **Clone or copy the project**
   ```bash
   git clone https://github.com/your-repo/render-visio-svg-high-zoom-groupdocs-viewer-java.git
   cd render-visio-svg-high-zoom-groupdocs-viewer-java
   ```
2. **Add your license file** (optional but recommended) – copy `GroupDocs.Viewer.Java.lic` into the project root.
3. **Place a Visio file** you want to render inside `resources/input/`. The project already contains `sample.vsdx`, which you can replace.
4. **Build the project**
   ```bash
   mvn clean compile
   ```
5. **Run the example**
   - Using Maven Exec plugin:
     ```bash
     mvn exec:java
     ```

## What Happens When You Run It?
- The program loads the license (if present).
- It checks `resources/input/sample.vsdx`. If the file is missing, execution stops with an error message.
- An output directory `resources/output/` is created if it does not already exist.
- `setForPrinting(true)` converts the Visio pages to vector SVG inside HTML.
- HTML pages are written as `page_1.html`, `page_2.html`, and so on.
- Console output informs you about the progress and any possible errors.

## Customization
- **Disable SVG/print optimization** – remove or set `options.setForPrinting(false)` for regular HTML output.
- **Use external resources** – replace `HtmlViewOptions.forEmbeddedResources(...)` with `HtmlViewOptions.forExternalResources(...)` to write assets into separate files.
- **Render to PDF or images** – use `PdfViewOptions`, `PngViewOptions`, or `JpgViewOptions` instead of HTML options.
- **Render another diagram** – replace `resources/input/sample.vsdx` with another Visio file, or change `INPUT_FILE` in the source.
- **Render a page range** – call `viewer.view(options, 1, 2)` to render the first two pages instead of the whole document.

## Notes
- `setForPrinting(true)` is what turns Visio HTML pages into vector SVG (supported for diagram formats such as VSDX/VSD). Output is still `.html`, not standalone `.svg` files—open it in a browser to zoom without quality loss.
- Supported Visio formats include VSDX, VSD, VSDM, VSSX, VSTX, VDX, and related stencil/template formats.
- Ensure the `resources/input/` and `resources/output/` directories are at the same level as `pom.xml` as shown in the structure above.
- Official docs: [Optimize HTML for printing (SVG)](https://docs.groupdocs.com/viewer/java/how-to-optimize-output-html-for-printing/), [Render Visio documents](https://docs.groupdocs.com/viewer/java/render-visio-documents/).

---

*This is a showcase project for GroupDocs Viewer. It is intended for demonstration and educational purposes.*
