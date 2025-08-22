package org.apache.commons.net.ftp.parser;

import java.util.List;
import java.util.ListIterator;
import org.apache.commons.net.ftp.d;

public class p extends b {

    /* renamed from: h  reason: collision with root package name */
    static final String f94978h = "MMM d yyyy";

    /* renamed from: i  reason: collision with root package name */
    static final String f94979i = "MMM d HH:mm";

    /* renamed from: j  reason: collision with root package name */
    static final String f94980j = "yyyy-MM-dd HH:mm";

    /* renamed from: k  reason: collision with root package name */
    private static final String f94981k = "月";

    /* renamed from: l  reason: collision with root package name */
    private static final String f94982l = "日";

    /* renamed from: m  reason: collision with root package name */
    private static final String f94983m = "年";

    /* renamed from: n  reason: collision with root package name */
    private static final String f94984n = "M'月' d'日' yyyy'年'";

    /* renamed from: o  reason: collision with root package name */
    private static final String f94985o = "M'月' d'日' HH:mm";

    /* renamed from: p  reason: collision with root package name */
    public static final d f94986p = new d(d.f94796i, f94980j, (String) null);

    /* renamed from: q  reason: collision with root package name */
    private static final String f94987q = "([bcdelfmpSs-])(((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-])))\\+?\\s*(\\d+)\\s+(?:(\\S+(?:\\s\\S+)*?)\\s+)?(?:(\\S+(?:\\s\\S+)*)\\s+)?(\\d+(?:,\\s*\\d+)?)\\s+((?:\\d+[-/]\\d+[-/]\\d+)|(?:\\S{3}\\s+\\d{1,2})|(?:\\d{1,2}\\s+\\S{3})|(?:\\d{1,2}月\\s+\\d{1,2}日))\\s+((?:\\d+(?::\\d+)?)|(?:\\d{4}年))\\s(.*)";

    /* renamed from: g  reason: collision with root package name */
    final boolean f94988g;

    public p() {
        this((d) null);
    }

    public p(d dVar) {
        this(dVar, false);
    }

    public p(d dVar, boolean z10) {
        super(f94987q);
        d(dVar);
        this.f94988g = z10;
    }

    public List<String> a(List<String> list) {
        ListIterator<String> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().matches("^total \\d+$")) {
                listIterator.remove();
            }
        }
        return list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f5 A[SYNTHETIC, Splitter:B:32:0x00f5] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0126  */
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
            if (r2 == 0) goto L_0x012a
            r2 = 1
            java.lang.String r3 = r0.h(r2)
            r4 = 15
            java.lang.String r4 = r0.h(r4)
            r5 = 16
            java.lang.String r5 = r0.h(r5)
            r6 = 17
            java.lang.String r6 = r0.h(r6)
            r7 = 18
            java.lang.String r7 = r0.h(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9 = 19
            java.lang.String r10 = r0.h(r9)
            r8.append(r10)
            java.lang.String r10 = " "
            r8.append(r10)
            r10 = 20
            java.lang.String r10 = r0.h(r10)
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            r10 = 21
            java.lang.String r10 = r0.h(r10)
            boolean r11 = r0.f94988g
            if (r11 == 0) goto L_0x0061
            java.lang.String r11 = "^\\s+"
            java.lang.String r12 = ""
            java.lang.String r10 = r10.replaceFirst(r11, r12)
        L_0x0061:
            java.lang.String r9 = r0.h(r9)     // Catch:{ ParseException -> 0x008d }
            java.lang.String r11 = "月"
            boolean r9 = r9.contains(r11)     // Catch:{ ParseException -> 0x008d }
            if (r9 == 0) goto L_0x0088
            org.apache.commons.net.ftp.parser.g r9 = new org.apache.commons.net.ftp.parser.g     // Catch:{ ParseException -> 0x008d }
            r9.<init>()     // Catch:{ ParseException -> 0x008d }
            org.apache.commons.net.ftp.d r11 = new org.apache.commons.net.ftp.d     // Catch:{ ParseException -> 0x008d }
            java.lang.String r12 = "UNIX"
            java.lang.String r13 = "M'月' d'日' yyyy'年'"
            java.lang.String r14 = "M'月' d'日' HH:mm"
            r11.<init>(r12, r13, r14)     // Catch:{ ParseException -> 0x008d }
            r9.d(r11)     // Catch:{ ParseException -> 0x008d }
            java.util.Calendar r8 = r9.a(r8)     // Catch:{ ParseException -> 0x008d }
        L_0x0084:
            r1.setTimestamp(r8)     // Catch:{ ParseException -> 0x008d }
            goto L_0x008d
        L_0x0088:
            java.util.Calendar r8 = super.m(r8)     // Catch:{ ParseException -> 0x008d }
            goto L_0x0084
        L_0x008d:
            r8 = 0
            char r3 = r3.charAt(r8)
            r9 = 45
            r11 = 3
            r12 = 2
            if (r3 == r9) goto L_0x00ab
            r9 = 108(0x6c, float:1.51E-43)
            if (r3 == r9) goto L_0x00a2
            switch(r3) {
                case 98: goto L_0x00a8;
                case 99: goto L_0x00a8;
                case 100: goto L_0x00a5;
                case 101: goto L_0x00a2;
                case 102: goto L_0x00ab;
                default: goto L_0x009f;
            }
        L_0x009f:
            r9 = r8
            r3 = r11
            goto L_0x00ad
        L_0x00a2:
            r9 = r8
            r3 = r12
            goto L_0x00ad
        L_0x00a5:
            r3 = r2
            r9 = r8
            goto L_0x00ad
        L_0x00a8:
            r9 = r2
            r3 = r8
            goto L_0x00ad
        L_0x00ab:
            r3 = r8
            r9 = r3
        L_0x00ad:
            r1.setType(r3)
            r14 = r8
            r15 = 4
        L_0x00b2:
            if (r14 >= r11) goto L_0x00f3
            java.lang.String r11 = r0.h(r15)
            java.lang.String r13 = "-"
            boolean r11 = r11.equals(r13)
            r11 = r11 ^ r2
            r1.setPermission(r14, r8, r11)
            int r11 = r15 + 1
            java.lang.String r11 = r0.h(r11)
            boolean r11 = r11.equals(r13)
            r11 = r11 ^ r2
            r1.setPermission(r14, r2, r11)
            int r11 = r15 + 2
            java.lang.String r11 = r0.h(r11)
            boolean r13 = r11.equals(r13)
            if (r13 != 0) goto L_0x00ea
            char r11 = r11.charAt(r8)
            boolean r11 = java.lang.Character.isUpperCase(r11)
            if (r11 != 0) goto L_0x00ea
            r1.setPermission(r14, r12, r2)
            goto L_0x00ed
        L_0x00ea:
            r1.setPermission(r14, r12, r8)
        L_0x00ed:
            int r14 = r14 + 1
            int r15 = r15 + 4
            r11 = 3
            goto L_0x00b2
        L_0x00f3:
            if (r9 != 0) goto L_0x00fc
            int r2 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x00fc }
            r1.setHardLinkCount(r2)     // Catch:{ NumberFormatException -> 0x00fc }
        L_0x00fc:
            r1.setUser(r5)
            r1.setGroup(r6)
            long r4 = java.lang.Long.parseLong(r7)     // Catch:{ NumberFormatException -> 0x0109 }
            r1.setSize(r4)     // Catch:{ NumberFormatException -> 0x0109 }
        L_0x0109:
            if (r3 != r12) goto L_0x0126
            java.lang.String r2 = " -> "
            int r2 = r10.indexOf(r2)
            r3 = -1
            if (r2 != r3) goto L_0x0115
            goto L_0x0126
        L_0x0115:
            java.lang.String r3 = r10.substring(r8, r2)
            r1.setName(r3)
            r3 = 4
            int r2 = r2 + r3
            java.lang.String r2 = r10.substring(r2)
            r1.setLink(r2)
            goto L_0x0129
        L_0x0126:
            r1.setName(r10)
        L_0x0129:
            return r1
        L_0x012a:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.p.b(java.lang.String):org.apache.commons.net.ftp.FTPFile");
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94796i, "MMM d yyyy", "MMM d HH:mm");
    }
}
