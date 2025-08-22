package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.e;

@Deprecated
public abstract class b<Z> implements p<Z> {

    /* renamed from: a  reason: collision with root package name */
    private e f19723a;

    public void h(@Nullable Drawable drawable) {
    }

    @Nullable
    public e i() {
        return this.f19723a;
    }

    public void j(@Nullable Drawable drawable) {
    }

    public void m(@Nullable e eVar) {
        this.f19723a = eVar;
    }

    public void n(@Nullable Drawable drawable) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}
