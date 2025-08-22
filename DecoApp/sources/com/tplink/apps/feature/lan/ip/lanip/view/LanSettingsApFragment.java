package com.tplink.apps.feature.lan.ip.lanip.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.lan.ip.lanip.model.b;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.i;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u0005H\u0014R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/i;", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "data", "Lkotlin/d1;", "E1", "", "y1", "A1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x1", "l1", "g1", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "o", "Lkotlin/p;", "z1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "viewModel", "<init>", "()V", "p", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanSettingsApFragment extends Hilt_LanSettingsApFragment<i> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f32153p = new a((u) null);

    /* renamed from: q  reason: collision with root package name */
    private static c f32154q;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32155o = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanSettingsApFragment$special$$inlined$activityViewModels$default$1(this), new LanSettingsApFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanSettingsApFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApFragment$a;", "", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApFragment;", "a", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final LanSettingsApFragment a() {
            return new LanSettingsApFragment();
        }
    }

    private final void A1() {
        ((i) N0()).f34907l.f22378b.setTitle(getString(c.e.mp_wl_internet_connection));
        ((i) N0()).f34905j.setOnClickListener(new w0(this));
        ((i) N0()).f34899d.setOnClickListener(new x0(this));
    }

    /* access modifiers changed from: private */
    public static final void B1(LanSettingsApFragment lanSettingsApFragment, View view) {
        if (f32154q == null) {
            f32154q = new sb.c();
        }
        if (!f32154q.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(lanSettingsApFragment, "this$0");
            lanSettingsApFragment.z1().u().n(LanSettingsViewModel.f32287w);
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(LanSettingsApFragment lanSettingsApFragment, View view) {
        if (f32154q == null) {
            f32154q = new sb.c();
        }
        if (!f32154q.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanSettingsApFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(lanSettingsApFragment, "this$0");
            lanSettingsApFragment.z1().u().n(LanSettingsViewModel.f32285u);
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void E1(e eVar) {
        if (eVar != null) {
            i iVar = (i) N0();
            iVar.f34898c.setContentText(y1());
            TPTwoLineItemView tPTwoLineItemView = iVar.f34901f;
            b e10 = eVar.e();
            String str = null;
            tPTwoLineItemView.setContentText(e10 != null ? e10.o() : null);
            TPTwoLineItemView tPTwoLineItemView2 = iVar.f34904i;
            b e11 = eVar.e();
            tPTwoLineItemView2.setContentText(e11 != null ? e11.v() : null);
            TPTwoLineItemView tPTwoLineItemView3 = iVar.f34900e;
            b e12 = eVar.e();
            tPTwoLineItemView3.setContentText(e12 != null ? e12.n() : null);
            TPTwoLineItemView tPTwoLineItemView4 = iVar.f34902g;
            b e13 = eVar.e();
            tPTwoLineItemView4.setContentText(e13 != null ? e13.r() : null);
            b e14 = eVar.e();
            String u10 = e14 != null ? e14.u() : null;
            if (u10 == null || u10.length() == 0) {
                TPTwoLineItemView tPTwoLineItemView5 = iVar.f34903h;
                f0.o(tPTwoLineItemView5, "itemSecondaryDns");
                tPTwoLineItemView5.setVisibility(8);
                return;
            }
            TPTwoLineItemView tPTwoLineItemView6 = iVar.f34903h;
            f0.o(tPTwoLineItemView6, "itemSecondaryDns");
            tPTwoLineItemView6.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView7 = iVar.f34903h;
            b e15 = eVar.e();
            if (e15 != null) {
                str = e15.u();
            }
            tPTwoLineItemView7.setContentText(str);
        }
    }

    public static final /* synthetic */ i v1(LanSettingsApFragment lanSettingsApFragment) {
        return (i) lanSettingsApFragment.N0();
    }

    private final int y1() {
        return f0.g(z1().A(), "dynamic") ? c.e.mp_wl_dynamic_ip : c.e.mp_wl_static_ip;
    }

    private final LanSettingsViewModel z1() {
        return (LanSettingsViewModel) this.f32155o.getValue();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((i) N0()).f34907l.f22378b);
        z1().P();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        A1();
        z1().z().j(getViewLifecycleOwner(), new y0(new LanSettingsApFragment$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x1 */
    public i q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i c10 = i.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }
}
