package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.n;

public abstract class e<T> implements p<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f19724a;

    /* renamed from: b  reason: collision with root package name */
    private final int f19725b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private com.bumptech.glide.request.e f19726c;

    public e() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public e(int i10, int i11) {
        if (n.w(i10, i11)) {
            this.f19724a = i10;
            this.f19725b = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    public final void a(@NonNull o oVar) {
    }

    public void h(@Nullable Drawable drawable) {
    }

    @Nullable
    public final com.bumptech.glide.request.e i() {
        return this.f19726c;
    }

    public final void m(@Nullable com.bumptech.glide.request.e eVar) {
        this.f19726c = eVar;
    }

    public void n(@Nullable Drawable drawable) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public final void q(@NonNull o oVar) {
        oVar.e(this.f19724a, this.f19725b);
    }
}
