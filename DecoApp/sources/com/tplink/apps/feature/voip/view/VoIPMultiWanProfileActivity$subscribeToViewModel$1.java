package com.tplink.apps.feature.voip.view;

import com.tplink.apps.data.voip.model.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VoIPMultiWanProfileActivity$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<a, d1> {
    VoIPMultiWanProfileActivity$subscribeToViewModel$1(Object obj) {
        super(1, obj, VoIPMultiWanProfileActivity.class, "updateSelectedProfile", "updateSelectedProfile(Lcom/tplink/apps/data/voip/model/VoIPProfileBean;)V", 0);
    }

    public final void i(@Nullable a aVar) {
        ((VoIPMultiWanProfileActivity) this.receiver).r3(aVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((a) obj);
        return d1.f92397a;
    }
}
