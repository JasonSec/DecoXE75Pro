package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

public final /* synthetic */ class h0 implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ h0 f26376a = new h0();

    private /* synthetic */ h0() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new o((Context) componentContainer.get(Context.class));
    }
}
