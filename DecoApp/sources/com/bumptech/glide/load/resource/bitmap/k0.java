package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.n;

public final class k0 implements g<Bitmap, Bitmap> {

    private static final class a implements s<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f19388a;

        a(@NonNull Bitmap bitmap) {
            this.f19388a = bitmap;
        }

        public int a() {
            return n.h(this.f19388a);
        }

        @NonNull
        /* renamed from: b */
        public Bitmap get() {
            return this.f19388a;
        }

        public void c() {
        }

        @NonNull
        public Class<Bitmap> d() {
            return Bitmap.class;
        }
    }

    /* renamed from: c */
    public s<Bitmap> b(@NonNull Bitmap bitmap, int i10, int i11, @NonNull f fVar) {
        return new a(bitmap);
    }

    /* renamed from: d */
    public boolean a(@NonNull Bitmap bitmap, @NonNull f fVar) {
        return true;
    }
}
