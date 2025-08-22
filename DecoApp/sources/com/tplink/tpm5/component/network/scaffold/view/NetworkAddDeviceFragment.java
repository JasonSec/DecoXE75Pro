package com.tplink.tpm5.component.network.scaffold.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.network.scaffold.viewmodel.o;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import gk.rq;
import sb.c;
import sb.d;

public class NetworkAddDeviceFragment extends BaseMvvmModalSheet<rq> {
    private s1 V1;

    /* renamed from: b2  reason: collision with root package name */
    private o f74769b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f74770i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f74771v2;

    public interface a {
        void a();

        void b();

        void c();

        void d();
    }

    private void K3() {
        a aVar = this.f74770i2;
        if (aVar != null) {
            aVar.a();
            dismiss();
        }
        sk.c.k().u(a.b.R0, a.C0470a.M4);
    }

    private void L3() {
        a aVar;
        this.f74769b2.v();
        if (!this.V1.p2()) {
            k4();
        } else if (this.f74769b2.m()) {
            n4();
        } else if (this.f74769b2.n()) {
            i4();
        } else if (this.V1.A2()) {
            m4(R.string.network_wifi_schedule_effect_add_easy_mesh_device);
            sk.c.k().u("CategoryEcoMode", a.C0470a.f59155k4);
        } else if (!this.f74769b2.l() || (aVar = this.f74770i2) == null) {
            h4();
        } else {
            aVar.b();
            dismiss();
        }
    }

    private void M3() {
        a aVar;
        a aVar2;
        sk.c.k().u(a.b.R0, a.C0470a.L4);
        if (!this.V1.p2()) {
            k4();
        } else if (this.V1.s2() && (aVar2 = this.f74770i2) != null) {
            aVar2.d();
            dismiss();
        } else if (this.V1.A2()) {
            m4(R.string.wifi_schedule_cannot_add_deco);
            sk.c.k().u("CategoryEcoMode", a.C0470a.f59155k4);
        } else {
            Boolean z32 = this.V1.z3();
            if (Boolean.TRUE.equals(z32) && (aVar = this.f74770i2) != null) {
                aVar.d();
                dismiss();
            } else if (Boolean.FALSE.equals(z32)) {
                l4();
            } else {
                j4();
            }
        }
    }

    private void N3() {
        sk.c.k().u(a.b.R0, a.C0470a.N4);
        if (!this.V1.p2()) {
            k4();
        } else if (!this.V1.c2()) {
            l4();
        } else if (this.V1.A2()) {
            m4(R.string.network_wifi_schedule_effect_replace_main_deco);
            sk.c.k().u("CategoryEcoMode", a.C0470a.f59155k4);
        } else {
            a aVar = this.f74770i2;
            if (aVar != null) {
                aVar.c();
                dismiss();
            }
        }
    }

    private void O3() {
        int i10 = 8;
        ((rq) this.Y).f85082f.setVisibility(this.V1.M1() ? 0 : 8);
        ((rq) this.Y).f85082f.getTitle().setSingleLine(false);
        ((rq) this.Y).f85082f.getContent().setSingleLine(false);
        ((rq) this.Y).f85082f.setOnClickListener(new t(this));
        ((rq) this.Y).f85083g.setVisibility(this.V1.d2() ? 0 : 8);
        ((rq) this.Y).f85083g.getTitle().setSingleLine(false);
        ((rq) this.Y).f85083g.getContent().setSingleLine(false);
        ((rq) this.Y).f85083g.setOnClickListener(new u(this));
        TPTwoLineItemView tPTwoLineItemView = ((rq) this.Y).f85081e;
        if (this.V1.V1()) {
            i10 = 0;
        }
        tPTwoLineItemView.setVisibility(i10);
        ((rq) this.Y).f85081e.getTitle().setSingleLine(false);
        ((rq) this.Y).f85081e.getContent().setSingleLine(false);
        ((rq) this.Y).f85081e.setOnClickListener(new f(this));
        ((rq) this.Y).f85078b.getTitle().setSingleLine(false);
        ((rq) this.Y).f85078b.getContent().setSingleLine(false);
        ((rq) this.Y).f85078b.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f74771v2 == null) {
            this.f74771v2 = new c();
        }
        if (!this.f74771v2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkAddDeviceFragment", "lambda$initView$0", new Object[]{view}))) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f74771v2 == null) {
            this.f74771v2 = new c();
        }
        if (!this.f74771v2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkAddDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f74771v2 == null) {
            this.f74771v2 = new c();
        }
        if (!this.f74771v2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkAddDeviceFragment", "lambda$initView$2", new Object[]{view}))) {
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.f74771v2 == null) {
            this.f74771v2 = new c();
        }
        if (!this.f74771v2.b(d.b("com/tplink/tpm5/component/network/scaffold/view/NetworkAddDeviceFragment", "lambda$initView$3", new Object[]{view}))) {
            K3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(DialogInterface dialogInterface, int i10) {
        this.f74769b2.i();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(DialogInterface dialogInterface, int i10) {
        this.f74769b2.u();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), FirmwareActivity.class));
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            b3("tplink://modular.platform/feature/more/ecomode/general");
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(Boolean bool) {
        Dialog dialog;
        int i10;
        if (bool != null) {
            b.d();
            if (Boolean.TRUE.equals(bool)) {
                dialog = getDialog();
                i10 = R.string.network_enable_easy_mesh_success;
            } else {
                dialog = getDialog();
                i10 = R.string.common_save_failed;
            }
            nk.b.B(dialog, getString(i10), 0);
        } else if (getContext() != null) {
            b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(Boolean bool) {
        if (bool != null) {
            b.d();
            if (Boolean.TRUE.equals(bool)) {
                L3();
            } else {
                nk.b.B(getDialog(), getString(R.string.common_save_failed), 0);
            }
        } else if (getContext() != null) {
            b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        }
    }

    private void h4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.network_enable_easy_mesh_title).B(R.string.network_enable_easy_mesh, new r(this)).r(R.string.common_cancel, new s()).O();
        }
    }

    private void i4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.easy_mesh_wireless_enable_hide_ssid_tips).B(R.string.easy_mesh_wireless_unhide_ssid, new m(this)).r(R.string.common_cancel, new n()).O();
        }
    }

    private void j4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.dashboard_add_new_device_need_to_update_firmware).B(R.string.update, new j(this)).r(R.string.common_cancel, new k()).O();
        }
    }

    private void k4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.network_no_permission_add_device).B(R.string.common_got_it_lowercase, new e()).O();
        }
    }

    private void l4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.quicksetup_add_new_device_no_wireless).B(R.string.common_ok, new q()).O();
        }
    }

    private void m4(int i10) {
        if (getContext() != null) {
            new x2.b(getContext()).m(i10).B(R.string.wifi_schedule_go_to_set, new o(this)).r(R.string.common_cancel, new p()).O();
        }
    }

    private void n4() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.easy_mesh_wireless_encryption_wpa3_tips).B(R.string.common_ok, new l()).O();
        }
    }

    private void o4() {
        this.f74769b2.j().j(getViewLifecycleOwner(), new h(this));
        this.f74769b2.k().j(getViewLifecycleOwner(), new i(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public rq G2(@NonNull View view, @Nullable Bundle bundle) {
        return rq.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_devices));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_network_add_device));
    }

    public void g4(a aVar) {
        this.f74770i2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (s1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(s1.class);
        this.f74769b2 = (o) new w0((a1) this, (w0.b) new i((Fragment) this)).a(o.class);
        O3();
        o4();
    }
}
