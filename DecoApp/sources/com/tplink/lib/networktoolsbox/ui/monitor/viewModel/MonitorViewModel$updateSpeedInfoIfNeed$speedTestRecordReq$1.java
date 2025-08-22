package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel;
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

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Landroidx/collection/a;", "", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestRecord;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1", f = "MonitorViewModel.kt", i = {}, l = {856}, m = "invokeSuspend", n = {}, s = {})
final class MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<a<Long, SpeedTestRecord>>>, Object> {
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1(MonitorViewModel monitorViewModel, c<? super MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1> cVar) {
        super(2, cVar);
        this.this$0 = monitorViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<a<Long, SpeedTestRecord>>> cVar) {
        return ((MonitorViewModel$updateSpeedInfoIfNeed$speedTestRecordReq$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDbRepo$p = this.this$0.dbRepo;
            this.label = 1;
            obj = access$getDbRepo$p.getHistory(SpeedTestHistoryViewModel.SPEED_TEST_HISTORY_TYPE, SpeedTestRecord.class, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
