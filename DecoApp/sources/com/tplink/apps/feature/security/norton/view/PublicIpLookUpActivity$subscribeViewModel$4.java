package com.tplink.apps.feature.security.norton.view;

import android.content.DialogInterface;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import x2.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpActivity$subscribeViewModel$4 extends Lambda implements l<String, d1> {
    final /* synthetic */ PublicIpLookUpActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpActivity$subscribeViewModel$4(PublicIpLookUpActivity publicIpLookUpActivity) {
        super(1);
        this.this$0 = publicIpLookUpActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return d1.f92397a;
    }

    public final void invoke(String str) {
        PublicIpLookUpActivity.z2(this.this$0).f51643b.setInProgress(false);
        if (!str.equals(this.this$0.getString(c.g.mp_hs_security_norton_not_connect_to_internet))) {
            new b(this.this$0).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).d(false).O();
        } else {
            com.tplink.design.dialog.b.f46261a.u(this.this$0, (Integer) null, str);
        }
    }
}
