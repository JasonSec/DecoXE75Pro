package com.tplink.apps.feature.nat.ipmacbinding.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddCustomBindingItemSheet$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<Boolean, d1> {
    AddCustomBindingItemSheet$subscribeToViewModel$1(Object obj) {
        super(1, obj, AddCustomBindingItemSheet.class, "handleModifyIPMacBindingItemEvent", "handleModifyIPMacBindingItemEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((AddCustomBindingItemSheet) this.receiver).F3(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
