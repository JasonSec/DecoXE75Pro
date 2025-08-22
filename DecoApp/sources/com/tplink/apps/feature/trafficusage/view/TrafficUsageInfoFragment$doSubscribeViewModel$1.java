package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.helper.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$doSubscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$doSubscribeViewModel$1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(1);
        this.this$0 = trafficUsageInfoFragment;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            Long E = this.this$0.B2().E();
            if (E != null) {
                TrafficUsageInfoFragment trafficUsageInfoFragment = this.this$0;
                trafficUsageInfoFragment.B.setTimeInMillis(E.longValue());
                trafficUsageInfoFragment.B.set(11, 12);
            }
            TrafficUsageInfoFragment trafficUsageInfoFragment2 = this.this$0;
            String R1 = trafficUsageInfoFragment2.f43278q;
            String str = null;
            if (R1 == null) {
                f0.S("displayMode");
                R1 = null;
            }
            String R12 = this.this$0.f43278q;
            if (R12 == null) {
                f0.S("displayMode");
                R12 = null;
            }
            long h10 = f0.g(R12, "week") ? a.f43219a.h(this.this$0.B.getTimeInMillis()) : this.this$0.B.getTimeInMillis();
            String R13 = this.this$0.f43278q;
            if (R13 == null) {
                f0.S("displayMode");
            } else {
                str = R13;
            }
            trafficUsageInfoFragment2.C = new TrafficUsageParams(R1, h10, Long.valueOf(f0.g(str, "week") ? a.f43219a.f(this.this$0.B.getTimeInMillis()) : this.this$0.B.getTimeInMillis()));
            this.this$0.o3();
            this.this$0.D2();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
