package org.bouncycastle.asn1.x509;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.o2;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z1;

public class j1 extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    c0 f97352a;

    public j1(Date date) {
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(simpleTimeZone);
        String str = simpleDateFormat.format(date) + "Z";
        int parseInt = Integer.parseInt(str.substring(0, 4));
        this.f97352a = (parseInt < 1950 || parseInt > 2049) ? new z1(str) : new o2(str.substring(2));
    }

    public j1(Date date, Locale locale) {
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        simpleDateFormat.setTimeZone(simpleTimeZone);
        String str = simpleDateFormat.format(date) + "Z";
        int parseInt = Integer.parseInt(str.substring(0, 4));
        this.f97352a = (parseInt < 1950 || parseInt > 2049) ? new z1(str) : new o2(str.substring(2));
    }

    public j1(c0 c0Var) {
        if ((c0Var instanceof q0) || (c0Var instanceof o)) {
            this.f97352a = c0Var;
            return;
        }
        throw new IllegalArgumentException("unknown object passed to Time");
    }

    public static j1 K(Object obj) {
        if (obj == null || (obj instanceof j1)) {
            return (j1) obj;
        }
        if (obj instanceof q0) {
            return new j1((c0) (q0) obj);
        }
        if (obj instanceof o) {
            return new j1((c0) (o) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static j1 L(n0 n0Var, boolean z10) {
        return K(n0Var.m0());
    }

    public Date J() {
        try {
            c0 c0Var = this.f97352a;
            return c0Var instanceof q0 ? ((q0) c0Var).Z() : ((o) c0Var).c0();
        } catch (ParseException e10) {
            throw new IllegalStateException("invalid date string: " + e10.getMessage());
        }
    }

    public String Q() {
        c0 c0Var = this.f97352a;
        return c0Var instanceof q0 ? ((q0) c0Var).a0() : ((o) c0Var).f0();
    }

    public c0 o() {
        return this.f97352a;
    }

    public String toString() {
        return Q();
    }
}
