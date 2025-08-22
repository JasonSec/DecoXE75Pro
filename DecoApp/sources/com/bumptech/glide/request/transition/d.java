package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.f;

public class d implements f<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f19789a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f19790b;

    public d(int i10, boolean z10) {
        this.f19789a = i10;
        this.f19790b = z10;
    }

    /* renamed from: b */
    public boolean a(Drawable drawable, f.a aVar) {
        Drawable c10 = aVar.c();
        if (c10 == null) {
            c10 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{c10, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f19790b);
        transitionDrawable.startTransition(this.f19789a);
        aVar.b(transitionDrawable);
        return true;
    }
}
