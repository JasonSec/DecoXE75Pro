package com.tplink.apps.feature.internet.wan.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class InternetProfileSettingFragment$subscribeViewModel$2 extends FunctionReferenceImpl implements l<Boolean, d1> {
    InternetProfileSettingFragment$subscribeViewModel$2(Object obj) {
        super(1, obj, InternetProfileSettingFragment.class, "handleProfileSaveEvent", "handleProfileSaveEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((InternetProfileSettingFragment) this.receiver).D1(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
