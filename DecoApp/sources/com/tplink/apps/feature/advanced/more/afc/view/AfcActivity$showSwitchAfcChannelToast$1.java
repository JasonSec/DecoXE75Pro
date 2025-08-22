package com.tplink.apps.feature.advanced.more.afc.view;

import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/design/snackbar/TPSnackBar$a;", "Lkotlin/d1;", "a", "(Lcom/tplink/design/snackbar/TPSnackBar$a;)V"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$showSwitchAfcChannelToast$1 extends Lambda implements l<TPSnackBar.a, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final AfcActivity$showSwitchAfcChannelToast$1 f29900a = new AfcActivity$showSwitchAfcChannelToast$1();

    AfcActivity$showSwitchAfcChannelToast$1() {
        super(1);
    }

    public final void a(@NotNull TPSnackBar.a aVar) {
        f0.p(aVar, "$this$show");
        aVar.U(true);
        aVar.L(true);
        aVar.E(true);
        aVar.S(10);
        aVar.Q(-2);
        aVar.D(Integer.valueOf(b.g.tpds_ic_snackbar_cancel));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TPSnackBar.a) obj);
        return d1.f92397a;
    }
}
