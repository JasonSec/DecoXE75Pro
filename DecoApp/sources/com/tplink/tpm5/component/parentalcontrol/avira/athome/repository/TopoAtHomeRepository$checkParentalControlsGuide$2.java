package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TopoAtHomeRepository$checkParentalControlsGuide$2 extends FunctionReferenceImpl implements l<Pair<? extends Boolean, ? extends Long>, d1> {
    TopoAtHomeRepository$checkParentalControlsGuide$2(Object obj) {
        super(1, obj, SingleLiveEvent2.class, "postValue", "postValue(Ljava/lang/Object;)V", 0);
    }

    public final void i(Pair<Boolean, Long> pair) {
        ((SingleLiveEvent2) this.receiver).n(pair);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Pair) obj);
        return d1.f92397a;
    }
}
