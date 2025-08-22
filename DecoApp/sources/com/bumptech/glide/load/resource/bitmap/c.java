package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.resource.drawable.h;
import com.bumptech.glide.util.n;

public class c extends h<BitmapDrawable> implements o {

    /* renamed from: b  reason: collision with root package name */
    private final e f19347b;

    public c(BitmapDrawable bitmapDrawable, e eVar) {
        super(bitmapDrawable);
        this.f19347b = eVar;
    }

    public int a() {
        return n.h(((BitmapDrawable) this.f19439a).getBitmap());
    }

    public void b() {
        ((BitmapDrawable) this.f19439a).getBitmap().prepareToDraw();
    }

    public void c() {
        this.f19347b.d(((BitmapDrawable) this.f19439a).getBitmap());
    }

    @NonNull
    public Class<BitmapDrawable> d() {
        return BitmapDrawable.class;
    }
}
