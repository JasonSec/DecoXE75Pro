package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import androidx.collection.a;
import androidx.recyclerview.widget.RecyclerView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042&\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001 \u0002*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/collection/a;", "", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Landroidx/collection/a;)V"}, k = 3, mv = {1, 7, 1})
final class WifiInterferApTestFragment$subscribeToViewModel$6 extends Lambda implements l<a<Integer, Integer>, d1> {
    final /* synthetic */ WifiInterferApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferApTestFragment$subscribeToViewModel$6(WifiInterferApTestFragment wifiInterferApTestFragment) {
        super(1);
        this.this$0 = wifiInterferApTestFragment;
    }

    public final void a(a<Integer, Integer> aVar) {
        WifiInterferApTestFragment wifiInterferApTestFragment = this.this$0;
        wifiInterferApTestFragment.h1(wifiInterferApTestFragment.b1().getApDirtyLevelColumns());
        WifiInterferApTestFragment wifiInterferApTestFragment2 = this.this$0;
        RecyclerView recyclerView = WifiInterferApTestFragment.O0(wifiInterferApTestFragment2).D;
        f0.o(recyclerView, "mViewBinding.dirtyLevelRyl");
        f0.o(aVar, "it");
        wifiInterferApTestFragment2.k1(recyclerView, aVar, this.this$0.b1().getCurrentBand());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
