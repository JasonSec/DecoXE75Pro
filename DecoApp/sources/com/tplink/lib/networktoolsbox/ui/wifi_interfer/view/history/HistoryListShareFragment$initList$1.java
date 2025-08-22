package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer.InterferHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import lc.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment$initList$1", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter$a;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "item", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "", "touchX", "touchY", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class HistoryListShareFragment$initList$1 implements InterferHistoryListAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ HistoryListShareFragment f54878a;

    HistoryListShareFragment$initList$1(HistoryListShareFragment historyListShareFragment) {
        this.f54878a = historyListShareFragment;
    }

    public void a(@NotNull InterferResult interferResult) {
        f0.p(interferResult, "item");
        a K0 = this.f54878a.f54876g;
        if (K0 == null) {
            f0.S("historyCallBack");
            K0 = null;
        }
        K0.C((ApTestResult) interferResult);
    }

    public void b(@NotNull View view, float f10, float f11, @NotNull InterferResult interferResult) {
        f0.p(view, "view");
        f0.p(interferResult, "item");
        HistoryListShareFragment historyListShareFragment = this.f54878a;
        historyListShareFragment.S0(view, f10, f11, new HistoryListShareFragment$initList$1$onItemLongClick$1(historyListShareFragment, interferResult));
    }
}
