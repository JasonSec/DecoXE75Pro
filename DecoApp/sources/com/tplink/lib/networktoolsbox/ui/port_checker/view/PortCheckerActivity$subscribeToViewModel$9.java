package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerPortListAdapter;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerActivity$subscribeToViewModel$9 extends Lambda implements l<ArrayList<PortInfoItem>, d1> {
    final /* synthetic */ PortCheckerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerActivity$subscribeToViewModel$9(PortCheckerActivity portCheckerActivity) {
        super(1);
        this.this$0 = portCheckerActivity;
    }

    public final void a(ArrayList<PortInfoItem> arrayList) {
        PortCheckerPortListAdapter b32 = this.this$0.W;
        PortCheckerPortListAdapter portCheckerPortListAdapter = null;
        if (b32 == null) {
            f0.S("portListAdapter");
            b32 = null;
        }
        int itemCount = b32.getItemCount();
        PortCheckerPortListAdapter b33 = this.this$0.W;
        if (b33 == null) {
            f0.S("portListAdapter");
        } else {
            portCheckerPortListAdapter = b33;
        }
        f0.o(arrayList, "it");
        portCheckerPortListAdapter.e(arrayList);
        if ((!arrayList.isEmpty()) && arrayList.size() > itemCount) {
            PortCheckerActivity.c3(this.this$0).f66574h.scrollToPosition(arrayList.size() - 1);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
