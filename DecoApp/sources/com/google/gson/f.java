package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class f extends i implements Iterable<i> {

    /* renamed from: a  reason: collision with root package name */
    private final List<i> f26042a;

    public f() {
        this.f26042a = new ArrayList();
    }

    public f(int i10) {
        this.f26042a = new ArrayList(i10);
    }

    public short E() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).E();
        }
        throw new IllegalStateException();
    }

    public String G() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).G();
        }
        throw new IllegalStateException();
    }

    public void Q(i iVar) {
        if (iVar == null) {
            iVar = j.f26250a;
        }
        this.f26042a.add(iVar);
    }

    public void S(Boolean bool) {
        this.f26042a.add(bool == null ? j.f26250a : new m(bool));
    }

    public void T(Character ch2) {
        this.f26042a.add(ch2 == null ? j.f26250a : new m(ch2));
    }

    public void V(Number number) {
        this.f26042a.add(number == null ? j.f26250a : new m(number));
    }

    public void W(String str) {
        this.f26042a.add(str == null ? j.f26250a : new m(str));
    }

    public void X(f fVar) {
        this.f26042a.addAll(fVar.f26042a);
    }

    public boolean Y(i iVar) {
        return this.f26042a.contains(iVar);
    }

    /* renamed from: Z */
    public f b() {
        if (this.f26042a.isEmpty()) {
            return new f();
        }
        f fVar = new f(this.f26042a.size());
        for (i b10 : this.f26042a) {
            fVar.Q(b10.b());
        }
        return fVar;
    }

    public i a0(int i10) {
        return this.f26042a.get(i10);
    }

    public i b0(int i10) {
        return this.f26042a.remove(i10);
    }

    public BigDecimal c() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).c();
        }
        throw new IllegalStateException();
    }

    public boolean c0(i iVar) {
        return this.f26042a.remove(iVar);
    }

    public BigInteger d() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).d();
        }
        throw new IllegalStateException();
    }

    public i d0(int i10, i iVar) {
        return this.f26042a.set(i10, iVar);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof f) && ((f) obj).f26042a.equals(this.f26042a));
    }

    public boolean f() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return this.f26042a.hashCode();
    }

    public byte i() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).i();
        }
        throw new IllegalStateException();
    }

    public Iterator<i> iterator() {
        return this.f26042a.iterator();
    }

    public char k() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).k();
        }
        throw new IllegalStateException();
    }

    public double m() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).m();
        }
        throw new IllegalStateException();
    }

    public float n() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).n();
        }
        throw new IllegalStateException();
    }

    public int o() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).o();
        }
        throw new IllegalStateException();
    }

    public int size() {
        return this.f26042a.size();
    }

    public long v() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).v();
        }
        throw new IllegalStateException();
    }

    public Number w() {
        if (this.f26042a.size() == 1) {
            return this.f26042a.get(0).w();
        }
        throw new IllegalStateException();
    }
}
