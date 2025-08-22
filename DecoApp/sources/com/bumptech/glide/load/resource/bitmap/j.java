package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.IOException;
import java.nio.ByteBuffer;

public class j implements g<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final u f19374a;

    public j(u uVar) {
        this.f19374a = uVar;
    }

    /* renamed from: c */
    public s<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull f fVar) throws IOException {
        return this.f19374a.h(byteBuffer, i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f fVar) {
        return this.f19374a.t(byteBuffer);
    }
}
