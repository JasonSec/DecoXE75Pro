package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import ec.a;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel$getSpeedTestHistory$1", f = "SpeedTestHistoryViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryViewModel$getSpeedTestHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ SpeedTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryViewModel$getSpeedTestHistory$1(SpeedTestHistoryViewModel speedTestHistoryViewModel, c<? super SpeedTestHistoryViewModel$getSpeedTestHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestHistoryViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SpeedTestHistoryViewModel$getSpeedTestHistory$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryViewModel$getSpeedTestHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        a aVar;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseRepo$p = this.this$0.dataBaseRepo;
            this.label = 1;
            obj = access$getDataBaseRepo$p.getHistory(SpeedTestHistoryViewModel.SPEED_TEST_HISTORY_TYPE, SpeedTestRecord.class, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GeneralResponse generalResponse = (GeneralResponse) obj;
        if (generalResponse.isSuccess() && (aVar = (a) generalResponse.getResult()) != null) {
            SpeedTestHistoryViewModel speedTestHistoryViewModel = this.this$0;
            speedTestHistoryViewModel.historyMap = aVar;
            speedTestHistoryViewModel.historyList.clear();
            speedTestHistoryViewModel.historyList.addAll(aVar.values());
            speedTestHistoryViewModel.handleHistoryList();
            sk.c.k().w(a.b.f66008n, "ActionHistoryEnter", "HistoryCount", kotlin.coroutines.jvm.internal.a.g((long) speedTestHistoryViewModel.historyList.size()));
        }
        return d1.f92397a;
    }
}
