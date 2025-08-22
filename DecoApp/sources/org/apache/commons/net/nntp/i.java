package org.apache.commons.net.nntp;

import io.netty.util.internal.StringUtil;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f95127a;

    /* renamed from: b  reason: collision with root package name */
    private final String f95128b;

    /* renamed from: c  reason: collision with root package name */
    private StringBuffer f95129c = null;

    /* renamed from: d  reason: collision with root package name */
    private StringBuffer f95130d = null;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f95131e;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(java.util.Calendar r8, boolean r9) {
        /*
            r7 = this;
            r7.<init>()
            r0 = 0
            r7.f95129c = r0
            r7.f95130d = r0
            r7.f95131e = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r0 = 1
            int r1 = r8.get(r0)
            java.lang.String r1 = java.lang.Integer.toString(r1)
            int r2 = r1.length()
            java.lang.String r3 = "00"
            r4 = 2
            if (r2 < r4) goto L_0x002a
            int r2 = r2 - r4
            java.lang.String r1 = r1.substring(r2)
            r9.append(r1)
            goto L_0x002d
        L_0x002a:
            r9.append(r3)
        L_0x002d:
            int r1 = r8.get(r4)
            int r1 = r1 + r0
            java.lang.String r1 = java.lang.Integer.toString(r1)
            int r2 = r1.length()
            java.lang.String r5 = "01"
            r6 = 48
            if (r2 != r0) goto L_0x0047
            r9.append(r6)
        L_0x0043:
            r9.append(r1)
            goto L_0x004d
        L_0x0047:
            if (r2 != r4) goto L_0x004a
            goto L_0x0043
        L_0x004a:
            r9.append(r5)
        L_0x004d:
            r1 = 5
            int r1 = r8.get(r1)
            java.lang.String r1 = java.lang.Integer.toString(r1)
            int r2 = r1.length()
            if (r2 != r0) goto L_0x0063
            r9.append(r6)
        L_0x005f:
            r9.append(r1)
            goto L_0x0069
        L_0x0063:
            if (r2 != r4) goto L_0x0066
            goto L_0x005f
        L_0x0066:
            r9.append(r5)
        L_0x0069:
            java.lang.String r1 = r9.toString()
            r7.f95127a = r1
            r1 = 0
            r9.setLength(r1)
            r1 = 11
            int r1 = r8.get(r1)
            java.lang.String r1 = java.lang.Integer.toString(r1)
            int r2 = r1.length()
            if (r2 != r0) goto L_0x008a
            r9.append(r6)
        L_0x0086:
            r9.append(r1)
            goto L_0x0090
        L_0x008a:
            if (r2 != r4) goto L_0x008d
            goto L_0x0086
        L_0x008d:
            r9.append(r3)
        L_0x0090:
            r1 = 12
            int r1 = r8.get(r1)
            java.lang.String r1 = java.lang.Integer.toString(r1)
            int r2 = r1.length()
            if (r2 != r0) goto L_0x00a7
            r9.append(r6)
        L_0x00a3:
            r9.append(r1)
            goto L_0x00ad
        L_0x00a7:
            if (r2 != r4) goto L_0x00aa
            goto L_0x00a3
        L_0x00aa:
            r9.append(r3)
        L_0x00ad:
            r1 = 13
            int r8 = r8.get(r1)
            java.lang.String r8 = java.lang.Integer.toString(r8)
            int r1 = r8.length()
            if (r1 != r0) goto L_0x00c4
            r9.append(r6)
        L_0x00c0:
            r9.append(r8)
            goto L_0x00ca
        L_0x00c4:
            if (r1 != r4) goto L_0x00c7
            goto L_0x00c0
        L_0x00c7:
            r9.append(r3)
        L_0x00ca:
            java.lang.String r8 = r9.toString()
            r7.f95128b = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.nntp.i.<init>(java.util.Calendar, boolean):void");
    }

    public void a(String str) {
        StringBuffer stringBuffer = this.f95129c;
        if (stringBuffer != null) {
            stringBuffer.append(StringUtil.COMMA);
        } else {
            this.f95129c = new StringBuffer();
        }
        this.f95129c.append(str);
    }

    public void b(String str) {
        StringBuffer stringBuffer = this.f95130d;
        if (stringBuffer != null) {
            stringBuffer.append(StringUtil.COMMA);
        } else {
            this.f95130d = new StringBuffer();
        }
        this.f95130d.append(str);
    }

    public String c() {
        return this.f95127a;
    }

    public String d() {
        StringBuffer stringBuffer = this.f95129c;
        if (stringBuffer == null) {
            return null;
        }
        return stringBuffer.toString();
    }

    public String e() {
        StringBuffer stringBuffer = this.f95130d;
        if (stringBuffer == null) {
            return null;
        }
        return stringBuffer.toString();
    }

    public String f() {
        return this.f95128b;
    }

    public boolean g() {
        return this.f95131e;
    }

    public void h(String str) {
        b("!" + str);
    }
}
