package org.apache.commons.net.ftp.parser;

import org.apache.commons.net.ftp.d;

public class j extends b {

    /* renamed from: g  reason: collision with root package name */
    static final String f94961g = "MMM d yyyy";

    /* renamed from: h  reason: collision with root package name */
    static final String f94962h = "MMM d HH:mm";

    /* renamed from: i  reason: collision with root package name */
    private static final String f94963i = "([bcdelfmpSs-])(((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-])))\\+?\\s+((folder\\s+)|((\\d+)\\s+(\\d+)\\s+))(\\d+)\\s+((?:\\d+[-/]\\d+[-/]\\d+)|(?:\\S{3}\\s+\\d{1,2})|(?:\\d{1,2}\\s+\\S{3}))\\s+(\\d+(?::\\d+)?)\\s+(\\S*)(\\s*.*)";

    public j() {
        this((d) null);
    }

    public j(d dVar) {
        super(f94963i);
        d(dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00bb A[SYNTHETIC, Splitter:B:26:0x00bb] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.apache.commons.net.ftp.FTPFile b(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r16
            org.apache.commons.net.ftp.FTPFile r1 = new org.apache.commons.net.ftp.FTPFile
            r1.<init>()
            r2 = r17
            r1.setRawListing(r2)
            boolean r2 = r16.i(r17)
            r3 = 0
            if (r2 == 0) goto L_0x0105
            r2 = 1
            java.lang.String r4 = r0.h(r2)
            java.lang.String r5 = "0"
            r6 = 20
            java.lang.String r6 = r0.h(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 21
            java.lang.String r8 = r0.h(r8)
            r7.append(r8)
            java.lang.String r8 = " "
            r7.append(r8)
            r8 = 22
            java.lang.String r8 = r0.h(r8)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r8 = 23
            java.lang.String r8 = r0.h(r8)
            r9 = 24
            java.lang.String r9 = r0.h(r9)
            java.util.Calendar r7 = super.m(r7)     // Catch:{ ParseException -> 0x0053 }
            r1.setTimestamp(r7)     // Catch:{ ParseException -> 0x0053 }
        L_0x0053:
            r7 = 0
            char r4 = r4.charAt(r7)
            r10 = 45
            r11 = 3
            r12 = 2
            if (r4 == r10) goto L_0x0071
            r10 = 108(0x6c, float:1.51E-43)
            if (r4 == r10) goto L_0x0068
            switch(r4) {
                case 98: goto L_0x006e;
                case 99: goto L_0x006e;
                case 100: goto L_0x006b;
                case 101: goto L_0x0068;
                case 102: goto L_0x0071;
                default: goto L_0x0065;
            }
        L_0x0065:
            r10 = r7
            r4 = r11
            goto L_0x0073
        L_0x0068:
            r10 = r7
            r4 = r12
            goto L_0x0073
        L_0x006b:
            r4 = r2
            r10 = r7
            goto L_0x0073
        L_0x006e:
            r10 = r2
            r4 = r7
            goto L_0x0073
        L_0x0071:
            r4 = r7
            r10 = r4
        L_0x0073:
            r1.setType(r4)
            r14 = r7
            r15 = 4
        L_0x0078:
            if (r14 >= r11) goto L_0x00b9
            java.lang.String r11 = r0.h(r15)
            java.lang.String r13 = "-"
            boolean r11 = r11.equals(r13)
            r11 = r11 ^ r2
            r1.setPermission(r14, r7, r11)
            int r11 = r15 + 1
            java.lang.String r11 = r0.h(r11)
            boolean r11 = r11.equals(r13)
            r11 = r11 ^ r2
            r1.setPermission(r14, r2, r11)
            int r11 = r15 + 2
            java.lang.String r11 = r0.h(r11)
            boolean r13 = r11.equals(r13)
            if (r13 != 0) goto L_0x00b0
            char r11 = r11.charAt(r7)
            boolean r11 = java.lang.Character.isUpperCase(r11)
            if (r11 != 0) goto L_0x00b0
            r1.setPermission(r14, r12, r2)
            goto L_0x00b3
        L_0x00b0:
            r1.setPermission(r14, r12, r7)
        L_0x00b3:
            int r14 = r14 + 1
            int r15 = r15 + 4
            r11 = 3
            goto L_0x0078
        L_0x00b9:
            if (r10 != 0) goto L_0x00c2
            int r2 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x00c2 }
            r1.setHardLinkCount(r2)     // Catch:{ NumberFormatException -> 0x00c2 }
        L_0x00c2:
            r1.setUser(r3)
            r1.setGroup(r3)
            long r2 = java.lang.Long.parseLong(r6)     // Catch:{ NumberFormatException -> 0x00cf }
            r1.setSize(r2)     // Catch:{ NumberFormatException -> 0x00cf }
        L_0x00cf:
            if (r9 != 0) goto L_0x00d5
            r1.setName(r8)
            goto L_0x0104
        L_0x00d5:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            if (r4 != r12) goto L_0x0101
            java.lang.String r3 = " -> "
            int r3 = r2.indexOf(r3)
            r4 = -1
            if (r3 != r4) goto L_0x00f0
            goto L_0x0101
        L_0x00f0:
            java.lang.String r4 = r2.substring(r7, r3)
            r1.setName(r4)
            r4 = 4
            int r3 = r3 + r4
            java.lang.String r2 = r2.substring(r3)
            r1.setLink(r2)
            goto L_0x0104
        L_0x0101:
            r1.setName(r2)
        L_0x0104:
            return r1
        L_0x0105:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.j.b(java.lang.String):org.apache.commons.net.ftp.FTPFile");
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94796i, "MMM d yyyy", "MMM d HH:mm");
    }
}
