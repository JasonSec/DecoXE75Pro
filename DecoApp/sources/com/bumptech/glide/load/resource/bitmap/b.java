package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.h;
import java.io.File;

public class b implements h<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final e f19330a;

    /* renamed from: b  reason: collision with root package name */
    private final h<Bitmap> f19331b;

    public b(e eVar, h<Bitmap> hVar) {
        this.f19330a = eVar;
        this.f19331b = hVar;
    }

    @NonNull
    public EncodeStrategy b(@NonNull f fVar) {
        return this.f19331b.b(fVar);
    }

    /* renamed from: c */
    public boolean a(@NonNull s<BitmapDrawable> sVar, @NonNull File file, @NonNull f fVar) {
        return this.f19331b.a(new g(sVar.get().getBitmap(), this.f19330a), file, fVar);
    }
}
