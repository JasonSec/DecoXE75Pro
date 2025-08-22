package com.tplink.design.menu;

import android.widget.TextView;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPSimplePopupAdapter$getView$1$2 extends Lambda implements a<String> {
    final /* synthetic */ TPSimplePopupMenuItem $item;
    final /* synthetic */ TextView $titleView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPSimplePopupAdapter$getView$1$2(TPSimplePopupMenuItem tPSimplePopupMenuItem, TextView textView) {
        super(0);
        this.$item = tPSimplePopupMenuItem;
        this.$titleView = textView;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String i10 = this.$item.i();
        return i10 == null ? this.$titleView.getText().toString() : i10;
    }
}
