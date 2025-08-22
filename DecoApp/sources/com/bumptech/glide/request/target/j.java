package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.f;

public abstract class j<Z> extends r<ImageView, Z> implements f.a {
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Animatable f19751j;

    public j(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public j(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }

    private void t(@Nullable Z z10) {
        if (z10 instanceof Animatable) {
            Animatable animatable = (Animatable) z10;
            this.f19751j = animatable;
            animatable.start();
            return;
        }
        this.f19751j = null;
    }

    private void v(@Nullable Z z10) {
        u(z10);
        t(z10);
    }

    public void b(Drawable drawable) {
        ((ImageView) this.f19767b).setImageDrawable(drawable);
    }

    @Nullable
    public Drawable c() {
        return ((ImageView) this.f19767b).getDrawable();
    }

    public void h(@Nullable Drawable drawable) {
        super.h(drawable);
        v((Object) null);
        b(drawable);
    }

    public void j(@Nullable Drawable drawable) {
        super.j(drawable);
        Animatable animatable = this.f19751j;
        if (animatable != null) {
            animatable.stop();
        }
        v((Object) null);
        b(drawable);
    }

    public void k(@NonNull Z z10, @Nullable f<? super Z> fVar) {
        if (fVar == null || !fVar.a(z10, this)) {
            v(z10);
        } else {
            t(z10);
        }
    }

    public void n(@Nullable Drawable drawable) {
        super.n(drawable);
        v((Object) null);
        b(drawable);
    }

    public void onStart() {
        Animatable animatable = this.f19751j;
        if (animatable != null) {
            animatable.start();
        }
    }

    public void onStop() {
        Animatable animatable = this.f19751j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void u(@Nullable Z z10);
}
