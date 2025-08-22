package org.apache.commons.net.ftp.parser;

import java.util.regex.Pattern;
import org.apache.commons.net.ftp.d;
import org.apache.commons.net.ftp.f;

public class c implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f94931a = "\\p{javaJavaIdentifierStart}(\\p{javaJavaIdentifierPart})*";

    /* renamed from: b  reason: collision with root package name */
    private static final String f94932b = "(\\p{javaJavaIdentifierStart}(\\p{javaJavaIdentifierPart})*\\.)+\\p{javaJavaIdentifierStart}(\\p{javaJavaIdentifierPart})*";

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f94933c = Pattern.compile(f94932b);

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.apache.commons.net.ftp.f c(java.lang.String r5, org.apache.commons.net.ftp.d r6) {
        /*
            r4 = this;
            java.lang.String r0 = "Error initializing parser"
            java.util.regex.Pattern r1 = f94933c
            java.util.regex.Matcher r1 = r1.matcher(r5)
            boolean r1 = r1.matches()
            if (r1 == 0) goto L_0x0048
            java.lang.Class r1 = java.lang.Class.forName(r5)     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.Object r2 = r1.newInstance()     // Catch:{ ClassCastException -> 0x0027, Exception -> 0x0020, ExceptionInInitializerError -> 0x0019 }
            org.apache.commons.net.ftp.f r2 = (org.apache.commons.net.ftp.f) r2     // Catch:{ ClassCastException -> 0x0027, Exception -> 0x0020, ExceptionInInitializerError -> 0x0019 }
            goto L_0x0049
        L_0x0019:
            r1 = move-exception
            org.apache.commons.net.ftp.parser.ParserInitializationException r2 = new org.apache.commons.net.ftp.parser.ParserInitializationException     // Catch:{ ClassNotFoundException -> 0x0048 }
            r2.<init>(r0, r1)     // Catch:{ ClassNotFoundException -> 0x0048 }
            throw r2     // Catch:{ ClassNotFoundException -> 0x0048 }
        L_0x0020:
            r1 = move-exception
            org.apache.commons.net.ftp.parser.ParserInitializationException r2 = new org.apache.commons.net.ftp.parser.ParserInitializationException     // Catch:{ ClassNotFoundException -> 0x0048 }
            r2.<init>(r0, r1)     // Catch:{ ClassNotFoundException -> 0x0048 }
            throw r2     // Catch:{ ClassNotFoundException -> 0x0048 }
        L_0x0027:
            r0 = move-exception
            org.apache.commons.net.ftp.parser.ParserInitializationException r2 = new org.apache.commons.net.ftp.parser.ParserInitializationException     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x0048 }
            r3.<init>()     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.String r1 = r1.getName()     // Catch:{ ClassNotFoundException -> 0x0048 }
            r3.append(r1)     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.String r1 = " does not implement the interface "
            r3.append(r1)     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.String r1 = "org.apache.commons.net.ftp.FTPFileEntryParser."
            r3.append(r1)     // Catch:{ ClassNotFoundException -> 0x0048 }
            java.lang.String r1 = r3.toString()     // Catch:{ ClassNotFoundException -> 0x0048 }
            r2.<init>(r1, r0)     // Catch:{ ClassNotFoundException -> 0x0048 }
            throw r2     // Catch:{ ClassNotFoundException -> 0x0048 }
        L_0x0048:
            r2 = 0
        L_0x0049:
            if (r2 != 0) goto L_0x0100
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r0 = r5.toUpperCase(r0)
            java.lang.String r1 = "UNIX_LTRIM"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x0061
            org.apache.commons.net.ftp.parser.p r2 = new org.apache.commons.net.ftp.parser.p
            r5 = 1
            r2.<init>(r6, r5)
            goto L_0x0100
        L_0x0061:
            java.lang.String r1 = "UNIX"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x0071
            org.apache.commons.net.ftp.parser.p r2 = new org.apache.commons.net.ftp.parser.p
            r5 = 0
            r2.<init>(r6, r5)
            goto L_0x0100
        L_0x0071:
            java.lang.String r1 = "VMS"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x0080
            org.apache.commons.net.ftp.parser.r r2 = new org.apache.commons.net.ftp.parser.r
            r2.<init>(r6)
            goto L_0x0100
        L_0x0080:
            java.lang.String r1 = "WINDOWS"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x008e
            org.apache.commons.net.ftp.f r2 = r4.f(r6)
            goto L_0x0100
        L_0x008e:
            java.lang.String r1 = "OS/2"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x009c
            org.apache.commons.net.ftp.parser.m r2 = new org.apache.commons.net.ftp.parser.m
            r2.<init>(r6)
            goto L_0x0100
        L_0x009c:
            java.lang.String r1 = "OS/400"
            int r1 = r0.indexOf(r1)
            if (r1 >= 0) goto L_0x00fc
            java.lang.String r1 = "AS/400"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x00ad
            goto L_0x00fc
        L_0x00ad:
            java.lang.String r1 = "MVS"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x00bb
            org.apache.commons.net.ftp.parser.i r2 = new org.apache.commons.net.ftp.parser.i
            r2.<init>()
            goto L_0x0100
        L_0x00bb:
            java.lang.String r1 = "NETWARE"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x00c9
            org.apache.commons.net.ftp.parser.l r2 = new org.apache.commons.net.ftp.parser.l
            r2.<init>(r6)
            goto L_0x0100
        L_0x00c9:
            java.lang.String r1 = "MACOS PETER"
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L_0x00d7
            org.apache.commons.net.ftp.parser.j r2 = new org.apache.commons.net.ftp.parser.j
            r2.<init>(r6)
            goto L_0x0100
        L_0x00d7:
            java.lang.String r1 = "TYPE: L8"
            int r0 = r0.indexOf(r1)
            if (r0 < 0) goto L_0x00e5
            org.apache.commons.net.ftp.parser.p r2 = new org.apache.commons.net.ftp.parser.p
            r2.<init>(r6)
            goto L_0x0100
        L_0x00e5:
            org.apache.commons.net.ftp.parser.ParserInitializationException r6 = new org.apache.commons.net.ftp.parser.ParserInitializationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown parser type: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L_0x00fc:
            org.apache.commons.net.ftp.f r2 = r4.j(r6)
        L_0x0100:
            boolean r5 = r2 instanceof org.apache.commons.net.ftp.a
            if (r5 == 0) goto L_0x010a
            r5 = r2
            org.apache.commons.net.ftp.a r5 = (org.apache.commons.net.ftp.a) r5
            r5.d(r6)
        L_0x010a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.c.c(java.lang.String, org.apache.commons.net.ftp.d):org.apache.commons.net.ftp.f");
    }

    private f f(d dVar) {
        if (dVar != null && d.f94799l.equals(dVar.e())) {
            return new k(dVar);
        }
        d dVar2 = dVar != null ? new d(dVar) : null;
        f[] fVarArr = new f[2];
        k kVar = new k(dVar);
        boolean z10 = false;
        fVarArr[0] = kVar;
        if (dVar2 != null && d.f94797j.equals(dVar2.e())) {
            z10 = true;
        }
        fVarArr[1] = new p(dVar2, z10);
        return new a(fVarArr);
    }

    private f j(d dVar) {
        if (dVar != null && d.f94801n.equals(dVar.e())) {
            return new n(dVar);
        }
        d dVar2 = dVar != null ? new d(dVar) : null;
        f[] fVarArr = new f[2];
        n nVar = new n(dVar);
        boolean z10 = false;
        fVarArr[0] = nVar;
        if (dVar2 != null && d.f94797j.equals(dVar2.e())) {
            z10 = true;
        }
        fVarArr[1] = new p(dVar2, z10);
        return new a(fVarArr);
    }

    public f a(d dVar) throws ParserInitializationException {
        return c(dVar.e(), dVar);
    }

    public f b(String str) {
        if (str != null) {
            return c(str, (d) null);
        }
        throw new ParserInitializationException("Parser key cannot be null");
    }

    public f d() {
        return new i();
    }

    public f e() {
        return f((d) null);
    }

    public f g() {
        return new l();
    }

    public f h() {
        return new m();
    }

    public f i() {
        return j((d) null);
    }

    public f k() {
        return new p();
    }

    public f l() {
        return new r();
    }
}
