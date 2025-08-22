package com.tplink.apps.feature.trafficusage.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAdapter;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$doSubscribeViewModel$4 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$doSubscribeViewModel$4(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(1);
        this.this$0 = trafficUsageInfoFragment;
    }

    public final void a(Boolean bool) {
        ArrayList<TrafficUsageClientBean> clientTrafficUsageList;
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            TrafficUsageBean I = this.this$0.B2().I();
            if (!(I == null || (clientTrafficUsageList = I.getClientTrafficUsageList()) == null)) {
                TrafficUsageInfoFragment trafficUsageInfoFragment = this.this$0;
                if (!clientTrafficUsageList.isEmpty()) {
                    TrafficUsageInfoFragment.d2(trafficUsageInfoFragment).f52026o.setVisibility(8);
                    TrafficUsageInfoFragment.d2(trafficUsageInfoFragment).f52015d.setVisibility(0);
                } else if (!trafficUsageInfoFragment.f43287z) {
                    TrafficUsageInfoFragment.d2(trafficUsageInfoFragment).f52026o.setVisibility(0);
                    TrafficUsageInfoFragment.d2(trafficUsageInfoFragment).f52015d.setVisibility(8);
                }
                if (trafficUsageInfoFragment.f43285x) {
                    trafficUsageInfoFragment.A2().o(trafficUsageInfoFragment.x2(clientTrafficUsageList), trafficUsageInfoFragment.B2().I(), trafficUsageInfoFragment.f43280s);
                    trafficUsageInfoFragment.r3(trafficUsageInfoFragment.f43280s);
                } else {
                    TrafficUsageAdapter U1 = trafficUsageInfoFragment.z2();
                    TrafficUsageBean I2 = trafficUsageInfoFragment.B2().I();
                    U1.n(clientTrafficUsageList, Integer.valueOf(I2 != null ? I2.getMaxClientNum() : clientTrafficUsageList.size()));
                    TrafficUsageClientBean trafficUsageClientBean = null;
                    if (!trafficUsageInfoFragment.D) {
                        if (trafficUsageInfoFragment.f43279r != null) {
                            trafficUsageClientBean = trafficUsageInfoFragment.C2();
                        }
                        trafficUsageInfoFragment.q3(trafficUsageClientBean);
                        trafficUsageInfoFragment.D = true;
                    } else {
                        trafficUsageInfoFragment.q3((TrafficUsageClientBean) null);
                    }
                }
            }
            this.this$0.f43287z = true;
        } else if (TrafficUsageInfoFragment.d2(this.this$0).getRoot() != null) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = TrafficUsageInfoFragment.d2(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = this.this$0.getString(c.f.mp_gc_traffic_usage_load_data_fail);
            f0.o(string, "getString(R.string.mp_gc…fic_usage_load_data_fail)");
            companion.b(b10, string, AnonymousClass2.f43293a);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
