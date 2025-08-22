package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import ec.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestHistoryViewModel$clearPingTestHistory$1", f = "PingTestHistoryViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
final class PingTestHistoryViewModel$clearPingTestHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ PingTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestHistoryViewModel$clearPingTestHistory$1(PingTestHistoryViewModel pingTestHistoryViewModel, c<? super PingTestHistoryViewModel$clearPingTestHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = pingTestHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PingTestHistoryViewModel$clearPingTestHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PingTestHistoryViewModel$clearPingTestHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseStorageRepository$p = this.this$0.dataBaseStorageRepository;
            this.label = 1;
            obj = access$getDataBaseStorageRepository$p.clearHistory(PingTestViewModel.PING_TEST_HISTORY_TYPE, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.getOriginalHistoryList().clear();
            this.this$0.historyList.q(this.this$0.getOriginalHistoryList());
            this.this$0.showEmptyView.q(a.a(true));
            sk.c.k().v(a.b.f66006l, "ActionHistoryClear", "HistoryClear");
        }
        return d1.f92397a;
    }
}
