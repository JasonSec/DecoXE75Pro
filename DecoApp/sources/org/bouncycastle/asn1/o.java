package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.bouncycastle.util.Strings;
import org.slf4j.Marker;

public class o extends c0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96621b = new a(o.class, 24);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96622a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return o.b0(f2Var.b0());
        }
    }

    public o(String str) {
        this.f96622a = Strings.i(str);
        try {
            c0();
        } catch (ParseException e10) {
            throw new IllegalArgumentException("invalid date string: " + e10.getMessage());
        }
    }

    public o(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", f3.f96363c);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f96622a = Strings.i(simpleDateFormat.format(date));
    }

    public o(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f96622a = Strings.i(simpleDateFormat.format(date));
    }

    o(byte[] bArr) {
        if (bArr.length >= 4) {
            this.f96622a = bArr;
            if (!k0(0) || !k0(1) || !k0(2) || !k0(3)) {
                throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
            }
            return;
        }
        throw new IllegalArgumentException("GeneralizedTime string too short");
    }

    private SimpleDateFormat Y() {
        SimpleDateFormat simpleDateFormat = h0() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : j0() ? new SimpleDateFormat("yyyyMMddHHmmssz") : i0() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    private String Z(String str) {
        String str2;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str2 = "-";
        } else {
            str2 = Marker.ANY_NON_NULL_MARKER;
        }
        int i10 = rawOffset / 3600000;
        int i11 = (rawOffset - (((i10 * 60) * 60) * 1000)) / 60000;
        try {
            if (timeZone.useDaylightTime()) {
                if (h0()) {
                    str = l0(str);
                }
                SimpleDateFormat Y = Y();
                if (timeZone.inDaylightTime(Y.parse(str + "GMT" + str2 + a0(i10) + ":" + a0(i11)))) {
                    i10 += str2.equals(Marker.ANY_NON_NULL_MARKER) ? 1 : -1;
                }
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str2 + a0(i10) + ":" + a0(i11);
    }

    private String a0(int i10) {
        if (i10 >= 10) {
            return Integer.toString(i10);
        }
        return "0" + i10;
    }

    static o b0(byte[] bArr) {
        return new o(bArr);
    }

    public static o d0(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof o) {
                return (o) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (o) f96621b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static o e0(n0 n0Var, boolean z10) {
        return (o) f96621b.f(n0Var, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r3 = r0[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean k0(int r3) {
        /*
            r2 = this;
            byte[] r0 = r2.f96622a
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.o.k0(int):boolean");
    }

    private String l0(String str) {
        String str2;
        StringBuilder sb2;
        String substring = str.substring(14);
        int i10 = 1;
        while (i10 < substring.length() && '0' <= (r4 = substring.charAt(i10)) && r4 <= '9') {
            i10++;
        }
        int i11 = i10 - 1;
        if (i11 > 3) {
            str2 = substring.substring(0, 4) + substring.substring(i10);
            sb2 = new StringBuilder();
        } else if (i11 == 1) {
            str2 = substring.substring(0, i10) + "00" + substring.substring(i10);
            sb2 = new StringBuilder();
        } else if (i11 != 2) {
            return str;
        } else {
            str2 = substring.substring(0, i10) + "0" + substring.substring(i10);
            sb2 = new StringBuilder();
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof o)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96622a, ((o) c0Var).f96622a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 24, this.f96622a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, this.f96622a.length);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new z1(this.f96622a);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new z1(this.f96622a);
    }

    public Date c0() throws ParseException {
        SimpleDateFormat simpleDateFormat;
        String c10 = Strings.c(this.f96622a);
        if (c10.endsWith("Z")) {
            simpleDateFormat = h0() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : j0() ? new SimpleDateFormat("yyyyMMddHHmmss'Z'") : i0() ? new SimpleDateFormat("yyyyMMddHHmm'Z'") : new SimpleDateFormat("yyyyMMddHH'Z'");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (c10.indexOf(45) > 0 || c10.indexOf(43) > 0) {
            c10 = f0();
            simpleDateFormat = Y();
        } else {
            simpleDateFormat = h0() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : j0() ? new SimpleDateFormat("yyyyMMddHHmmss") : i0() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (h0()) {
            c10 = l0(c10);
        }
        return f3.a(simpleDateFormat.parse(c10));
    }

    public String f0() {
        String c10 = Strings.c(this.f96622a);
        if (c10.charAt(c10.length() - 1) == 'Z') {
            return c10.substring(0, c10.length() - 1) + "GMT+00:00";
        }
        int length = c10.length() - 6;
        char charAt = c10.charAt(length);
        if ((charAt == '-' || charAt == '+') && c10.indexOf("GMT") == length - 3) {
            return c10;
        }
        int length2 = c10.length() - 5;
        char charAt2 = c10.charAt(length2);
        if (charAt2 == '-' || charAt2 == '+') {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c10.substring(0, length2));
            sb2.append("GMT");
            int i10 = length2 + 3;
            sb2.append(c10.substring(length2, i10));
            sb2.append(":");
            sb2.append(c10.substring(i10));
            return sb2.toString();
        }
        int length3 = c10.length() - 3;
        char charAt3 = c10.charAt(length3);
        if (charAt3 == '-' || charAt3 == '+') {
            return c10.substring(0, length3) + "GMT" + c10.substring(length3) + ":00";
        }
        return c10 + Z(c10);
    }

    public String g0() {
        return Strings.c(this.f96622a);
    }

    /* access modifiers changed from: protected */
    public boolean h0() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f96622a;
            if (i10 == bArr.length) {
                return false;
            }
            if (bArr[i10] == 46 && i10 == 14) {
                return true;
            }
            i10++;
        }
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96622a);
    }

    /* access modifiers changed from: protected */
    public boolean i0() {
        return k0(10) && k0(11);
    }

    /* access modifiers changed from: protected */
    public boolean j0() {
        return k0(12) && k0(13);
    }
}
