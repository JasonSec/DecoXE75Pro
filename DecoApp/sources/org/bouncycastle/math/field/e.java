package org.bouncycastle.math.field;

import java.math.BigInteger;
import org.bouncycastle.util.j;

class e implements g {

    /* renamed from: a  reason: collision with root package name */
    protected final b f100420a;

    /* renamed from: b  reason: collision with root package name */
    protected final f f100421b;

    e(b bVar, f fVar) {
        this.f100420a = bVar;
        this.f100421b = fVar;
    }

    public int a() {
        return this.f100421b.a();
    }

    public int b() {
        return this.f100420a.b() * this.f100421b.a();
    }

    public BigInteger c() {
        return this.f100420a.c();
    }

    public b d() {
        return this.f100420a;
    }

    public f e() {
        return this.f100421b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f100420a.equals(eVar.f100420a) && this.f100421b.equals(eVar.f100421b);
    }

    public int hashCode() {
        return this.f100420a.hashCode() ^ j.e(this.f100421b.hashCode(), 16);
    }
}
