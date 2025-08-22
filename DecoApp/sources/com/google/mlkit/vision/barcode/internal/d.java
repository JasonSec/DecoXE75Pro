package com.google.mlkit.vision.barcode.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.e;

public final /* synthetic */ class d implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ d f26632a = new d();

    private /* synthetic */ d() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new e((f) componentContainer.get(f.class), (e) componentContainer.get(e.class));
    }
}
