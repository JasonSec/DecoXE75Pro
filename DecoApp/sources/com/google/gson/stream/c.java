package com.google.gson.stream;

import io.netty.util.internal.StringUtil;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kl.a;

public class c implements Closeable, Flushable {

    /* renamed from: j  reason: collision with root package name */
    private static final String[] f26289j = new String[128];

    /* renamed from: k  reason: collision with root package name */
    private static final String[] f26290k;

    /* renamed from: a  reason: collision with root package name */
    private final Writer f26291a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f26292b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    private int f26293c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f26294d;

    /* renamed from: e  reason: collision with root package name */
    private String f26295e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f26296f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f26297g;

    /* renamed from: h  reason: collision with root package name */
    private String f26298h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f26299i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f26289j[i10] = String.format("\\u%04x", new Object[]{Integer.valueOf(i10)});
        }
        String[] strArr = f26289j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f26290k = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        D(6);
        this.f26295e = ":";
        this.f26299i = true;
        if (writer != null) {
            this.f26291a = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    private c B(int i10, char c10) throws IOException {
        c();
        D(i10);
        this.f26291a.write(c10);
        return this;
    }

    private int C() {
        int i10 = this.f26293c;
        if (i10 != 0) {
            return this.f26292b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void D(int i10) {
        int i11 = this.f26293c;
        int[] iArr = this.f26292b;
        if (i11 == iArr.length) {
            this.f26292b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f26292b;
        int i12 = this.f26293c;
        this.f26293c = i12 + 1;
        iArr2[i12] = i10;
    }

    private void D0() throws IOException {
        if (this.f26298h != null) {
            a();
            P(this.f26298h);
            this.f26298h = null;
        }
    }

    private void F(int i10) {
        this.f26292b[this.f26293c - 1] = i10;
    }

    private void P(String str) throws IOException {
        String str2;
        String[] strArr = this.f26297g ? f26290k : f26289j;
        this.f26291a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i10 < i11) {
                this.f26291a.write(str, i10, i11 - i10);
            }
            this.f26291a.write(str2);
            i10 = i11 + 1;
        }
        if (i10 < length) {
            this.f26291a.write(str, i10, length - i10);
        }
        this.f26291a.write(34);
    }

    private void a() throws IOException {
        int C = C();
        if (C == 5) {
            this.f26291a.write(44);
        } else if (C != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        z();
        F(4);
    }

    private void c() throws IOException {
        int C = C();
        if (C == 1) {
            F(2);
        } else if (C == 2) {
            this.f26291a.append(StringUtil.COMMA);
        } else if (C != 4) {
            if (C != 6) {
                if (C != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f26296f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            F(7);
            return;
        } else {
            this.f26291a.append(this.f26295e);
            F(5);
            return;
        }
        z();
    }

    private c h(int i10, int i11, char c10) throws IOException {
        int C = C();
        if (C != i11 && C != i10) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f26298h == null) {
            this.f26293c--;
            if (C == i11) {
                z();
            }
            this.f26291a.write(c10);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f26298h);
        }
    }

    private void z() throws IOException {
        if (this.f26294d != null) {
            this.f26291a.write(10);
            int i10 = this.f26293c;
            for (int i11 = 1; i11 < i10; i11++) {
                this.f26291a.write(this.f26294d);
            }
        }
    }

    public c A() throws IOException {
        if (this.f26298h != null) {
            if (this.f26299i) {
                D0();
            } else {
                this.f26298h = null;
                return this;
            }
        }
        c();
        this.f26291a.write("null");
        return this;
    }

    public final void I(boolean z10) {
        this.f26297g = z10;
    }

    public final void M(String str) {
        String str2;
        if (str.length() == 0) {
            this.f26294d = null;
            str2 = ":";
        } else {
            this.f26294d = str;
            str2 = a.f87086c;
        }
        this.f26295e = str2;
    }

    public final void N(boolean z10) {
        this.f26296f = z10;
    }

    public final void O(boolean z10) {
        this.f26299i = z10;
    }

    public c R(double d10) throws IOException {
        D0();
        if (this.f26296f || (!Double.isNaN(d10) && !Double.isInfinite(d10))) {
            c();
            this.f26291a.append(Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    public c U(long j10) throws IOException {
        D0();
        c();
        this.f26291a.write(Long.toString(j10));
        return this;
    }

    public c b0(Boolean bool) throws IOException {
        if (bool == null) {
            return A();
        }
        D0();
        c();
        this.f26291a.write(bool.booleanValue() ? ok.a.f87262g : ok.a.f87261f);
        return this;
    }

    public void close() throws IOException {
        this.f26291a.close();
        int i10 = this.f26293c;
        if (i10 > 1 || (i10 == 1 && this.f26292b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f26293c = 0;
    }

    public c d0(Number number) throws IOException {
        if (number == null) {
            return A();
        }
        D0();
        String obj = number.toString();
        if (this.f26296f || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            c();
            this.f26291a.append(obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c e() throws IOException {
        D0();
        return B(1, '[');
    }

    public void flush() throws IOException {
        if (this.f26293c != 0) {
            this.f26291a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public c g() throws IOException {
        D0();
        return B(3, '{');
    }

    public c j() throws IOException {
        return h(1, 2, ']');
    }

    public c l() throws IOException {
        return h(3, 5, '}');
    }

    public c l0(String str) throws IOException {
        if (str == null) {
            return A();
        }
        D0();
        c();
        P(str);
        return this;
    }

    public final boolean m() {
        return this.f26299i;
    }

    public final boolean q() {
        return this.f26297g;
    }

    public boolean r() {
        return this.f26296f;
    }

    public c x(String str) throws IOException {
        if (str == null) {
            return A();
        }
        D0();
        c();
        this.f26291a.append(str);
        return this;
    }

    public c x0(boolean z10) throws IOException {
        D0();
        c();
        this.f26291a.write(z10 ? ok.a.f87262g : ok.a.f87261f);
        return this;
    }

    public c y(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.f26298h != null) {
            throw new IllegalStateException();
        } else if (this.f26293c != 0) {
            this.f26298h = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }
}
