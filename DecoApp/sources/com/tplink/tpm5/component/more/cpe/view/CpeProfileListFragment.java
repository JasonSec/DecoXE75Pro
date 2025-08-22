package com.tplink.tpm5.component.more.cpe.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.b0;
import com.tplink.tpm5.component.more.cpe.viewmodel.z0;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshIspProfileUpdateFragment;
import gk.xn;
import java.util.List;
import nk.b;
import sb.c;
import sb.d;

public class CpeProfileListFragment extends TPModalBottomSheet {
    protected int X = -1;
    private int Y = 0;
    private h Z;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public b0 f62075b1;

    /* renamed from: i1  reason: collision with root package name */
    private z0 f62076i1;

    /* renamed from: v1  reason: collision with root package name */
    private xn f62077v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f62078x1;

    class a implements h.b {
        a() {
        }

        public void a() {
            if (CpeProfileListFragment.this.f62075b1.B()) {
                CpeProfileListFragment.this.b3();
            } else {
                CpeProfileListFragment.this.c3((CpeProfileBean) null);
            }
        }

        public void b(View view) {
            if (CpeProfileListFragment.this.f62075b1.B()) {
                CpeProfileListFragment.this.b3();
                return;
            }
            CpeProfileListFragment.this.S2((CpeProfileBean) view.getTag());
        }

        public void c(View view) {
            if (CpeProfileListFragment.this.f62075b1.B()) {
                CpeProfileListFragment.this.b3();
            } else {
                CpeProfileListFragment.this.f62075b1.C0((CpeProfileBean) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public void S2(CpeProfileBean cpeProfileBean) {
        if ("isp".equals(cpeProfileBean.getType())) {
            IspCpeProfileFragment.S2(cpeProfileBean).show(getChildFragmentManager(), IspCpeProfileFragment.class.getName());
        } else {
            c3(cpeProfileBean);
        }
    }

    /* access modifiers changed from: private */
    public void T2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    /* access modifiers changed from: private */
    public void U2(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            this.X = intValue;
            this.Z.n(Integer.valueOf(intValue));
        }
    }

    /* access modifiers changed from: private */
    public void V2(Boolean bool) {
        TPUnderlineButton tPUnderlineButton;
        int i10;
        if (bool == null || !bool.booleanValue()) {
            tPUnderlineButton = this.f62077v1.f86478d;
            i10 = 0;
        } else {
            tPUnderlineButton = this.f62077v1.f86478d;
            i10 = 4;
        }
        tPUnderlineButton.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void W2(Integer num) {
        int i10 = 0;
        if (num == null) {
            this.f62077v1.f86478d.setText(R.string.firmware_update_upgrading);
            this.f62077v1.f86477c.setVisibility(0);
            return;
        }
        this.f62077v1.f86478d.setText(R.string.quicksetup_isp_profile_update_title);
        this.f62077v1.f86477c.setVisibility(4);
        int intValue = num.intValue();
        if (intValue == -2) {
            this.Y++;
            Dialog dialog = getDialog();
            String string = getString(R.string.quicksetup_isp_profile_update_failed_tips);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            b.B(dialog, string, i10);
            if (this.Y >= 3) {
                a3(3);
            }
        } else if (intValue != -1) {
            if (intValue == 2) {
                com.tplink.design.dialog.b.t(requireContext(), Integer.valueOf(R.string.common_succeeded));
            } else if (intValue != 3) {
                return;
            }
            this.f62077v1.f86478d.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
            this.f62077v1.f86478d.setEnabled(false);
        } else {
            Dialog dialog2 = getDialog();
            String string2 = getString(R.string.network_unstable_tip);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            b.B(dialog2, string2, i10);
        }
    }

    private void X2() {
        if (this.f62075b1.B()) {
            this.f62077v1.f86480f.getRoot().setVisibility(0);
        }
        h hVar = new h();
        this.Z = hVar;
        hVar.setHasStableIds(true);
        this.Z.n(Integer.valueOf(this.X));
        this.Z.o(new a());
        this.f62077v1.f86479e.setAdapter(this.Z);
        this.f62077v1.f86478d.setOnClickListener(new o0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f62078x1 == null) {
            this.f62078x1 = new c();
        }
        if (!this.f62078x1.b(d.b("com/tplink/tpm5/component/more/cpe/view/CpeProfileListFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f62075b1.B()) {
                b3();
            } else {
                f3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(boolean z10) {
        this.f62075b1.v0(false);
        if (z10) {
            this.f62077v1.f86478d.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
            this.f62077v1.f86478d.setEnabled(false);
            this.f62075b1.o0();
        }
    }

    private void a3(int i10) {
        this.f62075b1.v0(true);
        MeshIspProfileUpdateFragment F3 = MeshIspProfileUpdateFragment.F3(this.f62075b1.s0(), i10, this.f62075b1.t0(), (com.tplink.libtpnetwork.mesh.context.c) null);
        F3.H3(new u0(this));
        F3.show(getChildFragmentManager(), MeshIspProfileUpdateFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void b3() {
        b.D(getString(R.string.manager_permission_toast), this.f62077v1.getRoot());
    }

    private void d3() {
        this.f62075b1.q0().j(getViewLifecycleOwner(), new p0(this));
        this.f62075b1.r0().j(getViewLifecycleOwner(), new q0(this));
        this.f62075b1.p0().j(getViewLifecycleOwner(), new r0(this));
        this.f62075b1.u().j(getViewLifecycleOwner(), new s0(this));
        this.f62076i1.r().j(getViewLifecycleOwner(), new t0(this));
    }

    /* access modifiers changed from: private */
    public void e3(List<CpeProfileBean> list) {
        if (list != null) {
            this.Z.m(this.f62075b1.u0(), list);
        }
    }

    private void f3() {
        if (this.f62076i1.u()) {
            this.f62076i1.o(true, this.f62075b1.s0());
        } else {
            a3(0);
        }
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f62077v1 = xn.a(view);
        w0 w0Var = new w0((a1) this, (w0.b) new i((Fragment) this));
        this.f62075b1 = (b0) w0Var.a(R2());
        this.f62076i1 = (z0) w0Var.a(Q2());
        X2();
        d3();
        this.f62075b1.n0();
    }

    /* access modifiers changed from: protected */
    public Class<? extends z0> Q2() {
        return z0.class;
    }

    /* access modifiers changed from: protected */
    public Class<? extends b0> R2() {
        return b0.class;
    }

    /* access modifiers changed from: protected */
    public void c3(CpeProfileBean cpeProfileBean) {
        UserCpeProfileFragment.C3(cpeProfileBean, this.X).show(getChildFragmentManager(), UserCpeProfileFragment.class.getName());
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.cpe_profile_mobile_isp));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_cpe_profile));
        return super.onCreateDialog(bundle);
    }
}
