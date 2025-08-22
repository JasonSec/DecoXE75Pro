package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.a;
import java.io.IOException;
import java.io.InputStream;

@RequiresApi(api = 28)
public final class c0 implements g<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final f f19348a = new f();

    /* renamed from: c */
    public s<Bitmap> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull f fVar) throws IOException {
        return this.f19348a.b(ImageDecoder.createSource(a.b(inputStream)), i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull InputStream inputStream, @NonNull f fVar) throws IOException {
        return true;
    }
}
