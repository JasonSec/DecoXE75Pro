package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import com.tplink.lib.networktoolsbox.ui.speedTest.SpeedTestHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.l;
import ic.o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestHistoryFragment$subscribeToViewModel$1 extends Lambda implements l<ArrayList<SpeedTestHistoryItem>, d1> {
    final /* synthetic */ SpeedTestHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryFragment$subscribeToViewModel$1(SpeedTestHistoryFragment speedTestHistoryFragment) {
        super(1);
        this.this$0 = speedTestHistoryFragment;
    }

    public final void a(ArrayList<SpeedTestHistoryItem> arrayList) {
        SpeedTestHistoryListAdapter J2 = this.this$0.X;
        o0 o0Var = null;
        if (J2 == null) {
            f0.S("adapter");
            J2 = null;
        }
        f0.o(arrayList, "it");
        J2.n(arrayList);
        o0 K2 = this.this$0.Y;
        if (K2 == null) {
            f0.S("mBinding");
            K2 = null;
        }
        K2.f66623f.setEndOptionEnable(!arrayList.isEmpty());
        o0 K22 = this.this$0.Y;
        if (K22 == null) {
            f0.S("mBinding");
        } else {
            o0Var = K22;
        }
        o0Var.f66620c.setVisibility(arrayList.isEmpty() ? 0 : 8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
