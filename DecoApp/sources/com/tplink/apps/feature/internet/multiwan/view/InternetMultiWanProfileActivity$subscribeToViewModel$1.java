package com.tplink.apps.feature.internet.multiwan.view;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import p7.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/e;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/internet/wan/model/e;)V"}, k = 3, mv = {1, 7, 1})
final class InternetMultiWanProfileActivity$subscribeToViewModel$1 extends Lambda implements l<e, d1> {
    final /* synthetic */ InternetMultiWanProfileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetMultiWanProfileActivity$subscribeToViewModel$1(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
        super(1);
        this.this$0 = internetMultiWanProfileActivity;
    }

    public final void a(e eVar) {
        InternetMultiWanProfile n10 = eVar.n();
        if (n10 != null) {
            InternetMultiWanProfileActivity internetMultiWanProfileActivity = this.this$0;
            c y22 = internetMultiWanProfileActivity.K2();
            ProfileInfo profileInfo = n10.getProfileInfo();
            String str = null;
            y22.q(profileInfo != null ? profileInfo.getProfileId() : null);
            c w22 = internetMultiWanProfileActivity.I2();
            ProfileInfo profileInfo2 = n10.getProfileInfo();
            if (profileInfo2 != null) {
                str = profileInfo2.getProfileId();
            }
            w22.q(str);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((e) obj);
        return d1.f92397a;
    }
}
