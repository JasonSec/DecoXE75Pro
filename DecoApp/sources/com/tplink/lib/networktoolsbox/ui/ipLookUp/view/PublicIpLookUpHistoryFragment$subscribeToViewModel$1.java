package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import com.tplink.lib.networktoolsbox.ui.ipLookUp.PublicIpLookupListAdapter;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import gm.l;
import ic.n0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpHistoryFragment$subscribeToViewModel$1 extends Lambda implements l<ArrayList<PublicIpLookupResult>, d1> {
    final /* synthetic */ PublicIpLookUpHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryFragment$subscribeToViewModel$1(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment) {
        super(1);
        this.this$0 = publicIpLookUpHistoryFragment;
    }

    public final void a(ArrayList<PublicIpLookupResult> arrayList) {
        PublicIpLookupListAdapter u32 = this.this$0.z3();
        f0.o(arrayList, "it");
        u32.k(arrayList);
        n0 v32 = this.this$0.V1;
        n0 n0Var = null;
        if (v32 == null) {
            f0.S("mBinding");
            v32 = null;
        }
        v32.f66583b.setVisibility(arrayList.isEmpty() ? 0 : 8);
        n0 v33 = this.this$0.V1;
        if (v33 == null) {
            f0.S("mBinding");
        } else {
            n0Var = v33;
        }
        n0Var.f66587f.setEndOptionVisible(!arrayList.isEmpty());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
