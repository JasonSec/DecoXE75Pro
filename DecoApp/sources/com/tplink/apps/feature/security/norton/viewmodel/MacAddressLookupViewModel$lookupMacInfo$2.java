package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import com.tplink.apps.feature.security.norton.c;
import gm.l;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupViewModel$lookupMacInfo$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $mac;
    final /* synthetic */ MacAddressLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacAddressLookupViewModel$lookupMacInfo$2(MacAddressLookupViewModel macAddressLookupViewModel, Context context, String str) {
        super(1);
        this.this$0 = macAddressLookupViewModel;
        this.$context = context;
        this.$mac = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        if (th2 instanceof UnknownHostException) {
            this.this$0.r().n(this.$context.getString(c.g.mp_hs_security_norton_not_connect_to_internet));
            return;
        }
        this.this$0.getMacVendorData().n(new com.tplink.apps.data.security.norton.model.c(this.$mac, "--", "--"));
    }
}
