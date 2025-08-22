package org.jsoup.parser;

import com.amazon.identity.auth.device.datastore.a;
import org.apache.commons.codec.language.l;
import org.jsoup.helper.c;

public class g {

    /* renamed from: c  reason: collision with root package name */
    private static final char f103148c = '\\';

    /* renamed from: a  reason: collision with root package name */
    private String f103149a;

    /* renamed from: b  reason: collision with root package name */
    private int f103150b = 0;

    public g(String str) {
        c.j(str);
        this.f103149a = str;
    }

    private int C() {
        return this.f103149a.length() - this.f103150b;
    }

    public static String D(String str) {
        StringBuilder b10 = org.jsoup.internal.c.b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i10 = 0;
        char c10 = 0;
        while (i10 < length) {
            char c11 = charArray[i10];
            if (c11 != '\\' || (c10 != 0 && c10 == '\\')) {
                b10.append(c11);
            }
            i10++;
            c10 = c11;
        }
        return org.jsoup.internal.c.o(b10);
    }

    public char A() {
        if (r()) {
            return 0;
        }
        return this.f103149a.charAt(this.f103150b);
    }

    public String B() {
        String str = this.f103149a;
        String substring = str.substring(this.f103150b, str.length());
        this.f103150b = this.f103149a.length();
        return substring;
    }

    public void a(Character ch2) {
        b(ch2.toString());
    }

    public void b(String str) {
        this.f103149a = str + this.f103149a.substring(this.f103150b);
        this.f103150b = 0;
    }

    public void c() {
        if (!r()) {
            this.f103150b++;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0078 A[EDGE_INSN: B:41:0x0078->B:34:0x0078 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String d(char r10, char r11) {
        /*
            r9 = this;
            r0 = -1
            r1 = 0
            r5 = r0
            r6 = r5
            r2 = r1
            r3 = r2
            r4 = r3
        L_0x0007:
            boolean r7 = r9.r()
            if (r7 == 0) goto L_0x000f
            goto L_0x0078
        L_0x000f:
            char r7 = r9.g()
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            if (r1 == 0) goto L_0x001d
            r8 = 92
            if (r1 == r8) goto L_0x006c
        L_0x001d:
            r8 = 39
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0034
            char r8 = r7.charValue()
            if (r8 == r10) goto L_0x0034
            if (r2 != 0) goto L_0x0034
            r3 = r3 ^ 1
            goto L_0x004a
        L_0x0034:
            r8 = 34
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x004a
            char r8 = r7.charValue()
            if (r8 == r10) goto L_0x004a
            if (r3 != 0) goto L_0x004a
            r2 = r2 ^ 1
        L_0x004a:
            if (r3 != 0) goto L_0x0076
            if (r2 == 0) goto L_0x004f
            goto L_0x0076
        L_0x004f:
            java.lang.Character r8 = java.lang.Character.valueOf(r10)
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x0060
            int r4 = r4 + 1
            if (r5 != r0) goto L_0x006c
            int r5 = r9.f103150b
            goto L_0x006c
        L_0x0060:
            java.lang.Character r8 = java.lang.Character.valueOf(r11)
            boolean r8 = r7.equals(r8)
            if (r8 == 0) goto L_0x006c
            int r4 = r4 + -1
        L_0x006c:
            if (r4 <= 0) goto L_0x0072
            if (r1 == 0) goto L_0x0072
            int r6 = r9.f103150b
        L_0x0072:
            char r1 = r7.charValue()
        L_0x0076:
            if (r4 > 0) goto L_0x0007
        L_0x0078:
            if (r6 < 0) goto L_0x0081
            java.lang.String r10 = r9.f103149a
            java.lang.String r10 = r10.substring(r5, r6)
            goto L_0x0083
        L_0x0081:
            java.lang.String r10 = ""
        L_0x0083:
            if (r4 <= 0) goto L_0x009e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r11.append(r0)
            r11.append(r10)
            java.lang.String r0 = "'"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            org.jsoup.helper.c.a(r11)
        L_0x009e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.g.d(char, char):java.lang.String");
    }

    public String e(String str) {
        String m10 = m(str);
        s(str);
        return m10;
    }

    public String f(String str) {
        String o10 = o(str);
        s(str);
        return o10;
    }

    public char g() {
        String str = this.f103149a;
        int i10 = this.f103150b;
        this.f103150b = i10 + 1;
        return str.charAt(i10);
    }

    public void h(String str) {
        if (t(str)) {
            int length = str.length();
            if (length <= C()) {
                this.f103150b += length;
                return;
            }
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    public String i() {
        int i10 = this.f103150b;
        while (!r() && (z() || u(l.f94698d, '_', ':'))) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public String j() {
        int i10 = this.f103150b;
        while (!r() && (z() || u(l.f94698d, '_'))) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public String k() {
        int i10 = this.f103150b;
        while (!r() && (z() || v("*|", a.f17691i, "_", "-"))) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public String l() {
        int i10 = this.f103150b;
        while (!r() && (z() || u(':', '_', l.f94698d))) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public String m(String str) {
        int indexOf = this.f103149a.indexOf(str, this.f103150b);
        if (indexOf == -1) {
            return B();
        }
        String substring = this.f103149a.substring(this.f103150b, indexOf);
        this.f103150b += substring.length();
        return substring;
    }

    public String n(String... strArr) {
        int i10 = this.f103150b;
        while (!r() && !v(strArr)) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public String o(String str) {
        int i10;
        int i11;
        int i12 = this.f103150b;
        String substring = str.substring(0, 1);
        boolean equals = substring.toLowerCase().equals(substring.toUpperCase());
        while (!r() && !t(str)) {
            if (equals) {
                int indexOf = this.f103149a.indexOf(substring, this.f103150b);
                int i13 = this.f103150b;
                int i14 = indexOf - i13;
                if (i14 == 0) {
                    i11 = i13 + 1;
                } else if (i14 < 0) {
                    i10 = this.f103149a.length();
                } else {
                    i11 = i13 + i14;
                }
                this.f103150b = i11;
            } else {
                i10 = this.f103150b + 1;
            }
            this.f103150b = i10;
        }
        return this.f103149a.substring(i12, this.f103150b);
    }

    public boolean p() {
        boolean z10 = false;
        while (y()) {
            this.f103150b++;
            z10 = true;
        }
        return z10;
    }

    public String q() {
        int i10 = this.f103150b;
        while (z()) {
            this.f103150b++;
        }
        return this.f103149a.substring(i10, this.f103150b);
    }

    public boolean r() {
        return C() == 0;
    }

    public boolean s(String str) {
        if (!t(str)) {
            return false;
        }
        this.f103150b += str.length();
        return true;
    }

    public boolean t(String str) {
        return this.f103149a.regionMatches(true, this.f103150b, str, 0, str.length());
    }

    public String toString() {
        return this.f103149a.substring(this.f103150b);
    }

    public boolean u(char... cArr) {
        if (r()) {
            return false;
        }
        for (char c10 : cArr) {
            if (this.f103149a.charAt(this.f103150b) == c10) {
                return true;
            }
        }
        return false;
    }

    public boolean v(String... strArr) {
        for (String t10 : strArr) {
            if (t(t10)) {
                return true;
            }
        }
        return false;
    }

    public boolean w(String str) {
        return this.f103149a.startsWith(str, this.f103150b);
    }

    public boolean x() {
        return C() >= 2 && this.f103149a.charAt(this.f103150b) == '<' && Character.isLetter(this.f103149a.charAt(this.f103150b + 1));
    }

    public boolean y() {
        return !r() && org.jsoup.internal.c.i(this.f103149a.charAt(this.f103150b));
    }

    public boolean z() {
        return !r() && Character.isLetterOrDigit(this.f103149a.charAt(this.f103150b));
    }
}
