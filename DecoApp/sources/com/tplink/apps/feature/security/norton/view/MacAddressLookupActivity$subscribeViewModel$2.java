package com.tplink.apps.feature.security.norton.view;

import com.tplink.apps.data.security.norton.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/c;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/security/norton/model/c;)V"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupActivity$subscribeViewModel$2 extends Lambda implements l<c, d1> {
    final /* synthetic */ MacAddressLookupActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacAddressLookupActivity$subscribeViewModel$2(MacAddressLookupActivity macAddressLookupActivity) {
        super(1);
        this.this$0 = macAddressLookupActivity;
    }

    public final void a(c cVar) {
        if (cVar != null) {
            MacAddressLookupActivity.w2(this.this$0).f51605b.setInProgress(false);
            this.this$0.Z2(cVar);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
