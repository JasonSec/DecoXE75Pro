package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.gif.c;
import com.bumptech.glide.util.a;
import g2.b;

public class d implements e<c, byte[]> {
    @Nullable
    public s<byte[]> a(@NonNull s<c> sVar, @NonNull f fVar) {
        return new b(a.e(sVar.get().f()));
    }
}
