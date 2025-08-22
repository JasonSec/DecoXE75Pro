package com.google.mlkit.vision.common.internal;

import com.google.android.odml.image.MlImage;
import java.util.concurrent.Callable;

public final /* synthetic */ class j implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MobileVisionBase f26710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MlImage f26711b;

    public /* synthetic */ j(MobileVisionBase mobileVisionBase, MlImage mlImage) {
        this.f26710a = mobileVisionBase;
        this.f26711b = mlImage;
    }

    public final Object call() {
        return this.f26710a.m(this.f26711b);
    }
}
