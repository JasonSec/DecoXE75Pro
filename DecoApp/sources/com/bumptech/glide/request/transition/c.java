package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

public class c implements g<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f19783a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f19784b;

    /* renamed from: c  reason: collision with root package name */
    private d f19785c;

    public static class a {

        /* renamed from: c  reason: collision with root package name */
        private static final int f19786c = 300;

        /* renamed from: a  reason: collision with root package name */
        private final int f19787a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f19788b;

        public a() {
            this(300);
        }

        public a(int i10) {
            this.f19787a = i10;
        }

        public c a() {
            return new c(this.f19787a, this.f19788b);
        }

        public a b(boolean z10) {
            this.f19788b = z10;
            return this;
        }
    }

    protected c(int i10, boolean z10) {
        this.f19783a = i10;
        this.f19784b = z10;
    }

    private f<Drawable> b() {
        if (this.f19785c == null) {
            this.f19785c = new d(this.f19783a, this.f19784b);
        }
        return this.f19785c;
    }

    public f<Drawable> a(DataSource dataSource, boolean z10) {
        return dataSource == DataSource.MEMORY_CACHE ? e.b() : b();
    }
}
