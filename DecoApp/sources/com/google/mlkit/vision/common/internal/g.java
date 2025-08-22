package com.google.mlkit.vision.common.internal;

import com.google.mlkit.vision.common.InputImage;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MobileVisionBase f26706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InputImage f26707b;

    public /* synthetic */ g(MobileVisionBase mobileVisionBase, InputImage inputImage) {
        this.f26706a = mobileVisionBase;
        this.f26707b = inputImage;
    }

    public final Object call() {
        return this.f26706a.l(this.f26707b);
    }
}
