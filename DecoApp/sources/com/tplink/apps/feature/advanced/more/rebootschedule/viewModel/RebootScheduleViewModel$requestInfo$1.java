package com.tplink.apps.feature.advanced.more.rebootschedule.viewModel;

import androidx.lifecycle.f0;
import com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis.RebootScheduleAnalysis;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import n4.b;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln4/a;", "it", "Lkotlin/d1;", "a", "(Ln4/a;)V"}, k = 3, mv = {1, 7, 1})
final class RebootScheduleViewModel$requestInfo$1 extends Lambda implements l<n4.a, d1> {
    final /* synthetic */ RebootScheduleViewModel this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30265a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode[] r0 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode r1 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.EVERY_DAY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode r1 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.EVERY_WEEK     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode r1 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.EVERY_MONTH     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f30265a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel$requestInfo$1.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RebootScheduleViewModel$requestInfo$1(RebootScheduleViewModel rebootScheduleViewModel) {
        super(1);
        this.this$0 = rebootScheduleViewModel;
    }

    public final void a(@NotNull n4.a aVar) {
        f0<Boolean> f0Var;
        kotlin.jvm.internal.f0.p(aVar, "it");
        this.this$0.f30248d = new n4.a(aVar.h(), aVar.f(), b.d(aVar.g(), (RebootScheduleDefine.RepeatRuleMode) null, 0, 3, (Object) null));
        this.this$0.w().n(aVar);
        this.this$0.y().n(Boolean.valueOf(aVar.h()));
        int i10 = a.f30265a[aVar.g().e().ordinal()];
        if (i10 == 1) {
            f0Var = this.this$0.r();
        } else if (i10 != 2) {
            if (i10 == 3) {
                f0Var = this.this$0.u();
            }
            this.this$0.e(RebootScheduleAnalysis.CATEGORY_REBOOT_SCHEDULE, "Entry", rd.b.a().z(aVar));
        } else {
            f0Var = this.this$0.A();
        }
        f0Var.n(Boolean.TRUE);
        this.this$0.e(RebootScheduleAnalysis.CATEGORY_REBOOT_SCHEDULE, "Entry", rd.b.a().z(aVar));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((n4.a) obj);
        return d1.f92397a;
    }
}
