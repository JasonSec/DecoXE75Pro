package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.lib.networktoolsbox.ui.macLookup.MacLookupHistoryListAdapter;
import gm.l;
import ic.g0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class MacLookupHistoryFragment$subscribeToViewModel$1 extends Lambda implements l<ArrayList<MacVendorBean>, d1> {
    final /* synthetic */ MacLookupHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryFragment$subscribeToViewModel$1(MacLookupHistoryFragment macLookupHistoryFragment) {
        super(1);
        this.this$0 = macLookupHistoryFragment;
    }

    public final void a(ArrayList<MacVendorBean> arrayList) {
        MacLookupHistoryListAdapter y32 = this.this$0.y3();
        f0.o(arrayList, "it");
        y32.k(arrayList);
        g0 u32 = this.this$0.V1;
        g0 g0Var = null;
        if (u32 == null) {
            f0.S("mBinding");
            u32 = null;
        }
        u32.f66407b.setVisibility(arrayList.isEmpty() ? 0 : 8);
        g0 u33 = this.this$0.V1;
        if (u33 == null) {
            f0.S("mBinding");
        } else {
            g0Var = u33;
        }
        g0Var.f66411f.setEndOptionVisible(!arrayList.isEmpty());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
