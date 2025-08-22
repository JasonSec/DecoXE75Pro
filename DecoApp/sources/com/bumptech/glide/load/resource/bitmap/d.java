package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;

@Deprecated
public class d implements i<BitmapDrawable> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Drawable> f19349c;

    public d(i<Bitmap> iVar) {
        this.f19349c = (i) m.d(new w(iVar, false));
    }

    private static s<BitmapDrawable> c(s<Drawable> sVar) {
        if (sVar.get() instanceof BitmapDrawable) {
            return sVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + sVar.get());
    }

    private static s<Drawable> d(s<BitmapDrawable> sVar) {
        return sVar;
    }

    @NonNull
    public s<BitmapDrawable> a(@NonNull Context context, @NonNull s<BitmapDrawable> sVar, int i10, int i11) {
        return c(this.f19349c.a(context, d(sVar), i10, i11));
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f19349c.b(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f19349c.equals(((d) obj).f19349c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19349c.hashCode();
    }
}
