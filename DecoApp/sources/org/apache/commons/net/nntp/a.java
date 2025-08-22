package org.apache.commons.net.nntp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.util.ArrayList;

public class a implements o {

    /* renamed from: a  reason: collision with root package name */
    private long f95061a = -1;

    /* renamed from: b  reason: collision with root package name */
    private String f95062b;

    /* renamed from: c  reason: collision with root package name */
    private String f95063c;

    /* renamed from: d  reason: collision with root package name */
    private String f95064d;

    /* renamed from: e  reason: collision with root package name */
    private String f95065e;

    /* renamed from: f  reason: collision with root package name */
    private String f95066f;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<String> f95067g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f95068h = false;

    /* renamed from: i  reason: collision with root package name */
    public a f95069i;

    /* renamed from: j  reason: collision with root package name */
    public a f95070j;

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b1 A[LOOP:3: B:47:0x00a7->B:50:0x00b1, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void C() {
        /*
            r9 = this;
            java.lang.String r0 = r9.r()
            int r1 = r0.length()
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x000b:
            if (r3 != 0) goto L_0x00c4
        L_0x000d:
            r3 = 32
            if (r4 >= r1) goto L_0x001a
            char r5 = r0.charAt(r4)
            if (r5 != r3) goto L_0x001a
            int r4 = r4 + 1
            goto L_0x000d
        L_0x001a:
            int r5 = r1 + -2
            if (r4 >= r5) goto L_0x0097
            char r6 = r0.charAt(r4)
            r7 = 114(0x72, float:1.6E-43)
            if (r6 == r7) goto L_0x002e
            char r6 = r0.charAt(r4)
            r7 = 82
            if (r6 != r7) goto L_0x0097
        L_0x002e:
            int r6 = r4 + 1
            char r7 = r0.charAt(r6)
            r8 = 101(0x65, float:1.42E-43)
            if (r7 == r8) goto L_0x0040
            char r6 = r0.charAt(r6)
            r7 = 69
            if (r6 != r7) goto L_0x0097
        L_0x0040:
            int r6 = r4 + 2
            char r7 = r0.charAt(r6)
            r8 = 58
            if (r7 != r8) goto L_0x004e
            int r4 = r4 + 3
        L_0x004c:
            r5 = r2
            goto L_0x0098
        L_0x004e:
            if (r4 >= r5) goto L_0x0097
            char r5 = r0.charAt(r6)
            r7 = 91
            if (r5 == r7) goto L_0x0060
            char r5 = r0.charAt(r6)
            r6 = 40
            if (r5 != r6) goto L_0x0097
        L_0x0060:
            int r5 = r4 + 3
        L_0x0062:
            if (r5 >= r1) goto L_0x0077
            char r6 = r0.charAt(r5)
            r7 = 48
            if (r6 < r7) goto L_0x0077
            char r6 = r0.charAt(r5)
            r7 = 57
            if (r6 > r7) goto L_0x0077
            int r5 = r5 + 1
            goto L_0x0062
        L_0x0077:
            int r6 = r1 + -1
            if (r5 >= r6) goto L_0x0097
            char r6 = r0.charAt(r5)
            r7 = 93
            if (r6 == r7) goto L_0x008b
            char r6 = r0.charAt(r5)
            r7 = 41
            if (r6 != r7) goto L_0x0097
        L_0x008b:
            int r6 = r5 + 1
            char r6 = r0.charAt(r6)
            if (r6 != r8) goto L_0x0097
            int r5 = r5 + 2
            r4 = r5
            goto L_0x004c
        L_0x0097:
            r5 = 1
        L_0x0098:
            java.lang.String r6 = "(no subject)"
            java.lang.String r7 = r9.f95065e
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x00a6
            java.lang.String r6 = ""
            r9.f95065e = r6
        L_0x00a6:
            r6 = r1
        L_0x00a7:
            if (r6 <= r4) goto L_0x00b4
            int r7 = r6 + -1
            char r7 = r0.charAt(r7)
            if (r7 >= r3) goto L_0x00b4
            int r6 = r6 + -1
            goto L_0x00a7
        L_0x00b4:
            if (r4 != 0) goto L_0x00bb
            if (r6 != r1) goto L_0x00bb
            r9.f95065e = r0
            goto L_0x00c1
        L_0x00bb:
            java.lang.String r3 = r0.substring(r4, r6)
            r9.f95065e = r3
        L_0x00c1:
            r3 = r5
            goto L_0x000b
        L_0x00c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.nntp.a.C():void");
    }

    private void k() {
        this.f95065e = null;
    }

    public static void s(a aVar) {
        u(aVar, 0, System.out);
    }

    public static void t(a aVar, int i10) {
        u(aVar, i10, System.out);
    }

    public static void u(a aVar, int i10, PrintStream printStream) {
        for (int i11 = 0; i11 < i10; i11++) {
            printStream.print("==>");
        }
        printStream.println(aVar.r() + "\t" + aVar.p() + "\t" + aVar.l());
        a aVar2 = aVar.f95069i;
        if (aVar2 != null) {
            t(aVar2, i10 + 1);
        }
        a aVar3 = aVar.f95070j;
        if (aVar3 != null) {
            t(aVar3, i10);
        }
    }

    public static void v(a aVar, PrintStream printStream) {
        u(aVar, 0, printStream);
    }

    public void A(String str) {
        this.f95066f = str;
    }

    public void B(String str) {
        this.f95062b = str;
    }

    public String a() {
        if (this.f95065e == null) {
            C();
        }
        return this.f95065e;
    }

    public boolean b() {
        return this.f95068h;
    }

    public String c() {
        return this.f95064d;
    }

    public o d() {
        return new a();
    }

    public void e(o oVar) {
        this.f95070j = (a) oVar;
        k();
    }

    public boolean f() {
        return this.f95061a == -1;
    }

    public String[] g() {
        return q();
    }

    public void h(o oVar) {
        this.f95069i = (a) oVar;
        k();
    }

    @Deprecated
    public void i(String str, String str2) {
    }

    public void j(String str) {
        if (str != null && str.length() != 0) {
            if (this.f95067g == null) {
                this.f95067g = new ArrayList<>();
            }
            this.f95068h = true;
            for (String add : str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                this.f95067g.add(add);
            }
        }
    }

    public String l() {
        return this.f95064d;
    }

    @Deprecated
    public int m() {
        return (int) this.f95061a;
    }

    public long n() {
        return this.f95061a;
    }

    public String o() {
        return this.f95063c;
    }

    public String p() {
        return this.f95066f;
    }

    public String[] q() {
        ArrayList<String> arrayList = this.f95067g;
        return arrayList == null ? new String[0] : (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public String r() {
        return this.f95062b;
    }

    public String toString() {
        return this.f95061a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95064d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f95062b;
    }

    public void w(String str) {
        this.f95064d = str;
    }

    @Deprecated
    public void x(int i10) {
        this.f95061a = (long) i10;
    }

    public void y(long j10) {
        this.f95061a = j10;
    }

    public void z(String str) {
        this.f95063c = str;
    }
}
