package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import android.content.Context;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment$setOnClick$1", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class HistoryListShareFragment$setOnClick$1 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ HistoryListShareFragment f54879a;

    HistoryListShareFragment$setOnClick$1(HistoryListShareFragment historyListShareFragment) {
        this.f54879a = historyListShareFragment;
    }

    public void a() {
        TpToolsErrMsg.a aVar = TpToolsErrMsg.Companion;
        Context requireContext = this.f54879a.requireContext();
        f0.o(requireContext, "requireContext()");
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(aVar, requireContext, TpToolsErrorCode.ERROR_CODE_CLEAR_HISTORY, new HistoryListShareFragment$setOnClick$1$onEndOptionClick$msg$1(this.f54879a), (a) null, 8, (Object) null);
        q.f54007a.s(this.f54879a.requireActivity(), b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    public void b() {
        lc.a K0 = this.f54879a.f54876g;
        if (K0 == null) {
            f0.S("historyCallBack");
            K0 = null;
        }
        K0.d0(HistoryStep.HISTORY_LIST);
    }
}
