package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;

final class j extends h<Drawable> {
    private j(Drawable drawable) {
        super(drawable);
    }

    @Nullable
    static s<Drawable> f(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new j(drawable);
        }
        return null;
    }

    public int a() {
        return Math.max(1, this.f19439a.getIntrinsicWidth() * this.f19439a.getIntrinsicHeight() * 4);
    }

    public void c() {
    }

    @NonNull
    public Class<Drawable> d() {
        return this.f19439a.getClass();
    }
}
