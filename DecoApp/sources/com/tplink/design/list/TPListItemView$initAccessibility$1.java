package com.tplink.design.list;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class TPListItemView$initAccessibility$1 extends Lambda implements a<Boolean> {
    final /* synthetic */ TPListItemView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPListItemView$initAccessibility$1(TPListItemView tPListItemView) {
        super(0);
        this.this$0 = tPListItemView;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.getActionCheckbox().getVisibility() == 0 ? this.this$0.getActionCheckbox().isChecked() : this.this$0.getActionRadio().getVisibility() == 0 ? this.this$0.getActionRadio().isChecked() : this.this$0.isSelected());
    }
}
