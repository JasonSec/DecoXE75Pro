package com.tplink.tpm5.component.smart.tss.repository;

import android.graphics.Bitmap;
import android.widget.ImageView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/d1;", "a", "(Landroid/graphics/Bitmap;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTssResourceRepository$loadTssImageResource$1 extends Lambda implements l<Bitmap, d1> {
    final /* synthetic */ ImageView $imageView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTssResourceRepository$loadTssImageResource$1(ImageView imageView) {
        super(1);
        this.$imageView = imageView;
    }

    public final void a(@NotNull Bitmap bitmap) {
        f0.p(bitmap, "bitmap");
        this.$imageView.setImageBitmap(bitmap);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Bitmap) obj);
        return d1.f92397a;
    }
}
