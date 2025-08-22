package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import androidx.fragment.app.FragmentActivity;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestHistoryFragment$setOnClick$1", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestHistoryFragment$setOnClick$1 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SpeedTestHistoryFragment f54670a;

    SpeedTestHistoryFragment$setOnClick$1(SpeedTestHistoryFragment speedTestHistoryFragment) {
        this.f54670a = speedTestHistoryFragment;
    }

    public void a() {
        TpToolsErrMsg.a aVar = TpToolsErrMsg.Companion;
        FragmentActivity requireActivity = this.f54670a.requireActivity();
        f0.o(requireActivity, "requireActivity()");
        q.f54007a.w(this.f54670a.requireActivity(), (String) null, this.f54670a.getString(c.r.tools_common_clear_history_tips), this.f54670a.getString(c.r.tools_action_clear), this.f54670a.getString(c.r.tools_common_cancel), TpToolsErrMsg.a.b(aVar, requireActivity, TpToolsErrorCode.ERROR_CODE_SHOW_CLEAR_HISTORY_DIALOG, new SpeedTestHistoryFragment$setOnClick$1$onEndOptionClick$msg$1(this.f54670a), (a) null, 8, (Object) null).getPositiveAction(), (a<d1>) null);
    }

    public void b() {
        this.f54670a.dismiss();
    }
}
