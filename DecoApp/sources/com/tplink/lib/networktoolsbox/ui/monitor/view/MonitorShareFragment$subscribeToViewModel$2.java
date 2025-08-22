package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class MonitorShareFragment$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ MonitorShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$subscribeToViewModel$2(MonitorShareFragment monitorShareFragment) {
        super(1);
        this.this$0 = monitorShareFragment;
    }

    public final void a(Boolean bool) {
        TipsCardItem eduCardItem = this.this$0.S0().getEduCardItem();
        if (eduCardItem != null) {
            MonitorShareFragment monitorShareFragment = this.this$0;
            MonitorShareFragment.N0(monitorShareFragment).f66851i.setImageDrawable(eduCardItem.getIcon());
            MonitorShareFragment.N0(monitorShareFragment).f66852j.setText(monitorShareFragment.getString(eduCardItem.getTitle()));
            MonitorShareFragment.N0(monitorShareFragment).f66850h.setText(monitorShareFragment.getString(eduCardItem.getContent()));
            MonitorShareFragment.N0(monitorShareFragment).f66848f.setText(monitorShareFragment.getString(eduCardItem.getBtnText()));
        }
        TPConstraintCardView tPConstraintCardView = MonitorShareFragment.N0(this.this$0).f66847e;
        f0.o(bool, "it");
        tPConstraintCardView.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
