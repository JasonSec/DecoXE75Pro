package org.bouncycastle.jcajce.spec;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.security.spec.AlgorithmParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.util.j;

public class u implements AlgorithmParameterSpec {

    /* renamed from: b  reason: collision with root package name */
    public static final int f99501b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f99502c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f99503d = 8;

    /* renamed from: e  reason: collision with root package name */
    public static final int f99504e = 12;

    /* renamed from: f  reason: collision with root package name */
    public static final int f99505f = 16;

    /* renamed from: g  reason: collision with root package name */
    public static final int f99506g = 20;

    /* renamed from: h  reason: collision with root package name */
    public static final int f99507h = 48;

    /* renamed from: i  reason: collision with root package name */
    public static final int f99508i = 63;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Map f99509a;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Map f99510a = new HashMap();

        public b() {
        }

        public b(u uVar) {
            for (Integer num : uVar.f99509a.keySet()) {
                this.f99510a.put(num, uVar.f99509a.get(num));
            }
        }

        public u a() {
            return new u(this.f99510a);
        }

        public b b(int i10, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            } else if (i10 != 0 && (i10 <= 4 || i10 >= 63 || i10 == 48)) {
                throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
            } else if (i10 != 4) {
                this.f99510a.put(j.g(i10), bArr);
                return this;
            } else {
                throw new IllegalArgumentException("Parameter type 4 is reserved for internal use.");
            }
        }

        public b c(byte[] bArr) {
            return b(0, bArr);
        }

        public b d(byte[] bArr) {
            return b(16, bArr);
        }

        public b e(byte[] bArr) {
            return b(20, bArr);
        }

        public b f(Date date, String str, String str2) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, "UTF-8");
                outputStreamWriter.write(new SimpleDateFormat("YYYYMMDD").format(date));
                outputStreamWriter.write(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                outputStreamWriter.write(str);
                outputStreamWriter.write(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                outputStreamWriter.write(str2);
                outputStreamWriter.close();
                return b(8, byteArrayOutputStream.toByteArray());
            } catch (IOException e10) {
                throw new IllegalStateException("Byte I/O failed: " + e10);
            }
        }

        public b g(Date date, Locale locale, String str, String str2) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, "UTF-8");
                outputStreamWriter.write(new SimpleDateFormat("YYYYMMDD", locale).format(date));
                outputStreamWriter.write(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                outputStreamWriter.write(str);
                outputStreamWriter.write(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                outputStreamWriter.write(str2);
                outputStreamWriter.close();
                return b(8, byteArrayOutputStream.toByteArray());
            } catch (IOException e10) {
                throw new IllegalStateException("Byte I/O failed: " + e10);
            }
        }

        public b h(byte[] bArr) {
            return b(8, bArr);
        }

        public b i(byte[] bArr) {
            return b(12, bArr);
        }
    }

    public u() {
        this(new HashMap());
    }

    private u(Map map) {
        this.f99509a = Collections.unmodifiableMap(map);
    }

    public byte[] b() {
        return org.bouncycastle.util.a.p((byte[]) this.f99509a.get(j.g(0)));
    }

    public byte[] c() {
        return org.bouncycastle.util.a.p((byte[]) this.f99509a.get(j.g(16)));
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p((byte[]) this.f99509a.get(j.g(20)));
    }

    public Map e() {
        return this.f99509a;
    }

    public byte[] f() {
        return org.bouncycastle.util.a.p((byte[]) this.f99509a.get(j.g(8)));
    }

    public byte[] g() {
        return org.bouncycastle.util.a.p((byte[]) this.f99509a.get(j.g(12)));
    }
}
