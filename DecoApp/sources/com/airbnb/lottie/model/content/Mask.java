package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.animatable.h;

public class Mask {

    /* renamed from: a  reason: collision with root package name */
    private final MaskMode f16915a;

    /* renamed from: b  reason: collision with root package name */
    private final h f16916b;

    /* renamed from: c  reason: collision with root package name */
    private final d f16917c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f16918d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, h hVar, d dVar, boolean z10) {
        this.f16915a = maskMode;
        this.f16916b = hVar;
        this.f16917c = dVar;
        this.f16918d = z10;
    }

    public MaskMode a() {
        return this.f16915a;
    }

    public h b() {
        return this.f16916b;
    }

    public d c() {
        return this.f16917c;
    }

    public boolean d() {
        return this.f16918d;
    }
}
