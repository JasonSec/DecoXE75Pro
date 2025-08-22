package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

public class g extends j<Drawable> {
    public g(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public g(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: w */
    public void u(@Nullable Drawable drawable) {
        ((ImageView) this.f19767b).setImageDrawable(drawable);
    }
}
