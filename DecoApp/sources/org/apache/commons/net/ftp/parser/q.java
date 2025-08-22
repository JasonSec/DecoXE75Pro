package org.apache.commons.net.ftp.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.d;
import org.apache.commons.net.ftp.k;

public class q extends b {

    /* renamed from: g  reason: collision with root package name */
    private static final String f94989g = "d-MMM-yyyy HH:mm:ss";

    /* renamed from: h  reason: collision with root package name */
    private static final String f94990h = "(.*?;[0-9]+)\\s*(\\d+)/\\d+\\s*(\\S+)\\s+(\\S+)\\s+\\[(([0-9$A-Za-z_]+)|([0-9$A-Za-z_]+),([0-9$a-zA-Z_]+))\\]?\\s*\\([a-zA-Z]*,([a-zA-Z]*),([a-zA-Z]*),([a-zA-Z]*)\\)";

    public q() {
        this((d) null);
    }

    public q(d dVar) {
        super(f94990h);
        d(dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.apache.commons.net.ftp.FTPFile b(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r17
            boolean r1 = r17.i(r18)
            r2 = 0
            if (r1 == 0) goto L_0x00e2
            org.apache.commons.net.ftp.FTPFile r1 = new org.apache.commons.net.ftp.FTPFile
            r1.<init>()
            r3 = r18
            r1.setRawListing(r3)
            r3 = 1
            java.lang.String r4 = r0.h(r3)
            r5 = 2
            java.lang.String r6 = r0.h(r5)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 3
            java.lang.String r9 = r0.h(r8)
            r7.append(r9)
            java.lang.String r9 = " "
            r7.append(r9)
            r9 = 4
            java.lang.String r9 = r0.h(r9)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r9 = 5
            java.lang.String r9 = r0.h(r9)
            java.lang.String[] r10 = new java.lang.String[r8]
            r11 = 9
            java.lang.String r11 = r0.h(r11)
            r12 = 0
            r10[r12] = r11
            r11 = 10
            java.lang.String r11 = r0.h(r11)
            r10[r3] = r11
            r11 = 11
            java.lang.String r11 = r0.h(r11)
            r10[r5] = r11
            java.util.Calendar r7 = super.m(r7)     // Catch:{ ParseException -> 0x0062 }
            r1.setTimestamp(r7)     // Catch:{ ParseException -> 0x0062 }
        L_0x0062:
            java.util.StringTokenizer r7 = new java.util.StringTokenizer
            java.lang.String r11 = ","
            r7.<init>(r9, r11)
            int r9 = r7.countTokens()
            if (r9 == r3) goto L_0x0077
            if (r9 == r5) goto L_0x0073
            r7 = r2
            goto L_0x007b
        L_0x0073:
            java.lang.String r2 = r7.nextToken()
        L_0x0077:
            java.lang.String r7 = r7.nextToken()
        L_0x007b:
            java.lang.String r9 = ".DIR"
            int r9 = r4.lastIndexOf(r9)
            r11 = -1
            if (r9 == r11) goto L_0x0088
            r1.setType(r3)
            goto L_0x008b
        L_0x0088:
            r1.setType(r12)
        L_0x008b:
            boolean r9 = r17.n()
            if (r9 == 0) goto L_0x0092
            goto L_0x009c
        L_0x0092:
            java.lang.String r9 = ";"
            int r9 = r4.lastIndexOf(r9)
            java.lang.String r4 = r4.substring(r12, r9)
        L_0x009c:
            r1.setName(r4)
            long r13 = java.lang.Long.parseLong(r6)
            r15 = 512(0x200, double:2.53E-321)
            long r13 = r13 * r15
            r1.setSize(r13)
            r1.setGroup(r2)
            r1.setUser(r7)
            r2 = r12
        L_0x00b0:
            if (r2 >= r8) goto L_0x00e1
            r4 = r10[r2]
            r6 = 82
            int r6 = r4.indexOf(r6)
            if (r6 < 0) goto L_0x00be
            r6 = r3
            goto L_0x00bf
        L_0x00be:
            r6 = r12
        L_0x00bf:
            r1.setPermission(r2, r12, r6)
            r6 = 87
            int r6 = r4.indexOf(r6)
            if (r6 < 0) goto L_0x00cc
            r6 = r3
            goto L_0x00cd
        L_0x00cc:
            r6 = r12
        L_0x00cd:
            r1.setPermission(r2, r3, r6)
            r6 = 69
            int r4 = r4.indexOf(r6)
            if (r4 < 0) goto L_0x00da
            r4 = r3
            goto L_0x00db
        L_0x00da:
            r4 = r12
        L_0x00db:
            r1.setPermission(r2, r5, r4)
            int r2 = r2 + 1
            goto L_0x00b0
        L_0x00e1:
            return r1
        L_0x00e2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.q.b(java.lang.String):org.apache.commons.net.ftp.FTPFile");
    }

    public String c(BufferedReader bufferedReader) throws IOException {
        String readLine = bufferedReader.readLine();
        StringBuilder sb2 = new StringBuilder();
        while (readLine != null) {
            if (!readLine.startsWith("Directory") && !readLine.startsWith("Total")) {
                sb2.append(readLine);
                if (readLine.trim().endsWith(")")) {
                    break;
                }
            }
            readLine = bufferedReader.readLine();
        }
        if (sb2.length() == 0) {
            return null;
        }
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94798k, f94989g, (String) null);
    }

    /* access modifiers changed from: protected */
    public boolean n() {
        return false;
    }

    @Deprecated
    public FTPFile[] o(InputStream inputStream) throws IOException {
        k kVar = new k(this);
        kVar.h(inputStream, (String) null);
        return kVar.a();
    }
}
