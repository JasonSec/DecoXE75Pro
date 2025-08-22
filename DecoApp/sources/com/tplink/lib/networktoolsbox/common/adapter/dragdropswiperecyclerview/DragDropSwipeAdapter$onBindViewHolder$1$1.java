package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/DragDropSwipeAdapter$a;", "U", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DragDropSwipeAdapter$onBindViewHolder$1$1 extends Lambda implements a<Boolean> {
    final /* synthetic */ U $holder;
    final /* synthetic */ DragDropSwipeAdapter<T, U> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DragDropSwipeAdapter$onBindViewHolder$1$1(U u10, DragDropSwipeAdapter<T, U> dragDropSwipeAdapter) {
        super(0);
        this.$holder = u10;
        this.this$0 = dragDropSwipeAdapter;
    }

    @NotNull
    public final Boolean invoke() {
        boolean z10;
        int k10 = this.$holder.k();
        if (k10 != -1) {
            z10 = this.this$0.t(this.this$0.f53838b.get(k10), this.$holder, k10);
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
