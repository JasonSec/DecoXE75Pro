package com.google.mlkit.vision.text.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.e;

public final /* synthetic */ class v implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ v f26790a = new v();

    private /* synthetic */ v() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new q((r) componentContainer.get(r.class), (e) componentContainer.get(e.class));
    }
}
