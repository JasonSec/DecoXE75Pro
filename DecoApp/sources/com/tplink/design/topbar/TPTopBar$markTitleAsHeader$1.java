package com.tplink.design.topbar;

import android.view.View;
import androidx.core.view.accessibility.f0;
import gm.p;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/view/View;", "view", "Landroidx/core/view/accessibility/f0;", "info", "Lkotlin/d1;", "a", "(Landroid/view/View;Landroidx/core/view/accessibility/f0;)V"}, k = 3, mv = {1, 7, 1})
final class TPTopBar$markTitleAsHeader$1 extends Lambda implements p<View, f0, d1> {
    final /* synthetic */ TPTopBar this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTopBar$markTitleAsHeader$1(TPTopBar tPTopBar) {
        super(2);
        this.this$0 = tPTopBar;
    }

    public final void a(@NotNull View view, @NotNull f0 f0Var) {
        String str;
        CharSequence text;
        kotlin.jvm.internal.f0.p(view, "view");
        kotlin.jvm.internal.f0.p(f0Var, "info");
        CharSequence contentDescription = this.this$0.getMTitleTv().getContentDescription();
        if ((contentDescription == null || (str = contentDescription.toString()) == null) && ((text = this.this$0.getMTitleTv().getText()) == null || (str = text.toString()) == null)) {
            str = "";
        }
        f0Var.O1(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((View) obj, (f0) obj2);
        return d1.f92397a;
    }
}
