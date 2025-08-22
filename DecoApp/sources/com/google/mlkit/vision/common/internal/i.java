package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class i implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ i f26709a = new i();

    private /* synthetic */ i() {
    }

    public final void onFailure(Exception exc) {
        MobileVisionBase.f26683f.e("MobileVisionBase", "Error preloading model resource", exc);
    }
}
