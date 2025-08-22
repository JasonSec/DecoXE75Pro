package com.tplink.apps.feature.parentalcontrols.athome.view.family;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import b7.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.p2;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.t1;
import g8.v0;
import g8.x0;
import g8.z0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ParentControlFamilySettingFragment extends b<t1> {
    private static final List<String> P7 = new ArrayList();
    public static final String P9 = "family_time_bean";
    public static final String S7 = "family_time_mode";

    /* renamed from: cc  reason: collision with root package name */
    public static final String f36568cc = "mode_duration";

    /* renamed from: dc  reason: collision with root package name */
    public static final String f36569dc = "mode_setting";

    /* renamed from: pc  reason: collision with root package name */
    public static final String f36570pc = "mode_count_down";

    /* renamed from: sa  reason: collision with root package name */
    public static final String f36571sa = "family_time_selected_devices";
    private final List<String> E3 = new ArrayList();
    private boolean E4 = false;
    private FamilyTime G5;
    private c G6;
    private p2 M3;
    private CountDownTimer M4;
    private int M5 = 2;
    /* access modifiers changed from: private */
    public v0 O2;
    private int S4 = 120;
    private ParentControlFamilyTimeViewModel V2;

    /* renamed from: w3  reason: collision with root package name */
    private String f36572w3 = f36569dc;

    /* renamed from: x2  reason: collision with root package name */
    private x0 f36573x2;

    /* renamed from: y2  reason: collision with root package name */
    private z0 f36574y2;

    class a extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f36575a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, int i10) {
            super(j10, j11);
            this.f36575a = i10;
        }

        public void onFinish() {
            ParentControlFamilySettingFragment.this.N3();
            ParentControlFamilySettingFragment.this.q4(false);
        }

        public void onTick(long j10) {
            int i10 = (int) (j10 / ((long) this.f36575a));
            ParentControlFamilySettingFragment.this.O2.f47676d.setText(b.B(i10));
            ParentControlFamilySettingFragment.this.O2.f47674b.setProgress(i10 / 60);
        }
    }

    /* access modifiers changed from: private */
    public void N3() {
        CountDownTimer countDownTimer = this.M4;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.M4 = null;
        }
    }

    private void O3(int i10, long j10) {
        long j11 = (long) 1000;
        a aVar = new a((j10 > System.currentTimeMillis() / 1000 ? j10 - (System.currentTimeMillis() / 1000) : i10 > 0 ? ((long) i10) * 60 : 0) * j11, j11, 1000);
        this.M4 = aVar;
        aVar.start();
    }

    /* access modifiers changed from: private */
    public void P3() {
        String str = this.f36572w3;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -999580748:
                if (str.equals(f36569dc)) {
                    c10 = 0;
                    break;
                }
                break;
            case -53908304:
                if (str.equals(f36568cc)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1761584622:
                if (str.equals(f36570pc)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 2:
                this.V2.M();
                break;
            case 1:
                break;
            default:
                return;
        }
        dismiss();
    }

    private String Q3(int i10) {
        String str = P7.get(i10);
        if (str == null) {
            return Integer.toString(2);
        }
        if (i10 == 1) {
            return getString(c.h.parent_control_hour_single, str);
        }
        return getString(c.k.family_care_hour_plural, str);
    }

    private int R3(int i10) {
        int i11 = i10 / 60;
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        if (i11 != 4) {
            return i11 != 6 ? 2 : 4;
        }
        return 3;
    }

    private void S3() {
        ParentControlFamilyDeviceFragment R3 = ParentControlFamilyDeviceFragment.R3(ParentControlFamilyDeviceFragment.G5, this.E3);
        R3.S3(new q(this));
        R3.show(getParentFragmentManager(), ParentControlFamilyDeviceFragment.class.getName());
    }

    private void T3(FamilyTime familyTime) {
        if (familyTime != null) {
            this.S4 = familyTime.getTimeValue();
            this.E3.clear();
            if (familyTime.getClientList() != null) {
                this.E3.addAll(familyTime.getClientList());
            }
            this.M3.o(this.V2.q(this.E3));
            q4(familyTime.isEnable());
            if (familyTime.isEnable()) {
                this.f36572w3 = f36570pc;
                this.O2.f47674b.setMax(familyTime.getTimeValue());
                O3(familyTime.getRemainingTimeValue(), familyTime.getEndTimestampValue());
            } else {
                N3();
            }
            ((t1) this.Y).f47629d.setEnabled(!this.E3.isEmpty());
            int R3 = R3(familyTime.getTimeValue());
            this.M5 = R3;
            this.f36574y2.f47761h.setSelectedPosition(R3);
            this.f36574y2.f47760g.setContentText(Q3(this.M5));
            return;
        }
        this.f36572w3 = f36569dc;
        this.S4 = 120;
    }

    private void U3() {
        List<String> list = P7;
        list.clear();
        list.add("0.5");
        list.add(TerminalMeta.ANDROID);
        list.add("2");
        list.add(TerminalMeta.IPAD);
        list.add("6");
        this.f36573x2.f47722b.setData(list);
        this.f36574y2.f47761h.setData(list);
        if (getArguments() != null) {
            if (getArguments().containsKey(S7)) {
                this.f36572w3 = getArguments().getString(S7);
            }
            if (getArguments().containsKey(P9)) {
                this.f36572w3 = f36569dc;
                this.G5 = (FamilyTime) getArguments().getSerializable(P9);
            }
        }
        if (f36568cc.equals(this.f36572w3)) {
            this.E3.clear();
            this.E3.addAll(this.V2.u());
        }
    }

    private void V3() {
        ((t1) this.Y).f47630e.setText(c.h.parent_control_family_duration_title);
        this.f36573x2.f47722b.setFocusable(true);
        this.f36573x2.f47722b.setSelectedPosition(this.M5);
        TPWheelView tPWheelView = this.f36573x2.f47722b;
        tPWheelView.setContentDescription(Q3(this.M5) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f36573x2.f47722b.getRightText());
        this.f36573x2.f47722b.setOnItemSelectedListener(new k(this));
    }

    private void W3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        a2(false);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_next));
        S1(Integer.valueOf(c.e.sheet_parent_control_family));
        m2(new o(this));
        w2(new p(this));
    }

    private void X3() {
        ((t1) this.Y).f47630e.setText(c.h.family_care_family_time);
        this.f36574y2.f47760g.setContentText(Q3(this.M5));
        this.f36574y2.f47760g.setOnClickListener(new s(this));
        this.f36574y2.f47761h.setSelectedPosition(this.M5);
        n4(this.f36574y2.f47761h);
        TPWheelView tPWheelView = this.f36574y2.f47761h;
        tPWheelView.setContentDescription(Q3(this.M5) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f36574y2.f47761h.getRightText());
        this.f36574y2.f47761h.setOnItemSelectedListener(new t(this));
        this.M3.o(this.V2.q(this.E3));
        this.f36574y2.f47757d.setAdapter(this.M3);
        this.M3.n(new u(this));
        this.f36574y2.f47755b.setOnClickListener(new v(this));
        ((t1) this.Y).f47629d.setOnClickListener(new w(this));
        ((t1) this.Y).f47629d.setEnabled(!this.E3.isEmpty());
    }

    private void Y3() {
        ((t1) this.Y).f47630e.setVisibility(0);
        int i10 = 8;
        this.f36573x2.getRoot().setVisibility(f36568cc.equals(this.f36572w3) ? 0 : 8);
        this.f36574y2.getRoot().setVisibility((f36570pc.equals(this.f36572w3) || f36569dc.equals(this.f36572w3)) ? 0 : 8);
        Button button = ((t1) this.Y).f47629d;
        if (f36570pc.equals(this.f36572w3) || f36569dc.equals(this.f36572w3)) {
            i10 = 0;
        }
        button.setVisibility(i10);
        this.M3 = new p2();
        String str = this.f36572w3;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -999580748:
                if (str.equals(f36569dc)) {
                    c10 = 0;
                    break;
                }
                break;
            case -53908304:
                if (str.equals(f36568cc)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1761584622:
                if (str.equals(f36570pc)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i2(Boolean.TRUE);
                X3();
                FamilyTime familyTime = this.G5;
                if (familyTime != null) {
                    T3(familyTime);
                    break;
                }
                break;
            case 1:
                i2(Boolean.FALSE);
                V3();
                break;
            case 2:
                i2(Boolean.TRUE);
                q4(this.E4);
                break;
        }
        this.O2.f47674b.setIndicatorColor(P2(N2()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(List list) {
        this.E3.clear();
        this.E3.addAll(list);
        this.M3.o(this.V2.q(this.E3));
        ((t1) this.Y).f47629d.setEnabled(!this.E3.isEmpty());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.M5 = i10;
        n4(this.f36573x2.f47722b);
        TPWheelView tPWheelView = this.f36573x2.f47722b;
        tPWheelView.setContentDescription(Q3(i10) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f36573x2.f47722b.getRightText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4() {
        if (f36568cc.equals(this.f36572w3)) {
            this.f36572w3 = f36569dc;
        }
        Y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilySettingFragment", "lambda$initSettingView$5", new Object[]{view}))) {
            this.f36574y2.f47760g.getItemViewHelper().R(true);
            this.f36574y2.f47761h.setVisibility(0);
            this.f36574y2.f47761h.setFocusable(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.M5 = i10;
        this.f36574y2.f47760g.setContentText(Q3(i10));
        n4(this.f36574y2.f47761h);
        TPWheelView tPWheelView = this.f36574y2.f47761h;
        tPWheelView.setContentDescription(Q3(i10) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f36574y2.f47761h.getRightText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilySettingFragment", "lambda$initSettingView$7", new Object[]{view}))) {
            o4((ClientSampleModel) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilySettingFragment", "lambda$initSettingView$8", new Object[]{view}))) {
            S3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/family/ParentControlFamilySettingFragment", "lambda$initSettingView$9", new Object[]{view}))) {
            this.f36572w3 = f36570pc;
            int round = Math.round(Float.parseFloat(P7.get(this.M5)) * 60.0f);
            this.S4 = round;
            if (this.E4) {
                this.V2.O();
            } else {
                this.V2.N(round);
            }
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(ClientSampleModel clientSampleModel, DialogInterface dialogInterface, int i10) {
        this.E3.remove(clientSampleModel.T());
        this.V2.L(this.E3);
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && bool.booleanValue()) {
            q4(true);
            this.O2.f47674b.setMax(this.S4);
            O3(this.S4, 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && bool.booleanValue()) {
            q4(false);
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && bool.booleanValue()) {
            this.M3.o(this.V2.q(this.E3));
            ((t1) this.Y).f47629d.setEnabled(!this.E3.isEmpty());
        }
    }

    public static ParentControlFamilySettingFragment l4(FamilyTime familyTime) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(P9, familyTime);
        ParentControlFamilySettingFragment parentControlFamilySettingFragment = new ParentControlFamilySettingFragment();
        parentControlFamilySettingFragment.setArguments(bundle);
        return parentControlFamilySettingFragment;
    }

    public static ParentControlFamilySettingFragment m4(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(S7, str);
        ParentControlFamilySettingFragment parentControlFamilySettingFragment = new ParentControlFamilySettingFragment();
        parentControlFamilySettingFragment.setArguments(bundle);
        return parentControlFamilySettingFragment;
    }

    private void n4(TPWheelView tPWheelView) {
        if (tPWheelView.getSelectedItem() == null) {
            tPWheelView.setSelectedPosition(2);
            tPWheelView.setRightText(getString(c.k.common_hours));
            return;
        }
        tPWheelView.setRightText(getString(this.M5 == 1 ? c.k.speedtest_unit_hour : c.k.common_hours));
    }

    private void o4(ClientSampleModel clientSampleModel) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(b7.a.b(requireContext(), clientSampleModel.V(), clientSampleModel.c0())).B(c.k.common_remove, new r(this, clientSampleModel)).O();
    }

    private void p4() {
        this.V2.B().j(this, new l(this));
        this.V2.C().j(this, new m(this));
        this.V2.z().j(this, new n(this));
    }

    /* access modifiers changed from: private */
    public void q4(boolean z10) {
        this.E4 = z10;
        ((t1) this.Y).f47629d.setText(z10 ? c.k.thermostat_stop : c.h.family_care_family_time_start);
        int i10 = 8;
        this.f36574y2.f47759f.setVisibility(z10 ? 8 : 0);
        this.f36574y2.f47758e.setVisibility(z10 ? 8 : 0);
        this.f36574y2.f47755b.setVisibility(z10 ? 8 : 0);
        ConstraintLayout constraintLayout = this.O2.f47675c;
        if (z10) {
            i10 = 0;
        }
        constraintLayout.setVisibility(i10);
        this.M3.h(z10);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        W3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: M3 */
    public t1 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        return t1.a(view);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        P3();
        return true;
    }

    public void onDismiss(@NotNull @NonNull DialogInterface dialogInterface) {
        N3();
        if (f36569dc.equals(this.f36572w3) || f36570pc.equals(this.f36572w3)) {
            this.V2.M();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        T t10 = this.Y;
        this.f36573x2 = ((t1) t10).f47627b;
        z0 z0Var = ((t1) t10).f47628c;
        this.f36574y2 = z0Var;
        this.O2 = z0Var.f47762i;
        Fragment requireParentFragment = requireParentFragment();
        if (requireParentFragment.getParentFragment() != null) {
            requireParentFragment = requireParentFragment.getParentFragment();
        }
        this.V2 = (ParentControlFamilyTimeViewModel) new w0(requireParentFragment).a(ParentControlFamilyTimeViewModel.class);
        U3();
        Y3();
        p4();
    }
}
