package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.PublicIpLookupListAdapter;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter;", "b", "()Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpHistoryFragment$adapter$2 extends Lambda implements a<PublicIpLookupListAdapter> {
    final /* synthetic */ PublicIpLookUpHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryFragment$adapter$2(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment) {
        super(0);
        this.this$0 = publicIpLookUpHistoryFragment;
    }

    /* access modifiers changed from: private */
    public static final void c(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment, View view, float f10, float f11, PublicIpLookupResult publicIpLookupResult) {
        f0.p(publicIpLookUpHistoryFragment, "this$0");
        f0.p(view, "view");
        f0.p(publicIpLookupResult, "item");
        publicIpLookUpHistoryFragment.D3(view, f10, f11, new PublicIpLookUpHistoryFragment$adapter$2$1$1(publicIpLookUpHistoryFragment, publicIpLookupResult));
    }

    @NotNull
    /* renamed from: b */
    public final PublicIpLookupListAdapter invoke() {
        return new PublicIpLookupListAdapter(new k(this.this$0));
    }
}
