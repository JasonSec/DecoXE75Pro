package org.apache.commons.net.ftp.parser;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.ParseException;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.d;

public class i extends b {

    /* renamed from: i  reason: collision with root package name */
    static final int f94948i = -1;

    /* renamed from: j  reason: collision with root package name */
    static final int f94949j = 0;

    /* renamed from: k  reason: collision with root package name */
    static final int f94950k = 1;

    /* renamed from: l  reason: collision with root package name */
    static final int f94951l = 2;

    /* renamed from: m  reason: collision with root package name */
    static final int f94952m = 3;

    /* renamed from: n  reason: collision with root package name */
    static final int f94953n = 4;

    /* renamed from: o  reason: collision with root package name */
    static final String f94954o = "yyyy/MM/dd HH:mm";

    /* renamed from: p  reason: collision with root package name */
    static final String f94955p = "\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+[FV]\\S*\\s+\\S+\\s+\\S+\\s+(PS|PO|PO-E)\\s+(\\S+)\\s*";

    /* renamed from: q  reason: collision with root package name */
    static final String f94956q = "(\\S+)\\s+\\S+\\s+\\S+\\s+(\\S+)\\s+(\\S+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s*";

    /* renamed from: r  reason: collision with root package name */
    static final String f94957r = "(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s*";

    /* renamed from: s  reason: collision with root package name */
    static final String f94958s = "(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+).*";

    /* renamed from: g  reason: collision with root package name */
    private int f94959g = -1;

    /* renamed from: h  reason: collision with root package name */
    private p f94960h;

    public i() {
        super("");
        super.d((d) null);
    }

    private boolean n(FTPFile fTPFile, String str) {
        if (!i(str)) {
            return false;
        }
        fTPFile.setRawListing(str);
        String h10 = h(2);
        String h11 = h(1);
        fTPFile.setName(h10);
        if ("PS".equals(h11)) {
            fTPFile.setType(0);
        } else if (!"PO".equals(h11) && !"PO-E".equals(h11)) {
            return false;
        } else {
            fTPFile.setType(1);
        }
        return true;
    }

    private boolean o(FTPFile fTPFile, String str) {
        if (!i(str) || !h(3).equalsIgnoreCase("OUTPUT")) {
            return false;
        }
        fTPFile.setRawListing(str);
        fTPFile.setName(h(2));
        fTPFile.setType(0);
        return true;
    }

    private boolean p(FTPFile fTPFile, String str) {
        if (!i(str) || !h(4).equalsIgnoreCase("OUTPUT")) {
            return false;
        }
        fTPFile.setRawListing(str);
        fTPFile.setName(h(2));
        fTPFile.setType(0);
        return true;
    }

    private boolean q(FTPFile fTPFile, String str) {
        if (i(str)) {
            fTPFile.setRawListing(str);
            String str2 = h(2) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + h(3);
            fTPFile.setName(h(1));
            fTPFile.setType(0);
            try {
                fTPFile.setTimestamp(super.m(str2));
                return true;
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    private boolean r(FTPFile fTPFile, String str) {
        if (str == null || str.trim().length() <= 0) {
            return false;
        }
        fTPFile.setRawListing(str);
        fTPFile.setName(str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)[0]);
        fTPFile.setType(0);
        return true;
    }

    private boolean s(FTPFile fTPFile, String str) {
        return this.f94960h.b(str) != null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.String> a(java.util.List<java.lang.String> r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x0088
            int r0 = r6.size()
            if (r0 <= 0) goto L_0x0088
            r0 = 0
            java.lang.Object r1 = r6.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "Volume"
            int r2 = r1.indexOf(r2)
            r3 = 3
            if (r2 < 0) goto L_0x0029
            java.lang.String r2 = "Dsname"
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L_0x0029
            r5.t(r0)
            java.lang.String r1 = "\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s+[FV]\\S*\\s+\\S+\\s+\\S+\\s+(PS|PO|PO-E)\\s+(\\S+)\\s*"
        L_0x0025:
            super.j(r1)
            goto L_0x0081
        L_0x0029:
            java.lang.String r2 = "Name"
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L_0x0040
            java.lang.String r2 = "Id"
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L_0x0040
            r1 = 1
            r5.t(r1)
            java.lang.String r1 = "(\\S+)\\s+\\S+\\s+\\S+\\s+(\\S+)\\s+(\\S+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+\\S+\\s*"
            goto L_0x0025
        L_0x0040:
            java.lang.String r2 = "total"
            int r2 = r1.indexOf(r2)
            if (r2 != 0) goto L_0x0054
            r1 = 2
            r5.t(r1)
            org.apache.commons.net.ftp.parser.p r1 = new org.apache.commons.net.ftp.parser.p
            r1.<init>()
            r5.f94960h = r1
            goto L_0x0081
        L_0x0054:
            java.lang.String r2 = "Spool Files"
            int r2 = r1.indexOf(r2)
            r4 = 30
            if (r2 < r4) goto L_0x0064
            r5.t(r3)
            java.lang.String r1 = "(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s*"
            goto L_0x0025
        L_0x0064:
            java.lang.String r2 = "JOBNAME"
            int r2 = r1.indexOf(r2)
            if (r2 != 0) goto L_0x007d
            java.lang.String r2 = "JOBID"
            int r1 = r1.indexOf(r2)
            r2 = 8
            if (r1 <= r2) goto L_0x007d
            r1 = 4
            r5.t(r1)
            java.lang.String r1 = "(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+)\\s+(\\S+).*"
            goto L_0x0025
        L_0x007d:
            r1 = -1
            r5.t(r1)
        L_0x0081:
            int r1 = r5.f94959g
            if (r1 == r3) goto L_0x0088
            r6.remove(r0)
        L_0x0088:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.parser.i.a(java.util.List):java.util.List");
    }

    public FTPFile b(String str) {
        boolean z10;
        FTPFile fTPFile = new FTPFile();
        int i10 = this.f94959g;
        if (i10 == 0) {
            z10 = n(fTPFile, str);
        } else if (i10 == 1) {
            boolean q10 = q(fTPFile, str);
            z10 = !q10 ? r(fTPFile, str) : q10;
        } else {
            z10 = i10 == 2 ? s(fTPFile, str) : i10 == 3 ? o(fTPFile, str) : i10 == 4 ? p(fTPFile, str) : false;
        }
        if (!z10) {
            return null;
        }
        return fTPFile;
    }

    /* access modifiers changed from: protected */
    public d l() {
        return new d(d.f94803p, f94954o, (String) null);
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) {
        this.f94959g = i10;
    }
}
