package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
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

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel$clearHistory$1", f = "SpeedTestHistoryViewModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryViewModel$clearHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ SpeedTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryViewModel$clearHistory$1(SpeedTestHistoryViewModel speedTestHistoryViewModel, c<? super SpeedTestHistoryViewModel$clearHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SpeedTestHistoryViewModel$clearHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryViewModel$clearHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseRepo$p = this.this$0.dataBaseRepo;
            this.label = 1;
            obj = access$getDataBaseRepo$p.clearHistory(SpeedTestHistoryViewModel.SPEED_TEST_HISTORY_TYPE, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.historyList.clear();
            this.this$0.historyMap.clear();
            this.this$0.originalHistoryItemList.clear();
            this.this$0.historyItemList.n(this.this$0.originalHistoryItemList);
        }
        return d1.f92397a;
    }
}
