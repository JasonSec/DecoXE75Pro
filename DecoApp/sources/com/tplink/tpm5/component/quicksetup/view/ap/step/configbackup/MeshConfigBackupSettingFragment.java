package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.f;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv4Params;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv6Params;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.ap.flow.b;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.ua;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import sb.c;

public class MeshConfigBackupSettingFragment extends MeshOnboardingBaseFragment<ua, k0> {

    /* renamed from: v  reason: collision with root package name */
    public static final String f76658v = "config_backup_result_bean";

    /* renamed from: w  reason: collision with root package name */
    public static final String f76659w = "is_app_local_config";

    /* renamed from: x  reason: collision with root package name */
    protected static final String f76660x = "2g4";

    /* renamed from: y  reason: collision with root package name */
    protected static final String f76661y = "6g";

    /* renamed from: z  reason: collision with root package name */
    private static c f76662z;

    /* renamed from: r  reason: collision with root package name */
    private ConfigBackupSetResult f76663r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f76664s;

    /* renamed from: t  reason: collision with root package name */
    private final Map<String, TPIndicatorInnerErrorTextField> f76665t = new LinkedHashMap();

    /* renamed from: u  reason: collision with root package name */
    private c f76666u;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPIndicatorInnerErrorTextField f76667a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f76668b;

        a(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, String str) {
            this.f76667a = tPIndicatorInnerErrorTextField;
            this.f76668b = str;
        }

        public void afterTextChanged(Editable editable) {
            MeshConfigBackupSettingFragment meshConfigBackupSettingFragment;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            MeshConfigBackupSettingFragment.this.U1(this.f76667a, this.f76668b);
            MeshConfigBackupSettingFragment.this.v2();
            boolean z10 = false;
            if (!((k0) MeshConfigBackupSettingFragment.this.f77872l).c0() && editable.toString().length() >= ((k0) MeshConfigBackupSettingFragment.this.f77872l).N()) {
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(editable.toString());
                this.f76667a.setPasswordIndicator(MeshConfigBackupSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
                meshConfigBackupSettingFragment = MeshConfigBackupSettingFragment.this;
                tPIndicatorInnerErrorTextField = this.f76667a;
                z10 = true;
            } else {
                meshConfigBackupSettingFragment = MeshConfigBackupSettingFragment.this;
                tPIndicatorInnerErrorTextField = this.f76667a;
            }
            meshConfigBackupSettingFragment.E2(tPIndicatorInnerErrorTextField, z10);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A2(IPv4WanBean iPv4WanBean) {
        MeshConfigBackupWanInfoFragment.x3(iPv4WanBean).show(getChildFragmentManager(), MeshConfigBackupWanInfoFragment.class.getName());
    }

    private void B2() {
        if (this.f76664s) {
            ((ua) this.f21616j).f85681n.setVisibility(8);
            ((ua) this.f21616j).f85680m.setVisibility(0);
            return;
        }
        ((ua) this.f21616j).f85681n.setVisibility(0);
        ((ua) this.f21616j).f85680m.setVisibility(8);
        if (e2()) {
            ((ua) this.f21616j).f85669b.setVisibility(8);
            ((ua) this.f21616j).f85674g.setVisibility(8);
        }
    }

    private void C2(@NonNull TPTwoLineItemView tPTwoLineItemView, String str) {
        tPTwoLineItemView.setTitleText((int) R.string.common_password);
        TextView content = tPTwoLineItemView.getContent();
        int id2 = content.getId();
        int indexOfChild = tPTwoLineItemView.indexOfChild(content);
        ConstraintLayout.b bVar = (ConstraintLayout.b) content.getLayoutParams();
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) View.inflate(requireContext(), R.layout.layout_passwd_edit_view, (ViewGroup) null);
        tPIndicatorInnerErrorTextField.t0(false);
        tPIndicatorInnerErrorTextField.setId(id2);
        tPIndicatorInnerErrorTextField.V(new a(tPIndicatorInnerErrorTextField, str));
        tPIndicatorInnerErrorTextField.T(new m(this, tPIndicatorInnerErrorTextField, tPTwoLineItemView, str));
        if (tPIndicatorInnerErrorTextField.getEditText() != null) {
            tPIndicatorInnerErrorTextField.getEditText().setHint(getString(R.string.wireless_password_quick_set));
            tPIndicatorInnerErrorTextField.getEditText().clearFocus();
            tPIndicatorInnerErrorTextField.getEditText().setImeOptions(6);
            tPIndicatorInnerErrorTextField.getEditText().setOnEditorActionListener(new p(this, tPIndicatorInnerErrorTextField));
        }
        d2(tPIndicatorInnerErrorTextField);
        E2(tPIndicatorInnerErrorTextField, false);
        this.f76665t.put(str, tPIndicatorInnerErrorTextField);
        tPTwoLineItemView.removeView(content);
        bVar.setMargins(0, 0, 0, 0);
        bVar.setMarginStart(0);
        bVar.setMarginEnd(0);
        tPTwoLineItemView.addView(tPIndicatorInnerErrorTextField, indexOfChild, bVar);
        tPTwoLineItemView.setEndIcon((int) R.drawable.mp_svg_edit_highlight);
        tPTwoLineItemView.getEndIcon().setVisibility(0);
        tPIndicatorInnerErrorTextField.findViewById(R.id.end_icon_password).setVisibility(8);
        tPTwoLineItemView.getEndIcon().setOnClickListener(new q(tPIndicatorInnerErrorTextField, tPTwoLineItemView));
    }

    private void D2(TPTwoLineItemView tPTwoLineItemView, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            tPTwoLineItemView.getContent().setVisibility(0);
            tPTwoLineItemView.setTitleText((int) R.string.common_password);
            tPTwoLineItemView.setContentText(str);
            tPTwoLineItemView.getContent().setTag(Boolean.FALSE);
            u2(false, tPTwoLineItemView);
            tPTwoLineItemView.getEndIcon().setOnClickListener(new r(this, tPTwoLineItemView));
        } else if (this.f77875o.o1()) {
            tPTwoLineItemView.setTitleText((int) R.string.iot_network_encryption_option_no_passwd);
            tPTwoLineItemView.getContent().setVisibility(8);
            tPTwoLineItemView.setEndIcon((Drawable) null);
        } else {
            C2(tPTwoLineItemView, str2);
        }
    }

    /* access modifiers changed from: private */
    public void E2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, boolean z10) {
        if (!((k0) this.f77872l).Y()) {
            tPIndicatorInnerErrorTextField.y0(z10);
        }
    }

    private void F2(QsWirelessBean qsWirelessBean) {
        if (qsWirelessBean != null) {
            ((ua) this.f21616j).f85688u.setContentText(qsWirelessBean.getSsid());
            D2(((ua) this.f21616j).f85687t, qsWirelessBean.getPassword(), f76660x);
            if (!this.f77876p.b().getMeshInfoBean().isWirelessBand6gSupport() || TextUtils.isEmpty(qsWirelessBean.getSsid6g())) {
                ((ua) this.f21616j).f85690w.setVisibility(8);
                return;
            }
            ((ua) this.f21616j).f85690w.setVisibility(0);
            ((ua) this.f21616j).f85692y.setContentText(qsWirelessBean.getSsid6g());
            D2(((ua) this.f21616j).f85691x, qsWirelessBean.getPassword6g(), f76661y);
        }
    }

    private void G2(b bVar) {
        if (this.f77877q != null) {
            if (this.f77873m.isSupportPoESwitch() && this.f77873m.isPoE()) {
                Y1(bVar);
            } else if (!this.f77873m.isSupportPoESwitch() || !this.f77873m.isOutdoor()) {
                S1(bVar);
            } else {
                X1(bVar);
            }
        }
    }

    private void S1(b bVar) {
        int o10;
        OnboardingStep onboardingStep;
        MeshInfoBean meshInfoBean = this.f77876p.b().getMeshInfoBean();
        if (meshInfoBean.isAvsSupport()) {
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.ALEXA_SETUP;
        } else if (meshInfoBean.isTelephonySupport() && meshInfoBean.isDectSupport()) {
            bVar.n(bVar.o() - 1, OnboardingStep.TELEPHONY_SETUP);
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.DECT_SETUP;
        } else if (meshInfoBean.isTelephonySupport()) {
            o10 = bVar.o() - 1;
            onboardingStep = OnboardingStep.TELEPHONY_SETUP;
        } else {
            if (this.f77873m.isSupportCombo()) {
                o10 = bVar.o() - 1;
                onboardingStep = OnboardingStep.COMBO_CONNECT;
            }
            this.f77877q.G(bVar);
        }
        bVar.n(o10, onboardingStep);
        this.f77877q.G(bVar);
    }

    private boolean W1() {
        if (this.f76665t.isEmpty()) {
            return true;
        }
        for (Map.Entry next : this.f76665t.entrySet()) {
            if (!V1((TPIndicatorInnerErrorTextField) next.getValue(), (String) next.getKey())) {
                return false;
            }
        }
        return true;
    }

    private void X1(b bVar) {
        bVar.n(bVar.o(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
        this.f77877q.G(bVar);
    }

    private void Y1(b bVar) {
        bVar.n(bVar.o(), OnboardingStep.POE_MOUNT_GUIDE);
        this.f77877q.G(bVar);
    }

    /* access modifiers changed from: private */
    /* renamed from: Z1 */
    public String i2(TPTwoLineItemView tPTwoLineItemView) {
        if (TextUtils.isEmpty(tPTwoLineItemView.getContent().getText().toString())) {
            if (g.q(requireContext())) {
                tPTwoLineItemView.setOnClickListener((View.OnClickListener) null);
                tPTwoLineItemView.setClickable(false);
            }
            return getString(R.string.iot_network_encryption_option_no_passwd);
        }
        if (g.q(requireContext())) {
            tPTwoLineItemView.setOnClickListener(new u(tPTwoLineItemView));
        }
        return g.s(getString(R.string.common_password), ((Boolean) tPTwoLineItemView.getContent().getTag()).booleanValue() ? tPTwoLineItemView.getContent().getText().toString() : getString(R.string.wireless_hidden_network_new));
    }

    private void a2() {
        if (this.f77877q != null) {
            requireActivity().getWindow().clearFlags(8192);
            this.f77876p.b().setConfigImport(false);
            this.f77876p.b().setAppLocalConfigImport(false);
            this.f77875o.S2((ConfigBackupBean) null);
            this.f77876p.b().setConfigBackupBean((ConfigBackupSetResult) null);
            this.f77876p.b().setNickNameBean((QsNickNameBean) null);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void b2() {
        String str;
        String str2;
        String str3;
        String str4;
        if (!W1()) {
            ((ua) this.f21616j).f85672e.setEnabled(false);
            return;
        }
        if (!this.f77876p.b().getMeshInfoBean().isWirelessBand6gSupport() || TextUtils.isEmpty(this.f76663r.getWireless().getSsid6g())) {
            str2 = null;
            str = null;
        } else {
            String ssid6g = this.f76663r.getWireless().getSsid6g();
            String password6g = this.f76663r.getWireless().getPassword6g();
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = this.f76665t.get(f76661y);
            if (tPIndicatorInnerErrorTextField != null) {
                password6g = tPIndicatorInnerErrorTextField.getText();
            }
            str2 = ssid6g;
            str = password6g;
        }
        String password = this.f76663r.getWireless().getPassword();
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = this.f76665t.get(f76660x);
        if (tPIndicatorInnerErrorTextField2 != null) {
            password = tPIndicatorInnerErrorTextField2.getText();
        }
        String str5 = password;
        if (this.f77876p.b().getMeshInfoBean().isWirelessMloSupport()) {
            String ssidMlo = this.f76663r.getWireless().getSsidMlo();
            str3 = this.f76663r.getWireless().getPasswordMlo();
            str4 = ssidMlo;
        } else {
            str4 = null;
            str3 = null;
        }
        ((k0) this.f77872l).u(this.f76663r.getWireless().getSsid(), str5, str4, str3, str2, str);
        b bVar = new b();
        bVar.p(OnboardingStep.DEVICE_SETTING);
        bVar.p(OnboardingStep.INTERNET_DETECT);
        bVar.p(OnboardingStep.WAN_SETTING);
        bVar.n(bVar.b().indexOf(OnboardingStep.DEVICE_FOUND) + 1, OnboardingStep.BACKUP_SETTING);
        bVar.n(bVar.b().indexOf(OnboardingStep.INSTALL_GUIDE) + 1, OnboardingStep.BACKUP_SETTING_GUIDE);
        G2(bVar);
        if (this.f77877q != null) {
            requireActivity().getWindow().clearFlags(8192);
            this.f77877q.G(bVar);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void c2(TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getEndIcon().setImportantForAccessibility(2);
        g.g(tPTwoLineItemView).r(new x(this, tPTwoLineItemView)).h(new n(this, tPTwoLineItemView));
    }

    private void d2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
        if (((k0) this.f77872l).Y()) {
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = tPIndicatorInnerErrorTextField;
            tPIndicatorInnerErrorTextField2.setPasswordTextIndicator(getString(R.string.common_password_tip, 8), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            tPIndicatorInnerErrorTextField.z0(false);
        }
    }

    private boolean e2() {
        ConfigBackupBean k02 = this.f77875o.k0();
        if (k02 == null || TextUtils.isEmpty(k02.getConfigFile())) {
            return false;
        }
        return this.f77875o.o1() && EnumOperationMode.MODE_AP.equals(EnumOperationMode.fromString(rg.a.d(k02.getConfigFile()).trim()));
    }

    private boolean f2(@NonNull TPInnerErrorTextField tPInnerErrorTextField) {
        String text = tPInnerErrorTextField.getText();
        if (text.matches(((k0) this.f77872l).I())) {
            return true;
        }
        tPInnerErrorTextField.setError((CharSequence) getString(d.p(text) ? R.string.wireless_password_isp_error_tip : R.string.wireless_psw_invalid));
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g2(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (f76662z == null) {
            f76662z = new c();
        }
        if (!f76662z.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$getPasswordContentDescription$11", new Object[]{view}))) {
            tPTwoLineItemView.getEndIcon().performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h2(TPTwoLineItemView tPTwoLineItemView) {
        if (TextUtils.isEmpty(tPTwoLineItemView.getContent().getText().toString())) {
            return "";
        }
        return getString(((Boolean) tPTwoLineItemView.getContent().getTag()).booleanValue() ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f76666u == null) {
            this.f76666u = new c();
        }
        if (!this.f76666u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f76666u == null) {
            this.f76666u = new c();
        }
        if (!this.f76666u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            b2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(DialogInterface dialogInterface, int i10) {
        a2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(WanIPv4Params wanIPv4Params, View view) {
        if (this.f76666u == null) {
            this.f76666u = new c();
        }
        if (!this.f76666u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$showInternetIpv4View$6", new Object[]{view}))) {
            A2(wanIPv4Params.getIPv4WanBean());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, TPTwoLineItemView tPTwoLineItemView, String str, View view, boolean z10) {
        if (((k0) this.f77872l).Y()) {
            tPIndicatorInnerErrorTextField.z0(z10);
        }
        boolean z11 = false;
        if (z10) {
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            tPIndicatorInnerErrorTextField.findViewById(R.id.end_icon_password).setVisibility(0);
            Selection.setSelection(tPIndicatorInnerErrorTextField.getEditText().getText(), tPIndicatorInnerErrorTextField.getText().length());
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(tPIndicatorInnerErrorTextField.getText());
        ImageView endIcon = tPTwoLineItemView.getEndIcon();
        if (isEmpty) {
            endIcon.setVisibility(0);
            tPIndicatorInnerErrorTextField.findViewById(R.id.end_icon_password).setVisibility(8);
        } else {
            endIcon.setVisibility(8);
            tPIndicatorInnerErrorTextField.findViewById(R.id.end_icon_password).setVisibility(0);
        }
        V1(tPIndicatorInnerErrorTextField, str);
        v2();
        if (!TextUtils.isEmpty(tPIndicatorInnerErrorTextField.getText()) && tPIndicatorInnerErrorTextField.getText().length() >= ((k0) this.f77872l).N() && !((k0) this.f77872l).c0()) {
            z11 = true;
        }
        E2(tPIndicatorInnerErrorTextField, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        tPIndicatorInnerErrorTextField.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void q2(TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, TPTwoLineItemView tPTwoLineItemView, View view) {
        if (f76662z == null) {
            f76662z = new c();
        }
        if (!f76662z.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$showPasswdEditView$5", new Object[]{view}))) {
            tPIndicatorInnerErrorTextField.getEditText().requestFocus();
            tPTwoLineItemView.getEndIcon().setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (this.f76666u == null) {
            this.f76666u = new c();
        }
        if (!this.f76666u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSettingFragment", "lambda$showPasswdView$2", new Object[]{view}))) {
            boolean z10 = !((Boolean) tPTwoLineItemView.getContent().getTag()).booleanValue();
            tPTwoLineItemView.getContent().setTag(Boolean.valueOf(z10));
            u2(z10, tPTwoLineItemView);
        }
    }

    private boolean s2(String str) {
        return f76661y.equals(str);
    }

    @NonNull
    public static MeshConfigBackupSettingFragment t2(ConfigBackupSetResult configBackupSetResult, boolean z10, com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        bundle.putSerializable(f76658v, configBackupSetResult);
        bundle.putBoolean(f76659w, z10);
        MeshConfigBackupSettingFragment meshConfigBackupSettingFragment = new MeshConfigBackupSettingFragment();
        meshConfigBackupSettingFragment.setArguments(bundle);
        return meshConfigBackupSettingFragment;
    }

    private void u2(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        TransformationMethod transformationMethod;
        TextView textView;
        if (z10) {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            tPTwoLineItemView.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            textView = tPTwoLineItemView.getContent();
            transformationMethod = PasswordTransformationMethod.getInstance();
        }
        textView.setTransformationMethod(transformationMethod);
    }

    /* access modifiers changed from: private */
    public void v2() {
        Button button;
        boolean z10 = true;
        if (!this.f76665t.isEmpty()) {
            Iterator<Map.Entry<String, TPIndicatorInnerErrorTextField>> it2 = this.f76665t.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) it2.next().getValue();
                if (tPIndicatorInnerErrorTextField.j0() && !tPIndicatorInnerErrorTextField.k0()) {
                    button = ((ua) this.f21616j).f85672e;
                    z10 = false;
                    break;
                }
            }
            button.setEnabled(z10);
        }
        button = ((ua) this.f21616j).f85672e;
        button.setEnabled(z10);
    }

    private void w2() {
        if (this.f76663r != null) {
            if (e2()) {
                ((ua) this.f21616j).f85678k.setVisibility(8);
                ((ua) this.f21616j).f85675h.setVisibility(8);
            } else {
                y2(this.f76663r.getIpv4());
                if (!((k0) this.f77872l).f0() || this.f76663r.getIpv6() == null) {
                    ((ua) this.f21616j).f85677j.setVisibility(8);
                    ((ua) this.f21616j).f85676i.K(false);
                } else {
                    ((ua) this.f21616j).f85677j.setVisibility(0);
                    ((ua) this.f21616j).f85676i.K(true);
                    z2(this.f76663r.getIpv6());
                }
            }
            F2(this.f76663r.getWireless());
            B2();
        }
    }

    private void x2() {
        new x2.b(requireContext()).m(R.string.onboarding_config_backup_restore_create_content).B(R.string.onboarding_config_backup_restore_create_action, new s(this)).r(R.string.common_cancel, new t()).O();
    }

    private void y2(WanIPv4Params wanIPv4Params) {
        if (wanIPv4Params == null || wanIPv4Params.getIPv4WanBean() == null) {
            ((ua) this.f21616j).f85676i.setContentText(com.tplink.tpm5.component.more.wan.b.e(EnumWanConnectType.DYNAMIC_IPV4));
            ((ua) this.f21616j).f85676i.setEndIcon((Drawable) null);
            return;
        }
        ((ua) this.f21616j).f85676i.setContentText(com.tplink.tpm5.component.more.wan.b.e(wanIPv4Params.getIPv4WanBean().getWanConnectType()));
        if (EnumWanConnectType.STATIC_IP.equals(wanIPv4Params.getIPv4WanBean().getWanConnectType())) {
            ((ua) this.f21616j).f85676i.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            ((ua) this.f21616j).f85676i.getEndIcon().setOnClickListener(new o(this, wanIPv4Params));
            return;
        }
        ((ua) this.f21616j).f85676i.setEndIcon((Drawable) null);
    }

    private void z2(WanIPv6Params wanIPv6Params) {
        if (wanIPv6Params == null || !wanIPv6Params.isEnableIPv6()) {
            ((ua) this.f21616j).f85677j.setContentText((int) R.string.common_off);
        } else {
            ((ua) this.f21616j).f85677j.setContentText(com.tplink.tpm5.component.more.wan.b.e((wanIPv6Params.getIPv6WanBean() == null || wanIPv6Params.getIPv6WanBean().getWanConnectType() == null) ? EnumWanConnectType.DYNAMIC_IPV6 : wanIPv6Params.getIPv6WanBean().getWanConnectType()));
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: T1 */
    public ua q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        return ua.d(layoutInflater, viewGroup, false);
    }

    public void U1(@NonNull TPInnerErrorTextField tPInnerErrorTextField, String str) {
        String text = tPInnerErrorTextField.getText();
        tPInnerErrorTextField.setError((CharSequence) text.length() > ((k0) this.f77872l).M(s2(str), text) ? getString(R.string.please_enter_from_to_characters, Integer.valueOf(((k0) this.f77872l).N()), Integer.valueOf(((k0) this.f77872l).M(s2(str), text))) : (TextUtils.isEmpty(text) || !d.q(text)) ? null : getString(R.string.wireless_psw_invalid));
    }

    public boolean V1(@NonNull TPInnerErrorTextField tPInnerErrorTextField, String str) {
        int i10;
        String string;
        String text = tPInnerErrorTextField.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() > ((k0) this.f77872l).M(s2(str), text)) {
                string = getString(R.string.please_enter_from_to_characters, Integer.valueOf(((k0) this.f77872l).N()), Integer.valueOf(((k0) this.f77872l).M(s2(str), text)));
            } else {
                if (d.q(text)) {
                    i10 = R.string.wireless_psw_invalid;
                } else if (text.length() >= ((k0) this.f77872l).N()) {
                    if (!((k0) this.f77872l).g0() || !((k0) this.f77872l).c0()) {
                        if (((k0) this.f77872l).g0() && !d.o(text)) {
                            i10 = R.string.wireless_password_isp_error_tip;
                        }
                    } else if (!f2(tPInnerErrorTextField)) {
                        return false;
                    }
                    if (((k0) this.f77872l).Y() && !d.i(text)) {
                        i10 = R.string.wireless_password_brazil_error_tip;
                    } else if (text.endsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || text.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                        tPInnerErrorTextField.setHelperText(getString(R.string.wireless_password_start_end_with_space_tip));
                        return true;
                    } else {
                        tPInnerErrorTextField.setError((CharSequence) null);
                        return true;
                    }
                }
                string = getString(i10);
            }
            tPInnerErrorTextField.setError((CharSequence) string);
            return false;
        }
        string = ((k0) this.f77872l).H();
        tPInnerErrorTextField.setError((CharSequence) string);
        return false;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((ua) this.f21616j).f85685r.f22378b);
    }

    public boolean m() {
        requireActivity().getWindow().clearFlags(8192);
        return f.a(this);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f76663r = (ConfigBackupSetResult) getArguments().getSerializable(f76658v);
            this.f76664s = getArguments().getBoolean(f76659w);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ua) this.f21616j).f85673f.setOnClickListener(new v(this));
        ((ua) this.f21616j).f85672e.setOnClickListener(new w(this));
        w2();
        T t10 = this.f21616j;
        g.x(((ua) t10).f85685r.f22378b, ((ua) t10).f85671d);
        c2(((ua) this.f21616j).f85687t);
        c2(((ua) this.f21616j).f85691x);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((k0) this.f77872l).V(this.f77875o.B0());
        ((k0) this.f77872l).T(this.f77875o.g0());
    }
}
