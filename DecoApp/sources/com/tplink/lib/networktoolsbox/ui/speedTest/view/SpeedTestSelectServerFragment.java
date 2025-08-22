package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.speedTest.f;
import com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel;
import ec.a;
import ic.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import sk.c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestSelectServerFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "L2", "M2", "K2", "N2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "L1", "Lic/p0;", "X", "Lic/p0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;", "Y", "Lkotlin/p;", "J2", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/f;", "Z", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/f;", "adapter", "", "b1", "I", "selectedIndex", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestSelectServerFragment extends TPModalBottomSheet {
    private p0 X;
    @NotNull
    private final p Y = r.a(new SpeedTestSelectServerFragment$mViewModel$2(this));
    private f Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public int f54671b1 = -1;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestSelectServerFragment$a", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpeedTestSelectServerFragment f54672a;

        a(SpeedTestSelectServerFragment speedTestSelectServerFragment) {
            this.f54672a = speedTestSelectServerFragment;
        }

        public void a() {
            if (this.f54672a.f54671b1 >= 0) {
                this.f54672a.J2().setServer(this.f54672a.J2().getServerItemList().get(this.f54672a.f54671b1).getServer());
                c.k().v(a.b.f66008n, "ActionChangeServer", a.c.f66022e0);
            }
            this.f54672a.dismiss();
        }

        public void b() {
            this.f54672a.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final SpeedTestViewModel J2() {
        return (SpeedTestViewModel) this.Y.getValue();
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K2() {
        /*
            r6 = this;
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel r0 = r6.J2()
            java.util.ArrayList r0 = r0.getServerItemList()
            r0.clear()
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel r0 = r6.J2()
            java.util.ArrayList r0 = r0.getServerList()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0018:
            boolean r2 = r0.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r0.next()
            gb.i r2 = (gb.i) r2
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel r4 = r6.J2()
            gb.i r4 = r4.getSelectedServer()
            if (r4 == 0) goto L_0x0033
            java.lang.String r3 = r4.g()
        L_0x0033:
            java.lang.String r4 = r2.g()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x003f
            r6.f54671b1 = r1
        L_0x003f:
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel r4 = r6.J2()
            java.util.ArrayList r4 = r4.getServerItemList()
            com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestServerSimpleItem r5 = new com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestServerSimpleItem
            r5.<init>(r2, r3)
            r4.add(r5)
            int r1 = r1 + 1
            goto L_0x0018
        L_0x0052:
            com.tplink.lib.networktoolsbox.ui.speedTest.f r0 = r6.Z
            if (r0 != 0) goto L_0x005c
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.f0.S(r0)
            r0 = r3
        L_0x005c:
            com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel r1 = r6.J2()
            java.util.ArrayList r1 = r1.getServerItemList()
            r0.i(r1)
            int r0 = r6.f54671b1
            if (r0 < 0) goto L_0x007d
            ic.p0 r0 = r6.X
            if (r0 != 0) goto L_0x0075
            java.lang.String r0 = "mBinding"
            kotlin.jvm.internal.f0.S(r0)
            goto L_0x0076
        L_0x0075:
            r3 = r0
        L_0x0076:
            androidx.recyclerview.widget.RecyclerView r0 = r3.f66654c
            int r1 = r6.f54671b1
            r0.scrollToPosition(r1)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.speedTest.view.SpeedTestSelectServerFragment.K2():void");
    }

    private final void L2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_speed_test_select_server));
    }

    private final void M2() {
        f fVar = null;
        this.Z = new f((Context) ComponentCallbackExtKt.e(this).y().t(n0.d(Context.class), (up.a) null, (gm.a<tp.a>) null), new SpeedTestSelectServerFragment$initView$1(this));
        p0 p0Var = this.X;
        if (p0Var == null) {
            f0.S("mBinding");
            p0Var = null;
        }
        RecyclerView recyclerView = p0Var.f66654c;
        f fVar2 = this.Z;
        if (fVar2 == null) {
            f0.S("adapter");
        } else {
            fVar = fVar2;
        }
        recyclerView.setAdapter(fVar);
        N2();
    }

    private final void N2() {
        p0 p0Var = this.X;
        if (p0Var == null) {
            f0.S("mBinding");
            p0Var = null;
        }
        p0Var.f66656e.setActionListener(new a(this));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        p0 a10 = p0.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        M2();
        K2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        L2();
        super.onCreate(bundle);
    }
}
