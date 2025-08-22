package com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.toast.TPToast;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.util.spannable.d;
import gk.qc;
import nk.b;
import sb.c;

public class MeshWifiConnectFailedFragment extends MeshOnboardingNetBaseFragment<qc, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: y  reason: collision with root package name */
    private static final String f77705y = "tag_ssid";

    /* renamed from: z  reason: collision with root package name */
    private static final String f77706z = "tag_password";

    /* renamed from: t  reason: collision with root package name */
    private String f77707t = "";

    /* renamed from: u  reason: collision with root package name */
    private String f77708u = "";

    /* renamed from: v  reason: collision with root package name */
    private boolean f77709v;

    /* renamed from: w  reason: collision with root package name */
    private a f77710w;

    /* renamed from: x  reason: collision with root package name */
    private c f77711x;

    public interface a {
        void onDismiss();
    }

    @Nullable
    private CharSequence Z2() {
        if (getContext() == null) {
            return null;
        }
        return d.H().p(getContext(), R.string.onboarding_optimize_connect_network_fail_tip_3, getString(R.string.quicksetup_failed_to_connect_wifi_settings), true, b.s(getContext()), b.v(getContext()), new z(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f77711x == null) {
            this.f77711x = new c();
        }
        if (!this.f77711x.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshWifiConnectFailedFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f77709v = !this.f77709v;
            m3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f77711x == null) {
            this.f77711x = new c();
        }
        if (!this.f77711x.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshWifiConnectFailedFragment", "lambda$initView$2", new Object[]{view}))) {
            ClipboardManager clipboardManager = (ClipboardManager) requireActivity().getSystemService("clipboard");
            ClipData newPlainText = ClipData.newPlainText(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, ((qc) this.f21616j).f84730n.getContent().getText());
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
            }
            TPToast.r(requireContext(), new y());
            a2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f77711x == null) {
            this.f77711x = new c();
        }
        if (!this.f77711x.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshWifiConnectFailedFragment", "lambda$initView$3", new Object[]{view}))) {
            a aVar = this.f77710w;
            if (aVar != null) {
                aVar.onDismiss();
            }
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.e();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.f77711x == null) {
            this.f77711x = new c();
        }
        if (!this.f77711x.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wificonnect/MeshWifiConnectFailedFragment", "lambda$initView$4", new Object[]{view}))) {
            s1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return getString(R.string.wireless_network_password_hide_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return g.s((String) ((qc) this.f21616j).f84730n.getTitle().getText(), (String) ((qc) this.f21616j).f84730n.getContent().getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i3() {
        return getString(R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j3() {
        return g.s((String) ((qc) this.f21616j).f84730n.getTitle().getText(), getString(R.string.wireless_hidden_network_new));
    }

    @NonNull
    public static MeshWifiConnectFailedFragment k3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f77705y, str);
        bundle.putString(f77706z, str2);
        MeshWifiConnectFailedFragment meshWifiConnectFailedFragment = new MeshWifiConnectFailedFragment();
        meshWifiConnectFailedFragment.setArguments(bundle);
        return meshWifiConnectFailedFragment;
    }

    private void m3() {
        TransformationMethod transformationMethod;
        TextView textView;
        if (this.f77709v) {
            ((qc) this.f21616j).f84730n.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            g.g(((qc) this.f21616j).f84730n).h(new a0(this)).r(new b0(this));
            textView = ((qc) this.f21616j).f84730n.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            ((qc) this.f21616j).f84730n.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            g.g(((qc) this.f21616j).f84730n).h(new c0(this)).r(new d0(this));
            textView = ((qc) this.f21616j).f84730n.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    /* access modifiers changed from: protected */
    /* renamed from: Y2 */
    public qc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return qc.d(layoutInflater, viewGroup, false);
    }

    public void l3(a aVar) {
        this.f77710w = aVar;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null && getArguments().containsKey(f77705y)) {
            this.f77707t = getArguments().getString(f77705y);
        }
        if (getArguments() != null && getArguments().containsKey(f77706z)) {
            this.f77708u = getArguments().getString(f77706z);
        }
        this.f77875o.U3(a.d.C2);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10;
        TPTextViewDrawable tPTextViewDrawable;
        j1(((qc) this.f21616j).f84727k.f22378b);
        ((qc) this.f21616j).f84727k.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((qc) this.f21616j).f84727k.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f77875o.p1()) {
            ((qc) this.f21616j).f84724h.setText(R.string.onboarding_config_backup_restore_fail_reason1);
            ((qc) this.f21616j).f84725i.setText(Z2());
            ((qc) this.f21616j).f84725i.setMovementMethod(d.H().I());
            tPTextViewDrawable = ((qc) this.f21616j).f84725i;
            i10 = 0;
        } else {
            ((qc) this.f21616j).f84724h.setText(Z2());
            ((qc) this.f21616j).f84724h.setMovementMethod(d.H().I());
            tPTextViewDrawable = ((qc) this.f21616j).f84725i;
            i10 = 8;
        }
        tPTextViewDrawable.setVisibility(i10);
        ((qc) this.f21616j).f84729m.setContentText(this.f77707t);
        ((qc) this.f21616j).f84730n.setContentText(this.f77708u);
        ((qc) this.f21616j).f84730n.setOnClickListener(new u(this));
        m3();
        ((qc) this.f21616j).f84720d.setOnClickListener(new v(this));
        ((qc) this.f21616j).f84718b.setOnClickListener(new w(this));
        ((qc) this.f21616j).f84726j.setOnClickListener(new x(this));
        T t10 = this.f21616j;
        g.x(((qc) t10).f84727k.f22378b, ((qc) t10).f84719c);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
