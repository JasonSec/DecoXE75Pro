package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;

public class d extends n {
    public d(String str) {
        super(str);
    }

    public String H() {
        return "#cdata";
    }

    /* access modifiers changed from: package-private */
    public void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        appendable.append("<![CDATA[").append(p0());
    }

    /* access modifiers changed from: package-private */
    public void M(Appendable appendable, int i10, Document.OutputSettings outputSettings) {
        try {
            appendable.append("]]>");
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    public String v0() {
        return p0();
    }
}
