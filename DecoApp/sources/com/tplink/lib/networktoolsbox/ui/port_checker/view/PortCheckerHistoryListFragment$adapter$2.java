package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerHistoryListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter;"}, k = 3, mv = {1, 7, 1})
final class PortCheckerHistoryListFragment$adapter$2 extends Lambda implements a<PortCheckerHistoryListAdapter> {
    final /* synthetic */ PortCheckerHistoryListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryListFragment$adapter$2(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        super(0);
        this.this$0 = portCheckerHistoryListFragment;
    }

    @NotNull
    /* renamed from: a */
    public final PortCheckerHistoryListAdapter invoke() {
        final PortCheckerHistoryListFragment portCheckerHistoryListFragment = this.this$0;
        return new PortCheckerHistoryListAdapter(new PortCheckerHistoryListAdapter.a() {
            public void a(int i10) {
                portCheckerHistoryListFragment.P0().setSelectedItem(i10);
                a J0 = portCheckerHistoryListFragment.f54583f;
                if (J0 != null) {
                    J0.invoke();
                }
            }

            public void b(@NotNull View view, float f10, float f11, int i10) {
                f0.p(view, "view");
                PortCheckerHistoryListFragment portCheckerHistoryListFragment = portCheckerHistoryListFragment;
                portCheckerHistoryListFragment.U0(view, f10, f11, new PortCheckerHistoryListFragment$adapter$2$1$onItemLongClick$1(portCheckerHistoryListFragment, i10));
            }
        });
    }
}
