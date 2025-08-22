package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class zbvr extends LinkedHashMap {
    private static final zbvr zba;
    private boolean zbb = true;

    static {
        zbvr zbvr = new zbvr();
        zba = zbvr;
        zbvr.zbb = false;
    }

    private zbvr() {
    }

    private zbvr(Map map) {
        super(map);
    }

    public static zbvr zba() {
        return zba;
    }

    private static int zbf(Object obj) {
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = zbuu.zbd;
            int length = bArr.length;
            int zbb2 = zbuu.zbb(length, bArr, 0, length);
            if (zbb2 == 0) {
                return 1;
            }
            return zbb2;
        } else if (!(obj instanceof zbum)) {
            return obj.hashCode();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    private final void zbg() {
        if (!this.zbb) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        zbg();
        super.clear();
    }

    public final Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    public final boolean equals(Object obj) {
        boolean z10;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(value instanceof byte[]) || !(obj2 instanceof byte[])) {
                z10 = value.equals(obj2);
                continue;
            } else {
                z10 = Arrays.equals((byte[]) value, (byte[]) obj2);
                continue;
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i10 = 0;
        for (Map.Entry entry : entrySet()) {
            i10 += zbf(entry.getValue()) ^ zbf(entry.getKey());
        }
        return i10;
    }

    public final Object put(Object obj, Object obj2) {
        zbg();
        byte[] bArr = zbuu.zbd;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    public final void putAll(Map map) {
        zbg();
        for (Object next : map.keySet()) {
            byte[] bArr = zbuu.zbd;
            next.getClass();
            map.get(next).getClass();
        }
        super.putAll(map);
    }

    public final Object remove(Object obj) {
        zbg();
        return super.remove(obj);
    }

    public final zbvr zbb() {
        return isEmpty() ? new zbvr() : new zbvr(this);
    }

    public final void zbc() {
        this.zbb = false;
    }

    public final void zbd(zbvr zbvr) {
        zbg();
        if (!zbvr.isEmpty()) {
            putAll(zbvr);
        }
    }

    public final boolean zbe() {
        return this.zbb;
    }
}
