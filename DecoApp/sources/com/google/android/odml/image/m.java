package com.google.android.odml.image;

import android.graphics.Bitmap;

final class m implements o {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f25826a;

    /* renamed from: b  reason: collision with root package name */
    private final e f25827b;

    public m(Bitmap bitmap) {
        this.f25826a = bitmap;
        j jVar = new j();
        int i10 = l.f25825a[bitmap.getConfig().ordinal()];
        jVar.a(i10 != 1 ? i10 != 2 ? 0 : 1 : 8);
        jVar.b(1);
        this.f25827b = jVar.c();
    }

    public final Bitmap a() {
        return this.f25826a;
    }

    public final e zzb() {
        return this.f25827b;
    }

    public final void zzc() {
        this.f25826a.recycle();
    }
}
