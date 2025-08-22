package com.tplink.apps.feature.voip.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VoIPMultiWanProfileActivity$subscribeToViewModel$5 extends FunctionReferenceImpl implements l<Boolean, d1> {
    VoIPMultiWanProfileActivity$subscribeToViewModel$5(Object obj) {
        super(1, obj, VoIPMultiWanProfileActivity.class, "handleRemoveProfileEvent", "handleRemoveProfileEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((VoIPMultiWanProfileActivity) this.receiver).Z2(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
