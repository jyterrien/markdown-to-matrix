package fr.gouv.tchap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import org.junit.jupiter.api.Test;

public final class MarkdownToMatrixTest {

    @Test
    public void toHtmlTest() throws Exception {
        String markdown = """
                # État des files d'attente

                | queue | count | trend |
                |:---|---:|:---:|
                | np010-orbis-out | 150 | **↗** 🌧️|
                | ng485-phedra-in | 0 | ↘ ☀️|
                | np422-routeur | 15 | → 🌥️|
                ---
                """;
        String expected = """
                <h1>État des files d'attente</h1>
                <table>
                <thead>
                <tr>
                <th align="left">queue</th>
                <th align="right">count</th>
                <th align="center">trend</th>
                </tr>
                </thead>
                <tbody>
                <tr>
                <td align="left">np010-orbis-out</td>
                <td align="right">150</td>
                <td align="center"><strong>↗</strong> 🌧️</td>
                </tr>
                <tr>
                <td align="left">ng485-phedra-in</td>
                <td align="right">0</td>
                <td align="center">↘ ☀️</td>
                </tr>
                <tr>
                <td align="left">np422-routeur</td>
                <td align="right">15</td>
                <td align="center">→ 🌥️</td>
                </tr>
                </tbody>
                </table>
                <hr />
                """;

        var html = new MarkdownToMatrix().toHtml(markdown);
        // var b = html.getBytes(StandardCharsets.UTF_8);
        // var p = Paths.get(".", "table.html");
        // Files.write(p, b, StandardOpenOption.CREATE);
        // System.out.println(html);
        assertEquals(expected, html);
    }
}
