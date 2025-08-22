package com.tplink.apps.feature.lan.ip.lanip.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.f0;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.lan.ip.lanip.model.i;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.g;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/g;", "Lkotlin/d1;", "z1", "Lcom/tplink/apps/data/lan/ip/lanip/model/b;", "ipv4", "G1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E1", "l1", "Landroid/view/View;", "view", "onViewCreated", "onResume", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "F1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class LanIpIpv4Fragment extends Hilt_LanIpIpv4Fragment<g> {

    /* renamed from: p  reason: collision with root package name */
    private static sb.c f32119p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32120o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new LanIpIpv4Fragment$special$$inlined$activityViewModels$default$1(this), new LanIpIpv4Fragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanIpIpv4Fragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv4Fragment f32121a;

        a(LanIpIpv4Fragment lanIpIpv4Fragment) {
            this.f32121a = lanIpIpv4Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            f0<Boolean> j02;
            Boolean bool;
            if (editable == null || editable.length() == 0) {
                LanIpIpv4Fragment.x1(this.f32121a).f34862e.setError((CharSequence) this.f32121a.getString(c.e.mp_wl_lanip_enter_lan_ip));
                this.f32121a.F1().R0(false);
                j02 = this.f32121a.F1().j0();
                bool = Boolean.FALSE;
            } else {
                String obj = editable.toString();
                com.tplink.apps.data.lan.ip.lanip.model.b e10 = this.f32121a.F1().N().e();
                if (kotlin.jvm.internal.f0.g(obj, e10 != null ? e10.o() : null)) {
                    LanIpIpv4Fragment.x1(this.f32121a).f34862e.setError((CharSequence) null);
                    this.f32121a.F1().R0(true);
                    j02 = this.f32121a.F1().j0();
                    bool = Boolean.valueOf(this.f32121a.F1().s());
                } else {
                    LanIpIpv4Fragment.x1(this.f32121a).f34862e.setError((CharSequence) null);
                    this.f32121a.F1().R0(true);
                    j02 = this.f32121a.F1().j0();
                    bool = Boolean.TRUE;
                }
            }
            j02.n(bool);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv4Fragment f32122a;

        b(LanIpIpv4Fragment lanIpIpv4Fragment) {
            this.f32122a = lanIpIpv4Fragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            kotlin.jvm.internal.f0.p(compoundButton, a0.B);
            if (z11) {
                LanIpIpv4Fragment.x1(this.f32122a).f34866i.getActionSwitch().setChecked(z10);
                int i10 = 0;
                LanIpIpv4Fragment.x1(this.f32122a).f34867j.setVisibility(z10 ? 0 : 8);
                TPTwoLineItemView tPTwoLineItemView = LanIpIpv4Fragment.x1(this.f32122a).f34868k;
                if (!z10) {
                    i10 = 8;
                }
                tPTwoLineItemView.setVisibility(i10);
                this.f32122a.F1().C0(z10);
                this.f32122a.F1().j0().n(Boolean.valueOf(this.f32122a.F1().s()));
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpIpv4Fragment f32123a;

        c(LanIpIpv4Fragment lanIpIpv4Fragment) {
            this.f32123a = lanIpIpv4Fragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            f0<Boolean> j02;
            Boolean bool;
            i s10;
            if (editable == null || editable.length() == 0) {
                LanIpIpv4Fragment.x1(this.f32123a).f34867j.setError((CharSequence) this.f32123a.getString(c.e.mp_wl_lanip_enter_lan_ip));
                this.f32123a.F1().U0(false);
                j02 = this.f32123a.F1().j0();
                bool = Boolean.FALSE;
            } else {
                String obj = editable.toString();
                com.tplink.apps.data.lan.ip.lanip.model.b e10 = this.f32123a.F1().N().e();
                if (kotlin.jvm.internal.f0.g(obj, (e10 == null || (s10 = e10.s()) == null) ? null : s10.g())) {
                    LanIpIpv4Fragment.x1(this.f32123a).f34867j.setError((CharSequence) null);
                    this.f32123a.F1().U0(true);
                    j02 = this.f32123a.F1().j0();
                    bool = Boolean.valueOf(this.f32123a.F1().s());
                } else {
                    LanIpIpv4Fragment.x1(this.f32123a).f34867j.setError((CharSequence) null);
                    this.f32123a.F1().U0(true);
                    j02 = this.f32123a.F1().j0();
                    bool = Boolean.TRUE;
                }
            }
            j02.n(bool);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public static final void A1(LanIpIpv4Fragment lanIpIpv4Fragment, View view, boolean z10) {
        kotlin.jvm.internal.f0.p(lanIpIpv4Fragment, "this$0");
        if (z10) {
            return;
        }
        if (!vd.b.j(((g) lanIpIpv4Fragment.N0()).f34862e.getText()) || !vd.b.i(((g) lanIpIpv4Fragment.N0()).f34862e.getText()) || !lanIpIpv4Fragment.F1().B(false, ((g) lanIpIpv4Fragment.N0()).f34862e.getText())) {
            ((g) lanIpIpv4Fragment.N0()).f34862e.setError((CharSequence) lanIpIpv4Fragment.getString(c.e.mp_wl_lanip_invalid_lan_ip));
            lanIpIpv4Fragment.F1().R0(false);
            lanIpIpv4Fragment.F1().j0().n(Boolean.FALSE);
            return;
        }
        ((g) lanIpIpv4Fragment.N0()).f34862e.setError((CharSequence) null);
        lanIpIpv4Fragment.F1().R0(true);
        lanIpIpv4Fragment.F1().w0(((g) lanIpIpv4Fragment.N0()).f34862e.getText());
        lanIpIpv4Fragment.F1().j0().n(Boolean.valueOf(lanIpIpv4Fragment.F1().s()));
    }

    /* access modifiers changed from: private */
    public static final void B1(LanIpIpv4Fragment lanIpIpv4Fragment, View view) {
        if (f32119p == null) {
            f32119p = new sb.c();
        }
        if (!f32119p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment", "addListener$lambda$3", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(lanIpIpv4Fragment, "this$0");
            Bundle bundle = new Bundle();
            bundle.putBoolean(SubnetMaskFragment.f32173u, false);
            f.a(lanIpIpv4Fragment).W(c.b.action_lanIpFragment_to_subnetMaskFragment, bundle);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x005b, code lost:
        r0 = r0.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void C1(com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv4Fragment r3, android.view.View r4, boolean r5) {
        /*
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r4)
            if (r5 != 0) goto L_0x00da
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            java.lang.String r4 = r4.getText()
            boolean r4 = vd.b.j(r4)
            r5 = 0
            if (r4 == 0) goto L_0x00b5
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            java.lang.String r4 = r4.getText()
            boolean r4 = vd.b.i(r4)
            if (r4 == 0) goto L_0x00b5
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r3.F1()
            t1.c r0 = r3.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34867j
            java.lang.String r0 = r0.getText()
            r1 = 1
            boolean r4 = r4.B(r1, r0)
            if (r4 != 0) goto L_0x0044
            goto L_0x00b5
        L_0x0044:
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            java.lang.String r4 = r4.getText()
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r3.F1()
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.U()
            r2 = 0
            if (r0 == 0) goto L_0x0066
            com.tplink.apps.data.lan.ip.lanip.model.b r0 = r0.e()
            if (r0 == 0) goto L_0x0066
            java.lang.String r0 = r0.o()
            goto L_0x0067
        L_0x0066:
            r0 = r2
        L_0x0067:
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r4 == 0) goto L_0x0078
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            int r0 = com.tplink.apps.feature.ip.c.e.mp_wl_lanip_second_lan_ip_cannot_same
            goto L_0x00bf
        L_0x0078:
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            r4.setError((java.lang.CharSequence) r2)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r3.F1()
            r4.U0(r1)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r3.F1()
            t1.c r5 = r3.N0()
            s7.g r5 = (s7.g) r5
            com.tplink.design.text.TPTextField r5 = r5.f34867j
            java.lang.String r5 = r5.getText()
            r4.D0(r5)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r3.F1()
            androidx.lifecycle.f0 r4 = r4.j0()
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r3 = r3.F1()
            boolean r3 = r3.s()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4.n(r3)
            goto L_0x00da
        L_0x00b5:
            t1.c r4 = r3.N0()
            s7.g r4 = (s7.g) r4
            com.tplink.design.text.TPTextField r4 = r4.f34867j
            int r0 = com.tplink.apps.feature.ip.c.e.mp_wl_lanip_invalid_lan_ip
        L_0x00bf:
            java.lang.String r0 = r3.getString(r0)
            r4.setError((java.lang.CharSequence) r0)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r4 = r3.F1()
            r4.U0(r5)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r3 = r3.F1()
            androidx.lifecycle.f0 r3 = r3.j0()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.n(r4)
        L_0x00da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv4Fragment.C1(com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv4Fragment, android.view.View, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void D1(LanIpIpv4Fragment lanIpIpv4Fragment, View view) {
        if (f32119p == null) {
            f32119p = new sb.c();
        }
        if (!f32119p.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanIpIpv4Fragment", "addListener$lambda$5", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(lanIpIpv4Fragment, "this$0");
            Bundle bundle = new Bundle();
            bundle.putBoolean(SubnetMaskFragment.f32173u, true);
            f.a(lanIpIpv4Fragment).W(c.b.action_lanIpFragment_to_subnetMaskFragment, bundle);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (kotlin.text.StringsKt__StringsKt.V2(r0, ":", false, 2, (java.lang.Object) null) == true) goto L_0x0014;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G1(com.tplink.apps.data.lan.ip.lanip.model.b r11) {
        /*
            r10 = this;
            java.lang.String r0 = r11.p()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x0013
            java.lang.String r3 = ":"
            r4 = 2
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r0, r3, r2, r4, r1)
            r3 = 1
            if (r0 != r3) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r3 = r2
        L_0x0014:
            if (r3 == 0) goto L_0x0030
            java.lang.String r4 = r11.p()
            if (r4 == 0) goto L_0x0027
            java.lang.String r5 = ":"
            java.lang.String r6 = "-"
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r1 = kotlin.text.u.k2(r4, r5, r6, r7, r8, r9)
        L_0x0027:
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34864g
            goto L_0x003c
        L_0x0030:
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34864g
            java.lang.String r1 = r11.p()
        L_0x003c:
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34862e
            java.lang.String r1 = r11.o()
            r0.setText(r1)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r10.F1()
            boolean r0 = r0.i0()
            java.lang.String r1 = "viewBinding.lanIpTf"
            java.lang.String r3 = "viewBinding.lanIpReadOnlyItem"
            r4 = 8
            if (r0 == 0) goto L_0x00a4
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34862e
            kotlin.jvm.internal.f0.o(r0, r1)
            r0.setVisibility(r4)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34869l
            r0.setClickable(r2)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34869l
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r4)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34861d
            kotlin.jvm.internal.f0.o(r0, r3)
            r0.setVisibility(r2)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34861d
            java.lang.String r1 = r11.o()
            r0.setContentText((java.lang.String) r1)
            goto L_0x00c0
        L_0x00a4:
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34861d
            kotlin.jvm.internal.f0.o(r0, r3)
            r0.setVisibility(r4)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34862e
            kotlin.jvm.internal.f0.o(r0, r1)
            r0.setVisibility(r2)
        L_0x00c0:
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34869l
            java.lang.String r1 = r11.v()
            r0.setContentText((java.lang.String) r1)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f34865h
            java.lang.Boolean r1 = r11.t()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x00e5
            r1 = r2
            goto L_0x00e6
        L_0x00e5:
            r1 = r4
        L_0x00e6:
            r0.setVisibility(r1)
            com.tplink.apps.data.lan.ip.lanip.model.i r11 = r11.s()
            if (r11 == 0) goto L_0x01c9
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34866i
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            java.lang.Boolean r1 = r11.f()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            r0.setChecked(r1)
            java.lang.Boolean r0 = r11.f()
            if (r0 == 0) goto L_0x011b
            boolean r0 = r0.booleanValue()
            t1.c r1 = r10.N0()
            s7.g r1 = (s7.g) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f34866i
            r1.K(r0)
        L_0x011b:
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34867j
            java.lang.Boolean r1 = r11.f()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x012f
            r1 = r2
            goto L_0x0130
        L_0x012f:
            r1 = r4
        L_0x0130:
            r0.setVisibility(r1)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.text.TPTextField r0 = r0.f34867j
            java.lang.String r1 = r11.g()
            r0.setText(r1)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34868k
            java.lang.Boolean r1 = r11.f()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x0156
            r1 = r2
            goto L_0x0157
        L_0x0156:
            r1 = r4
        L_0x0157:
            r0.setVisibility(r1)
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34868k
            java.lang.String r1 = r11.h()
            r0.setContentText((java.lang.String) r1)
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r0 = r10.F1()
            boolean r0 = r0.i0()
            if (r0 == 0) goto L_0x01c9
            t1.c r0 = r10.N0()
            s7.g r0 = (s7.g) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f34866i
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setVisibility(r4)
            java.lang.Boolean r11 = r11.f()
            boolean r11 = kotlin.jvm.internal.f0.g(r11, r3)
            if (r11 == 0) goto L_0x0197
            t1.c r11 = r10.N0()
            s7.g r11 = (s7.g) r11
            com.tplink.design.list.TPTwoLineItemView r11 = r11.f34866i
            int r0 = com.tplink.apps.design.c.k.common_on
            goto L_0x01a1
        L_0x0197:
            t1.c r11 = r10.N0()
            s7.g r11 = (s7.g) r11
            com.tplink.design.list.TPTwoLineItemView r11 = r11.f34866i
            int r0 = com.tplink.apps.design.c.k.common_off
        L_0x01a1:
            r11.setContentText((int) r0)
            t1.c r11 = r10.N0()
            s7.g r11 = (s7.g) r11
            com.tplink.design.text.TPTextField r11 = r11.f34867j
            r11.setEnabled(r2)
            t1.c r11 = r10.N0()
            s7.g r11 = (s7.g) r11
            com.tplink.design.list.TPTwoLineItemView r11 = r11.f34868k
            r11.setClickable(r2)
            t1.c r11 = r10.N0()
            s7.g r11 = (s7.g) r11
            com.tplink.design.list.TPTwoLineItemView r11 = r11.f34868k
            android.widget.ImageView r11 = r11.getEndIcon()
            r11.setVisibility(r4)
        L_0x01c9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.LanIpIpv4Fragment.G1(com.tplink.apps.data.lan.ip.lanip.model.b):void");
    }

    /* access modifiers changed from: private */
    public static final void H1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ g x1(LanIpIpv4Fragment lanIpIpv4Fragment) {
        return (g) lanIpIpv4Fragment.N0();
    }

    private final void z1() {
        EditText editText = ((g) N0()).f34862e.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new u(this));
        }
        ((g) N0()).f34862e.addTextChangedListener(new a(this));
        ((g) N0()).f34869l.setOnClickListener(new v(this));
        ((g) N0()).f34866i.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
        EditText editText2 = ((g) N0()).f34867j.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new w(this));
        }
        ((g) N0()).f34867j.addTextChangedListener(new c(this));
        ((g) N0()).f34868k.setOnClickListener(new x(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(layoutInflater, "inflater");
        g d10 = g.d(layoutInflater, viewGroup, false);
        kotlin.jvm.internal.f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final LanIpViewModel F1() {
        return (LanIpViewModel) this.f32120o.getValue();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1().Z().j(getViewLifecycleOwner(), new y(new LanIpIpv4Fragment$subscribeViewModel$1(this)));
    }

    public void onResume() {
        f0<Boolean> j02;
        Boolean valueOf;
        super.onResume();
        F1().L0();
        com.tplink.apps.data.lan.ip.lanip.model.b e10 = F1().N().e();
        if (e10 != null) {
            G1(e10);
        }
        if (!LanIpViewModel.C(F1(), false, (String) null, 2, (Object) null)) {
            ((g) N0()).f34862e.setError((CharSequence) getString(c.e.mp_wl_lanip_invalid_lan_ip));
            F1().R0(false);
        } else if (F1().E()) {
            ((g) N0()).f34867j.setError((CharSequence) getString(c.e.mp_wl_lanip_invalid_lan_ip));
        } else {
            j02 = F1().j0();
            valueOf = Boolean.valueOf(F1().s());
            j02.n(valueOf);
        }
        j02 = F1().j0();
        valueOf = Boolean.FALSE;
        j02.n(valueOf);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(view, "view");
        super.onViewCreated(view, bundle);
        z1();
    }
}
