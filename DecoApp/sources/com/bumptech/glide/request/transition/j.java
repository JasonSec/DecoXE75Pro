package com.bumptech.glide.request.transition;

import android.view.View;
import com.bumptech.glide.request.transition.f;

public class j<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    private final a f19799a;

    public interface a {
        void a(View view);
    }

    public j(a aVar) {
        this.f19799a = aVar;
    }

    public boolean a(R r10, f.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.f19799a.a(aVar.getView());
        return false;
    }
}
