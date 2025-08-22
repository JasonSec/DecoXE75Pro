package com.tplink.lib.networktoolsbox.ui.port_checker;

import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerHistoryListAdapter;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerHistoryListAdapter$onBindViewHolder$2", f = "PortCheckerHistoryListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PortCheckerHistoryListAdapter$onBindViewHolder$2 extends SuspendLambda implements l<c<? super d1>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ PortCheckerHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryListAdapter$onBindViewHolder$2(PortCheckerHistoryListAdapter portCheckerHistoryListAdapter, int i10, c<? super PortCheckerHistoryListAdapter$onBindViewHolder$2> cVar) {
        super(1, cVar);
        this.this$0 = portCheckerHistoryListAdapter;
        this.$position = i10;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new PortCheckerHistoryListAdapter$onBindViewHolder$2(this.this$0, this.$position, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((PortCheckerHistoryListAdapter$onBindViewHolder$2) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            PortCheckerHistoryListAdapter.a h10 = this.this$0.f54561a;
            if (h10 != null) {
                h10.a(this.$position);
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
