package com.google.mlkit.vision.common;

import android.media.Image;

final class e {

    /* renamed from: a  reason: collision with root package name */
    private final Image f26682a;

    e(Image image) {
        this.f26682a = image;
    }

    /* access modifiers changed from: package-private */
    public final Image a() {
        return this.f26682a;
    }

    /* access modifiers changed from: package-private */
    public final Image.Plane[] b() {
        return this.f26682a.getPlanes();
    }
}
