package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel", f = "MonitorViewModel.kt", i = {0}, l = {822}, m = "handleExamineHistory", n = {"this"}, s = {"L$0"})
final class MonitorViewModel$handleExamineHistory$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorViewModel$handleExamineHistory$1(MonitorViewModel monitorViewModel, c<? super MonitorViewModel$handleExamineHistory$1> cVar) {
        super(cVar);
        this.this$0 = monitorViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleExamineHistory((ArrayList<ExamineResult>) null, this);
    }
}
