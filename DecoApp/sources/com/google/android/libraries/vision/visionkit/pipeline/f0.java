package com.google.android.libraries.vision.visionkit.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcr;

public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f16118a;

    /* renamed from: b  reason: collision with root package name */
    private long f16119b;

    /* renamed from: c  reason: collision with root package name */
    private zbcr f16120c;

    /* renamed from: d  reason: collision with root package name */
    private int f16121d;

    /* renamed from: e  reason: collision with root package name */
    private int f16122e;

    public final f0 a(byte[] bArr) {
        this.f16118a = bArr;
        return this;
    }

    public final f0 b(zbcr zbcr) {
        this.f16120c = zbcr;
        return this;
    }

    public final f0 c(long j10) {
        this.f16119b = j10;
        return this;
    }

    public final g0 d() {
        return new g0(this.f16118a, this.f16119b, this.f16120c, this.f16121d, this.f16122e);
    }

    public final f0 e(int i10) {
        this.f16121d = 2;
        return this;
    }

    public final f0 f(int i10) {
        this.f16122e = i10;
        return this;
    }
}
