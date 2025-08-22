package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public class d extends q<Bitmap> {
    public d(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public d(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public Drawable w(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.f19767b).getResources(), bitmap);
    }
}
