package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import td.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.port_checker.view.PortCheckerHistoryListFragment$initData$1", f = "PortCheckerHistoryListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PortCheckerHistoryListFragment$initData$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ PortCheckerHistoryListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryListFragment$initData$1(PortCheckerHistoryListFragment portCheckerHistoryListFragment, c<? super PortCheckerHistoryListFragment$initData$1> cVar) {
        super(2, cVar);
        this.this$0 = portCheckerHistoryListFragment;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PortCheckerHistoryListFragment$initData$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PortCheckerHistoryListFragment$initData$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.P0().getHistoryList();
            a.c("GetHistory");
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
