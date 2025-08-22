package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneSettingFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosSceneSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneSettingFragment$subscribeViewModel$2(DpiQosSceneSettingFragment dpiQosSceneSettingFragment) {
        super(1);
        this.this$0 = dpiQosSceneSettingFragment;
    }

    public final void a(@Nullable Boolean bool) {
        SingleLiveEvent<Boolean> c02;
        Boolean bool2 = Boolean.TRUE;
        if (f0.g(bool, bool2)) {
            this.this$0.P1().c0().n(Boolean.FALSE);
            c02 = this.this$0.P1().a0();
        } else {
            Boolean bool3 = Boolean.FALSE;
            if (f0.g(bool, bool3)) {
                this.this$0.P1().c0().n(bool2);
                this.this$0.P1().a0().n(bool3);
                this.this$0.x1();
                return;
            }
            c02 = this.this$0.P1().c0();
            bool2 = null;
        }
        c02.n(bool2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
