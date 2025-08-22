package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.bouncycastle.util.Strings;

public class q0 extends c0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96909b = new a(q0.class, 23);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96910a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return q0.Y(f2Var.b0());
        }
    }

    public q0(String str) {
        this.f96910a = Strings.i(str);
        try {
            b0();
        } catch (ParseException e10) {
            throw new IllegalArgumentException("invalid date string: " + e10.getMessage());
        }
    }

    public q0(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", f3.f96363c);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f96910a = Strings.i(simpleDateFormat.format(date));
    }

    public q0(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f96910a = Strings.i(simpleDateFormat.format(date));
    }

    q0(byte[] bArr) {
        if (bArr.length >= 2) {
            this.f96910a = bArr;
            if (!f0(0) || !f0(1)) {
                throw new IllegalArgumentException("illegal characters in UTCTime string");
            }
            return;
        }
        throw new IllegalArgumentException("UTCTime string too short");
    }

    static q0 Y(byte[] bArr) {
        return new q0(bArr);
    }

    public static q0 c0(Object obj) {
        if (obj == null || (obj instanceof q0)) {
            return (q0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof q0) {
                return (q0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (q0) f96909b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static q0 d0(n0 n0Var, boolean z10) {
        return (q0) f96909b.f(n0Var, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r3 = r0[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean f0(int r3) {
        /*
            r2 = this;
            byte[] r0 = r2.f96910a
            int r1 = r0.length
            if (r1 <= r3) goto L_0x0011
            byte r3 = r0[r3]
            r0 = 48
            if (r3 < r0) goto L_0x0011
            r0 = 57
            if (r3 > r0) goto L_0x0011
            r3 = 1
            goto L_0x0012
        L_0x0011:
            r3 = 0
        L_0x0012:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.q0.f0(int):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof q0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96910a, ((q0) c0Var).f96910a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 23, this.f96910a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, this.f96910a.length);
    }

    public Date Z() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return f3.a(simpleDateFormat.parse(a0()));
    }

    public String a0() {
        StringBuilder sb2;
        String str;
        String e02 = e0();
        if (e02.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = "20";
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(e02);
        return sb2.toString();
    }

    public Date b0() throws ParseException {
        return f3.a(new SimpleDateFormat("yyMMddHHmmssz").parse(e0()));
    }

    public String e0() {
        StringBuilder sb2;
        String substring;
        String c10 = Strings.c(this.f96910a);
        if (c10.indexOf(45) >= 0 || c10.indexOf(43) >= 0) {
            int indexOf = c10.indexOf(45);
            if (indexOf < 0) {
                indexOf = c10.indexOf(43);
            }
            if (indexOf == c10.length() - 3) {
                c10 = c10 + "00";
            }
            if (indexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(c10.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(c10.substring(10, 13));
                sb2.append(":");
                substring = c10.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(c10.substring(0, 12));
                sb2.append("GMT");
                sb2.append(c10.substring(12, 15));
                sb2.append(":");
                substring = c10.substring(15, 17);
            }
        } else if (c10.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(c10.substring(0, 10));
            substring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(c10.substring(0, 12));
            substring = "GMT+00:00";
        }
        sb2.append(substring);
        return sb2.toString();
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96910a);
    }

    public String toString() {
        return Strings.c(this.f96910a);
    }
}
