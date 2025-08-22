package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.c;

public final class a {

    /* renamed from: i  reason: collision with root package name */
    static final char f103092i = '￿';

    /* renamed from: j  reason: collision with root package name */
    private static final int f103093j = 12;

    /* renamed from: k  reason: collision with root package name */
    static final int f103094k = 32768;

    /* renamed from: l  reason: collision with root package name */
    private static final int f103095l = 24576;

    /* renamed from: m  reason: collision with root package name */
    private static final int f103096m = 10;

    /* renamed from: a  reason: collision with root package name */
    private final char[] f103097a;

    /* renamed from: b  reason: collision with root package name */
    private final Reader f103098b;

    /* renamed from: c  reason: collision with root package name */
    private int f103099c;

    /* renamed from: d  reason: collision with root package name */
    private int f103100d;

    /* renamed from: e  reason: collision with root package name */
    private int f103101e;

    /* renamed from: f  reason: collision with root package name */
    private int f103102f;

    /* renamed from: g  reason: collision with root package name */
    private int f103103g;

    /* renamed from: h  reason: collision with root package name */
    private final String[] f103104h;

    public a(Reader reader) {
        this(reader, 32768);
    }

    public a(Reader reader, int i10) {
        this.f103103g = -1;
        this.f103104h = new String[512];
        c.j(reader);
        c.d(reader.markSupported());
        this.f103098b = reader;
        this.f103097a = new char[(i10 > 32768 ? 32768 : i10)];
        b();
        if (r()) {
            throw new UncheckedIOException("Input is binary and unsupported");
        }
    }

    public a(String str) {
        this(new StringReader(str), str.length());
    }

    static boolean I(char[] cArr, int i10, int i11, String str) {
        if (i11 != str.length()) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            if (i11 == 0) {
                return true;
            }
            int i14 = i10 + 1;
            int i15 = i12 + 1;
            if (cArr[i10] != str.charAt(i12)) {
                return false;
            }
            i10 = i14;
            i11 = i13;
            i12 = i15;
        }
    }

    private void b() {
        int i10 = this.f103101e;
        if (i10 >= this.f103100d) {
            try {
                this.f103098b.skip((long) i10);
                this.f103098b.mark(32768);
                int read = this.f103098b.read(this.f103097a);
                this.f103098b.reset();
                if (read != -1) {
                    this.f103099c = read;
                    this.f103102f += i10;
                    this.f103101e = 0;
                    this.f103103g = -1;
                    if (read > f103095l) {
                        read = f103095l;
                    }
                    this.f103100d = read;
                }
            } catch (IOException e10) {
                throw new UncheckedIOException(e10);
            }
        }
    }

    private static String c(char[] cArr, String[] strArr, int i10, int i11) {
        if (i11 > 12) {
            return new String(cArr, i10, i11);
        }
        if (i11 < 1) {
            return "";
        }
        int i12 = 0;
        int i13 = i10;
        int i14 = 0;
        while (i12 < i11) {
            i14 = (i14 * 31) + cArr[i13];
            i12++;
            i13++;
        }
        int length = i14 & (strArr.length - 1);
        String str = strArr[length];
        if (str == null) {
            String str2 = new String(cArr, i10, i11);
            strArr[length] = str2;
            return str2;
        } else if (I(cArr, i10, i11, str)) {
            return str;
        } else {
            String str3 = new String(cArr, i10, i11);
            strArr[length] = str3;
            return str3;
        }
    }

    private boolean t() {
        return this.f103101e >= this.f103099c;
    }

    /* access modifiers changed from: package-private */
    public boolean A(char[] cArr) {
        b();
        return !s() && Arrays.binarySearch(cArr, this.f103097a[this.f103101e]) >= 0;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = r3.f103097a[r3.f103101e];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean B() {
        /*
            r3 = this;
            boolean r0 = r3.s()
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            char[] r0 = r3.f103097a
            int r2 = r3.f103101e
            char r0 = r0[r2]
            r2 = 48
            if (r0 < r2) goto L_0x0017
            r2 = 57
            if (r0 > r2) goto L_0x0017
            r1 = 1
        L_0x0017:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.a.B():boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean C(String str) {
        b();
        int length = str.length();
        if (length > this.f103099c - this.f103101e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.toUpperCase(str.charAt(i10)) != Character.toUpperCase(this.f103097a[this.f103101e + i10])) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        if (s()) {
            return false;
        }
        char c10 = this.f103097a[this.f103101e];
        return (c10 >= 'A' && c10 <= 'Z') || (c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10);
    }

    /* access modifiers changed from: package-private */
    public int E(char c10) {
        b();
        for (int i10 = this.f103101e; i10 < this.f103099c; i10++) {
            if (c10 == this.f103097a[i10]) {
                return i10 - this.f103101e;
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public int F(CharSequence charSequence) {
        b();
        char charAt = charSequence.charAt(0);
        int i10 = this.f103101e;
        while (i10 < this.f103099c) {
            int i11 = 1;
            if (charAt != this.f103097a[i10]) {
                do {
                    i10++;
                    if (i10 >= this.f103099c) {
                        break;
                    }
                } while (charAt == this.f103097a[i10]);
            }
            int i12 = i10 + 1;
            int length = (charSequence.length() + i12) - 1;
            int i13 = this.f103099c;
            if (i10 < i13 && length <= i13) {
                int i14 = i12;
                while (i14 < length && charSequence.charAt(i11) == this.f103097a[i14]) {
                    i14++;
                    i11++;
                }
                if (i14 == length) {
                    return i10 - this.f103101e;
                }
            }
            i10 = i12;
        }
        return -1;
    }

    public int G() {
        return this.f103102f + this.f103101e;
    }

    /* access modifiers changed from: package-private */
    public boolean H(int i10, int i11, String str) {
        return I(this.f103097a, i10, i11, str);
    }

    /* access modifiers changed from: package-private */
    public void J() {
        int i10 = this.f103103g;
        if (i10 != -1) {
            this.f103101e = i10;
            return;
        }
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    /* access modifiers changed from: package-private */
    public void K() {
        int i10 = this.f103101e;
        if (i10 >= 1) {
            this.f103101e = i10 - 1;
            return;
        }
        throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
    }

    public void a() {
        this.f103101e++;
    }

    /* access modifiers changed from: package-private */
    public char d() {
        b();
        char c10 = t() ? 65535 : this.f103097a[this.f103101e];
        this.f103101e++;
        return c10;
    }

    /* access modifiers changed from: package-private */
    public String e() {
        int i10 = this.f103101e;
        int i11 = this.f103099c;
        char[] cArr = this.f103097a;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            if (c10 == 0 || c10 == '&' || c10 == '<') {
                break;
            }
            i12++;
        }
        this.f103101e = i12;
        return i12 > i10 ? c(this.f103097a, this.f103104h, i10, i12 - i10) : "";
    }

    /* access modifiers changed from: package-private */
    public String f() {
        int i10;
        char c10;
        b();
        int i11 = this.f103101e;
        while (true) {
            i10 = this.f103101e;
            if (i10 < this.f103099c && (c10 = this.f103097a[i10]) >= '0' && c10 <= '9') {
                this.f103101e = i10 + 1;
            }
        }
        return c(this.f103097a, this.f103104h, i11, i10 - i11);
    }

    /* access modifiers changed from: package-private */
    public String g() {
        int i10;
        char c10;
        b();
        int i11 = this.f103101e;
        while (true) {
            i10 = this.f103101e;
            if (i10 < this.f103099c && (((c10 = this.f103097a[i10]) >= '0' && c10 <= '9') || ((c10 >= 'A' && c10 <= 'F') || (c10 >= 'a' && c10 <= 'f')))) {
                this.f103101e = i10 + 1;
            }
        }
        return c(this.f103097a, this.f103104h, i11, i10 - i11);
    }

    /* access modifiers changed from: package-private */
    public String h() {
        char c10;
        b();
        int i10 = this.f103101e;
        while (true) {
            int i11 = this.f103101e;
            if (i11 < this.f103099c && (((c10 = this.f103097a[i11]) >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10)))) {
                this.f103101e++;
            }
        }
        return c(this.f103097a, this.f103104h, i10, this.f103101e - i10);
    }

    /* access modifiers changed from: package-private */
    public String i() {
        char c10;
        b();
        int i10 = this.f103101e;
        while (true) {
            int i11 = this.f103101e;
            if (i11 < this.f103099c && (((c10 = this.f103097a[i11]) >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10)))) {
                this.f103101e++;
            }
        }
        while (!t() && (r1 = this.f103097a[r2]) >= '0' && r1 <= '9') {
            this.f103101e = (r2 = this.f103101e) + 1;
        }
        return c(this.f103097a, this.f103104h, i10, this.f103101e - i10);
    }

    /* access modifiers changed from: package-private */
    public String j() {
        b();
        int i10 = this.f103101e;
        int i11 = this.f103099c;
        char[] cArr = this.f103097a;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            if (c10 == 0 || c10 == ' ' || c10 == '/' || c10 == '<' || c10 == '>' || c10 == 9 || c10 == 10 || c10 == 12 || c10 == 13) {
                break;
            }
            i12++;
        }
        this.f103101e = i12;
        return i12 > i10 ? c(this.f103097a, this.f103104h, i10, i12 - i10) : "";
    }

    public String k(char c10) {
        int E = E(c10);
        if (E == -1) {
            return o();
        }
        String c11 = c(this.f103097a, this.f103104h, this.f103101e, E);
        this.f103101e += E;
        return c11;
    }

    /* access modifiers changed from: package-private */
    public String l(String str) {
        int F = F(str);
        if (F == -1) {
            return o();
        }
        String c10 = c(this.f103097a, this.f103104h, this.f103101e, F);
        this.f103101e += F;
        return c10;
    }

    public String m(char... cArr) {
        b();
        int i10 = this.f103101e;
        int i11 = this.f103099c;
        char[] cArr2 = this.f103097a;
        int i12 = i10;
        loop0:
        while (i12 < i11) {
            for (char c10 : cArr) {
                if (cArr2[i12] == c10) {
                    break loop0;
                }
            }
            i12++;
        }
        this.f103101e = i12;
        return i12 > i10 ? c(this.f103097a, this.f103104h, i10, i12 - i10) : "";
    }

    /* access modifiers changed from: package-private */
    public String n(char... cArr) {
        b();
        int i10 = this.f103101e;
        int i11 = this.f103099c;
        char[] cArr2 = this.f103097a;
        int i12 = i10;
        while (i12 < i11 && Arrays.binarySearch(cArr, cArr2[i12]) < 0) {
            i12++;
        }
        this.f103101e = i12;
        return i12 > i10 ? c(this.f103097a, this.f103104h, i10, i12 - i10) : "";
    }

    /* access modifiers changed from: package-private */
    public String o() {
        b();
        char[] cArr = this.f103097a;
        String[] strArr = this.f103104h;
        int i10 = this.f103101e;
        String c10 = c(cArr, strArr, i10, this.f103099c - i10);
        this.f103101e = this.f103099c;
        return c10;
    }

    /* access modifiers changed from: package-private */
    public boolean p(String str) {
        Locale locale = Locale.ENGLISH;
        return F(str.toLowerCase(locale)) > -1 || F(str.toUpperCase(locale)) > -1;
    }

    public char q() {
        b();
        if (t()) {
            return 65535;
        }
        return this.f103097a[this.f103101e];
    }

    /* access modifiers changed from: package-private */
    public boolean r() {
        int i10 = 0;
        for (int i11 = this.f103101e; i11 < this.f103099c; i11++) {
            if (this.f103097a[i11] == 0) {
                i10++;
            }
        }
        return i10 >= 10;
    }

    public boolean s() {
        b();
        return this.f103101e >= this.f103099c;
    }

    public String toString() {
        char[] cArr = this.f103097a;
        int i10 = this.f103101e;
        return new String(cArr, i10, this.f103099c - i10);
    }

    /* access modifiers changed from: package-private */
    public void u() {
        this.f103100d = 0;
        b();
        this.f103103g = this.f103101e;
    }

    /* access modifiers changed from: package-private */
    public boolean v(String str) {
        b();
        if (!y(str)) {
            return false;
        }
        this.f103101e += str.length();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean w(String str) {
        if (!C(str)) {
            return false;
        }
        this.f103101e += str.length();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean x(char c10) {
        return !s() && this.f103097a[this.f103101e] == c10;
    }

    /* access modifiers changed from: package-private */
    public boolean y(String str) {
        b();
        int length = str.length();
        if (length > this.f103099c - this.f103101e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != this.f103097a[this.f103101e + i10]) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean z(char... cArr) {
        if (s()) {
            return false;
        }
        b();
        char c10 = this.f103097a[this.f103101e];
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }
}
