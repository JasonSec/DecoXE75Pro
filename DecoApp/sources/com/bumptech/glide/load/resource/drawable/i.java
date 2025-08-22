package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.m;
import com.bumptech.glide.request.transition.c;
import com.bumptech.glide.request.transition.g;

public final class i extends m<i, Drawable> {
    @NonNull
    public static i n(@NonNull g<Drawable> gVar) {
        return (i) new i().g(gVar);
    }

    @NonNull
    public static i o() {
        return new i().i();
    }

    @NonNull
    public static i p(int i10) {
        return new i().j(i10);
    }

    @NonNull
    public static i q(@NonNull c.a aVar) {
        return new i().k(aVar);
    }

    @NonNull
    public static i r(@NonNull c cVar) {
        return new i().l(cVar);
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
        return l(aVar.a());
    }

    @NonNull
    public i l(@NonNull c cVar) {
        return (i) g(cVar);
    }
}
