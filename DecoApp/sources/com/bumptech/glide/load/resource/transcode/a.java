package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import g2.b;
import java.io.ByteArrayOutputStream;

public class a implements e<Bitmap, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap.CompressFormat f19521a;

    /* renamed from: b  reason: collision with root package name */
    private final int f19522b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i10) {
        this.f19521a = compressFormat;
        this.f19522b = i10;
    }

    @Nullable
    public s<byte[]> a(@NonNull s<Bitmap> sVar, @NonNull f fVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sVar.get().compress(this.f19521a, this.f19522b, byteArrayOutputStream);
        sVar.c();
        return new b(byteArrayOutputStream.toByteArray());
    }
}
