package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

public class w implements i<Drawable> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Bitmap> f19416c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f19417d;

    public w(i<Bitmap> iVar, boolean z10) {
        this.f19416c = iVar;
        this.f19417d = z10;
    }

    private s<Drawable> d(Context context, s<Bitmap> sVar) {
        return d0.f(context.getResources(), sVar);
    }

    @NonNull
    public s<Drawable> a(@NonNull Context context, @NonNull s<Drawable> sVar, int i10, int i11) {
        e h10 = c.e(context).h();
        Drawable drawable = sVar.get();
        s<Bitmap> a10 = v.a(h10, drawable, i10, i11);
        if (a10 != null) {
            s<Bitmap> a11 = this.f19416c.a(context, a10, i10, i11);
            if (!a11.equals(a10)) {
                return d(context, a11);
            }
            a11.c();
            return sVar;
        } else if (!this.f19417d) {
            return sVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f19416c.b(messageDigest);
    }

    public i<BitmapDrawable> c() {
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f19416c.equals(((w) obj).f19416c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19416c.hashCode();
    }
}
