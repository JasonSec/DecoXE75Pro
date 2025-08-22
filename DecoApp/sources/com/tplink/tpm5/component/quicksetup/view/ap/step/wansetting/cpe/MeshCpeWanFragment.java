package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.la;
import gk.yp;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class MeshCpeWanFragment extends MeshOnboardingBaseFragment<la, v> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f77253u = "pdp_type";

    /* renamed from: v  reason: collision with root package name */
    private static final String f77254v = "apn_type";

    /* renamed from: w  reason: collision with root package name */
    private static final String f77255w = "auth_type";

    /* renamed from: x  reason: collision with root package name */
    private static c f77256x;

    /* renamed from: r  reason: collision with root package name */
    private int f77257r = 0;

    /* renamed from: s  reason: collision with root package name */
    private boolean f77258s;

    /* renamed from: t  reason: collision with root package name */
    private c f77259t;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77260a;

        a(TPTextField tPTextField) {
            this.f77260a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            if (((la) MeshCpeWanFragment.this.f21616j).f83467t.equals(this.f77260a)) {
                MeshCpeWanFragment.this.j2(editable);
            } else if (((la) MeshCpeWanFragment.this.f21616j).f83456i.equals(this.f77260a)) {
                MeshCpeWanFragment.this.h2(editable);
            } else if (((la) MeshCpeWanFragment.this.f21616j).f83450c.equals(this.f77260a)) {
                MeshCpeWanFragment.this.e2(editable);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void A2(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (f77256x == null) {
            f77256x = new c();
        }
        if (!f77256x.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$getPasswordContentDescription$19", new Object[]{view}))) {
            tPTwoLineItemView.getEndIcon().performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(boolean z10) {
        if (z10) {
            ((v) this.f77872l).O0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$gotoProfileMenuFragment$10", new Object[]{view}))) {
            ((v) this.f77872l).N0((CpeProfileBean) view.getTag());
            W2(((v) this.f77872l).k());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D2() {
        return o2(((la) this.f21616j).f83455h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2() {
        if (TextUtils.isEmpty(((la) this.f21616j).f83455h.getContent().getText().toString())) {
            return "";
        }
        return getString(this.f77258s ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initToolBar$2", new Object[]{view})) || this.f77877q == null) {
            return;
        }
        if (y2()) {
            this.f77877q.e();
        } else {
            this.f77877q.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$3", new Object[]{view}))) {
            t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$4", new Object[]{view}))) {
            X2(f77253u);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$5", new Object[]{view}))) {
            X2(f77254v);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$6", new Object[]{view}))) {
            X2(f77255w);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$7", new Object[]{view}))) {
            r2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$initView$8", new Object[]{view}))) {
            s2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(k kVar) {
        if (kVar != null && kVar.j() && kVar.c() != null && ((InternetBean) kVar.c()).getCpeWan() != null) {
            InternetCpeBean cpeWan = ((InternetBean) kVar.c()).getCpeWan();
            Integer valueOf = Integer.valueOf(cpeWan.getAutoDetectProfileId() == null ? -1 : cpeWan.getAutoDetectProfileId().intValue());
            ((v) this.f77872l).M0(cpeWan.getProfiles());
            ((v) this.f77872l).T(valueOf, false, cpeWan.getDefaultPdpType());
            W2(((v) this.f77872l).k());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            ((la) this.f21616j).f83461n.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
            ((la) this.f21616j).f83461n.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        TextView textView;
        TransformationMethod transformationMethod;
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$showCpeProfileInfoView$9", new Object[]{view}))) {
            boolean z10 = !this.f77258s;
            this.f77258s = z10;
            if (z10) {
                ((la) this.f21616j).f83455h.setEndIcon((int) R.drawable.svg_design_ic_visibility);
                textView = ((la) this.f21616j).f83455h.getContent();
                transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                ((la) this.f21616j).f83455h.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
                textView = ((la) this.f21616j).f83455h.getContent();
                transformationMethod = PasswordTransformationMethod.getInstance();
            }
            textView.setTransformationMethod(transformationMethod);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(yp ypVar, View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$showSelectTypeView$12", new Object[]{view}))) {
            V2(ypVar, 1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(yp ypVar, View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$showSelectTypeView$13", new Object[]{view}))) {
            V2(ypVar, 2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(yp ypVar, View view) {
        if (this.f77259t == null) {
            this.f77259t = new c();
        }
        if (!this.f77259t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeWanFragment", "lambda$showSelectTypeView$14", new Object[]{view}))) {
            V2(ypVar, 3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(String str, TPModalBottomSheet tPModalBottomSheet, View view) {
        yp a10 = yp.a(view);
        w2(str, a10);
        a10.f86744b.getActionRadio().setClickable(false);
        a10.f86745c.getActionRadio().setClickable(false);
        a10.f86746d.getActionRadio().setClickable(false);
        a10.f86744b.setOnClickListener(new r(this, a10));
        a10.f86745c.setOnClickListener(new s(this, a10));
        a10.f86746d.setOnClickListener(new t(this, a10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(String str, TPModalBottomSheet tPModalBottomSheet) {
        Y2(str, this.f77257r);
        tPModalBottomSheet.dismiss();
    }

    @NonNull
    public static MeshCpeWanFragment U2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshCpeWanFragment meshCpeWanFragment = new MeshCpeWanFragment();
        meshCpeWanFragment.setArguments(bundle);
        return meshCpeWanFragment;
    }

    private void V2(@NonNull yp ypVar, int i10) {
        this.f77257r = i10;
        boolean z10 = false;
        ypVar.f86744b.setActionChecked(i10 == 1);
        ypVar.f86745c.setActionChecked(i10 == 2);
        TPSingleLineItemView tPSingleLineItemView = ypVar.f86746d;
        if (i10 == 3) {
            z10 = true;
        }
        tPSingleLineItemView.setActionChecked(z10);
    }

    private void W2(@NonNull CpeProfileBean cpeProfileBean) {
        ((la) this.f21616j).f83459l.setContentText(cpeProfileBean.getName());
        ((la) this.f21616j).f83457j.setContentText(p2(cpeProfileBean.getPdpType()));
        ((la) this.f21616j).f83451d.setContentText(m2(cpeProfileBean.getApnType()));
        ((la) this.f21616j).f83453f.setContentText(n2(cpeProfileBean.getAuthenticationType()));
        String str = "";
        if ("isp".equals(cpeProfileBean.getType())) {
            ((la) this.f21616j).f83457j.setEnabled(false);
            ((la) this.f21616j).f83451d.setEnabled(false);
            ((la) this.f21616j).f83453f.setEnabled(false);
            ((la) this.f21616j).f83450c.setVisibility(8);
            if ("dynamic".equals(cpeProfileBean.getApnType())) {
                ((la) this.f21616j).f83449b.setVisibility(8);
            } else {
                ((la) this.f21616j).f83449b.setVisibility(0);
                ((la) this.f21616j).f83449b.setContentText(cpeProfileBean.getApn() == null ? str : cpeProfileBean.getApn());
            }
            ((la) this.f21616j).f83466s.setVisibility(0);
            ((la) this.f21616j).f83467t.setVisibility(8);
            ((la) this.f21616j).f83466s.setContentText(cpeProfileBean.getUsername() == null ? str : cpeProfileBean.getUsername());
            ((la) this.f21616j).f83455h.setVisibility(0);
            ((la) this.f21616j).f83456i.setVisibility(8);
            ((la) this.f21616j).f83455h.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            TPTwoLineItemView tPTwoLineItemView = ((la) this.f21616j).f83455h;
            if (cpeProfileBean.getPassword() != null) {
                str = cpeProfileBean.getPassword();
            }
            tPTwoLineItemView.setContentText(str);
            ((la) this.f21616j).f83455h.getContent().setTransformationMethod(PasswordTransformationMethod.getInstance());
            ((la) this.f21616j).f83455h.getEndIcon().setOnClickListener(new y(this));
            ((la) this.f21616j).f83454g.setEnabled(true);
            return;
        }
        ((la) this.f21616j).f83457j.setEnabled(true);
        ((la) this.f21616j).f83451d.setEnabled(true);
        ((la) this.f21616j).f83453f.setEnabled(true);
        ((la) this.f21616j).f83449b.setVisibility(8);
        if ("dynamic".equals(cpeProfileBean.getApnType())) {
            ((la) this.f21616j).f83450c.setVisibility(8);
        } else {
            ((la) this.f21616j).f83450c.setVisibility(0);
            ((la) this.f21616j).f83450c.setText(cpeProfileBean.getApn() == null ? str : cpeProfileBean.getApn());
        }
        ((la) this.f21616j).f83466s.setVisibility(8);
        ((la) this.f21616j).f83467t.setVisibility(0);
        ((la) this.f21616j).f83467t.setText(cpeProfileBean.getUsername() == null ? str : cpeProfileBean.getUsername());
        ((la) this.f21616j).f83455h.setVisibility(8);
        ((la) this.f21616j).f83456i.setVisibility(0);
        TPTextField tPTextField = ((la) this.f21616j).f83456i;
        if (cpeProfileBean.getPassword() != null) {
            str = cpeProfileBean.getPassword();
        }
        tPTextField.setText(str);
        ((la) this.f21616j).f83454g.setEnabled(g2());
    }

    private void X2(String str) {
        new TPModalBottomSheet.Builder().p(R.string.common_done).f(R.layout.sheet_mesh_ap_onboarding_cpe_type_select).g(new o(this, str)).s(new p(this, str)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void Y2(@NonNull String str, int i10) {
        int i11;
        TPTwoLineItemView tPTwoLineItemView;
        str.hashCode();
        boolean z10 = false;
        char c10 = 65535;
        switch (str.hashCode()) {
            case -519908195:
                if (str.equals(f77253u)) {
                    c10 = 0;
                    break;
                }
                break;
            case 1110591834:
                if (str.equals(f77254v)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1460908913:
                if (str.equals(f77255w)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                CpeProfileBean k10 = ((v) this.f77872l).k();
                String str2 = i10 == 1 ? CpeProfileBean.PdpType.IPV4 : i10 == 2 ? CpeProfileBean.PdpType.IPV6 : "dual";
                k10.setPdpType(str2);
                tPTwoLineItemView = ((la) this.f21616j).f83457j;
                i11 = p2(str2);
                break;
            case 1:
                CpeProfileBean k11 = ((v) this.f77872l).k();
                if (i10 == 1) {
                    k11.setApnType("dynamic");
                    ((la) this.f21616j).f83451d.setContentText(m2("dynamic"));
                    ((la) this.f21616j).f83450c.setVisibility(8);
                    T t10 = this.f21616j;
                    Button button = ((la) t10).f83454g;
                    if (l2(((la) t10).f83467t.getText()) && l2(((la) this.f21616j).f83456i.getText())) {
                        z10 = true;
                    }
                    button.setEnabled(z10);
                    return;
                }
                k11.setApnType("static");
                ((la) this.f21616j).f83451d.setContentText(m2("static"));
                ((la) this.f21616j).f83450c.setText("");
                ((la) this.f21616j).f83450c.setVisibility(0);
                ((la) this.f21616j).f83454g.setEnabled(g2());
                return;
            case 2:
                CpeProfileBean k12 = ((v) this.f77872l).k();
                String str3 = i10 == 1 ? CpeProfileBean.AuthenticationType.PAP : i10 == 2 ? CpeProfileBean.AuthenticationType.CHAP : "none";
                k12.setAuthenticationType(str3);
                tPTwoLineItemView = ((la) this.f21616j).f83453f;
                i11 = n2(str3);
                break;
            default:
                return;
        }
        tPTwoLineItemView.setContentText(i11);
    }

    private void Z2() {
        sk.c.k().v(a.b.f59268c, a.C0470a.C1, ((v) this.f77872l).k() != null ? "isp".equals(((v) this.f77872l).k().getType()) ? ((v) this.f77872l).k().getName() : "Custom" : "");
    }

    private void c2(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new a(tPTextField));
    }

    /* access modifiers changed from: private */
    public void e2(Editable editable) {
        boolean z10 = true;
        ((la) this.f21616j).f83454g.setEnabled(!TextUtils.isEmpty(editable));
        if (k2(editable)) {
            ((la) this.f21616j).f83450c.setError((CharSequence) null);
            T t10 = this.f21616j;
            Button button = ((la) t10).f83454g;
            if (!l2(((la) t10).f83467t.getText()) || !l2(((la) this.f21616j).f83456i.getText())) {
                z10 = false;
            }
            button.setEnabled(z10);
            return;
        }
        ((la) this.f21616j).f83450c.setError((CharSequence) getString(R.string.cpe_profile_apn_invalid));
        ((la) this.f21616j).f83454g.setEnabled(false);
    }

    private boolean f2() {
        if ("dynamic".equals(((v) this.f77872l).k().getApnType())) {
            return true;
        }
        String text = ((la) this.f21616j).f83450c.getText();
        if (text.isEmpty()) {
            return false;
        }
        return x2(text);
    }

    private boolean g2() {
        return f2() && l2(((la) this.f21616j).f83467t.getText()) && l2(((la) this.f21616j).f83456i.getText());
    }

    /* access modifiers changed from: private */
    public void h2(Editable editable) {
        Button button;
        boolean z10 = false;
        if (editable == null || l2(editable.toString())) {
            ((la) this.f21616j).f83456i.setError((CharSequence) null);
            button = ((la) this.f21616j).f83454g;
            if (f2() && l2(((la) this.f21616j).f83467t.getText())) {
                z10 = true;
            }
        } else {
            ((la) this.f21616j).f83456i.setError((CharSequence) getString(R.string.wireless_psw_invalid));
            button = ((la) this.f21616j).f83454g;
        }
        button.setEnabled(z10);
    }

    private boolean i2(String str) {
        return Pattern.compile(com.tplink.tpm5.b.f21612w).matcher(str).matches();
    }

    /* access modifiers changed from: private */
    public void j2(Editable editable) {
        Button button;
        boolean z10 = false;
        if (editable == null || l2(editable.toString())) {
            ((la) this.f21616j).f83467t.setError((CharSequence) null);
            button = ((la) this.f21616j).f83454g;
            if (f2() && l2(((la) this.f21616j).f83456i.getText())) {
                z10 = true;
            }
        } else {
            ((la) this.f21616j).f83467t.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
            button = ((la) this.f21616j).f83454g;
        }
        button.setEnabled(z10);
    }

    private boolean k2(Editable editable) {
        if (editable == null || editable.length() == 0) {
            return false;
        }
        return x2(editable.toString());
    }

    private boolean l2(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return x2(str);
    }

    private int m2(String str) {
        return "dynamic".equals(str) ? R.string.common_dynamic : R.string.common_static;
    }

    private int n2(String str) {
        return CpeProfileBean.AuthenticationType.CHAP.equals(str) ? R.string.cpe_profile_authentication_type_chap : CpeProfileBean.AuthenticationType.PAP.equals(str) ? R.string.cpe_profile_authentication_type_pap : R.string.m6_iot_space_detail_display_none;
    }

    private String o2(TPTwoLineItemView tPTwoLineItemView) {
        if (TextUtils.isEmpty(tPTwoLineItemView.getContent().getText().toString())) {
            if (g.q(requireContext())) {
                tPTwoLineItemView.setOnClickListener((View.OnClickListener) null);
                tPTwoLineItemView.setClickable(false);
            }
            return getString(R.string.iot_network_encryption_option_no_passwd);
        }
        if (g.q(requireContext())) {
            tPTwoLineItemView.setOnClickListener(new g(tPTwoLineItemView));
        }
        return g.s(getString(R.string.common_password), this.f77258s ? tPTwoLineItemView.getContent().getText().toString() : getString(R.string.wireless_hidden_network_new));
    }

    private int p2(String str) {
        return CpeProfileBean.PdpType.IPV4.equals(str) ? R.string.advanced_ipv4 : CpeProfileBean.PdpType.IPV6.equals(str) ? R.string.advanced_ipv6 : R.string.cpe_profile_pdp_type_dual;
    }

    private String q2() {
        QsMasterResult masterResult = this.f77876p.b().getMasterResult();
        if (masterResult != null && masterResult.getWireless() != null && masterResult.getWireless().getSsid() != null) {
            return masterResult.getWireless().getSsid();
        }
        if (this.f77876p.b().getMeshInfoBean().getSsidWifiOnBoarding() == null) {
            return "";
        }
        String ssidWifiOnBoarding = this.f77876p.b().getMeshInfoBean().getSsidWifiOnBoarding();
        return !i2(ssidWifiOnBoarding) ? getString(R.string.quicksetup_deco_name) : ssidWifiOnBoarding;
    }

    private void r2() {
        MeshIspProfileUpdateFragment F3 = MeshIspProfileUpdateFragment.F3(((v) this.f77872l).v().d(), 0, q2(), this.f77875o.B0());
        F3.H3(new x(this));
        F3.show(getParentFragmentManager(), MeshIspProfileUpdateFragment.class.getName());
    }

    private void s2() {
        requireActivity().getWindow().clearFlags(8192);
        Z2();
        CpeProfileBean k10 = ((v) this.f77872l).k();
        if ("custom".equals(k10.getType())) {
            if (!"dynamic".equals(k10.getApnType())) {
                k10.setApn(((la) this.f21616j).f83450c.getText());
            }
            k10.setUsername(((la) this.f21616j).f83467t.getText());
            k10.setPassword(((la) this.f21616j).f83456i.getText());
        }
        if (this.f77877q != null) {
            this.f77876p.b().setCpeWan(k10);
            this.f77877q.Z(this.f77876p);
            if (z2()) {
                this.f77875o.i3(true);
                this.f77877q.d();
                return;
            }
            this.f77877q.l();
        }
    }

    private void t2() {
        MeshCpeProfileMenuFragment G3 = MeshCpeProfileMenuFragment.G3();
        G3.H3(new u(this));
        G3.show(getChildFragmentManager(), MeshCpeProfileMenuFragment.class.getName());
    }

    private void u2() {
        T t10 = this.f21616j;
        g.x(((la) t10).f83463p.f22378b, ((la) t10).f83462o);
        ((la) this.f21616j).f83455h.getEndIcon().setImportantForAccessibility(2);
        g.g(((la) this.f21616j).f83455h).r(new v(this)).h(new w(this));
    }

    private void v2() {
        j1(((la) this.f21616j).f83463p.f22378b);
        ((la) this.f21616j).f83463p.f22378b.setNavigationIcon(y2() ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross);
        ((la) this.f21616j).f83463p.f22378b.setNavigationContentDescription(y2() ? R.string.talkback_back : R.string.talkback_close);
        ((la) this.f21616j).f83463p.f22378b.setNavigationOnClickListener(new n(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x008a, code lost:
        if (com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean.AuthenticationType.CHAP.equals(r2) != false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00af, code lost:
        if ("dynamic".equals(r1) != false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00b2, code lost:
        V2(r10, 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00e0, code lost:
        V2(r10, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ea, code lost:
        if (com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean.PdpType.IPV6.equals(r0) != false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ed, code lost:
        V2(r10, 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w2(@androidx.annotation.NonNull java.lang.String r9, gk.yp r10) {
        /*
            r8 = this;
            V r0 = r8.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r0
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r0 = r0.k()
            java.lang.String r0 = r0.getPdpType()
            V r1 = r8.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r1
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r1 = r1.k()
            java.lang.String r1 = r1.getApnType()
            V r2 = r8.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r2 = (com.tplink.tpm5.component.quicksetup.viewmodel.ap.v) r2
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r2 = r2.k()
            java.lang.String r2 = r2.getAuthenticationType()
            r9.hashCode()
            int r3 = r9.hashCode()
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = -1
            switch(r3) {
                case -519908195: goto L_0x0049;
                case 1110591834: goto L_0x003e;
                case 1460908913: goto L_0x0033;
                default: goto L_0x0032;
            }
        L_0x0032:
            goto L_0x0053
        L_0x0033:
            java.lang.String r3 = "auth_type"
            boolean r9 = r9.equals(r3)
            if (r9 != 0) goto L_0x003c
            goto L_0x0053
        L_0x003c:
            r7 = r4
            goto L_0x0053
        L_0x003e:
            java.lang.String r3 = "apn_type"
            boolean r9 = r9.equals(r3)
            if (r9 != 0) goto L_0x0047
            goto L_0x0053
        L_0x0047:
            r7 = r6
            goto L_0x0053
        L_0x0049:
            java.lang.String r3 = "pdp_type"
            boolean r9 = r9.equals(r3)
            if (r9 != 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r7 = r5
        L_0x0053:
            r9 = 3
            switch(r7) {
                case 0: goto L_0x00b6;
                case 1: goto L_0x008d;
                case 2: goto L_0x0059;
                default: goto L_0x0057;
            }
        L_0x0057:
            goto L_0x00f0
        L_0x0059:
            com.tplink.design.list.TPSingleLineItemView r0 = r10.f86745c
            r0.K(r6)
            com.tplink.design.list.TPSingleLineItemView r0 = r10.f86746d
            r0.setVisibility(r5)
            com.tplink.design.list.TPSingleLineItemView r0 = r10.f86744b
            r1 = 2131953446(0x7f130726, float:1.9543363E38)
            r0.setTitleText((int) r1)
            com.tplink.design.list.TPSingleLineItemView r0 = r10.f86745c
            r1 = 2131953445(0x7f130725, float:1.9543361E38)
            r0.setTitleText((int) r1)
            com.tplink.design.list.TPSingleLineItemView r0 = r10.f86746d
            r1 = 2131954827(0x7f130c8b, float:1.9546164E38)
            r0.setTitleText((int) r1)
            java.lang.String r0 = "pap"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0084
            goto L_0x00e0
        L_0x0084:
            java.lang.String r0 = "chap"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00ed
            goto L_0x00b2
        L_0x008d:
            com.tplink.design.list.TPSingleLineItemView r9 = r10.f86745c
            r9.K(r5)
            com.tplink.design.list.TPSingleLineItemView r9 = r10.f86746d
            r0 = 8
            r9.setVisibility(r0)
            com.tplink.design.list.TPSingleLineItemView r9 = r10.f86744b
            r0 = 2131953085(0x7f1305bd, float:1.9542631E38)
            r9.setTitleText((int) r0)
            com.tplink.design.list.TPSingleLineItemView r9 = r10.f86745c
            r0 = 2131953270(0x7f130676, float:1.9543006E38)
            r9.setTitleText((int) r0)
            java.lang.String r9 = "dynamic"
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto L_0x00b2
            goto L_0x00e0
        L_0x00b2:
            r8.V2(r10, r4)
            goto L_0x00f0
        L_0x00b6:
            com.tplink.design.list.TPSingleLineItemView r1 = r10.f86745c
            r1.K(r6)
            com.tplink.design.list.TPSingleLineItemView r1 = r10.f86746d
            r1.setVisibility(r5)
            com.tplink.design.list.TPSingleLineItemView r1 = r10.f86744b
            r2 = 2131952004(0x7f130184, float:1.9540438E38)
            r1.setTitleText((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r10.f86745c
            r2 = 2131952024(0x7f130198, float:1.954048E38)
            r1.setTitleText((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r10.f86746d
            r2 = 2131953459(0x7f130733, float:1.954339E38)
            r1.setTitleText((int) r2)
            java.lang.String r1 = "ipv4"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00e4
        L_0x00e0:
            r8.V2(r10, r6)
            goto L_0x00f0
        L_0x00e4:
            java.lang.String r1 = "ipv6"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00ed
            goto L_0x00b2
        L_0x00ed:
            r8.V2(r10, r9)
        L_0x00f0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe.MeshCpeWanFragment.w2(java.lang.String, gk.yp):void");
    }

    private boolean x2(String str) {
        return Pattern.compile("^[^`'\",\\s]{0,31}$").matcher(str).matches();
    }

    private boolean y2() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    private boolean z2() {
        return OnboardingStep.WAN_DIAL_STATUS_DETECT.equals(this.f77876p.a());
    }

    /* access modifiers changed from: protected */
    /* renamed from: d2 */
    public la q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        return la.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (y2()) {
            p1();
            return true;
        }
        p();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((v) this.f77872l).V(this.f77875o.B0());
        ((v) this.f77872l).U();
        V v10 = this.f77872l;
        ((v) v10).T(((v) v10).v().a(), false, ((v) this.f77872l).v().c());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        v2();
        ((la) this.f21616j).f83461n.setVisibility(((v) this.f77872l).a0() ? 8 : 0);
        W2(((v) this.f77872l).k());
        ((la) this.f21616j).f83459l.setOnClickListener(new h(this));
        ((la) this.f21616j).f83457j.setOnClickListener(new i(this));
        ((la) this.f21616j).f83451d.setOnClickListener(new j(this));
        ((la) this.f21616j).f83453f.setOnClickListener(new k(this));
        ((la) this.f21616j).f83461n.setOnClickListener(new l(this));
        ((la) this.f21616j).f83454g.setOnClickListener(new m(this));
        c2(((la) this.f21616j).f83467t);
        c2(((la) this.f21616j).f83456i);
        c2(((la) this.f21616j).f83450c);
        u2();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).q().j(getViewLifecycleOwner(), new f(this));
        ((v) this.f77872l).s().j(getViewLifecycleOwner(), new q(this));
    }
}
