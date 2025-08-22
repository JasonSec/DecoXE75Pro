package com.google.zxing.oned.rss.expanded.decoders;

final class CurrentParsingState {

    /* renamed from: a  reason: collision with root package name */
    private int f27327a = 0;

    /* renamed from: b  reason: collision with root package name */
    private State f27328b = State.NUMERIC;

    private enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    CurrentParsingState() {
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f27327a;
    }

    /* access modifiers changed from: package-private */
    public void b(int i10) {
        this.f27327a += i10;
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        return this.f27328b == State.ALPHA;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f27328b == State.ISO_IEC_646;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f27328b == State.NUMERIC;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f27328b = State.ALPHA;
    }

    /* access modifiers changed from: package-private */
    public void g() {
        this.f27328b = State.ISO_IEC_646;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        this.f27328b = State.NUMERIC;
    }

    /* access modifiers changed from: package-private */
    public void i(int i10) {
        this.f27327a = i10;
    }
}
