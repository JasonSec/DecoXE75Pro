package org.bouncycastle.asn1.est;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class a extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private final y f96341a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.asn1.pkcs.a f96342b;

    public a(org.bouncycastle.asn1.pkcs.a aVar) {
        this.f96341a = null;
        this.f96342b = aVar;
    }

    public a(y yVar) {
        this.f96341a = yVar;
        this.f96342b = null;
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof y) {
                return new a(y.e0(o10));
            }
            if (o10 instanceof f0) {
                return new a(org.bouncycastle.asn1.pkcs.a.Q(o10));
            }
        }
        if (obj instanceof byte[]) {
            try {
                return K(c0.V((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unknown encoding in getInstance()");
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
        }
    }

    public org.bouncycastle.asn1.pkcs.a J() {
        return this.f96342b;
    }

    public y L() {
        return this.f96341a;
    }

    public boolean Q() {
        return this.f96341a != null;
    }

    public c0 o() {
        y yVar = this.f96341a;
        return yVar != null ? yVar : this.f96342b.o();
    }
}
