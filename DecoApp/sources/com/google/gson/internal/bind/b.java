package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.stream.c;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public final class b extends c {

    /* renamed from: o  reason: collision with root package name */
    private static final Writer f26230o = new a();

    /* renamed from: p  reason: collision with root package name */
    private static final m f26231p = new m(l.f58357d);

    /* renamed from: l  reason: collision with root package name */
    private final List<i> f26232l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private String f26233m;

    /* renamed from: n  reason: collision with root package name */
    private i f26234n = j.f26250a;

    class a extends Writer {
        a() {
        }

        public void close() throws IOException {
            throw new AssertionError();
        }

        public void flush() throws IOException {
            throw new AssertionError();
        }

        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public b() {
        super(f26230o);
    }

    private i L0() {
        List<i> list = this.f26232l;
        return list.get(list.size() - 1);
    }

    private void a1(i iVar) {
        if (this.f26233m != null) {
            if (!iVar.J() || m()) {
                ((k) L0()).Q(this.f26233m, iVar);
            }
            this.f26233m = null;
        } else if (this.f26232l.isEmpty()) {
            this.f26234n = iVar;
        } else {
            i L0 = L0();
            if (L0 instanceof f) {
                ((f) L0).Q(iVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public c A() throws IOException {
        a1(j.f26250a);
        return this;
    }

    public i E0() {
        if (this.f26232l.isEmpty()) {
            return this.f26234n;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f26232l);
    }

    public c R(double d10) throws IOException {
        if (r() || (!Double.isNaN(d10) && !Double.isInfinite(d10))) {
            a1(new m((Number) Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    public c U(long j10) throws IOException {
        a1(new m((Number) Long.valueOf(j10)));
        return this;
    }

    public c b0(Boolean bool) throws IOException {
        if (bool == null) {
            return A();
        }
        a1(new m(bool));
        return this;
    }

    public void close() throws IOException {
        if (this.f26232l.isEmpty()) {
            this.f26232l.add(f26231p);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public c d0(Number number) throws IOException {
        if (number == null) {
            return A();
        }
        if (!r()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a1(new m(number));
        return this;
    }

    public c e() throws IOException {
        f fVar = new f();
        a1(fVar);
        this.f26232l.add(fVar);
        return this;
    }

    public void flush() throws IOException {
    }

    public c g() throws IOException {
        k kVar = new k();
        a1(kVar);
        this.f26232l.add(kVar);
        return this;
    }

    public c j() throws IOException {
        if (this.f26232l.isEmpty() || this.f26233m != null) {
            throw new IllegalStateException();
        } else if (L0() instanceof f) {
            List<i> list = this.f26232l;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public c l() throws IOException {
        if (this.f26232l.isEmpty() || this.f26233m != null) {
            throw new IllegalStateException();
        } else if (L0() instanceof k) {
            List<i> list = this.f26232l;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public c l0(String str) throws IOException {
        if (str == null) {
            return A();
        }
        a1(new m(str));
        return this;
    }

    public c x0(boolean z10) throws IOException {
        a1(new m(Boolean.valueOf(z10)));
        return this;
    }

    public c y(String str) throws IOException {
        if (this.f26232l.isEmpty() || this.f26233m != null) {
            throw new IllegalStateException();
        } else if (L0() instanceof k) {
            this.f26233m = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }
}
