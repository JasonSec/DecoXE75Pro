package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t7.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0014\u0010\u001c\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanInitialSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lt7/b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "Lkotlin/d1;", "F3", "", "fragmentClassName", "J3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "x", "", "m", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lkotlin/Function0;", "block", "G3", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "x2", "Lkotlin/p;", "E3", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "y2", "D3", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Landroidx/fragment/app/Fragment;", "O2", "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "V2", "Lgm/a;", "mOnDismissBlock", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IPTVMultiWanInitialSheet extends Hilt_IPTVMultiWanInitialSheet<b> implements TPModalBottomSheet.b, TPModalBottomSheet.c {
    /* access modifiers changed from: private */
    @Nullable
    public Fragment O2;
    @Nullable
    private a<d1> V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31742x2 = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$1(this), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$2((a) null, this), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f31743y2 = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanParamViewModel.class), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$4(this), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$5((a) null, this), new IPTVMultiWanInitialSheet$special$$inlined$activityViewModels$default$6(this));

    private final IPTVMultiWanParamViewModel D3() {
        return (IPTVMultiWanParamViewModel) this.f31743y2.getValue();
    }

    private final IPTVMultiWanViewModel E3() {
        return (IPTVMultiWanViewModel) this.f31742x2.getValue();
    }

    private final void F3() {
        String t10 = n0.d(IPTVMultiWanFragment.class).t();
        f0.m(t10);
        J3(t10);
    }

    /* access modifiers changed from: private */
    public static final void H3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r3v6 */
    /* JADX WARNING: type inference failed for: r3v7 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J3(java.lang.String r6) {
        /*
            r5 = this;
            androidx.fragment.app.FragmentManager r0 = r5.getChildFragmentManager()
            androidx.fragment.app.f0 r0 = r0.u()
            java.lang.String r1 = "childFragmentManager.beginTransaction()"
            kotlin.jvm.internal.f0.o(r0, r1)
            androidx.fragment.app.Fragment r1 = r5.O2
            if (r1 == 0) goto L_0x001a
            boolean r2 = r1.isHidden()
            if (r2 != 0) goto L_0x001a
            r0.y(r1)
        L_0x001a:
            androidx.fragment.app.FragmentManager r1 = r5.getChildFragmentManager()
            androidx.fragment.app.Fragment r1 = r1.s0(r6)
            java.lang.Class<com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment> r2 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.class
            kotlin.reflect.d r2 = kotlin.jvm.internal.n0.d(r2)
            java.lang.String r2 = r2.t()
            boolean r2 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r2 == 0) goto L_0x0060
            if (r1 != 0) goto L_0x003e
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment$a r1 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.f31728x
            java.lang.String r2 = "page_mode_modal"
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r1 = r1.a(r2)
            kotlin.d1 r2 = kotlin.d1.f92397a
        L_0x003e:
            int r2 = com.tplink.apps.design.c.f.mp_svg_nav_cross
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.u2(r2)
            int r2 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_common_iptv
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.C2(r2)
            int r2 = com.tplink.apps.design.c.k.common_save
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.o2(r2)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L_0x005b:
            r5.i2(r2)
            goto L_0x00e7
        L_0x0060:
            java.lang.Class<com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment> r2 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment.class
            kotlin.reflect.d r2 = kotlin.jvm.internal.n0.d(r2)
            java.lang.String r2 = r2.t()
            boolean r2 = kotlin.jvm.internal.f0.g(r6, r2)
            r3 = 0
            if (r2 == 0) goto L_0x00a4
            if (r1 != 0) goto L_0x008f
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment$a r1 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment.f31744w
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r5.E3()
            androidx.lifecycle.LiveData r2 = r2.A()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.data.internet.wan.model.e r2 = (com.tplink.apps.data.internet.wan.model.e) r2
            if (r2 == 0) goto L_0x0089
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r3 = r2.n()
        L_0x0089:
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileFragment r1 = r1.a(r3)
            kotlin.d1 r2 = kotlin.d1.f92397a
        L_0x008f:
            int r2 = com.tplink.apps.design.c.f.mp_svg_nav_arrow_start
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.u2(r2)
            int r2 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_profile
        L_0x009a:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.C2(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L_0x005b
        L_0x00a4:
            java.lang.Class<com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment> r2 = com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment.class
            kotlin.reflect.d r2 = kotlin.jvm.internal.n0.d(r2)
            java.lang.String r2 = r2.t()
            boolean r2 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r2 == 0) goto L_0x00e7
            if (r1 != 0) goto L_0x00db
            com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment$a r1 = com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment.f31897r
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r5.E3()
            androidx.lifecycle.LiveData r2 = r2.D()
            java.lang.Object r2 = r2.f()
            com.tplink.apps.data.iptv.model.b r2 = (com.tplink.apps.data.iptv.model.b) r2
            if (r2 == 0) goto L_0x00d5
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r3 = r5.E3()
            java.lang.String r4 = "it"
            kotlin.jvm.internal.f0.o(r2, r4)
            java.util.List r3 = r3.H(r2)
        L_0x00d5:
            com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment r1 = r1.a(r3)
            kotlin.d1 r2 = kotlin.d1.f92397a
        L_0x00db:
            int r2 = com.tplink.apps.design.c.f.mp_svg_nav_arrow_start
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.u2(r2)
            int r2 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_common_lan_port
            goto L_0x009a
        L_0x00e7:
            if (r1 == 0) goto L_0x00fd
            boolean r2 = r1.isAdded()
            if (r2 == 0) goto L_0x00f3
            r0.T(r1)
            goto L_0x00f8
        L_0x00f3:
            int r2 = com.tplink.apps.feature.iptv.c.a.iptv_container
            r0.g(r2, r1, r6)
        L_0x00f8:
            r0.r()
            r5.O2 = r1
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanInitialSheet.J3(java.lang.String):void");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C3 */
    public b G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        b a10 = b.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public final void G3(@NotNull a<d1> aVar) {
        f0.p(aVar, "block");
        this.V2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(true);
        R1(false);
        setCancelable(false);
        S1(Integer.valueOf(c.b.mp_wl_sheet_iptv_multiwan_container));
        h2(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        o2(Integer.valueOf(c.k.common_save));
        C2(Integer.valueOf(c.C0298c.mp_wl_common_iptv));
        a2(false);
        b2(this);
        V1(this);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        D3().m();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        Fragment fragment = this.O2;
        if (fragment == null || (fragment instanceof IPTVMultiWanFragment)) {
            dismiss();
            return true;
        }
        String t10 = n0.d(IPTVMultiWanFragment.class).t();
        f0.m(t10);
        J3(t10);
        return true;
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        a<d1> aVar = this.V2;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        F3();
        D3().i().j(getViewLifecycleOwner(), new k0(new IPTVMultiWanInitialSheet$subscribeViewModel$1(this)));
        D3().h().j(getViewLifecycleOwner(), new l0(new IPTVMultiWanInitialSheet$subscribeViewModel$2(this)));
    }

    public void x(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        m();
    }
}
