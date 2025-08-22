package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryModalFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "G2", "H2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "L1", "<init>", "()V", "X", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryModalFragment extends TPModalBottomSheet {
    @NotNull
    public static final a X = new a((u) null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryModalFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryModalFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PortCheckerHistoryModalFragment a() {
            return new PortCheckerHistoryModalFragment();
        }
    }

    private final void G2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_modal_base));
        q2(Integer.valueOf(c.r.common_close));
    }

    private final void H2() {
        PortCheckerHistoryListFragment portCheckerHistoryListFragment = new PortCheckerHistoryListFragment((gm.a) null, 1, (u) null);
        portCheckerHistoryListFragment.S0(new PortCheckerHistoryModalFragment$initView$1(this, new PortCheckerHistoryDetailFragment(new PortCheckerHistoryModalFragment$initView$detailFragment$1(this, portCheckerHistoryListFragment))));
        getChildFragmentManager().u().g(c.i.fragment_ly, portCheckerHistoryListFragment, "historyList").r();
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        H2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        G2();
        super.onCreate(bundle);
    }
}
