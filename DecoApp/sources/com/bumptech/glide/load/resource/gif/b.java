package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.e;

public final class b implements GifDecoder.a {

    /* renamed from: a  reason: collision with root package name */
    private final e f19458a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f19459b;

    public b(e eVar) {
        this(eVar, (com.bumptech.glide.load.engine.bitmap_recycle.b) null);
    }

    public b(e eVar, @Nullable com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f19458a = eVar;
        this.f19459b = bVar;
    }

    public void a(@NonNull Bitmap bitmap) {
        this.f19458a.d(bitmap);
    }

    @NonNull
    public byte[] b(int i10) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.f19459b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.c(i10, byte[].class);
    }

    @NonNull
    public Bitmap c(int i10, int i11, @NonNull Bitmap.Config config) {
        return this.f19458a.f(i10, i11, config);
    }

    @NonNull
    public int[] d(int i10) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.f19459b;
        return bVar == null ? new int[i10] : (int[]) bVar.c(i10, int[].class);
    }

    public void e(@NonNull byte[] bArr) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.f19459b;
        if (bVar != null) {
            bVar.e(bArr);
        }
    }

    public void f(@NonNull int[] iArr) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.f19459b;
        if (bVar != null) {
            bVar.e(iArr);
        }
    }
}
