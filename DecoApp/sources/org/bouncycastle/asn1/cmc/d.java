package org.bouncycastle.asn1.cmc;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private final a f95509a;

    /* renamed from: b  reason: collision with root package name */
    private final c f95510b;

    public d(a aVar) {
        this.f95509a = aVar;
        this.f95510b = null;
    }

    public d(c cVar) {
        this.f95509a = null;
        this.f95510b = cVar;
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof t) {
                return new d(a.L(o10));
            }
            if (o10 instanceof f0) {
                return new d(c.K(o10));
            }
        }
        if (obj instanceof byte[]) {
            try {
                return L(c0.V((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unknown encoding in getInstance()");
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
        }
    }

    public a J() {
        return this.f95509a;
    }

    public c K() {
        return this.f95510b;
    }

    public boolean Q() {
        return this.f95509a != null;
    }

    public c0 o() {
        a aVar = this.f95509a;
        return aVar != null ? aVar.o() : this.f95510b.o();
    }
}
