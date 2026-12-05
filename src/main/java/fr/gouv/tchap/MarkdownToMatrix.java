package fr.gouv.tchap;

import java.util.List;

import org.commonmark.Extension;
import org.commonmark.ext.gfm.tables.TablesExtension;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

public final class MarkdownToMatrix {

    private final Parser parser;
    private final HtmlRenderer renderer;

    public MarkdownToMatrix() {
        List<Extension> extensions = List.of(TablesExtension.create());

        parser = Parser.builder()
                .extensions(extensions)
                .build();

        renderer = HtmlRenderer.builder()
                .extensions(extensions)
                .escapeHtml(true)
                .sanitizeUrls(true)
                .build();
    }

    public String toHtml(String markdown) {
        return renderer.render(parser.parse(markdown));
    }
}
