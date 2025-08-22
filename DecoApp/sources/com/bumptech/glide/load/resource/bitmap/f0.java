package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.drawable.k;

public class f0 implements g<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final k f19360a;

    /* renamed from: b  reason: collision with root package name */
    private final e f19361b;

    public f0(k kVar, e eVar) {
        this.f19360a = kVar;
        this.f19361b = eVar;
    }

    @Nullable
    /* renamed from: c */
    public s<Bitmap> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        s<Drawable> c10 = this.f19360a.b(uri, i10, i11, fVar);
        if (c10 == null) {
            return null;
        }
        return v.a(this.f19361b, c10.get(), i10, i11);
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri, @NonNull f fVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
