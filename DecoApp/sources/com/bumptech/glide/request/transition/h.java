package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.k;

public class h<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final k.a f19793a;

    /* renamed from: b  reason: collision with root package name */
    private f<R> f19794b;

    private static class a implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final Animation f19795a;

        a(Animation animation) {
            this.f19795a = animation;
        }

        public Animation a(Context context) {
            return this.f19795a;
        }
    }

    private static class b implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final int f19796a;

        b(int i10) {
            this.f19796a = i10;
        }

        public Animation a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f19796a);
        }
    }

    public h(int i10) {
        this((k.a) new b(i10));
    }

    public h(Animation animation) {
        this((k.a) new a(animation));
    }

    h(k.a aVar) {
        this.f19793a = aVar;
    }

    public f<R> a(DataSource dataSource, boolean z10) {
        if (dataSource == DataSource.MEMORY_CACHE || !z10) {
            return e.b();
        }
        if (this.f19794b == null) {
            this.f19794b = new k(this.f19793a);
        }
        return this.f19794b;
    }
}
