package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.xt;
import java.util.Objects;
import kotlin.d1;

public class MeshIPv6SettingFragment extends BaseMvvmModalSheet<xt> {
    private static final int E3 = 0;
    private static final int E4 = 2;
    private static final int M3 = 1;

    /* renamed from: w3  reason: collision with root package name */
    private static final String f77430w3 = "extra_ipv4_connect_type";
    private Snackbar O2;
    private QsWanIPv6Bean V1 = null;
    private sb.c V2;

    /* renamed from: b2  reason: collision with root package name */
    private String f77431b2;

    /* renamed from: i2  reason: collision with root package name */
    private QsWanIPv6Bean f77432i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private String f77433v2;
    /* access modifiers changed from: private */

    /* renamed from: w2  reason: collision with root package name */
    public int f77434w2 = 0;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public int f77435x2 = 64;

    /* renamed from: y2  reason: collision with root package name */
    private v f77436y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((xt) MeshIPv6SettingFragment.this.Y).f86540x.setError((CharSequence) null);
            String obj = editable.toString();
            if (!TextUtils.isEmpty(obj) && xd.b.d(obj) > 255) {
                ((xt) MeshIPv6SettingFragment.this.Y).f86540x.setError((CharSequence) MeshIPv6SettingFragment.this.getString(R.string.advanced_pppep_username_invalid));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            ((xt) MeshIPv6SettingFragment.this.Y).f86539w.setError((CharSequence) null);
            String obj = editable.toString();
            if (!TextUtils.isEmpty(obj) && xd.b.d(obj) > 255) {
                ((xt) MeshIPv6SettingFragment.this.Y).f86539w.setError((CharSequence) MeshIPv6SettingFragment.this.getString(R.string.advanced_pppep_password_invalid));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            MeshIPv6SettingFragment.this.c4(true, 0);
            Integer c10 = ExtensionsKt.c(((xt) MeshIPv6SettingFragment.this.Y).f86521e.getText());
            if (c10 != null && c10.intValue() >= 0 && c10.intValue() <= 32) {
                int unused = MeshIPv6SettingFragment.this.f77434w2 = c10.intValue();
            }
            MeshIPv6SettingFragment.this.O4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            MeshIPv6SettingFragment.this.c4(true, 1);
            if (((xt) MeshIPv6SettingFragment.this.Y).f86521e.getError() == null && !TextUtils.isEmpty(((xt) MeshIPv6SettingFragment.this.Y).f86521e.getText())) {
                Integer b10 = ExtensionsKt.b(editable);
                int Q3 = MeshIPv6SettingFragment.this.f77434w2 + 32;
                if (b10 != null && b10.intValue() >= 1 && b10.intValue() <= Q3) {
                    int unused = MeshIPv6SettingFragment.this.f77435x2 = b10.intValue();
                } else {
                    int unused2 = MeshIPv6SettingFragment.this.f77435x2 = Q3;
                }
                MeshIPv6SettingFragment.this.O4();
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {
        e() {
        }

        public void afterTextChanged(Editable editable) {
            MeshIPv6SettingFragment.this.c4(true, 2);
            MeshIPv6SettingFragment.this.O4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {
        f() {
        }

        public void afterTextChanged(Editable editable) {
            ((xt) MeshIPv6SettingFragment.this.Y).f86528l.setError((CharSequence) null);
            MeshIPv6SettingFragment.this.O4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @NonNull
    public static MeshIPv6SettingFragment B4(QsWanIPv6Bean qsWanIPv6Bean, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.R, qsWanIPv6Bean);
        bundle.putString(f77430w3, str);
        MeshIPv6SettingFragment meshIPv6SettingFragment = new MeshIPv6SettingFragment();
        meshIPv6SettingFragment.setArguments(bundle);
        return meshIPv6SettingFragment;
    }

    private void C4() {
        ((xt) this.Y).f86538v.setVisibility(8);
        ((xt) this.Y).f86519c.setVisibility(8);
        ((xt) this.Y).f86522f.setVisibility(8);
        ((xt) this.Y).f86529m.setVisibility(8);
        ((xt) this.Y).f86533q.setVisibility(8);
    }

    private void D4() {
        this.V1.setIpInfoBean(new IPInfoBean());
        if (((xt) this.Y).f86520d.I()) {
            this.V1.getIpInfoBean().setAutoConfig(Boolean.TRUE);
            return;
        }
        this.V1.getIpInfoBean().setAutoConfig(Boolean.FALSE);
        this.V1.getIpInfoBean().setIpv4MaskLength(Integer.valueOf(this.f77434w2));
        this.V1.getIpInfoBean().setIp6rdPrefixLength(Integer.valueOf(this.f77435x2));
        this.V1.getIpInfoBean().setIp6rdPrefix(((xt) this.Y).f86524h.getText());
        this.V1.getIpInfoBean().setRelayIPv4Address(((xt) this.Y).f86528l.getText());
    }

    private void E4() {
        MeshIPv6SelectFragment f42 = MeshIPv6SelectFragment.f4(0, this.V1, this.f77431b2, this.f77436y2.W());
        f42.g4(new n(this));
        f42.show(getParentFragmentManager(), "MeshIPv6CommonSelectFragment");
    }

    private void F4(int i10) {
        MeshIPv6SelectFragment e42 = MeshIPv6SelectFragment.e4(i10, this.V1);
        e42.g4(new v(this, i10));
        e42.show(getParentFragmentManager(), "MeshIPv6CommonSelectFragment");
    }

    private void G4(@NonNull String str) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        C4();
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1380801655:
                if (str.equals("bridge")) {
                    c10 = 0;
                    break;
                }
                break;
            case -365495994:
                if (str.equals("pppoev6")) {
                    c10 = 1;
                    break;
                }
                break;
            case 55528:
                if (str.equals(DialType.IPV6_6RD)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1723683:
                if (str.equals("6to4")) {
                    c10 = 3;
                    break;
                }
                break;
            case 581178855:
                if (str.equals("dynamic_ipv6")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                tPTwoLineItemView = ((xt) this.Y).f86532p;
                i10 = R.string.advanced_bridge_ipv6;
                break;
            case 1:
                ((xt) this.Y).f86538v.setVisibility(0);
                ((xt) this.Y).f86529m.setVisibility(0);
                ((xt) this.Y).f86533q.setVisibility(0);
                if ("********".equals(((xt) this.Y).f86539w.getText())) {
                    ((xt) this.Y).f86539w.setInputType(145);
                    ((xt) this.Y).f86539w.setPasswordVisibilityToggleEnabled(false);
                } else {
                    ((xt) this.Y).f86539w.setInputType(129);
                    ((xt) this.Y).f86539w.setPasswordVisibilityToggleEnabled(true);
                }
                tPTwoLineItemView = ((xt) this.Y).f86532p;
                i10 = R.string.advanced_pppoe;
                break;
            case 2:
                ((xt) this.Y).f86532p.setContentText((int) R.string.advanced_6rd);
                ((xt) this.Y).f86519c.setVisibility(0);
                ((xt) this.Y).f86533q.setVisibility(0);
                return;
            case 3:
                ((xt) this.Y).f86533q.setVisibility(0);
                tPTwoLineItemView = ((xt) this.Y).f86532p;
                i10 = R.string.advanced_tunnel_6to4;
                break;
            case 4:
                ((xt) this.Y).f86529m.setVisibility(0);
                ((xt) this.Y).f86533q.setVisibility(0);
                tPTwoLineItemView = ((xt) this.Y).f86532p;
                i10 = R.string.advanced_dynamic_ip;
                break;
            default:
                return;
        }
        tPTwoLineItemView.setContentText(i10);
    }

    private void H4(int i10) {
        EditText editText = ((xt) this.Y).f86526j.getEditText();
        Objects.requireNonNull(editText);
        editText.setHint(getString(R.string.advanced_vlan_error_range_hint_format, 1, Integer.valueOf(i10)));
    }

    private void I4() {
        int i10 = 8;
        if (this.V1.getIpInfoBean() == null) {
            ((xt) this.Y).f86520d.setActionChecked(true);
            ((xt) this.Y).f86522f.setVisibility(8);
            return;
        }
        TPSingleLineItemView tPSingleLineItemView = ((xt) this.Y).f86520d;
        Boolean bool = Boolean.FALSE;
        tPSingleLineItemView.setActionChecked(true ^ bool.equals(this.V1.getIpInfoBean().getAutoConfig()));
        Group group = ((xt) this.Y).f86522f;
        boolean equals = bool.equals(this.V1.getIpInfoBean().getAutoConfig());
        int i11 = 0;
        if (equals) {
            i10 = 0;
        }
        group.setVisibility(i10);
        TPTextField tPTextField = ((xt) this.Y).f86521e;
        if (this.V1.getIpInfoBean().getIpv4MaskLength() != null) {
            i11 = this.V1.getIpInfoBean().getIpv4MaskLength().intValue();
        }
        tPTextField.setText(ExtensionsKt.a(Integer.valueOf(i11)));
        ((xt) this.Y).f86526j.setText(ExtensionsKt.a(Integer.valueOf(this.V1.getIpInfoBean().getIp6rdPrefixLength() == null ? 32 : this.V1.getIpInfoBean().getIp6rdPrefixLength().intValue())));
        ((xt) this.Y).f86524h.setText(this.V1.getIpInfoBean().getIp6rdPrefix());
        ((xt) this.Y).f86528l.setText(this.V1.getIpInfoBean().getRelayIPv4Address());
    }

    private void J4() {
        String dialType = this.V1.getDialType();
        this.f77433v2 = dialType;
        if (dialType == null || dialType.equals("unknown")) {
            this.f77433v2 = "dynamic_ipv6";
            this.V1.setDialType("dynamic_ipv6");
        }
        G4(this.f77433v2);
        h2(Boolean.TRUE);
        if (Objects.equals(this.f77433v2, "pppoev6")) {
            P4();
        }
        if (Objects.equals(this.f77433v2, DialType.IPV6_6RD)) {
            I4();
        }
    }

    private void K4() {
        EnumIPv6AddressType addressType = this.V1.getAddressType();
        if (addressType == null) {
            addressType = EnumIPv6AddressType.AUTO;
            this.V1.setAddressType(addressType);
        }
        ((xt) this.Y).f86518b.setContentText(com.tplink.tpm5.component.more.wan.b.c(requireContext(), addressType));
    }

    private void L4() {
        Boolean enableAutoDNS = this.V1.getEnableAutoDNS();
        if (enableAutoDNS == null) {
            enableAutoDNS = Boolean.TRUE;
            this.V1.setEnableAutoDNS(enableAutoDNS);
        }
        ((xt) this.Y).f86534r.setContentText(enableAutoDNS.booleanValue() ? R.string.advanced_ipv6_address_type_auto : R.string.internet_connection_dns_manual);
    }

    private void M4() {
        J4();
        K4();
        R4();
        L4();
        Q4();
    }

    /* access modifiers changed from: private */
    /* renamed from: N4 */
    public void A4(int i10, QsWanIPv6Bean qsWanIPv6Bean) {
        this.V1 = qsWanIPv6Bean;
        if (i10 != 0) {
            if (i10 == 1) {
                K4();
            } else if (i10 == 2) {
                L4();
            } else if (i10 == 3) {
                R4();
            }
        } else if (!Objects.equals(this.f77433v2, qsWanIPv6Bean.getDialType())) {
            J4();
        }
    }

    /* access modifiers changed from: private */
    public void O4() {
        h2(Boolean.valueOf(!DialType.IPV6_6RD.equals(this.f77433v2) || ((xt) this.Y).f86520d.I() || (((xt) this.Y).f86521e.getError() == null && !TextUtils.isEmpty(((xt) this.Y).f86521e.getText()) && ((xt) this.Y).f86526j.getError() == null && !TextUtils.isEmpty(((xt) this.Y).f86526j.getText()) && ((xt) this.Y).f86524h.getError() == null && !TextUtils.isEmpty(((xt) this.Y).f86524h.getText()) && ((xt) this.Y).f86528l.getError() == null && !TextUtils.isEmpty(((xt) this.Y).f86528l.getText()))));
    }

    private void P4() {
        boolean equals = Boolean.TRUE.equals(this.V1.getEnableShareIPv4UserInfo());
        if (equals && !Objects.equals(this.f77431b2, "pppoe")) {
            Snackbar snackbar = this.O2;
            if (snackbar != null && snackbar.S()) {
                this.O2.A();
            }
            equals = false;
        }
        ((xt) this.Y).f86541y.setActionChecked(equals);
        int i10 = 8;
        ((xt) this.Y).f86540x.setVisibility(equals ? 8 : 0);
        TPTextField tPTextField = ((xt) this.Y).f86539w;
        if (!equals) {
            i10 = 0;
        }
        tPTextField.setVisibility(i10);
        UserInfoBean userInfoBean = this.V1.getUserInfoBean();
        String str = "";
        String username = (userInfoBean == null || userInfoBean.getUsername() == null) ? str : userInfoBean.getUsername();
        if (!TextUtils.isEmpty(username)) {
            ((xt) this.Y).f86539w.setInputType(145);
            ((xt) this.Y).f86539w.setPasswordVisibilityToggleEnabled(false);
            str = "********";
        } else {
            ((xt) this.Y).f86539w.setInputType(129);
            ((xt) this.Y).f86539w.setPasswordVisibilityToggleEnabled(true);
        }
        ((xt) this.Y).f86540x.setText(username);
        ((xt) this.Y).f86539w.setText(str);
    }

    private void Q4() {
        Boolean enablePrefixDelegation = this.V1.getEnablePrefixDelegation();
        if (enablePrefixDelegation == null) {
            enablePrefixDelegation = Boolean.TRUE;
            this.V1.setEnablePrefixDelegation(enablePrefixDelegation);
        }
        ((xt) this.Y).f86542z.setActionChecked(Boolean.TRUE.equals(enablePrefixDelegation));
    }

    private void R4() {
        EnumWanAssignedType lanAssignedType = this.V1.getLanAssignedType();
        if (lanAssignedType == null) {
            lanAssignedType = EnumWanAssignedType.SLAAC;
            this.V1.setLanAssignedType(lanAssignedType);
        }
        ((xt) this.Y).f86530n.setContentText(com.tplink.tpm5.component.more.wan.b.a(requireContext(), lanAssignedType));
    }

    private boolean W3(boolean z10, int i10) {
        if (TextUtils.isEmpty(((xt) this.Y).f86521e.getText())) {
            if (z10) {
                ((xt) this.Y).f86521e.setError((CharSequence) null);
            } else if (i10 == 0) {
                ((xt) this.Y).f86521e.setError((CharSequence) getString(R.string.common_required));
            }
            H4(64);
            return false;
        }
        Integer c10 = ExtensionsKt.c(((xt) this.Y).f86521e.getText());
        int intValue = (c10 == null ? 32 : c10.intValue()) + 32;
        if (c10 == null) {
            ((xt) this.Y).f86521e.setError((CharSequence) null);
            H4(64);
            return true;
        } else if (c10.intValue() < 0 || c10.intValue() > 32) {
            ((xt) this.Y).f86521e.setError((CharSequence) getString(R.string.advanced_6rd_param_out_of_range, 0, 32));
            H4(64);
            return false;
        } else {
            ((xt) this.Y).f86521e.setError((CharSequence) null);
            H4(intValue);
            return true;
        }
    }

    private void X3(boolean z10, int i10) {
        int i11;
        TPTextField tPTextField;
        String text = ((xt) this.Y).f86524h.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.contains(com.tplink.tpm5.component.more.wan.b.K)) {
                tPTextField = ((xt) this.Y).f86524h;
                i11 = R.string.advanced_6rd_prefix_contain_mask_code_error;
            } else if (!text.matches(com.tplink.tpm5.component.more.wan.b.J)) {
                tPTextField = ((xt) this.Y).f86524h;
                i11 = R.string.advanced_6rd_prefix_invalid;
            }
            tPTextField.setError((CharSequence) getString(i11));
            return;
        } else if (!z10) {
            if (i10 == 2) {
                tPTextField = ((xt) this.Y).f86524h;
                i11 = R.string.common_required;
                tPTextField.setError((CharSequence) getString(i11));
                return;
            }
            return;
        }
        ((xt) this.Y).f86524h.setError((CharSequence) null);
    }

    private void Y3(boolean z10, int i10) {
        String str;
        TPTextField tPTextField;
        if (!TextUtils.isEmpty(((xt) this.Y).f86526j.getText())) {
            Integer c10 = ExtensionsKt.c(((xt) this.Y).f86526j.getText());
            if (c10 != null && (c10.intValue() < 1 || c10.intValue() > 64)) {
                tPTextField = ((xt) this.Y).f86526j;
                str = getString(R.string.advanced_6rd_param_out_of_range, 1, 64);
                tPTextField.setError((CharSequence) str);
                return;
            }
        } else if (!z10) {
            if (i10 == 1) {
                tPTextField = ((xt) this.Y).f86526j;
                str = getString(R.string.common_required);
                tPTextField.setError((CharSequence) str);
                return;
            }
            return;
        }
        ((xt) this.Y).f86526j.setError((CharSequence) null);
    }

    private boolean Z3(boolean z10, int i10) {
        if (TextUtils.isEmpty(((xt) this.Y).f86526j.getText())) {
            if (z10) {
                ((xt) this.Y).f86526j.setError((CharSequence) null);
            } else if (i10 == 1) {
                ((xt) this.Y).f86526j.setError((CharSequence) getString(R.string.common_required));
            }
            return false;
        }
        Integer c10 = ExtensionsKt.c(((xt) this.Y).f86526j.getText());
        Integer c11 = ExtensionsKt.c(((xt) this.Y).f86521e.getText());
        int intValue = (c11 == null ? 32 : c11.intValue()) + 32;
        if (c10 != null && (c10.intValue() < 1 || c10.intValue() > intValue)) {
            ((xt) this.Y).f86526j.setError((CharSequence) getString(R.string.advanced_6rd_param_out_of_range, 1, Integer.valueOf(intValue)));
            return false;
        }
        ((xt) this.Y).f86526j.setError((CharSequence) null);
        return true;
    }

    private boolean a4(boolean z10, int i10) {
        TPTextField tPTextField;
        int i11;
        String text = ((xt) this.Y).f86524h.getText();
        Integer c10 = ExtensionsKt.c(((xt) this.Y).f86526j.getText());
        if (TextUtils.isEmpty(text)) {
            if (z10) {
                ((xt) this.Y).f86524h.setError((CharSequence) null);
            } else if (i10 == 2) {
                ((xt) this.Y).f86524h.setError((CharSequence) getString(R.string.common_required));
            }
            return false;
        }
        if (text.contains(com.tplink.tpm5.component.more.wan.b.K)) {
            tPTextField = ((xt) this.Y).f86524h;
            i11 = R.string.advanced_6rd_prefix_contain_mask_code_error;
        } else {
            if (text.matches(com.tplink.tpm5.component.more.wan.b.J)) {
                if (this.f77436y2.i(text, c10 == null ? 32 : c10.intValue())) {
                    ((xt) this.Y).f86524h.setError((CharSequence) null);
                    return true;
                }
            }
            tPTextField = ((xt) this.Y).f86524h;
            i11 = R.string.advanced_6rd_prefix_invalid;
        }
        tPTextField.setError((CharSequence) getString(i11));
        return false;
    }

    private boolean b4() {
        TPTextField tPTextField;
        int i10;
        if (TextUtils.isEmpty(((xt) this.Y).f86528l.getText())) {
            tPTextField = ((xt) this.Y).f86528l;
            i10 = R.string.common_required;
        } else if (!com.tplink.tpm5.component.quicksetup.view.common.d.m(((xt) this.Y).f86528l.getText())) {
            tPTextField = ((xt) this.Y).f86528l;
            i10 = R.string.advanced_6rd_prefix_invalid;
        } else {
            ((xt) this.Y).f86528l.setError((CharSequence) null);
            return true;
        }
        tPTextField.setError((CharSequence) getString(i10));
        return false;
    }

    /* access modifiers changed from: private */
    public void c4(boolean z10, int i10) {
        if (!W3(z10, i10)) {
            Y3(z10, i10);
        } else if (Z3(z10, i10)) {
            a4(z10, i10);
            return;
        }
        X3(z10, i10);
    }

    private void d4() {
        if (this.V1.getIpInfoBean() != null) {
            this.V1.getIpInfoBean().setAutoConfig((Boolean) null);
            this.V1.getIpInfoBean().setIpv4MaskLength((Integer) null);
            this.V1.getIpInfoBean().setIp6rdPrefixLength((Integer) null);
            this.V1.getIpInfoBean().setIp6rdPrefix((String) null);
            this.V1.getIpInfoBean().setRelayIPv4Address((String) null);
        }
    }

    private void e4(QsWanIPv6Bean qsWanIPv6Bean) {
        UserInfoBean userInfoBean;
        String str = "";
        if (!((xt) this.Y).f86541y.I()) {
            qsWanIPv6Bean.setEnableShareIPv4UserInfo(Boolean.FALSE);
            if (TextUtils.isEmpty(((xt) this.Y).f86540x.getError()) && TextUtils.isEmpty(((xt) this.Y).f86539w.getError())) {
                userInfoBean = new UserInfoBean();
                userInfoBean.setUsername(((xt) this.Y).f86540x.getText());
                str = ((xt) this.Y).f86539w.getText();
                userInfoBean.setPassword(str);
                qsWanIPv6Bean.setUserInfoBean(userInfoBean);
            } else if (qsWanIPv6Bean.getUserInfoBean() == null || TextUtils.isEmpty(qsWanIPv6Bean.getUserInfoBean().getUsername()) || TextUtils.isEmpty(qsWanIPv6Bean.getUserInfoBean().getPassword())) {
                userInfoBean = new UserInfoBean();
            } else {
                return;
            }
        } else if (Objects.equals(this.f77431b2, "pppoe")) {
            qsWanIPv6Bean.setEnableShareIPv4UserInfo(Boolean.TRUE);
            userInfoBean = null;
            qsWanIPv6Bean.setUserInfoBean(userInfoBean);
        } else {
            qsWanIPv6Bean.setEnableShareIPv4UserInfo(Boolean.FALSE);
            userInfoBean = new UserInfoBean();
        }
        userInfoBean.setUsername(str);
        userInfoBean.setPassword(str);
        qsWanIPv6Bean.setUserInfoBean(userInfoBean);
    }

    @NonNull
    private QsWanIPv6Bean f4() {
        if (((xt) this.Y).f86537u.I()) {
            QsWanIPv6Bean qsWanIPv6Bean = (QsWanIPv6Bean) com.tplink.libtputility.serialize.a.a(this.f77432i2);
            Boolean bool = Boolean.TRUE;
            qsWanIPv6Bean.setEnableIpv6(bool);
            qsWanIPv6Bean.setDialType(this.V1.getDialType());
            if (Objects.equals(this.V1.getDialType(), "pppoev6")) {
                e4(qsWanIPv6Bean);
            } else {
                qsWanIPv6Bean.setEnableShareIPv4UserInfo((Boolean) null);
                qsWanIPv6Bean.setUserInfoBean((UserInfoBean) null);
            }
            if (((xt) this.Y).f86529m.getVisibility() == 0) {
                qsWanIPv6Bean.setAddressType(this.V1.getAddressType());
                qsWanIPv6Bean.setEnablePrefixDelegation(Boolean.valueOf(((xt) this.Y).f86542z.I()));
            } else {
                qsWanIPv6Bean.setAddressType((EnumIPv6AddressType) null);
                qsWanIPv6Bean.setEnablePrefixDelegation((Boolean) null);
            }
            if (((xt) this.Y).f86533q.getVisibility() == 0) {
                qsWanIPv6Bean.setEnableAutoDNS(this.V1.getEnableAutoDNS());
                qsWanIPv6Bean.setIpInfoBean(this.V1.getIpInfoBean());
                qsWanIPv6Bean.setLanAssignedType(this.V1.getLanAssignedType());
                return qsWanIPv6Bean;
            }
            qsWanIPv6Bean.setEnableAutoDNS(bool);
            qsWanIPv6Bean.setIpInfoBean((IPInfoBean) null);
            qsWanIPv6Bean.setLanAssignedType((EnumWanAssignedType) null);
            return qsWanIPv6Bean;
        }
        QsWanIPv6Bean qsWanIPv6Bean2 = new QsWanIPv6Bean();
        qsWanIPv6Bean2.setEnableIpv6(Boolean.FALSE);
        return qsWanIPv6Bean2;
    }

    private void g4() {
        ((xt) this.Y).f86520d.getActionSwitch().setOnUserCheckedChangeListener(new c0(this));
        ((xt) this.Y).f86521e.addTextChangedListener(new c());
        EditText editText = ((xt) this.Y).f86521e.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new o(this));
        EditText editText2 = ((xt) this.Y).f86521e.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setHint(getString(R.string.advanced_vlan_error_range_hint_format, 0, 32));
        ((xt) this.Y).f86526j.addTextChangedListener(new d());
        EditText editText3 = ((xt) this.Y).f86526j.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new p(this));
        H4(64);
        ((xt) this.Y).f86524h.addTextChangedListener(new e());
        ((xt) this.Y).f86524h.getEditText().setOnFocusChangeListener(new q(this));
        ((xt) this.Y).f86528l.addTextChangedListener(new f());
        ((xt) this.Y).f86528l.getEditText().setOnFocusChangeListener(new r(this));
        ((xt) this.Y).f86521e.setText(ExtensionsKt.a(0));
        ((xt) this.Y).f86526j.setText(ExtensionsKt.a(32));
    }

    private void h4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            QsWanIPv6Bean qsWanIPv6Bean = (QsWanIPv6Bean) arguments.getSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.R);
            this.f77432i2 = qsWanIPv6Bean;
            if (qsWanIPv6Bean == null) {
                QsWanIPv6Bean qsWanIPv6Bean2 = new QsWanIPv6Bean();
                this.f77432i2 = qsWanIPv6Bean2;
                qsWanIPv6Bean2.setEnableIpv6(Boolean.FALSE);
            }
            this.V1 = (QsWanIPv6Bean) com.tplink.libtputility.serialize.a.a(this.f77432i2);
            this.f77431b2 = arguments.getString(f77430w3, (String) null);
        }
    }

    private void i4() {
        ((xt) this.Y).f86541y.setActionCheckedChangeListener(new u(this));
        ((xt) this.Y).f86540x.addTextChangedListener(new a());
        ((xt) this.Y).f86539w.addTextChangedListener(new b());
    }

    private void j4() {
        if (this.V1 != null) {
            ((xt) this.Y).f86532p.setOnClickListener(new w(this));
            ((xt) this.Y).f86518b.setOnClickListener(new x(this));
            ((xt) this.Y).f86534r.setOnClickListener(new y(this));
            ((xt) this.Y).f86530n.setOnClickListener(new z(this));
            ((xt) this.Y).f86537u.setActionCheckedChangeListener(new a0(this));
            ((xt) this.Y).f86542z.setActionCheckedChangeListener(new b0(this));
            i4();
            g4();
            boolean booleanValue = this.V1.getEnableIpv6().booleanValue();
            ((xt) this.Y).f86537u.setActionChecked(booleanValue);
            if (booleanValue) {
                ((xt) this.Y).f86536t.setVisibility(0);
                M4();
                return;
            }
            ((xt) this.Y).f86536t.setVisibility(8);
        }
    }

    private boolean k4() {
        if (((xt) this.Y).f86520d.I()) {
            return true;
        }
        return W3(false, 0) && Z3(false, 1) && a4(false, 2) && b4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(TPModalBottomSheet tPModalBottomSheet) {
        if (!DialType.IPV6_6RD.equals(this.f77433v2)) {
            d4();
        } else if (!k4()) {
            h2(Boolean.FALSE);
            return;
        } else {
            if (this.f77432i2 != null) {
                D4();
            }
            dismiss();
        }
        this.f77436y2.x0(f4());
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(View view, boolean z10) {
        if (z10) {
            ((xt) this.Y).f86521e.setError((CharSequence) null);
        } else {
            c4(false, 0);
        }
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view, boolean z10) {
        if (z10) {
            ((xt) this.Y).f86526j.setError((CharSequence) null);
        } else {
            c4(false, 1);
        }
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(View view, boolean z10) {
        if (z10) {
            ((xt) this.Y).f86524h.setError((CharSequence) null);
        } else {
            c4(false, 2);
        }
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view, boolean z10) {
        TPTextField tPTextField = ((xt) this.Y).f86528l;
        if (z10) {
            tPTextField.setError((CharSequence) null);
            ((xt) this.Y).f86528l.getEditText().setHint("X.X.X.X");
        } else {
            tPTextField.getEditText().setHint(R.string.common_required);
            b4();
        }
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((xt) this.Y).f86522f.setVisibility(z10 ? 8 : 0);
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 r4(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.V(com.tplink.libtputility.platform.a.j(requireActivity()));
        aVar.L(true);
        aVar.Q(-2);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(CompoundButton compoundButton, boolean z10, boolean z11) {
        Snackbar snackbar;
        int i10 = 8;
        ((xt) this.Y).f86540x.setVisibility(z10 ? 8 : 0);
        TPTextField tPTextField = ((xt) this.Y).f86539w;
        if (!z10) {
            i10 = 0;
        }
        tPTextField.setVisibility(i10);
        ((xt) this.Y).f86541y.K(!z10);
        if (!z11) {
            return;
        }
        if (!z10 || Objects.equals(this.f77431b2, "pppoe") || getDialog() == null) {
            if (!z10 && (snackbar = this.O2) != null && snackbar.S()) {
                this.O2.A();
            }
            this.V1.setEnableShareIPv4UserInfo(Boolean.valueOf(z10));
            return;
        }
        this.V1.setEnableShareIPv4UserInfo(Boolean.FALSE);
        ((xt) this.Y).f86541y.setActionChecked(false);
        ((xt) this.Y).f86540x.setVisibility(0);
        ((xt) this.Y).f86539w.setVisibility(0);
        this.O2 = TPSnackBar.p(getDialog().getWindow().getDecorView(), getString(R.string.advanced_ipv6_pppoe_username_empty), new t(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshIPv6SettingFragment", "lambda$initView$1", new Object[]{view}))) {
            E4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshIPv6SettingFragment", "lambda$initView$2", new Object[]{view}))) {
            F4(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshIPv6SettingFragment", "lambda$initView$3", new Object[]{view}))) {
            F4(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshIPv6SettingFragment", "lambda$initView$4", new Object[]{view}))) {
            F4(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((xt) this.Y).f86536t.setVisibility(z10 ? 0 : 8);
        if (z11) {
            this.V1.setEnableIpv6(Boolean.valueOf(z10));
            if (z10) {
                M4();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.V1.setEnablePrefixDelegation(Boolean.valueOf(z10));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(QsWanIPv6Bean qsWanIPv6Bean) {
        A4(0, qsWanIPv6Bean);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        R1(false);
        C2(Integer.valueOf(R.string.advanced_ipv6));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_wan_ipv6_setting));
        V1(new s(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: V3 */
    public xt G2(@NonNull View view, @Nullable Bundle bundle) {
        return xt.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77436y2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        h4();
        j4();
    }
}
