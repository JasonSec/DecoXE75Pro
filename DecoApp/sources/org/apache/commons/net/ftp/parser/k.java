package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.d;

public class k extends b {

    /* renamed from: h  reason: collision with root package name */
    private static final String f94964h = "MM-dd-yy hh:mma";

    /* renamed from: i  reason: collision with root package name */
    private static final String f94965i = "MM-dd-yy kk:mm";

    /* renamed from: j  reason: collision with root package name */
    private static final String f94966j = "(\\S+)\\s+(\\S+)\\s+(?:(<DIR>)|([0-9]+))\\s+(\\S.*)";

    /* renamed from: g  reason: collision with root package name */
    private final f f94967g;

    public k() {
        this((d) null);
    }

    public k(d dVar) {
        super(f94966j, 32);
        d(dVar);
        d dVar2 = new d(d.f94799l, f94965i, (String) null);
        dVar2.l(f94965i);
        g gVar = new g();
        this.f94967g = gVar;
        gVar.d(dVar2);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0044 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.apache.commons.net.ftp.FTPFile b(java.lang.String r8) {
        /*
            r7 = this;
            org.apache.commons.net.ftp.FTPFile r0 = new org.apache.commons.net.ftp.FTPFile
            r0.<init>()
            r0.setRawListing(r8)
            boolean r8 = r7.i(r8)
            r1 = 0
            if (r8 == 0) goto L_0x0080
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r2 = 1
            java.lang.String r3 = r7.h(r2)
            r8.append(r3)
            java.lang.String r3 = " "
            r8.append(r3)
            r3 = 2
            java.lang.String r3 = r7.h(r3)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            r3 = 3
            java.lang.String r3 = r7.h(r3)
            r4 = 4
            java.lang.String r4 = r7.h(r4)
            r5 = 5
            java.lang.String r5 = r7.h(r5)
            java.util.Calendar r6 = super.m(r8)     // Catch:{ ParseException -> 0x0044 }
            r0.setTimestamp(r6)     // Catch:{ ParseException -> 0x0044 }
            goto L_0x004d
        L_0x0044:
            org.apache.commons.net.ftp.parser.f r6 = r7.f94967g     // Catch:{ ParseException -> 0x004d }
            java.util.Calendar r8 = r6.a(r8)     // Catch:{ ParseException -> 0x004d }
            r0.setTimestamp(r8)     // Catch:{ ParseException -> 0x004d }
        L_0x004d:
            if (r5 == 0) goto L_0x0080
            java.lang.String r8 = "."
            boolean r8 = r5.equals(r8)
            if (r8 != 0) goto L_0x0080
            java.lang.String r8 = ".."
            boolean r8 = r5.equals(r8)
            if (r8 == 0) goto L_0x0060
            goto L_0x0080
        L_0x0060:
            r0.setName(r5)
            java.lang.String r8 = "<DIR>"
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto L_0x0074
            r0.setType(r2)
            r1 = 0
        L_0x0070:
            r0.setSize(r1)
            goto L_0x007f
        L_0x0074:
            r8 = 0
            r0.setType(r8)
            if (r4 == 0) goto L_0x007f
            long r1 = java.lang.Long.parseLong(r4)
            goto L_0x0070
        L_0x007f:
            return r0
        L_0x0080:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.k.b(java.lang.String):org.apache.commons.net.ftp.FTPFile");
    }

    public d l() {
        return new d(d.f94799l, f94964h, (String) null);
    }
}
