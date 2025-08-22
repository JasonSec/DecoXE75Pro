package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.m;
import java.io.IOException;

public class a<DataType> implements g<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final g<DataType, Bitmap> f19310a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f19311b;

    public a(Context context, g<DataType, Bitmap> gVar) {
        this(context.getResources(), gVar);
    }

    @Deprecated
    public a(Resources resources, e eVar, g<DataType, Bitmap> gVar) {
        this(resources, gVar);
    }

    public a(@NonNull Resources resources, @NonNull g<DataType, Bitmap> gVar) {
        this.f19311b = (Resources) m.d(resources);
        this.f19310a = (g) m.d(gVar);
    }

    public boolean a(@NonNull DataType datatype, @NonNull f fVar) throws IOException {
        return this.f19310a.a(datatype, fVar);
    }

    public s<BitmapDrawable> b(@NonNull DataType datatype, int i10, int i11, @NonNull f fVar) throws IOException {
        return d0.f(this.f19311b, this.f19310a.b(datatype, i10, i11, fVar));
    }
}
