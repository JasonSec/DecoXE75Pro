package org.bouncycastle.crypto.params;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import org.bouncycastle.crypto.k;
import org.bouncycastle.util.j;

public class j2 implements k {

    /* renamed from: b  reason: collision with root package name */
    public static final int f51059b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f51060c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f51061d = 8;

    /* renamed from: e  reason: collision with root package name */
    public static final int f51062e = 12;

    /* renamed from: f  reason: collision with root package name */
    public static final int f51063f = 16;

    /* renamed from: g  reason: collision with root package name */
    public static final int f51064g = 20;

    /* renamed from: h  reason: collision with root package name */
    public static final int f51065h = 48;

    /* renamed from: i  reason: collision with root package name */
    public static final int f51066i = 63;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Hashtable f51067a;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Hashtable f51068a = new Hashtable();

        public b() {
        }

        public b(Hashtable hashtable) {
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                Integer num = (Integer) keys.nextElement();
                this.f51068a.put(num, hashtable.get(num));
            }
        }

        public b(j2 j2Var) {
            Enumeration keys = j2Var.f51067a.keys();
            while (keys.hasMoreElements()) {
                Integer num = (Integer) keys.nextElement();
                this.f51068a.put(num, j2Var.f51067a.get(num));
            }
        }

        public j2 a() {
            return new j2(this.f51068a);
        }

        public b b(int i10, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            } else if (i10 != 0 && (i10 < 4 || i10 >= 63 || i10 == 48)) {
                throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
            } else if (i10 != 4) {
                this.f51068a.put(j.g(i10), bArr);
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

    public j2() {
        this(new Hashtable());
    }

    private j2(Hashtable hashtable) {
        this.f51067a = hashtable;
    }

    public byte[] b() {
        return (byte[]) this.f51067a.get(j.g(0));
    }

    public byte[] c() {
        return (byte[]) this.f51067a.get(j.g(16));
    }

    public byte[] d() {
        return (byte[]) this.f51067a.get(j.g(20));
    }

    public Hashtable e() {
        return this.f51067a;
    }

    public byte[] f() {
        return (byte[]) this.f51067a.get(j.g(8));
    }

    public byte[] g() {
        return (byte[]) this.f51067a.get(j.g(12));
    }
}
