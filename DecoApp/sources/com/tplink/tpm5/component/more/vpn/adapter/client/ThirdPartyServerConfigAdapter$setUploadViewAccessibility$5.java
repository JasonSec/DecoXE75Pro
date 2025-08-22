package com.tplink.tpm5.component.more.vpn.adapter.client;

import com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter;
import gk.vh;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyServerConfigAdapter$setUploadViewAccessibility$5 extends Lambda implements a<d1> {
    final /* synthetic */ vh $binding;
    final /* synthetic */ ThirdPartyServerConfigAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyServerConfigAdapter$setUploadViewAccessibility$5(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, vh vhVar) {
        super(0);
        this.this$0 = thirdPartyServerConfigAdapter;
        this.$binding = vhVar;
    }

    public final void invoke() {
        this.this$0.f69315s = "";
        ThirdPartyServerConfigAdapter.f r10 = this.this$0.f69310n;
        if (r10 != null) {
            r10.a(this.this$0.j0());
        }
        this.$binding.f85970b.setVisibility(8);
    }
}
