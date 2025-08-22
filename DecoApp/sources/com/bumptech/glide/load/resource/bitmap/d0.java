package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.m;

public final class d0 implements s<BitmapDrawable>, o {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f19350a;

    /* renamed from: b  reason: collision with root package name */
    private final s<Bitmap> f19351b;

    private d0(@NonNull Resources resources, @NonNull s<Bitmap> sVar) {
        this.f19350a = (Resources) m.d(resources);
        this.f19351b = (s) m.d(sVar);
    }

    @Nullable
    public static s<BitmapDrawable> f(@NonNull Resources resources, @Nullable s<Bitmap> sVar) {
        if (sVar == null) {
            return null;
        }
        return new d0(resources, sVar);
    }

    @Deprecated
    public static d0 g(Context context, Bitmap bitmap) {
        return (d0) f(context.getResources(), g.f(bitmap, c.e(context).h()));
    }

    @Deprecated
    public static d0 h(Resources resources, e eVar, Bitmap bitmap) {
        return (d0) f(resources, g.f(bitmap, eVar));
    }

    public int a() {
        return this.f19351b.a();
    }

    public void b() {
        s<Bitmap> sVar = this.f19351b;
        if (sVar instanceof o) {
            ((o) sVar).b();
        }
    }

    public void c() {
        this.f19351b.c();
    }

    @NonNull
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }

    @NonNull
    /* renamed from: e */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f19350a, this.f19351b.get());
    }
}
