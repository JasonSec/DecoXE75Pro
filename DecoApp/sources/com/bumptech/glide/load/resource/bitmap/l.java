package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi(api = 28)
public final class l implements g<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final f f19389a = new f();

    /* renamed from: c */
    public s<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull f fVar) throws IOException {
        return this.f19389a.b(ImageDecoder.createSource(byteBuffer), i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f fVar) throws IOException {
        return true;
    }
}
