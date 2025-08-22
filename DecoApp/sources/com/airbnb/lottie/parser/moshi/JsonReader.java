package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;
import okio.c;
import okio.d;
import okio.e;
import okio.p;

public abstract class JsonReader implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f17116g = new String[128];

    /* renamed from: a  reason: collision with root package name */
    int f17117a;

    /* renamed from: b  reason: collision with root package name */
    int[] f17118b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    String[] f17119c = new String[32];

    /* renamed from: d  reason: collision with root package name */
    int[] f17120d = new int[32];

    /* renamed from: e  reason: collision with root package name */
    boolean f17121e;

    /* renamed from: f  reason: collision with root package name */
    boolean f17122f;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final String[] f17123a;

        /* renamed from: b  reason: collision with root package name */
        final p f17124b;

        private a(String[] strArr, p pVar) {
            this.f17123a = strArr;
            this.f17124b = pVar;
        }

        public static a a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                c cVar = new c();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    JsonReader.F(cVar, strArr[i10]);
                    cVar.readByte();
                    byteStringArr[i10] = cVar.a3();
                }
                return new a((String[]) strArr.clone(), p.f(byteStringArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f17116g[i10] = String.format("\\u%04x", new Object[]{Integer.valueOf(i10)});
        }
        String[] strArr = f17116g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    JsonReader() {
    }

    /* access modifiers changed from: private */
    public static void F(d dVar, String str) throws IOException {
        String str2;
        String[] strArr = f17116g;
        dVar.writeByte(34);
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
                dVar.T0(str, i10, i11);
            }
            dVar.M0(str2);
            i10 = i11 + 1;
        }
        if (i10 < length) {
            dVar.T0(str, i10, length);
        }
        dVar.writeByte(34);
    }

    public static JsonReader y(e eVar) {
        return new b(eVar);
    }

    /* access modifiers changed from: package-private */
    public final void A(int i10) {
        int i11 = this.f17117a;
        int[] iArr = this.f17118b;
        if (i11 == iArr.length) {
            if (i11 != 256) {
                this.f17118b = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.f17119c;
                this.f17119c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.f17120d;
                this.f17120d = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
        }
        int[] iArr3 = this.f17118b;
        int i12 = this.f17117a;
        this.f17117a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int B(a aVar) throws IOException;

    public abstract void C() throws IOException;

    public abstract void D() throws IOException;

    /* access modifiers changed from: package-private */
    public final JsonEncodingException I(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    public abstract void c() throws IOException;

    public abstract void e() throws IOException;

    public abstract void g() throws IOException;

    public final String getPath() {
        return a.a(this.f17117a, this.f17118b, this.f17119c, this.f17120d);
    }

    public abstract void h() throws IOException;

    public abstract boolean j() throws IOException;

    public abstract boolean l() throws IOException;

    public abstract double m() throws IOException;

    public abstract int q() throws IOException;

    public abstract String r() throws IOException;

    public abstract String x() throws IOException;

    public abstract Token z() throws IOException;
}
