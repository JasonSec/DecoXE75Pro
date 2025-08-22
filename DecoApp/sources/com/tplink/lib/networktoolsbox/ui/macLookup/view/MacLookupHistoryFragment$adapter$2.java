package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import android.view.View;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.lib.networktoolsbox.ui.macLookup.MacLookupHistoryListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter;", "b", "()Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter;"}, k = 3, mv = {1, 7, 1})
final class MacLookupHistoryFragment$adapter$2 extends Lambda implements a<MacLookupHistoryListAdapter> {
    final /* synthetic */ MacLookupHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryFragment$adapter$2(MacLookupHistoryFragment macLookupHistoryFragment) {
        super(0);
        this.this$0 = macLookupHistoryFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(MacLookupHistoryFragment macLookupHistoryFragment, View view, float f10, float f11, MacVendorBean macVendorBean) {
        f0.p(macLookupHistoryFragment, "this$0");
        f0.p(view, "view");
        f0.p(macVendorBean, "item");
        macLookupHistoryFragment.C3(view, f10, f11, new MacLookupHistoryFragment$adapter$2$1$1(macLookupHistoryFragment, macVendorBean));
    }

    @NotNull
    /* renamed from: b */
    public final MacLookupHistoryListAdapter invoke() {
        return new MacLookupHistoryListAdapter(new g(this.this$0));
    }
}
