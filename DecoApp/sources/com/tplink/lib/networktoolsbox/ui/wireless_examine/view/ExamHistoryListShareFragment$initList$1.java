package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_exam.ExamHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mc.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment$initList$1", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$a;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "item", "Lkotlin/d1;", "b", "Landroid/view/View;", "view", "", "touchX", "touchY", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryListShareFragment$initList$1 implements ExamHistoryListAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ExamHistoryListShareFragment f55062a;

    ExamHistoryListShareFragment$initList$1(ExamHistoryListShareFragment examHistoryListShareFragment) {
        this.f55062a = examHistoryListShareFragment;
    }

    public void a(@NotNull View view, float f10, float f11, @NotNull ExamineResult examineResult) {
        f0.p(view, "view");
        f0.p(examineResult, "item");
        ExamHistoryListShareFragment examHistoryListShareFragment = this.f55062a;
        examHistoryListShareFragment.U0(view, f10, f11, new ExamHistoryListShareFragment$initList$1$onItemLongClick$1(examHistoryListShareFragment, examineResult));
    }

    public void b(@NotNull ExamineResult examineResult) {
        f0.p(examineResult, "item");
        this.f55062a.P0().setCurrentIndex(this.f55062a.P0().getItemIndex(examineResult));
        a K0 = this.f55062a.f55060g;
        if (K0 == null) {
            f0.S("historyCallBack");
            K0 = null;
        }
        K0.L();
    }
}
