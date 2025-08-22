package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;)V"}, k = 3, mv = {1, 7, 1})
final class IPTVMultiWanProfileActivity$subscribeViewModel$1 extends Lambda implements l<InternetMultiWanProfile, d1> {
    final /* synthetic */ IPTVMultiWanProfileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IPTVMultiWanProfileActivity$subscribeViewModel$1(IPTVMultiWanProfileActivity iPTVMultiWanProfileActivity) {
        super(1);
        this.this$0 = iPTVMultiWanProfileActivity;
    }

    public final void a(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.this$0.W = internetMultiWanProfile;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((InternetMultiWanProfile) obj);
        return d1.f92397a;
    }
}
