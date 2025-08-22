package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

public class c extends j<Bitmap> {
    public c(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public c(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: w */
    public void u(Bitmap bitmap) {
        ((ImageView) this.f19767b).setImageBitmap(bitmap);
    }
}
