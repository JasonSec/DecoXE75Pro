package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.g;

public final class c implements e<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final e f19524a;

    /* renamed from: b  reason: collision with root package name */
    private final e<Bitmap, byte[]> f19525b;

    /* renamed from: c  reason: collision with root package name */
    private final e<com.bumptech.glide.load.resource.gif.c, byte[]> f19526c;

    public c(@NonNull e eVar, @NonNull e<Bitmap, byte[]> eVar2, @NonNull e<com.bumptech.glide.load.resource.gif.c, byte[]> eVar3) {
        this.f19524a = eVar;
        this.f19525b = eVar2;
        this.f19526c = eVar3;
    }

    @NonNull
    private static s<com.bumptech.glide.load.resource.gif.c> b(@NonNull s<Drawable> sVar) {
        return sVar;
    }

    @Nullable
    public s<byte[]> a(@NonNull s<Drawable> sVar, @NonNull f fVar) {
        Drawable drawable = sVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f19525b.a(g.f(((BitmapDrawable) drawable).getBitmap(), this.f19524a), fVar);
        }
        if (drawable instanceof com.bumptech.glide.load.resource.gif.c) {
            return this.f19526c.a(b(sVar), fVar);
        }
        return null;
    }
}
