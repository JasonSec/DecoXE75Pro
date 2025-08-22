package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.h;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u001a\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceStatusFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lj7/h;", "Lkotlin/d1;", "L3", "M3", "W3", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "period", "Y3", "Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "progress", "X3", "P3", "", "J3", "K3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H3", "q3", "L2", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "x2", "Lkotlin/p;", "I3", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "mViewModel", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "y2", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "mEcoDevice", "O2", "Ljava/lang/String;", "mDeviceId", "<init>", "()V", "V2", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoDeviceStatusFragment extends Hilt_EcoDeviceStatusFragment<h> {
    @NotNull
    public static final String E3 = "device_id";
    private static c M3 = null;
    @NotNull
    public static final a V2 = new a((u) null);
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final String f30706w3 = "MAC : ";
    @NotNull
    private String O2 = "";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f30707x2 = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoDeviceStatusFragment$special$$inlined$activityViewModels$default$1(this), new EcoDeviceStatusFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoDeviceStatusFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private EcoModeDeviceItem f30708y2;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceStatusFragment$a;", "", "", "deviceId", "Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceStatusFragment;", "a", "DEVICE_ID", "Ljava/lang/String;", "MAC", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoDeviceStatusFragment a(@NotNull String str) {
            f0.p(str, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putString("device_id", str);
            EcoDeviceStatusFragment ecoDeviceStatusFragment = new EcoDeviceStatusFragment();
            ecoDeviceStatusFragment.setArguments(bundle);
            return ecoDeviceStatusFragment;
        }
    }

    private final EcoModeViewModel I3() {
        return (EcoModeViewModel) this.f30707x2.getValue();
    }

    private final String J3() {
        EcoModeDeviceItem ecoModeDeviceItem = this.f30708y2;
        boolean z10 = false;
        if (ecoModeDeviceItem != null && ecoModeDeviceItem.isEcoLevel1()) {
            z10 = true;
        }
        String string = getString(z10 ? c.h.mp_ad_eco_mode_v2_skip_current_message : c.h.mp_ad_eco_mode_v2_skip_l2l3_message);
        f0.o(string, "getString(\n            i…e\n            }\n        )");
        return string;
    }

    private final void K3() {
        I3().x2(this.O2);
        Bundle bundle = new Bundle();
        bundle.putString("device_id", this.O2);
        f.a(this).W(c.e.action_ecoModeSettingsFragment_to_ecoDeviceSettingFragment, bundle);
    }

    private final void L3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("device_id", "");
            f0.o(string, "it.getString(DEVICE_ID, \"\")");
            this.O2 = string;
        }
    }

    /* access modifiers changed from: private */
    public final void M3() {
        float f10;
        int i10;
        EcoScheduleStatusView ecoScheduleStatusView;
        EcoModeDeviceItem j12 = I3().j1(this.O2);
        this.f30708y2 = j12;
        if (j12 != null) {
            ((h) Y2()).f33347c.setLabelText(j12.isMaster() ? getString(c.k.common_main_deco) : null);
            ((h) Y2()).f33347c.setTitleText(j12.getDeviceName());
            TPTwoLineItemView tPTwoLineItemView = ((h) Y2()).f33347c;
            tPTwoLineItemView.setContentText(f30706w3 + j12.getMac());
            if (j12.getDeviceModelResId() != -1) {
                if (f0.g(j12.isActive(), Boolean.TRUE)) {
                    ((h) Y2()).f33347c.setStartIcon((Drawable) new tb.a(e.a.b(requireContext(), j12.getDeviceModelResId()), e.a.b(requireContext(), c.d.mp_ad_device_in_eco), com.tplink.libtputility.platform.a.b(getContext(), 24.0f)));
                } else {
                    ((h) Y2()).f33347c.setStartIcon(j12.getDeviceModelResId());
                }
            }
            TextView textView = ((h) Y2()).f33355k;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            textView.setText(com.tplink.apps.feature.ecomode.advanced.widget.a.i(j12, requireContext));
            TextView textView2 = ((h) Y2()).f33354j;
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            textView2.setText(com.tplink.apps.feature.ecomode.advanced.widget.a.x(j12, requireContext2, I3().k1(), I3().n2()));
            W3();
            EcoScheduleStatusView ecoScheduleStatusView2 = ((h) Y2()).f33356l;
            f0.o(ecoScheduleStatusView2, "viewBinding.statusView");
            EcoScheduleStatusView.a0(ecoScheduleStatusView2, j12.getDeviceConfigureType(), (List) null, 0, false, false, 16, (Object) null);
        }
        Calendar deviceCalendar = I3().k1().getDeviceCalendar();
        ((h) Y2()).f33356l.X(I3().b1(deviceCalendar));
        if (deviceCalendar.get(12) % 60 < 15) {
            ecoScheduleStatusView = ((h) Y2()).f33356l;
            i10 = deviceCalendar.get(11);
            f10 = 0.0f;
        } else {
            ecoScheduleStatusView = ((h) Y2()).f33356l;
            i10 = deviceCalendar.get(11) + 1;
            f10 = 4.0f;
        }
        ecoScheduleStatusView.f0(i10, f10);
        ((h) Y2()).f33356l.g0(deviceCalendar.get(11), deviceCalendar.get(12));
        ((h) Y2()).f33353i.setOnClickListener(new b0(this));
        ((h) Y2()).f33350f.setOnClickListener(new c0(this));
        TextView textView3 = ((h) Y2()).f33355k;
        f0.o(textView3, "viewBinding.statusTitle");
        g.g(textView3).t();
        TPUnderlineButton tPUnderlineButton = ((h) Y2()).f33353i;
        f0.o(tPUnderlineButton, "viewBinding.skipButton");
        g.g(tPUnderlineButton).g();
    }

    /* access modifiers changed from: private */
    public static final void N3(EcoDeviceStatusFragment ecoDeviceStatusFragment, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceStatusFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(ecoDeviceStatusFragment, "this$0");
            ecoDeviceStatusFragment.P3();
        }
    }

    /* access modifiers changed from: private */
    public static final void O3(EcoDeviceStatusFragment ecoDeviceStatusFragment, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceStatusFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(ecoDeviceStatusFragment, "this$0");
            ecoDeviceStatusFragment.K3();
        }
    }

    private final void P3() {
        String str;
        b bVar = new b(requireContext());
        EcoModeDeviceItem ecoModeDeviceItem = this.f30708y2;
        boolean z10 = false;
        b D0 = bVar.J(ecoModeDeviceItem != null ? f0.g(ecoModeDeviceItem.isActive(), Boolean.TRUE) : false ? c.h.mp_ad_eco_mode_skip_current : c.h.mp_ad_eco_mode_skip_next);
        EcoModeDeviceItem ecoModeDeviceItem2 = this.f30708y2;
        if (ecoModeDeviceItem2 != null) {
            z10 = f0.g(ecoModeDeviceItem2.isActive(), Boolean.TRUE);
        }
        if (z10) {
            str = J3();
        } else {
            EcoModeDeviceItem ecoModeDeviceItem3 = this.f30708y2;
            if (ecoModeDeviceItem3 != null) {
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                str = com.tplink.apps.feature.ecomode.advanced.widget.a.C(ecoModeDeviceItem3, requireContext, I3().k1());
            } else {
                str = null;
            }
        }
        D0.n(str).B(c.k.common_skip, new z(this)).r(c.k.common_cancel, new a0()).O();
    }

    /* access modifiers changed from: private */
    public static final void Q3(EcoDeviceStatusFragment ecoDeviceStatusFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoDeviceStatusFragment, "this$0");
        ecoDeviceStatusFragment.I3().i4(ecoDeviceStatusFragment.O2);
    }

    /* access modifiers changed from: private */
    public static final void R3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void S3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void W3() {
        EcoModeDeviceItem ecoModeDeviceItem = this.f30708y2;
        if (ecoModeDeviceItem != null) {
            int deviceConfigureType = ecoModeDeviceItem.getDeviceConfigureType();
            int i10 = 0;
            if (deviceConfigureType == 5) {
                ((h) Y2()).f33354j.setVisibility(0);
                ((h) Y2()).f33352h.setVisibility(8);
                ((h) Y2()).f33353i.setVisibility(8);
                ((h) Y2()).f33348d.setVisibility(0);
            } else if (deviceConfigureType != 6) {
                if (deviceConfigureType != 7) {
                    ((h) Y2()).f33354j.setVisibility(0);
                } else {
                    ((h) Y2()).f33354j.setVisibility(8);
                }
                ((h) Y2()).f33352h.setVisibility(8);
                ((h) Y2()).f33353i.setVisibility(8);
                ((h) Y2()).f33348d.setVisibility(8);
            } else {
                ((h) Y2()).f33354j.setVisibility(0);
                ((h) Y2()).f33348d.setVisibility(0);
                TPUnderlineButton tPUnderlineButton = ((h) Y2()).f33353i;
                Boolean isActive = ecoModeDeviceItem.isActive();
                Boolean bool = Boolean.TRUE;
                tPUnderlineButton.setText(f0.g(isActive, bool) ? c.h.mp_ad_eco_mode_skip_current : c.h.mp_ad_eco_mode_skip_next);
                ((h) Y2()).f33353i.setVisibility((!f0.g(ecoModeDeviceItem.getCanSkip(), bool) || I3().k1().isHideSkip()) ? 8 : 0);
                ScheduleProgressView scheduleProgressView = ((h) Y2()).f33352h;
                if (!f0.g(ecoModeDeviceItem.isActive(), bool)) {
                    i10 = 8;
                }
                scheduleProgressView.setVisibility(i10);
                if (f0.g(ecoModeDeviceItem.isActive(), bool)) {
                    EcoModeViewModel I3 = I3();
                    String str = this.O2;
                    Context requireContext = requireContext();
                    f0.o(requireContext, "requireContext()");
                    I3.P0(str, requireContext);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void X3(com.tplink.apps.feature.ecomode.advanced.bean.a aVar) {
        Float f10;
        Integer h10;
        if (aVar != null) {
            if (aVar.h() == null || aVar.j() == null || ((h10 = aVar.h()) != null && h10.intValue() == 0)) {
                f10 = null;
            } else {
                Integer h11 = aVar.h();
                f0.m(h11);
                Integer h12 = aVar.h();
                f0.m(h12);
                Integer j10 = aVar.j();
                f0.m(j10);
                f10 = Float.valueOf(((float) h11.intValue()) / (((float) h12.intValue()) + ((float) j10.intValue())));
            }
            ((h) Y2()).f33352h.c(aVar.g(), aVar.i(), f10);
        }
    }

    /* access modifiers changed from: private */
    public final void Y3(com.tplink.apps.data.ecomode.advanced.model.c cVar) {
        if (cVar != null) {
            ((h) Y2()).f33356l.d0(cVar.h(), cVar.i());
            ((h) Y2()).f33356l.Y(cVar.j());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H3 */
    public h G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        h a10 = h.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        U1(Boolean.FALSE);
        S1(Integer.valueOf(c.f.mp_ad_fragment_eco_device_status));
        C2(Integer.valueOf(c.h.mp_ad_eco_power_usage_status));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        L3();
        M3();
        androidx.lifecycle.f0 f0Var = I3().d1().get(this.O2);
        if (f0Var != null) {
            f0Var.j(getViewLifecycleOwner(), new v(new EcoDeviceStatusFragment$subscribeViewModel$1(this)));
        }
        I3().l1().j(getViewLifecycleOwner(), new w(new EcoDeviceStatusFragment$subscribeViewModel$2(this)));
        SingleLiveEvent2<com.tplink.apps.feature.ecomode.advanced.bean.a> T1 = I3().T1();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        T1.j(viewLifecycleOwner, new x(new EcoDeviceStatusFragment$subscribeViewModel$3(this)));
        I3().c1().j(getViewLifecycleOwner(), new y(EcoDeviceStatusFragment$subscribeViewModel$4.f30709a));
        I3().e1(this.O2);
    }
}
