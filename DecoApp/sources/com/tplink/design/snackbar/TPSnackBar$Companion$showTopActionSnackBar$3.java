package com.tplink.design.snackbar;

import android.view.View;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/design/snackbar/TPSnackBar$a;", "Lkotlin/d1;", "a", "(Lcom/tplink/design/snackbar/TPSnackBar$a;)V"}, k = 3, mv = {1, 7, 1})
final class TPSnackBar$Companion$showTopActionSnackBar$3 extends Lambda implements l<TPSnackBar.a, d1> {
    final /* synthetic */ View $topOffsetView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPSnackBar$Companion$showTopActionSnackBar$3(View view) {
        super(1);
        this.$topOffsetView = view;
    }

    public final void a(@NotNull TPSnackBar.a aVar) {
        f0.p(aVar, "$this$show");
        aVar.U(true);
        aVar.L(true);
        View view = this.$topOffsetView;
        if (view != null) {
            aVar.V(view.getMeasuredHeight());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TPSnackBar.a) obj);
        return d1.f92397a;
    }
}
