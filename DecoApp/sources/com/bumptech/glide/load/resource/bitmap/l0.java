package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

@Deprecated
public class l0 extends VideoDecoder<ParcelFileDescriptor> {
    public l0(Context context) {
        this(c.e(context).h());
    }

    public l0(e eVar) {
        super(eVar, new VideoDecoder.g());
    }
}
