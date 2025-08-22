package com.tplink.apps.feature.security.norton.view;

import com.tplink.apps.feature.security.norton.adapter.u;
import com.tplink.apps.feature.security.norton.bean.PortItemViewType;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import p8.e;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lp8/e;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerScanFragment$subscribeViewModel$8 extends Lambda implements l<ArrayList<e>, d1> {
    final /* synthetic */ PortCheckerScanFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerScanFragment$subscribeViewModel$8(PortCheckerScanFragment portCheckerScanFragment) {
        super(1);
        this.this$0 = portCheckerScanFragment;
    }

    public final void a(ArrayList<e> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            PortCheckerScanFragment.C1(this.this$0).f51728i.setVisibility(8);
            PortCheckerScanFragment.C1(this.this$0).f51723d.setVisibility(0);
            PortCheckerScanFragment.C1(this.this$0).f51724e.setText("0");
            return;
        }
        PortCheckerScanFragment.C1(this.this$0).f51728i.setVisibility(0);
        PortCheckerScanFragment.C1(this.this$0).f51723d.setVisibility(8);
        u B1 = this.this$0.f39820k;
        int itemCount = B1 != null ? B1.getItemCount() : 0;
        u B12 = this.this$0.f39820k;
        if (B12 != null) {
            f0.o(arrayList, "it");
            B12.e(arrayList);
        }
        f0.o(arrayList, "it");
        if ((!arrayList.isEmpty()) && arrayList.size() > itemCount) {
            PortCheckerScanFragment.C1(this.this$0).f51729j.scrollToPosition(arrayList.size() - 1);
        }
        if (arrayList.get(0).h() == PortItemViewType.FOOTER) {
            PortCheckerScanFragment.C1(this.this$0).f51724e.setText(String.valueOf(arrayList.size() - 1));
        } else {
            PortCheckerScanFragment.C1(this.this$0).f51724e.setText(String.valueOf(arrayList.size()));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
