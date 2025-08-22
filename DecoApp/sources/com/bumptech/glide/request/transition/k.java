package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.transition.f;

public class k<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    private final a f19800a;

    interface a {
        Animation a(Context context);
    }

    k(a aVar) {
        this.f19800a = aVar;
    }

    public boolean a(R r10, f.a aVar) {
        View view = aVar.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.f19800a.a(view.getContext()));
        return false;
    }
}
