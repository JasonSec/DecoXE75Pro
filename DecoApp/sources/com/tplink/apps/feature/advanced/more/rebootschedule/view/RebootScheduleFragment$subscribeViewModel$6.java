package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.view.MenuItem;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln4/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ln4/a;)V"}, k = 3, mv = {1, 7, 1})
final class RebootScheduleFragment$subscribeViewModel$6 extends Lambda implements l<n4.a, d1> {
    final /* synthetic */ RebootScheduleFragment this$0;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30220a;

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
                f30220a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.rebootschedule.view.RebootScheduleFragment$subscribeViewModel$6.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RebootScheduleFragment$subscribeViewModel$6(RebootScheduleFragment rebootScheduleFragment) {
        super(1);
        this.this$0 = rebootScheduleFragment;
    }

    public final void a(n4.a aVar) {
        String str;
        RebootScheduleFragment.F1(this.this$0).f33743d.setActionChecked(aVar.h());
        n7.a[] aVarArr = new n7.a[2];
        RebootScheduleType rebootScheduleType = RebootScheduleType.REPEAT;
        String string = this.this$0.getString(c.g.mp_ad_reboot_schedule_repeat);
        f0.o(string, "getString(R.string.mp_ad_reboot_schedule_repeat)");
        int i10 = a.f30220a[aVar.g().e().ordinal()];
        if (i10 == 1) {
            str = this.this$0.getString(c.g.mp_ad_reboot_schedule_every_day);
        } else if (i10 != 2) {
            RebootScheduleFragment rebootScheduleFragment = this.this$0;
            str = rebootScheduleFragment.getString(c.g.mp_ad_reboot_schedule_every_, rebootScheduleFragment.f30216s.get(aVar.g().f() - 1));
        } else {
            RebootScheduleFragment rebootScheduleFragment2 = this.this$0;
            int i11 = c.g.mp_ad_reboot_schedule_every_;
            Object[] objArr = new Object[1];
            objArr[0] = rebootScheduleFragment2.f30215r.get(aVar.g().f() == 7 ? 0 : aVar.g().f());
            str = rebootScheduleFragment2.getString(i11, objArr);
        }
        f0.o(str, "when (it.repeatRule.mode…                        }");
        aVarArr[0] = new n7.a(rebootScheduleType, 3, string, str);
        RebootScheduleType rebootScheduleType2 = RebootScheduleType.REBOOT_TIME;
        String string2 = this.this$0.getString(c.g.mp_ad_reboot_schedule_reboot_time);
        f0.o(string2, "getString(R.string.mp_ad…oot_schedule_reboot_time)");
        aVarArr[1] = new n7.a(rebootScheduleType2, 0, string2, this.this$0.O1(aVar.f() / 60, aVar.f() % 60));
        List M = CollectionsKt__CollectionsKt.M(aVarArr);
        MenuItem C1 = this.this$0.f30213p;
        if (C1 != null) {
            C1.setVisible(true);
        }
        this.this$0.f30214q.h(M);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((n4.a) obj);
        return d1.f92397a;
    }
}
