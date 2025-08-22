package com.bumptech.glide.request.target;

import androidx.annotation.NonNull;

@Deprecated
public abstract class n<Z> extends b<Z> {

    /* renamed from: b  reason: collision with root package name */
    private final int f19761b;

    /* renamed from: c  reason: collision with root package name */
    private final int f19762c;

    public n() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public n(int i10, int i11) {
        this.f19761b = i10;
        this.f19762c = i11;
    }

    public void a(@NonNull o oVar) {
    }

    public final void q(@NonNull o oVar) {
        if (com.bumptech.glide.util.n.w(this.f19761b, this.f19762c)) {
            oVar.e(this.f19761b, this.f19762c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f19761b + " and height: " + this.f19762c + ", either provide dimensions in the constructor or call override()");
    }
}
