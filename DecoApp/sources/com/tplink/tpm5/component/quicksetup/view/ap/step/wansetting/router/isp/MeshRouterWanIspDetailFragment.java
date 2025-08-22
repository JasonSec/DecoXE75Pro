package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.more.wan.view.u;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshPPPOEAdvancedBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshAdvancedSettingFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import gk.ha;
import gk.ik;
import gk.lk;
import gk.yt;
import java.util.ArrayList;
import java.util.Objects;
import sb.d;

public class MeshRouterWanIspDetailFragment extends MeshOnboardingBaseFragment<ha, v> {
    public static final String A = "connection_mode_ipv6";
    public static final String B = "connection_mode_ipv4";
    public static final String C = "connection_mode";
    private static final String D = "isp_profile";
    private static sb.c E;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public lk f77555r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public ik f77556s;

    /* renamed from: t  reason: collision with root package name */
    private String f77557t = B;

    /* renamed from: u  reason: collision with root package name */
    private String f77558u = "pppoe";

    /* renamed from: v  reason: collision with root package name */
    private MeshPPPOEAdvancedBean f77559v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public DslIspProfileBean f77560w;

    /* renamed from: x  reason: collision with root package name */
    private QsWanIPv6Bean f77561x;

    /* renamed from: y  reason: collision with root package name */
    private QsWanBean f77562y;

    /* renamed from: z  reason: collision with root package name */
    private sb.c f77563z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            String obj = editable.toString();
            if (MeshRouterWanIspDetailFragment.this.f77560w.getPrefix() != null) {
                obj = MeshRouterWanIspDetailFragment.this.f77560w.getPrefix() + obj;
            }
            if (MeshRouterWanIspDetailFragment.this.f77560w.getPostfix() != null) {
                obj = obj + MeshRouterWanIspDetailFragment.this.f77560w.getPostfix();
            }
            if (obj.length() > 255) {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77555r.f83527d;
                str = MeshRouterWanIspDetailFragment.this.getString(R.string.quicksetup_ip_setting_username_invalid);
            } else {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77555r.f83527d;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanIspDetailFragment.this.B2();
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
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 255) {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77555r.f83528e;
                str = MeshRouterWanIspDetailFragment.this.getString(R.string.wireless_psw_invalid);
            } else {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77555r.f83528e;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanIspDetailFragment.this.B2();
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
            TPTextField tPTextField;
            String str;
            if (xd.b.d(editable.toString()) > 63) {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77556s.f82715c;
                str = MeshRouterWanIspDetailFragment.this.getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid);
            } else {
                tPTextField = MeshRouterWanIspDetailFragment.this.f77556s.f82715c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            MeshRouterWanIspDetailFragment.this.B2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void B2() {
        Pair pair;
        v vVar;
        String str = this.f77558u;
        str.hashCode();
        boolean z10 = false;
        boolean z11 = true;
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1322525251:
                if (str.equals("dslite")) {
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
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if ((n2() && !this.f77556s.f82714b.I()) || !n2()) {
                    if (U1() && !TextUtils.isEmpty(this.f77556s.f82715c.getText())) {
                        z10 = true;
                    }
                    z11 = z10;
                    break;
                }
            case 1:
            case 2:
                z11 = X1();
                break;
        }
        if (B.equals(this.f77557t)) {
            S1(z11);
            vVar = (v) this.f77872l;
            pair = new Pair(Boolean.valueOf(z11), (Object) null);
        } else {
            T1(z11);
            vVar = (v) this.f77872l;
            pair = new Pair((Object) null, Boolean.valueOf(z11));
        }
        vVar.F0(pair);
    }

    private void C2() {
        DslIspProfileBean dslIspProfileBean;
        DslIspProfileBean dslIspProfileBean2;
        int i10 = 8;
        if (B.equals(this.f77557t)) {
            DslIspProfileBean dslIspProfileBean3 = this.f77560w;
            if (dslIspProfileBean3 == null || !dslIspProfileBean3.isTelecomIspProfile()) {
                this.f77555r.f83529f.setVisibility(8);
            } else {
                this.f77555r.f83529f.setVisibility(0);
            }
            QsIspBean wanIspBean = this.f77876p.b().getWanIspBean();
            QsWanBean qsWanBean = this.f77562y;
            if (qsWanBean == null || qsWanBean.getUserInfo() == null || (dslIspProfileBean2 = this.f77560w) == null || !Objects.equals(dslIspProfileBean2.getIspName(), wanIspBean.getName())) {
                E2(this.f77555r.f83527d);
                D2(this.f77555r.f83528e);
            } else {
                QsIpAccountBean userInfo = this.f77562y.getUserInfo();
                this.f77555r.f83527d.setText(userInfo.getUsername());
                this.f77555r.f83528e.setText(userInfo.getPassword());
            }
            DslIspProfileBean dslIspProfileBean4 = this.f77560w;
            if (dslIspProfileBean4 == null || !dslIspProfileBean4.isAutoAccountProfile()) {
                this.f77555r.f83525b.setVisibility(8);
                this.f77555r.f83526c.setActionChecked(false);
                this.f77555r.f83530g.setVisibility(0);
            } else {
                this.f77555r.f83525b.setVisibility(0);
                this.f77555r.f83526c.setTitleText((int) R.string.internet_connection_pppoe_auto_account);
                QsWanBean qsWanBean2 = this.f77562y;
                boolean z10 = qsWanBean2 == null || qsWanBean2.getUserInfo() == null || Boolean.TRUE.equals(this.f77562y.getUserInfo().getAutoConfig());
                this.f77555r.f83526c.setActionChecked(z10);
                TPConstraintCardView tPConstraintCardView = this.f77555r.f83530g;
                if (!z10) {
                    i10 = 0;
                }
                tPConstraintCardView.setVisibility(i10);
                if (z10) {
                    this.f77555r.f83527d.setText("");
                    this.f77555r.f83528e.setText("");
                }
            }
            this.f77555r.f83526c.setEnabled(true);
            this.f77555r.f83526c.setEnabled(true);
            this.f77555r.f83526c.getTitle().setEnabled(true);
            return;
        }
        this.f77555r.f83529f.setVisibility(8);
        if ("pppoe".equals(this.f77560w.getDialType())) {
            this.f77555r.f83530g.setVisibility(8);
            this.f77555r.f83525b.setVisibility(0);
            this.f77555r.f83526c.setTitleText((int) R.string.internet_connecttion_ipv6_synv_ipv4_account);
            this.f77555r.f83526c.setActionChecked(true);
            this.f77555r.f83526c.setEnabled(false);
            this.f77555r.f83526c.setEnabled(false);
            this.f77555r.f83526c.getTitle().setEnabled(false);
            return;
        }
        this.f77555r.f83525b.setVisibility(8);
        this.f77555r.f83530g.setVisibility(0);
        QsIspBean wanIspBean2 = this.f77876p.b().getWanIspBean();
        QsWanBean qsWanBean3 = this.f77562y;
        if (qsWanBean3 == null || qsWanBean3.getIpv6() == null || this.f77562y.getIpv6().getUserInfoBean() == null || (dslIspProfileBean = this.f77560w) == null || !Objects.equals(dslIspProfileBean.getIspName(), wanIspBean2.getName())) {
            E2(this.f77555r.f83527d);
            D2(this.f77555r.f83528e);
            return;
        }
        UserInfoBean userInfoBean = this.f77562y.getIpv6().getUserInfoBean();
        this.f77555r.f83527d.setText(userInfoBean.getUsername());
        this.f77555r.f83528e.setText(userInfoBean.getPassword());
    }

    private void D2(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        tPTextField.setText(this.f77560w.getPassword());
        tPTextField.setEnabled(this.f77560w.getPassword() != null ? this.f77560w.isPasswordEditable() : true);
    }

    private void E2(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77560w.getUsername() != null) {
            tPTextField.setEnabled(this.f77560w.isUsernameEditable());
            tPTextField.setText(this.f77560w.getUsername());
            return;
        }
        tPTextField.setEnabled(true);
        if (this.f77560w.getPrefix() != null) {
            tPTextField.setPrefixText(this.f77560w.getPrefix());
        } else {
            tPTextField.setPrefixText("");
        }
        if (this.f77560w.getPostfix() != null) {
            tPTextField.setSuffixText(this.f77560w.getPostfix());
        } else {
            tPTextField.setSuffixText("");
        }
    }

    private void F2() {
        if (!"isp".equals(this.f77560w.getType()) || this.f77560w.getVlanId() == null) {
            ((ha) this.f21616j).f82395k.setVisibility(8);
            return;
        }
        ((ha) this.f21616j).f82395k.setVisibility(0);
        ((ha) this.f21616j).f82396l.setContentText(String.valueOf(this.f77560w.getVlanId()));
    }

    private void G2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_nav_cross).j(R.string.talkback_close).s(new u()).f(R.layout.sheet_wan_isp_account_guide).g(new d()).L(getParentFragmentManager(), "WAN_ISP_ACCOUNT_GUIDE");
    }

    private void S1(boolean z10) {
        if (z10) {
            ((v) this.f77872l).y0(c2());
            ((v) this.f77872l).A0(b2());
            ((v) this.f77872l).z0(a2());
        }
    }

    private void T1(boolean z10) {
        if (z10) {
            ((v) this.f77872l).A0(b2());
            ((v) this.f77872l).z0(a2());
            ((v) this.f77872l).E0(Z1());
        }
    }

    private boolean U1() {
        String trim = this.f77556s.f82715c.getText().trim();
        if (xd.b.d(trim) > 63 || !vd.b.t(trim)) {
            this.f77556s.f82715c.setError((CharSequence) getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid));
            return false;
        }
        this.f77556s.f82715c.setError((CharSequence) null);
        return true;
    }

    private boolean V1(TPTextField tPTextField, @NonNull DslIspProfileBean dslIspProfileBean) {
        if ((dslIspProfileBean.getPassword() == null || dslIspProfileBean.isPasswordEditable()) && tPTextField.getText().length() > 255) {
            tPTextField.setError((CharSequence) getString(R.string.wireless_psw_invalid));
            return false;
        }
        tPTextField.setError((CharSequence) null);
        return true;
    }

    private boolean W1(TPTextField tPTextField, @NonNull DslIspProfileBean dslIspProfileBean) {
        if (dslIspProfileBean.getUsername() == null || dslIspProfileBean.isUsernameEditable()) {
            String text = tPTextField.getText();
            if (dslIspProfileBean.getPrefix() != null) {
                text = dslIspProfileBean.getPrefix() + text;
            }
            if (dslIspProfileBean.getPostfix() != null) {
                text = text + dslIspProfileBean.getPostfix();
            }
            if (text.length() > 255) {
                tPTextField.setError((CharSequence) getString(R.string.quicksetup_ip_setting_username_invalid));
                return false;
            }
        }
        tPTextField.setError((CharSequence) null);
        return true;
    }

    private boolean X1() {
        boolean z10;
        boolean z11;
        if (this.f77555r.f83530g.getVisibility() == 0) {
            z11 = W1(this.f77555r.f83527d, this.f77560w);
            z10 = V1(this.f77555r.f83528e, this.f77560w);
        } else {
            z11 = true;
            z10 = true;
        }
        return z11 && z10;
    }

    private String Y1() {
        return B.equals(this.f77557t) ? this.f77560w.getDialType() : this.f77560w.getIPv6DialType();
    }

    @NonNull
    private QsWanIPv6Bean Z1() {
        QsWanIPv6Bean qsWanIPv6Bean = new QsWanIPv6Bean();
        qsWanIPv6Bean.setEnableIpv6(Boolean.valueOf(((ha) this.f21616j).f82393i.I()));
        qsWanIPv6Bean.setDialType("pppoev6");
        qsWanIPv6Bean.setAddressType(EnumIPv6AddressType.AUTO);
        Boolean bool = Boolean.TRUE;
        qsWanIPv6Bean.setEnablePrefixDelegation(bool);
        qsWanIPv6Bean.setEnableAutoDNS(bool);
        qsWanIPv6Bean.setLanAssignedType(EnumWanAssignedType.SLAAC);
        qsWanIPv6Bean.setServiceInfoBean(new ServiceInfoBean(false, (String) null, (String) null));
        if ("pppoe".equals(this.f77560w.getDialType())) {
            qsWanIPv6Bean.setUserInfoBean((UserInfoBean) null);
        } else {
            UserInfoBean userInfoBean = new UserInfoBean();
            userInfoBean.setUsername(this.f77555r.f83527d.getText());
            userInfoBean.setPassword(this.f77555r.f83528e.getText());
            qsWanIPv6Bean.setUserInfoBean(userInfoBean);
            bool = Boolean.FALSE;
        }
        qsWanIPv6Bean.setEnableShareIPv4UserInfo(bool);
        return qsWanIPv6Bean;
    }

    private QsMacCloneBean a2() {
        QsMacCloneBean f10 = ((v) this.f77872l).t().f();
        if (!((v) this.f77872l).d0() || f10 != null) {
            return f10;
        }
        QsMacCloneBean qsMacCloneBean = new QsMacCloneBean();
        qsMacCloneBean.setEnable(false);
        return qsMacCloneBean;
    }

    private QsVlanBean b2() {
        QsVlanBean qsVlanBean;
        if ("isp".equals(this.f77560w.getType())) {
            qsVlanBean = new QsVlanBean();
            if (this.f77560w.getVlanId() != null) {
                qsVlanBean.setEnable(true);
                qsVlanBean.setId(this.f77560w.getVlanId());
                qsVlanBean.setPriority(0);
                qsVlanBean.setIspName(this.f77560w.getIspName());
            } else {
                qsVlanBean.setEnable(false);
            }
        } else {
            qsVlanBean = ((v) this.f77872l).M().f();
            if (((v) this.f77872l).h0() && qsVlanBean == null) {
                qsVlanBean = new QsVlanBean();
                qsVlanBean.setEnable(false);
                if (((v) this.f77872l).j0()) {
                    qsVlanBean.setIptvEnable(Boolean.FALSE);
                }
            }
        }
        return qsVlanBean;
    }

    @Nullable
    private QsWanBean c2() {
        String str = this.f77558u;
        str.hashCode();
        if (!str.equals("dslite")) {
            Boolean bool = null;
            if (!str.equals("pppoe")) {
                return null;
            }
            QsIpAccountBean d22 = d2();
            DslIspProfileBean dslIspProfileBean = this.f77560w;
            if (dslIspProfileBean != null && dslIspProfileBean.isAutoAccountProfile()) {
                bool = Boolean.valueOf(this.f77555r.f83526c.I());
            }
            d22.setAutoConfig(bool);
            if (Boolean.TRUE.equals(bool)) {
                d22.setUsername(this.f77560w.getUsername());
                d22.setPassword(this.f77560w.getPassword());
            }
            QsWanBean qsWanBean = new QsWanBean("pppoe", true, d22);
            if (((v) this.f77872l).e0()) {
                if (((v) this.f77872l).A().f() != null) {
                    this.f77559v = ((v) this.f77872l).A().f();
                }
                qsWanBean.setServiceInfoBean(new ServiceInfoBean(this.f77559v.isAdvancedEnable(), this.f77559v.getServiceName(), this.f77559v.getServerName()));
            }
            return qsWanBean;
        }
        String trim = this.f77556s.f82715c.getText().trim();
        QsWanBean qsWanBean2 = new QsWanBean("dslite", true);
        if (n2()) {
            qsWanBean2.setAftrType(this.f77556s.f82714b.I() ? "auto" : "manual");
        }
        if (!n2() || !this.f77556s.f82714b.I()) {
            qsWanBean2.setAftrName(trim);
        }
        return qsWanBean2;
    }

    @NonNull
    private QsIpAccountBean d2() {
        lk lkVar = this.f77555r;
        String f22 = f2(lkVar.f83527d, lkVar.f83528e);
        lk lkVar2 = this.f77555r;
        return new QsIpAccountBean(f22, e2(lkVar2.f83527d, lkVar2.f83528e));
    }

    private String e2(TPTextField tPTextField, TPTextField tPTextField2) {
        if (this.f77560w.isPasswordEditable()) {
            return (!TextUtils.isEmpty(tPTextField.getText()) || !TextUtils.isEmpty(tPTextField2.getText())) ? tPTextField2.getText() : this.f77560w.getPassword() == null ? "" : this.f77560w.getPassword();
        }
        String password = this.f77560w.getPassword();
        return password == null ? tPTextField2.getText() : password;
    }

    private String f2(TPTextField tPTextField, TPTextField tPTextField2) {
        if (this.f77560w.isUsernameEditable()) {
            return (!TextUtils.isEmpty(tPTextField.getText()) || !TextUtils.isEmpty(tPTextField2.getText())) ? tPTextField.getText() : this.f77560w.getUsername() == null ? "" : this.f77560w.getUsername();
        }
        String username = this.f77560w.getUsername();
        if (username != null) {
            return username;
        }
        String text = tPTextField.getText();
        if (this.f77560w.getPrefix() != null) {
            text = this.f77560w.getPrefix() + text;
        }
        String str = text;
        if (this.f77560w.getPostfix() == null) {
            return str;
        }
        return str + this.f77560w.getPostfix();
    }

    private void g2() {
        MeshWanIspAdvancedSettingFragment.R3(this.f77558u, this.f77557t, this.f77560w.getVlanId() == null, getArguments() == null ? new ArrayList() : getArguments().getParcelableArrayList(MeshRouterWanIspSettingFragment.f77567v)).show(getChildFragmentManager(), MeshAdvancedSettingFragment.class.getSimpleName());
    }

    private void h2() {
        if (this.f77562y != null) {
            if (n2()) {
                this.f77556s.f82714b.setActionChecked(this.f77562y.getAftrType() == null || "auto".equals(this.f77562y.getAftrType()));
            }
            if (!n2() || "manual".equals(this.f77562y.getAftrType()) || this.f77562y.getAftrType() == null) {
                String aftrName = this.f77562y.getAftrName();
                TPTextField tPTextField = this.f77556s.f82715c;
                if (aftrName == null) {
                    aftrName = "";
                }
                tPTextField.setText(aftrName);
            }
        }
    }

    private void i2() {
        QsWanBean qsWanBean = this.f77562y;
        ServiceInfoBean serviceInfoBean = qsWanBean == null ? null : qsWanBean.getServiceInfoBean();
        boolean z10 = serviceInfoBean != null && serviceInfoBean.isEnable();
        String str = "";
        String serviceName = (serviceInfoBean == null || serviceInfoBean.getServiceName() == null) ? str : serviceInfoBean.getServiceName();
        if (!(serviceInfoBean == null || serviceInfoBean.getServerName() == null)) {
            str = serviceInfoBean.getServerName();
        }
        this.f77559v = new MeshPPPOEAdvancedBean(z10, serviceName, str);
    }

    private void j2() {
        if (this.f77560w != null) {
            this.f77555r.f83529f.setOnClickListener(new k(this));
            this.f77555r.f83526c.setActionCheckedChangeListener(new b(this));
            C2();
            if (((v) this.f77872l).e0()) {
                i2();
            }
        }
    }

    private void k2() {
        if (n2()) {
            this.f77556s.f82714b.setActionChecked(true);
            this.f77556s.f82714b.setVisibility(0);
            this.f77556s.f82714b.K(false);
            this.f77556s.f82716d.setVisibility(0);
            this.f77556s.f82715c.setVisibility(8);
        } else {
            this.f77556s.f82714b.setVisibility(8);
            this.f77556s.f82716d.setVisibility(8);
            this.f77556s.f82715c.setVisibility(0);
        }
        this.f77556s.f82714b.getActionSwitch().setOnUserCheckedChangeListener(new h(this));
        this.f77556s.f82715c.addTextChangedListener(new c());
        EditText editText = this.f77556s.f82715c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new i(this));
    }

    private void l2() {
        if (this.f77561x == null) {
            this.f77561x = new QsWanIPv6Bean();
        }
        if (this.f77561x.getEnableIpv6() == null) {
            this.f77561x.setEnableIpv6(Boolean.TRUE);
        }
        if (this.f77561x.getAddressType() == null) {
            this.f77561x.setAddressType(EnumIPv6AddressType.AUTO);
        }
        if (this.f77561x.getEnablePrefixDelegation() == null) {
            this.f77561x.setEnablePrefixDelegation(Boolean.TRUE);
        }
        if (this.f77561x.getEnableAutoDNS() == null) {
            this.f77561x.setEnableAutoDNS(Boolean.TRUE);
        }
        if (this.f77561x.getLanAssignedType() == null) {
            this.f77561x.setLanAssignedType(EnumWanAssignedType.SLAAC);
        }
    }

    private void m2() {
        this.f77555r.f83527d.addTextChangedListener(new a());
        this.f77555r.f83528e.addTextChangedListener(new b());
    }

    private boolean n2() {
        return ((v) this.f77872l).X();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        if (this.f77563z == null) {
            this.f77563z = new sb.c();
        }
        if (!this.f77563z.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshRouterWanIspDetailFragment", "lambda$handlePPPoEView$7", new Object[]{view}))) {
            G2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11 && B.equals(this.f77557t)) {
            this.f77555r.f83530g.setVisibility(z10 ? 8 : 0);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10) {
            this.f77556s.f82715c.setVisibility(8);
            this.f77556s.f82714b.K(false);
            this.f77556s.f82716d.setVisibility(0);
        } else {
            this.f77556s.f82715c.setVisibility(0);
            this.f77556s.f82714b.K(true);
            this.f77556s.f82716d.setVisibility(8);
        }
        B2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(this.f77556s.f82715c.getText()) || U1()) {
                tPTextField = this.f77556s.f82715c;
                str = null;
            } else {
                tPTextField = this.f77556s.f82715c;
                str = getString(R.string.advanced_ipv4_ds_lite_aftr_name_invalid);
            }
            tPTextField.setError((CharSequence) str);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.f77563z == null) {
            this.f77563z = new sb.c();
        }
        if (!this.f77563z.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshRouterWanIspDetailFragment", "lambda$initView$3", new Object[]{view}))) {
            g2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((ha) this.f21616j).f82390f.setVisibility(z10 ? 0 : 8);
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(MeshPPPOEAdvancedBean meshPPPOEAdvancedBean) {
        if (meshPPPOEAdvancedBean != null) {
            this.f77559v = meshPPPOEAdvancedBean;
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(QsVlanBean qsVlanBean) {
        if (qsVlanBean != null) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(QsMacCloneBean qsMacCloneBean) {
        if (qsMacCloneBean != null) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x2(TPModalBottomSheet tPModalBottomSheet, View view) {
        yt a10 = yt.a(view);
        a10.f86767c.setOnClickListener(new j(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f86768d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (E == null) {
            E = new sb.c();
        }
        if (!E.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshRouterWanIspDetailFragment", "lambda$showWanIspAccountDialog$9", new Object[]{view}))) {
            tPModalBottomSheet.dismissAllowingStateLoss();
        }
    }

    @NonNull
    public static MeshRouterWanIspDetailFragment z2(Bundle bundle, DslIspProfileBean dslIspProfileBean, String str) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable(D, dslIspProfileBean);
        bundle.putString(C, str);
        MeshRouterWanIspDetailFragment meshRouterWanIspDetailFragment = new MeshRouterWanIspDetailFragment();
        meshRouterWanIspDetailFragment.setArguments(bundle);
        return meshRouterWanIspDetailFragment;
    }

    /* access modifiers changed from: protected */
    public void A2() {
        ((ha) this.f21616j).f82394j.getRoot().setVisibility(8);
        ((ha) this.f21616j).f82391g.getRoot().setVisibility(8);
        String str = this.f77558u;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1322525251:
                if (str.equals("dslite")) {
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
            case 106882118:
                if (str.equals("pppoe")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((ha) this.f21616j).f82389e.setContentText((int) R.string.advanced_ipv4_ds_lite);
                ((ha) this.f21616j).f82391g.getRoot().setVisibility(0);
                k2();
                h2();
                break;
            case 1:
            case 2:
                ((ha) this.f21616j).f82389e.setContentText((int) R.string.advanced_pppoe);
                ((ha) this.f21616j).f82394j.getRoot().setVisibility(0);
                m2();
                j2();
                break;
        }
        F2();
        B2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: R1 */
    public ha q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ha.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        return false;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f77560w = (DslIspProfileBean) arguments.getParcelable(D);
            this.f77557t = arguments.getString(C, B);
        }
        this.f77558u = Y1();
        if (this.f77876p.b().getWanBean() != null) {
            QsWanBean wanBean = this.f77876p.b().getWanBean();
            this.f77562y = wanBean;
            this.f77561x = wanBean.getIpv6();
        }
        if (this.f77559v == null) {
            MeshPPPOEAdvancedBean meshPPPOEAdvancedBean = new MeshPPPOEAdvancedBean();
            this.f77559v = meshPPPOEAdvancedBean;
            meshPPPOEAdvancedBean.setAdvancedEnable(false);
        }
        if (A.equals(this.f77557t)) {
            l2();
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10;
        TPConstraintCardView tPConstraintCardView;
        T t10 = this.f21616j;
        this.f77555r = ((ha) t10).f82394j;
        this.f77556s = ((ha) t10).f82391g;
        ((ha) t10).f82386b.setOnClickListener(new a(this));
        ((ha) this.f21616j).f82393i.setActionCheckedChangeListener(new c(this));
        if (B.equals(this.f77557t)) {
            tPConstraintCardView = ((ha) this.f21616j).f82392h;
            i10 = 8;
        } else {
            ((ha) this.f21616j).f82393i.setActionChecked(true);
            tPConstraintCardView = ((ha) this.f21616j).f82392h;
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        A2();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((v) this.f77872l).A().j(getViewLifecycleOwner(), new e(this));
        ((v) this.f77872l).M().j(getViewLifecycleOwner(), new f(this));
        ((v) this.f77872l).t().j(getViewLifecycleOwner(), new g(this));
    }
}
