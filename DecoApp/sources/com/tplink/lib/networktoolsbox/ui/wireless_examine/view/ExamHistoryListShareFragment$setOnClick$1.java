package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.content.Context;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment$setOnClick$1", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryListShareFragment$setOnClick$1 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ExamHistoryListShareFragment f55063a;

    ExamHistoryListShareFragment$setOnClick$1(ExamHistoryListShareFragment examHistoryListShareFragment) {
        this.f55063a = examHistoryListShareFragment;
    }

    public void a() {
        TpToolsErrMsg.a aVar = TpToolsErrMsg.Companion;
        Context requireContext = this.f55063a.requireContext();
        f0.o(requireContext, "requireContext()");
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(aVar, requireContext, TpToolsErrorCode.ERROR_CODE_CLEAR_HISTORY, new ExamHistoryListShareFragment$setOnClick$1$onEndOptionClick$msg$1(this.f55063a), (a) null, 8, (Object) null);
        q.f54007a.s(this.f55063a.requireActivity(), b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    public void b() {
        mc.a K0 = this.f55063a.f55060g;
        if (K0 == null) {
            f0.S("historyCallBack");
            K0 = null;
        }
        K0.b0(HistoryStep.HISTORY_LIST);
    }
}
