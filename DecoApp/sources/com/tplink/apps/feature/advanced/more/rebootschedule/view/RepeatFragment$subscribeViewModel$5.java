package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.widget.TextView;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln4/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ln4/a;)V"}, k = 3, mv = {1, 7, 1})
final class RepeatFragment$subscribeViewModel$5 extends Lambda implements l<n4.a, d1> {
    final /* synthetic */ RepeatFragment this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30229a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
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
                f30229a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.rebootschedule.view.RepeatFragment$subscribeViewModel$5.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RepeatFragment$subscribeViewModel$5(RepeatFragment repeatFragment) {
        super(1);
        this.this$0 = repeatFragment;
    }

    public final void a(n4.a aVar) {
        TextView textView;
        int i10;
        int i11 = a.f30229a[aVar.g().e().ordinal()];
        List y12 = i11 != 1 ? i11 != 2 ? this.this$0.f30224q : this.this$0.f30223p : CollectionsKt__CollectionsKt.F();
        RepeatFragment.z1(this.this$0).f33749c.setData(y12);
        TPWheelView tPWheelView = RepeatFragment.z1(this.this$0).f33749c;
        f0.o(tPWheelView, "viewBinding.loopView");
        WheelView.setSelectedPosition$default(tPWheelView, this.this$0.D1().t(aVar.g()), false, 0, 6, (Object) null);
        if (!y12.isEmpty()) {
            textView = RepeatFragment.z1(this.this$0).f33754h;
            i10 = 0;
        } else {
            textView = RepeatFragment.z1(this.this$0).f33754h;
            i10 = 8;
        }
        textView.setVisibility(i10);
        RepeatFragment.z1(this.this$0).f33748b.setVisibility(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((n4.a) obj);
        return d1.f92397a;
    }
}
