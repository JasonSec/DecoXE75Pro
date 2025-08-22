package com.android.billingclient.api;

public final class w0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f18353a;

    private w0() {
    }

    /* synthetic */ w0(v0 v0Var) {
    }

    public final w0 a() {
        this.f18353a = true;
        return this;
    }

    public final y0 b() {
        if (this.f18353a) {
            return new y0(true, false, (x0) null);
        }
        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
    }
}
