package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class c2 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100602c = 0;

    /* renamed from: a  reason: collision with root package name */
    private final int f100603a;

    /* renamed from: b  reason: collision with root package name */
    private final h f100604b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f100605a;

        /* renamed from: b  reason: collision with root package name */
        private h f100606b;

        public c2 a() {
            return new c2(this.f100605a, this.f100606b);
        }

        public a b(int i10) {
            this.f100605a = i10;
            return this;
        }

        public a c(h hVar) {
            this.f100606b = hVar;
            return this;
        }
    }

    public c2(int i10, h hVar) {
        this.f100603a = i10;
        this.f100604b = hVar;
    }

    public static c2 K(Object obj) {
        if (obj instanceof c2) {
            return (c2) obj;
        }
        n0 k02 = n0.k0(obj);
        return new a().b(k02.n()).c(k02.m0()).a();
    }

    public int J() {
        return this.f100603a;
    }

    public h L() {
        return this.f100604b;
    }

    public c0 o() {
        return new n2(this.f100603a, this.f100604b);
    }
}
