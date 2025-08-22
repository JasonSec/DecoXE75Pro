package com.tplink.apps.feature.nat.ipmacbinding.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddClientBindingItemsSheet$subscribeToViewModel$2 extends FunctionReferenceImpl implements l<Boolean, d1> {
    AddClientBindingItemsSheet$subscribeToViewModel$2(Object obj) {
        super(1, obj, AddClientBindingItemsSheet.class, "handleModifyIPMacBindingItemEvent", "handleModifyIPMacBindingItemEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((AddClientBindingItemsSheet) this.receiver).N3(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
