package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.transition.f;

public interface p<R> extends m {

    /* renamed from: g0  reason: collision with root package name */
    public static final int f19763g0 = Integer.MIN_VALUE;

    void a(@NonNull o oVar);

    void h(@Nullable Drawable drawable);

    @Nullable
    e i();

    void j(@Nullable Drawable drawable);

    void k(@NonNull R r10, @Nullable f<? super R> fVar);

    void m(@Nullable e eVar);

    void n(@Nullable Drawable drawable);

    void q(@NonNull o oVar);
}
