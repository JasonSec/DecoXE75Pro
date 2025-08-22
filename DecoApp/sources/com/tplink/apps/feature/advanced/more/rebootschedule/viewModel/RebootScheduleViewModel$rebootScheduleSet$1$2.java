package com.tplink.apps.feature.advanced.more.rebootschedule.viewModel;

import com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis.RebootScheduleAnalysis;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis.RebootScheduleSetResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import n4.a;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RebootScheduleViewModel$rebootScheduleSet$1$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ a $bean;
    final /* synthetic */ RebootScheduleViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RebootScheduleViewModel$rebootScheduleSet$1$2(RebootScheduleViewModel rebootScheduleViewModel, a aVar) {
        super(1);
        this.this$0 = rebootScheduleViewModel;
        this.$bean = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        this.this$0.x().n(new com.tplink.apps.extensions.livedata.a(Boolean.FALSE));
        this.this$0.e(RebootScheduleAnalysis.CATEGORY_REBOOT_SCHEDULE, "Save", b.a().z(new RebootScheduleSetResult(this.$bean.h(), this.$bean.f(), this.$bean.g(), "failed", th2.getMessage())));
    }
}
