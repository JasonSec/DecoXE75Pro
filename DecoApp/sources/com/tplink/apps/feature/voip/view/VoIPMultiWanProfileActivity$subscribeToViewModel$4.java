package com.tplink.apps.feature.voip.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VoIPMultiWanProfileActivity$subscribeToViewModel$4 extends FunctionReferenceImpl implements l<Boolean, d1> {
    VoIPMultiWanProfileActivity$subscribeToViewModel$4(Object obj) {
        super(1, obj, VoIPMultiWanProfileActivity.class, "handleMultiWanInfoErrorSetEvent", "handleMultiWanInfoErrorSetEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((VoIPMultiWanProfileActivity) this.receiver).Y2(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
