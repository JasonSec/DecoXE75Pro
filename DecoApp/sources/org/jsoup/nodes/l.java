package org.jsoup.nodes;

import org.jsoup.nodes.Document;
import org.jsoup.parser.b;
import org.jsoup.parser.e;

final class l {
    l() {
    }

    static Document.OutputSettings a(k kVar) {
        Document N = kVar.N();
        if (N == null) {
            N = new Document("");
        }
        return N.z2();
    }

    static e b(k kVar) {
        Document N = kVar.N();
        return (N == null || N.C2() == null) ? new e(new b()) : N.C2();
    }
}
