package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;

public class g implements s<Bitmap>, o {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f19362a;

    /* renamed from: b  reason: collision with root package name */
    private final e f19363b;

    public g(@NonNull Bitmap bitmap, @NonNull e eVar) {
        this.f19362a = (Bitmap) m.e(bitmap, "Bitmap must not be null");
        this.f19363b = (e) m.e(eVar, "BitmapPool must not be null");
    }

    @Nullable
    public static g f(@Nullable Bitmap bitmap, @NonNull e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, eVar);
    }

    public int a() {
        return n.h(this.f19362a);
    }

    public void b() {
        this.f19362a.prepareToDraw();
    }

    public void c() {
        this.f19363b.d(this.f19362a);
    }

    @NonNull
    public Class<Bitmap> d() {
        return Bitmap.class;
    }

    @NonNull
    /* renamed from: e */
    public Bitmap get() {
        return this.f19362a;
    }
}
