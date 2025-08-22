package com.tplink.design.list;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/design/list/TPListItemViewHelper;", "a", "()Lcom/tplink/design/list/TPListItemViewHelper;"}, k = 3, mv = {1, 7, 1})
final class TPSingleLineItemView$itemViewHelper$2 extends Lambda implements a<TPListItemViewHelper> {
    final /* synthetic */ TPSingleLineItemView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPSingleLineItemView$itemViewHelper$2(TPSingleLineItemView tPSingleLineItemView) {
        super(0);
        this.this$0 = tPSingleLineItemView;
    }

    @NotNull
    /* renamed from: a */
    public final TPListItemViewHelper invoke() {
        return new TPListItemViewHelper(this.this$0, b.k.tpds_list_single_line_item_view);
    }
}
