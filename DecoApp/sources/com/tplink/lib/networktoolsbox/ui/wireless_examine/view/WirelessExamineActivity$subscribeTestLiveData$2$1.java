package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class WirelessExamineActivity$subscribeTestLiveData$2$1 extends FunctionReferenceImpl implements l<Object, d1> {
    WirelessExamineActivity$subscribeTestLiveData$2$1(Object obj) {
        super(1, obj, a.class, "handleTestLiveData", "handleTestLiveData(Ljava/lang/Object;)V", 0);
    }

    public final void i(@NotNull Object obj) {
        f0.p(obj, "p0");
        ((a) this.receiver).f(obj);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i(obj);
        return d1.f92397a;
    }
}
