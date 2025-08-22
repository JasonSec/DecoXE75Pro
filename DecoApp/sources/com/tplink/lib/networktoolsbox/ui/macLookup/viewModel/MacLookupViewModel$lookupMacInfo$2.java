package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.c;
import ec.a;
import gm.a;
import gm.l;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MacLookupViewModel$lookupMacInfo$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ String $mac;
    final /* synthetic */ MacLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupViewModel$lookupMacInfo$2(MacLookupViewModel macLookupViewModel, String str) {
        super(1);
        this.this$0 = macLookupViewModel;
        this.$mac = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        if (th2 instanceof UnknownHostException) {
            this.this$0.getUiEvent().b().n(new c(new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_NO_NETWORK, (String) null, (String) null, (Integer) null, (Integer) null, (a) null, (a) null, v.g.f6260o, (u) null)));
            return;
        }
        this.this$0.stopLoading();
        this.this$0.setLookupResult(this.$mac, "--", "--");
        sk.c.k().w(a.b.f66005k, "ActionLookup", "lookupResult", 0L);
    }
}
