package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import androidx.fragment.app.Fragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryListFragment$setOnClick$1", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryListFragment$setOnClick$1 implements TPTopBar.c {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ PortCheckerHistoryListFragment f54587a;

    PortCheckerHistoryListFragment$setOnClick$1(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        this.f54587a = portCheckerHistoryListFragment;
    }

    public void a() {
        q.f54007a.w(this.f54587a.getActivity(), (String) null, this.f54587a.getString(c.r.tools_common_clear_history_tips), this.f54587a.getString(c.r.tools_action_clear), this.f54587a.getString(c.r.tools_common_cancel), new PortCheckerHistoryListFragment$setOnClick$1$onEndOptionClick$1(this.f54587a), (a<d1>) null);
    }

    public void b() {
        Fragment parentFragment = this.f54587a.getParentFragment();
        f0.n(parentFragment, "null cannot be cast to non-null type com.tplink.design.bottomsheet.TPModalBottomSheet");
        ((TPModalBottomSheet) parentFragment).dismiss();
    }
}
