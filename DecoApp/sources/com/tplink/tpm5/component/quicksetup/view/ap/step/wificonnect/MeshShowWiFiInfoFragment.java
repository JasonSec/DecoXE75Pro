package com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.design.toast.TPToast;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.pa;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class MeshShowWiFiInfoFragment extends MeshOnboardingNetBaseFragment<pa, a> {

    /* renamed from: t  reason: collision with root package name */
    private g<Intent> f77701t;

    /* renamed from: u  reason: collision with root package name */
    private QsWirelessBean f77702u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f77703v;

    /* renamed from: w  reason: collision with root package name */
    private c f77704w;

    private void Z2() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshNetworkConnectFragment.j3(this.f77876p), MeshNetworkConnectFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f77704w == null) {
            this.f77704w = new c();
        }
        if (!this.f77704w.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshShowWiFiInfoFragment", "lambda$initData$0", new Object[]{view}))) {
            Z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(ActivityResult activityResult) {
        ((pa) this.f21616j).f84410e.setText(R.string.quicksetup_connect_same_ssid_failed_hint_m4_button);
        if (this.f77875o.t1(this.f77702u.getSsid())) {
            Z2();
        }
        ((pa) this.f21616j).f84410e.setOnClickListener(new t(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f77704w == null) {
            this.f77704w = new c();
        }
        if (!this.f77704w.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshShowWiFiInfoFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f77703v = !this.f77703v;
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f77704w == null) {
            this.f77704w = new c();
        }
        if (!this.f77704w.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshShowWiFiInfoFragment", "lambda$initView$4", new Object[]{view}))) {
            ClipboardManager clipboardManager = (ClipboardManager) requireActivity().getSystemService("clipboard");
            ClipData newPlainText = ClipData.newPlainText(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, this.f77702u.getPassword());
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
            }
            TPToast.r(requireContext(), new r());
            b2(this.f77701t);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f77704w == null) {
            this.f77704w = new c();
        }
        if (!this.f77704w.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshShowWiFiInfoFragment", "lambda$initView$5", new Object[]{view}))) {
            if (Build.VERSION.SDK_INT >= 29) {
                b2(this.f77701t);
            } else {
                Z2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return getString(R.string.wireless_network_password_hide_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return com.tplink.design.util.accessibility.g.s((String) ((pa) this.f21616j).f84414i.getTitle().getText(), (String) ((pa) this.f21616j).f84414i.getContent().getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i3() {
        return getString(R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j3() {
        return com.tplink.design.util.accessibility.g.s((String) ((pa) this.f21616j).f84414i.getTitle().getText(), getString(R.string.wireless_hidden_network_new));
    }

    @NonNull
    public static MeshShowWiFiInfoFragment k3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshShowWiFiInfoFragment meshShowWiFiInfoFragment = new MeshShowWiFiInfoFragment();
        meshShowWiFiInfoFragment.setArguments(bundle);
        return meshShowWiFiInfoFragment;
    }

    private void l3() {
        TransformationMethod transformationMethod;
        TextView textView;
        if (this.f77703v) {
            ((pa) this.f21616j).f84414i.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            com.tplink.design.util.accessibility.g.g(((pa) this.f21616j).f84414i).h(new k(this)).r(new l(this));
            textView = ((pa) this.f21616j).f84414i.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            ((pa) this.f21616j).f84414i.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            com.tplink.design.util.accessibility.g.g(((pa) this.f21616j).f84414i).h(new m(this)).r(new n(this));
            textView = ((pa) this.f21616j).f84414i.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return this.f77876p.b().isFastSwitchSetup() ? a.d.O0 : super.L0();
    }

    /* access modifiers changed from: protected */
    /* renamed from: Y2 */
    public pa q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return pa.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (this.f77876p.b().getMasterResult() != null) {
            this.f77702u = this.f77876p.b().getMasterResult().getWireless();
            this.f77875o.h3(this.f77876p.b().getMasterResult());
        }
        if (this.f77702u == null) {
            this.f77702u = new QsWirelessBean("", "");
        }
        this.f77875o.v3();
        this.f77701t = registerForActivityResult(new b.n(), new s(this));
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((pa) this.f21616j).f84411f.f22378b);
        ((pa) this.f21616j).f84411f.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((pa) this.f21616j).f84411f.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((pa) this.f21616j).f84413h.setContentText(this.f77702u.getSsid());
        ((pa) this.f21616j).f84414i.setContentText(this.f77702u.getPassword());
        ((pa) this.f21616j).f84414i.setOnClickListener(new o(this));
        l3();
        Button button = ((pa) this.f21616j).f84409d;
        int i10 = Build.VERSION.SDK_INT;
        button.setVisibility(i10 >= 29 ? 0 : 8);
        ((pa) this.f21616j).f84409d.setOnClickListener(new p(this));
        ((pa) this.f21616j).f84410e.setText(i10 >= 29 ? R.string.quicksetup_ip_setting_connect : R.string.common_next);
        ((pa) this.f21616j).f84410e.setOnClickListener(new q(this));
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((pa) t10).f84411f.f22378b, ((pa) t10).f84408c);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.q3();
    }
}
