package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.g;
import java.security.MessageDigest;

public class f implements i<c> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Bitmap> f19476c;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, com.bumptech.glide.load.i<android.graphics.Bitmap>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public f(com.bumptech.glide.load.i<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.bumptech.glide.util.m.d(r1)
            com.bumptech.glide.load.i r1 = (com.bumptech.glide.load.i) r1
            r0.f19476c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.gif.f.<init>(com.bumptech.glide.load.i):void");
    }

    @NonNull
    public s<c> a(@NonNull Context context, @NonNull s<c> sVar, int i10, int i11) {
        c cVar = sVar.get();
        g gVar = new g(cVar.h(), c.e(context).h());
        s<Bitmap> a10 = this.f19476c.a(context, gVar, i10, i11);
        if (!gVar.equals(a10)) {
            gVar.c();
        }
        cVar.r(this.f19476c, a10.get());
        return sVar;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f19476c.b(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f19476c.equals(((f) obj).f19476c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19476c.hashCode();
    }
}
