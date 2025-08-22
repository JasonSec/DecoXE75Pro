package com.tplink.apps.feature.advanced.more.afc.view;

import android.os.Bundle;
import androidx.activity.result.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$subscribeToViewModel$3 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ AfcActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcActivity$subscribeToViewModel$3(AfcActivity afcActivity) {
        super(1);
        this.this$0 = afcActivity;
    }

    public final void a(@Nullable Integer num) {
        if (num == null) {
            b.a.A(b.f46261a, this.this$0, Integer.valueOf(c.k.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            return;
        }
        this.this$0.d3();
        b.f46261a.d();
        if (num.intValue() < 0) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = this.this$0.getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            ConstraintLayout b10 = AfcActivity.G2(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
        if (num.intValue() == 0 && this.this$0.T2().J()) {
            this.this$0.i3();
        }
        if (num.intValue() > 0) {
            new Bundle().putInt("time", num.intValue());
            g F2 = this.this$0.W;
            if (F2 != null) {
                F2.b(BaseMvvmActivity.w1(this.this$0, "tplink://modular.platform/feature/more/wireless_count_down", (Bundle) null, (Integer) null, 6, (Object) null));
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
