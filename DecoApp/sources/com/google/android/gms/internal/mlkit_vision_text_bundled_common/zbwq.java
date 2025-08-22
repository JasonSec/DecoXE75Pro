package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Map;

final class zbwq implements Map.Entry, Comparable {
    final /* synthetic */ zbww zba;
    private final Comparable zbb;
    private Object zbc;

    zbwq(zbww zbww, Comparable comparable, Object obj) {
        this.zba = zbww;
        this.zbb = comparable;
        this.zbc = obj;
    }

    private static final boolean zbb(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.zbb.compareTo(((zbwq) obj).zbb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return zbb(this.zbb, entry.getKey()) && zbb(this.zbc, entry.getValue());
    }

    public final /* synthetic */ Object getKey() {
        return this.zbb;
    }

    public final Object getValue() {
        return this.zbc;
    }

    public final int hashCode() {
        Comparable comparable = this.zbb;
        int i10 = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.zbc;
        if (obj != null) {
            i10 = obj.hashCode();
        }
        return hashCode ^ i10;
    }

    public final Object setValue(Object obj) {
        this.zba.zbn();
        Object obj2 = this.zbc;
        this.zbc = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zbb);
        String valueOf2 = String.valueOf(this.zbc);
        return valueOf + "=" + valueOf2;
    }

    public final Comparable zba() {
        return this.zbb;
    }
}
