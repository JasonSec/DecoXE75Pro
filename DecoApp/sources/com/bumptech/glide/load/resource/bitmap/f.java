package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.j;
import java.io.IOException;

@RequiresApi(api = 28)
public final class f implements g<ImageDecoder.Source, Bitmap> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f19358b = "BitmapImageDecoder";

    /* renamed from: a  reason: collision with root package name */
    private final e f19359a = new com.bumptech.glide.load.engine.bitmap_recycle.f();

    /* renamed from: c */
    public s<Bitmap> b(@NonNull ImageDecoder.Source source, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
        Bitmap a10 = ImageDecoder.decodeBitmap(source, new j(i10, i11, fVar));
        if (Log.isLoggable(f19358b, 2)) {
            Log.v(f19358b, "Decoded [" + a10.getWidth() + "x" + a10.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new g(a10, this.f19359a);
    }

    /* renamed from: d */
    public boolean a(@NonNull ImageDecoder.Source source, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
        return true;
    }
}
