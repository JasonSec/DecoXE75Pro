package com.tplink.lib.networktoolsbox.ui.speedTest;

import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.SpeedTestHistoryListAdapter$onBindViewHolder$1", f = "SpeedTestHistoryListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryListAdapter$onBindViewHolder$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    final /* synthetic */ SpeedTestHistoryItem $item;
    int label;
    final /* synthetic */ SpeedTestHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryListAdapter$onBindViewHolder$1(SpeedTestHistoryListAdapter speedTestHistoryListAdapter, SpeedTestHistoryItem speedTestHistoryItem, c<? super SpeedTestHistoryListAdapter$onBindViewHolder$1> cVar) {
        super(1, cVar);
        this.this$0 = speedTestHistoryListAdapter;
        this.$item = speedTestHistoryItem;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new SpeedTestHistoryListAdapter$onBindViewHolder$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryListAdapter$onBindViewHolder$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            l g10 = this.this$0.f54636b;
            if (g10 != null) {
                g10.invoke(this.$item);
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
