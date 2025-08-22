package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.List;

final class ApplicationProtocolUtil {
    private static final int DEFAULT_LIST_SIZE = 2;

    private ApplicationProtocolUtil() {
    }

    static List<String> toList(int i10, Iterable<String> iterable) {
        if (iterable == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (String checkNonEmpty : iterable) {
            arrayList.add(ObjectUtil.checkNonEmpty(checkNonEmpty, "p"));
        }
        return (List) ObjectUtil.checkNonEmpty(arrayList, "result");
    }

    static List<String> toList(int i10, String... strArr) {
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (String checkNonEmpty : strArr) {
            arrayList.add(ObjectUtil.checkNonEmpty(checkNonEmpty, "p"));
        }
        return (List) ObjectUtil.checkNonEmpty(arrayList, "result");
    }

    static List<String> toList(Iterable<String> iterable) {
        return toList(2, iterable);
    }

    static List<String> toList(String... strArr) {
        return toList(2, strArr);
    }
}
