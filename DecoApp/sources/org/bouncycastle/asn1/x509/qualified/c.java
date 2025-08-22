package org.bouncycastle.asn1.x509.qualified;

import androidx.room.RoomDatabase;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class c extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    final int f97486a = 3;

    /* renamed from: b  reason: collision with root package name */
    final int f97487b = 1;

    /* renamed from: c  reason: collision with root package name */
    final int f97488c = RoomDatabase.f13841p;

    /* renamed from: d  reason: collision with root package name */
    h f97489d;

    /* renamed from: e  reason: collision with root package name */
    int f97490e;

    public c(int i10) {
        if (i10 > 999 || i10 < 1) {
            throw new IllegalArgumentException("wrong size in numeric code : not in (1..999)");
        }
        this.f97489d = new t((long) i10);
    }

    public c(String str) {
        if (str.length() <= 3) {
            this.f97489d = new i2(str);
            return;
        }
        throw new IllegalArgumentException("wrong size in alphabetic code : max size is 3");
    }

    public static c K(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof t) {
            return new c(t.Z(obj).i0());
        }
        if (obj instanceof d0) {
            return new c(d0.Z(obj).getString());
        }
        throw new IllegalArgumentException("unknown object in getInstance");
    }

    public String J() {
        return ((d0) this.f97489d).getString();
    }

    public int L() {
        return ((t) this.f97489d).i0();
    }

    public boolean Q() {
        return this.f97489d instanceof d0;
    }

    public c0 o() {
        return this.f97489d.o();
    }
}
