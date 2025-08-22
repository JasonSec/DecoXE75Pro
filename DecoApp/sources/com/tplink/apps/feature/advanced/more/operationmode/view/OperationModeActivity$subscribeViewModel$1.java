package com.tplink.apps.feature.advanced.more.operationmode.view;

import android.view.MenuItem;
import android.widget.TextView;
import com.tplink.design.card.TPConstraintCardView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class OperationModeActivity$subscribeViewModel$1 extends Lambda implements l<String, d1> {
    final /* synthetic */ OperationModeActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OperationModeActivity$subscribeViewModel$1(OperationModeActivity operationModeActivity) {
        super(1);
        this.this$0 = operationModeActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return d1.f92397a;
    }

    public final void invoke(String str) {
        OperationModeActivity.r2(this.this$0).f33685i.setVisibility(0);
        OperationModeActivity.r2(this.this$0).f33686j.setVisibility(8);
        OperationModeActivity.r2(this.this$0).f33688l.setChecked(f0.g(str, "Router"));
        OperationModeActivity.r2(this.this$0).f33687k.setChecked(f0.g(str, "AP"));
        MenuItem q22 = this.this$0.W;
        if (q22 != null) {
            q22.setVisible(this.this$0.x2().p());
        }
        if (this.this$0.x2().p()) {
            return;
        }
        if (f0.g(str, "Router")) {
            TextView textView = OperationModeActivity.r2(this.this$0).f33690n;
            f0.o(textView, "viewBinding.routerTagTv");
            textView.setVisibility(0);
            TPConstraintCardView tPConstraintCardView = OperationModeActivity.r2(this.this$0).f33682f;
            f0.o(tPConstraintCardView, "viewBinding.cvAp");
            tPConstraintCardView.setVisibility(8);
            OperationModeActivity.r2(this.this$0).f33683g.setClickable(false);
            return;
        }
        OperationModeActivity.r2(this.this$0).f33682f.setClickable(false);
        TPConstraintCardView tPConstraintCardView2 = OperationModeActivity.r2(this.this$0).f33683g;
        f0.o(tPConstraintCardView2, "viewBinding.cvRouter");
        tPConstraintCardView2.setVisibility(8);
        TextView textView2 = OperationModeActivity.r2(this.this$0).f33680d;
        f0.o(textView2, "viewBinding.apTagTv");
        textView2.setVisibility(0);
    }
}
