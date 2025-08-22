package com.tplink.design.menu;

import android.util.AttributeSet;
import androidx.appcompat.widget.ListPopupWindow;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/appcompat/widget/ListPopupWindow;", "a", "()Landroidx/appcompat/widget/ListPopupWindow;"}, k = 3, mv = {1, 7, 1})
final class TPListPopupWindow$listPopupWindow$2 extends Lambda implements a<ListPopupWindow> {
    final /* synthetic */ TPListPopupWindow this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPListPopupWindow$listPopupWindow$2(TPListPopupWindow tPListPopupWindow) {
        super(0);
        this.this$0 = tPListPopupWindow;
    }

    @NotNull
    /* renamed from: a */
    public final ListPopupWindow invoke() {
        return new ListPopupWindow(this.this$0.f46411a, (AttributeSet) null, this.this$0.f46414d, this.this$0.f46415e);
    }
}
