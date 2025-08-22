package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.m;
import com.bumptech.glide.request.transition.b;
import com.bumptech.glide.request.transition.c;
import com.bumptech.glide.request.transition.g;

public final class i extends m<i, Bitmap> {
    @NonNull
    public static i o(@NonNull g<Bitmap> gVar) {
        return (i) new i().g(gVar);
    }

    @NonNull
    public static i p() {
        return new i().i();
    }

    @NonNull
    public static i q(int i10) {
        return new i().j(i10);
    }

    @NonNull
    public static i r(@NonNull c.a aVar) {
        return new i().k(aVar);
    }

    @NonNull
    public static i s(@NonNull c cVar) {
        return new i().l(cVar);
    }

    @NonNull
    public static i t(@NonNull g<Drawable> gVar) {
        return new i().n(gVar);
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public i i() {
        return k(new c.a());
    }

    @NonNull
    public i j(int i10) {
        return k(new c.a(i10));
    }

    @NonNull
    public i k(@NonNull c.a aVar) {
        return n(aVar.a());
    }

    @NonNull
    public i l(@NonNull c cVar) {
        return n(cVar);
    }

    @NonNull
    public i n(@NonNull g<Drawable> gVar) {
        return (i) g(new b(gVar));
    }
}
