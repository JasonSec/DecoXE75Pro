package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.f;

public abstract class a<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final g<Drawable> f19780a;

    /* renamed from: com.bumptech.glide.request.transition.a$a  reason: collision with other inner class name */
    private final class C0225a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        private final f<Drawable> f19781a;

        C0225a(f<Drawable> fVar) {
            this.f19781a = fVar;
        }

        public boolean a(R r10, f.a aVar) {
            return this.f19781a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.b(r10)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f19780a = gVar;
    }

    public f<R> a(DataSource dataSource, boolean z10) {
        return new C0225a(this.f19780a.a(dataSource, z10));
    }

    /* access modifiers changed from: protected */
    public abstract Bitmap b(R r10);
}
