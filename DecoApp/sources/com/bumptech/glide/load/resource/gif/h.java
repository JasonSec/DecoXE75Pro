package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;

public final class h implements g<GifDecoder, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final e f19503a;

    public h(e eVar) {
        this.f19503a = eVar;
    }

    /* renamed from: c */
    public s<Bitmap> b(@NonNull GifDecoder gifDecoder, int i10, int i11, @NonNull f fVar) {
        return com.bumptech.glide.load.resource.bitmap.g.f(gifDecoder.a(), this.f19503a);
    }

    /* renamed from: d */
    public boolean a(@NonNull GifDecoder gifDecoder, @NonNull f fVar) {
        return true;
    }
}
