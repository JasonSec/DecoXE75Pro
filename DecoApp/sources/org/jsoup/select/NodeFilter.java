package org.jsoup.select;

import org.jsoup.nodes.k;

public interface NodeFilter {

    public enum FilterResult {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    FilterResult a(k kVar, int i10);

    FilterResult b(k kVar, int i10);
}
