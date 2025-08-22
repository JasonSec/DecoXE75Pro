package com.tplink.lib.networktoolsbox.ui.monitor;

import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$onBindViewHolder$1", f = "DiscoverCardAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DiscoverCardAdapter$onBindViewHolder$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    final /* synthetic */ TipsCardItem $item;
    int label;
    final /* synthetic */ DiscoverCardAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DiscoverCardAdapter$onBindViewHolder$1(DiscoverCardAdapter discoverCardAdapter, TipsCardItem tipsCardItem, c<? super DiscoverCardAdapter$onBindViewHolder$1> cVar) {
        super(1, cVar);
        this.this$0 = discoverCardAdapter;
        this.$item = tipsCardItem;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new DiscoverCardAdapter$onBindViewHolder$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((DiscoverCardAdapter$onBindViewHolder$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            l e10 = this.this$0.f54394a;
            if (e10 != null) {
                e10.invoke(this.$item);
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
