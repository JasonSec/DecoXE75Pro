package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.gif.c;
import com.bumptech.glide.util.m;

public abstract class h<T extends Drawable> implements s<T>, o {

    /* renamed from: a  reason: collision with root package name */
    protected final T f19439a;

    public h(T t10) {
        this.f19439a = (Drawable) m.d(t10);
    }

    public void b() {
        Bitmap h10;
        T t10 = this.f19439a;
        if (t10 instanceof BitmapDrawable) {
            h10 = ((BitmapDrawable) t10).getBitmap();
        } else if (t10 instanceof c) {
            h10 = ((c) t10).h();
        } else {
            return;
        }
        h10.prepareToDraw();
    }

    @NonNull
    /* renamed from: e */
    public final T get() {
        Drawable.ConstantState constantState = this.f19439a.getConstantState();
        return constantState == null ? this.f19439a : constantState.newDrawable();
    }
}
