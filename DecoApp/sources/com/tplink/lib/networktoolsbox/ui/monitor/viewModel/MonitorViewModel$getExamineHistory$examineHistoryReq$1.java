package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.p;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "Lkotlin/collections/ArrayList;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getExamineHistory$examineHistoryReq$1", f = "MonitorViewModel.kt", i = {}, l = {785}, m = "invokeSuspend", n = {}, s = {})
final class MonitorViewModel$getExamineHistory$examineHistoryReq$1 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<ArrayList<ExamineResult>>>, Object> {
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorViewModel$getExamineHistory$examineHistoryReq$1(MonitorViewModel monitorViewModel, c<? super MonitorViewModel$getExamineHistory$examineHistoryReq$1> cVar) {
        super(2, cVar);
        this.this$0 = monitorViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MonitorViewModel$getExamineHistory$examineHistoryReq$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<ArrayList<ExamineResult>>> cVar) {
        return ((MonitorViewModel$getExamineHistory$examineHistoryReq$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiRepository access$getRepo$p = this.this$0.repo;
            Application access$getContext$p = this.this$0.context;
            this.label = 1;
            obj = access$getRepo$p.getExamineHistory(access$getContext$p, this);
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
