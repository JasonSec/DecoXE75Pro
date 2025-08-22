package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import androidx.lifecycle.f0;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.cloud.define.CloudException;
import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookupViewModel$getIPLocation$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $ip;
    final /* synthetic */ PublicIpLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookupViewModel$getIPLocation$2(PublicIpLookupViewModel publicIpLookupViewModel, Context context, String str) {
        super(1);
        this.this$0 = publicIpLookupViewModel;
        this.$context = context;
        this.$ip = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        f0<String> f0Var;
        String str;
        if (!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -23103) {
            f0Var = this.this$0.F();
            str = this.$context.getString(c.g.mp_hs_security_norton_not_connect_to_internet);
        } else {
            f0Var = this.this$0.F();
            s0 s0Var = s0.f92571a;
            String string = this.$context.getString(c.g.mp_hs_security_norton_public_ip_lookup_ip_reserved);
            kotlin.jvm.internal.f0.o(string, "context.getString(R.stri…ic_ip_lookup_ip_reserved)");
            str = String.format(string, Arrays.copyOf(new Object[]{this.$ip}, 1));
            kotlin.jvm.internal.f0.o(str, "format(format, *args)");
        }
        f0Var.n(str);
    }
}
