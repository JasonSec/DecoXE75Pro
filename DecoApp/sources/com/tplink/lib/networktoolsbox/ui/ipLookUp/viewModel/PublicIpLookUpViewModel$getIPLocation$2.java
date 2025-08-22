package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.cloud.define.CloudException;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.c;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import ec.a;
import gm.a;
import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpViewModel$getIPLocation$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ String $ip;
    final /* synthetic */ String $unknown;
    final /* synthetic */ PublicIpLookUpViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpViewModel$getIPLocation$2(PublicIpLookUpViewModel publicIpLookUpViewModel, String str, String str2) {
        super(1);
        this.this$0 = publicIpLookUpViewModel;
        this.$ip = str;
        this.$unknown = str2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        if (!(th2 instanceof CloudException) || ((CloudException) th2).getErrCode() != -23103) {
            this.this$0.getUiEvent().b().n(new c(new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_NO_NETWORK, (String) null, (String) null, (Integer) null, (Integer) null, (a) null, (a) null, v.g.f6260o, (u) null)));
            return;
        }
        this.this$0.stopLoading();
        PublicIpLookUpViewModel publicIpLookUpViewModel = this.this$0;
        String str = this.$ip;
        String str2 = this.$unknown;
        publicIpLookUpViewModel.setLookupResult(new PublicIpLookupResult(str, str2, str2));
        androidx.lifecycle.f0<c<TpToolsErrMsg>> b10 = this.this$0.getUiEvent().b();
        TpToolsErrorCode tpToolsErrorCode = TpToolsErrorCode.ERROR_CODE_SHOW_MSG;
        s0 s0Var = s0.f92571a;
        String format = String.format(this.this$0.getString(c.r.tools_ip_lookup_ip_reserved), Arrays.copyOf(new Object[]{this.$ip}, 1));
        f0.o(format, "format(format, *args)");
        b10.n(new com.tplink.lib.networktoolsbox.common.utils.c(new TpToolsErrMsg((String) null, format, tpToolsErrorCode, (String) null, (String) null, (Integer) null, (Integer) null, (a) null, (a) null, v.g.f6258m, (u) null)));
        sk.c.k().w(a.b.f66004j, "ActionLookup", "lookupResult", 0L);
    }
}
