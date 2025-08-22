package com.tplink.tpble;

import java.util.Map;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, byte[]> f58205a;

    /* renamed from: b  reason: collision with root package name */
    private String f58206b;

    public v(Map<String, byte[]> map, String str) {
        this.f58205a = map;
        this.f58206b = str;
    }

    public String a() {
        return this.f58206b;
    }

    public Map<String, byte[]> b() {
        return this.f58205a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = r1.f58205a;
     */
    @io.reactivex.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] c(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x000e
            java.util.Map<java.lang.String, byte[]> r0 = r1.f58205a
            if (r0 != 0) goto L_0x0007
            goto L_0x000e
        L_0x0007:
            java.lang.Object r2 = r0.get(r2)
            byte[] r2 = (byte[]) r2
            return r2
        L_0x000e:
            r2 = 0
            byte[] r2 = new byte[r2]
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpble.v.c(java.lang.String):byte[]");
    }

    public void d(String str) {
        this.f58206b = str;
    }

    public void e(Map<String, byte[]> map) {
        this.f58205a = map;
    }
}
