package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RequiredType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspInfoBean;
import com.tplink.tpm5.component.more.voip.telephonenumber.viewmodel.p;
import gk.vs;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

public class TelephoneNumberFragment extends BaseMvvmModalSheet<vs> {
    private static final int G5 = 42;
    private static final int G6 = 64;
    private static final int M5 = 64;
    private static final int P7 = 1;
    private static final String P9 = "5060";
    private static final int S7 = 65535;

    /* renamed from: ad  reason: collision with root package name */
    private static final String f68990ad = "is_support_secondAddress";

    /* renamed from: cc  reason: collision with root package name */
    private static final String f68991cc = "phoneNumber";

    /* renamed from: dc  reason: collision with root package name */
    private static final String f68992dc = "defaultRegion";

    /* renamed from: pc  reason: collision with root package name */
    private static final String f68993pc = "is_modal";

    /* renamed from: sa  reason: collision with root package name */
    private static final String f68994sa = "0.0.0.0";
    private TPTextField E3;
    private p E4;
    private boolean M3 = false;
    private m M4;
    private boolean O2 = false;
    private sb.c S4;
    private int V1;
    private boolean V2 = false;

    /* renamed from: b2  reason: collision with root package name */
    private int f68995b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f68996i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f68997v2;

    /* renamed from: w2  reason: collision with root package name */
    private PhoneNumberBean f68998w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f68999w3 = true;

    /* renamed from: x2  reason: collision with root package name */
    private VoipIspBean f69000x2;

    /* renamed from: y2  reason: collision with root package name */
    private Map<String, VoipIspInfoBean.IspInfoBean> f69001y2 = new HashMap();

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.G4()) {
                ((vs) TelephoneNumberFragment.this.Y).f86045o.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).f86045o.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_with_range, 1, 65535));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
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
            TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
            telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.H4()));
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
            TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
            telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.H4()));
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
            if (TelephoneNumberFragment.this.E4()) {
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()));
                return;
            }
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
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
            if (TelephoneNumberFragment.this.E4()) {
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()));
                return;
            }
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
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
            if (TelephoneNumberFragment.this.E4()) {
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()));
                return;
            }
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class g implements TextWatcher {
        g() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.D4()) {
                ((vs) TelephoneNumberFragment.this.Y).B.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).B.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_exceed_limit, 42));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class h implements TextWatcher {
        h() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.L4()) {
                ((vs) TelephoneNumberFragment.this.Y).G.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).G.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_exceed_limit, 42));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class i implements TextWatcher {
        i() {
        }

        public void afterTextChanged(Editable editable) {
            if (TelephoneNumberFragment.this.F4()) {
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                telephoneNumberFragment.h2(Boolean.valueOf(telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()));
                return;
            }
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class j implements TextWatcher {
        j() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.I4()) {
                ((vs) TelephoneNumberFragment.this.Y).f86047q.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).f86047q.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_exceed_limit, 64));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class k implements TextWatcher {
        k() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.K4()) {
                ((vs) TelephoneNumberFragment.this.Y).D.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.J4() && TelephoneNumberFragment.this.G4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).D.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_with_range, 1, 65535));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class l implements TextWatcher {
        l() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            if (TelephoneNumberFragment.this.J4()) {
                ((vs) TelephoneNumberFragment.this.Y).J.setError((CharSequence) null);
                TelephoneNumberFragment telephoneNumberFragment = TelephoneNumberFragment.this;
                if (telephoneNumberFragment.E4() && TelephoneNumberFragment.this.D4() && TelephoneNumberFragment.this.L4() && TelephoneNumberFragment.this.F4() && TelephoneNumberFragment.this.I4() && TelephoneNumberFragment.this.K4() && TelephoneNumberFragment.this.G4()) {
                    z10 = true;
                }
                telephoneNumberFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((vs) TelephoneNumberFragment.this.Y).J.setError((CharSequence) TelephoneNumberFragment.this.getString(R.string.common_invalid_params_with_range, 1, 65535));
            TelephoneNumberFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface m {
        void onDismiss();
    }

    private void A4(StringBuilder sb2, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        sb2.append(str);
    }

    private boolean A5(List<String> list) {
        return list != null && list.size() > 1;
    }

    private int B4(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    private boolean B5(String str, int i10, int i11) {
        return str == null ? i10 == 0 : str.length() >= i10 && str.length() <= i11;
    }

    private boolean C5(int i10) {
        return i10 >= 1 && i10 <= 65535;
    }

    /* access modifiers changed from: private */
    public boolean D4() {
        if ("none".equals(m5(this.f69000x2.getAddress())) || A5(this.f69000x2.getAddressDefaultList())) {
            return true;
        }
        if (RequiredType.OPTIONAL.equals(m5(this.f69000x2.getAddress())) && TextUtils.isEmpty(((vs) this.Y).B.getText())) {
            return true;
        }
        return B5(((vs) this.Y).B.getText(), q5(P4(this.f69000x2.getAddress()), 1), p5(P4(this.f69000x2.getAddress()), 42));
    }

    private boolean D5() {
        return this.M3 && this.f69000x2.getSecondAddress() != null;
    }

    /* access modifiers changed from: private */
    public boolean E4() {
        boolean z10;
        String str;
        boolean z11;
        String str2;
        if (!"none".equals(o5(this.f69000x2.getAreaCode()))) {
            int q52 = q5(this.f69000x2.getAreaCode(), RequiredType.MUST.equals(o5(this.f69000x2.getAreaCode())) ? 1 : 0);
            int p52 = p5(this.f69000x2.getAreaCode(), 8);
            z10 = B5(((vs) this.Y).f86036f.getText(), q52, p52) && y5(((vs) this.Y).f86036f.getText());
            str = getString(R.string.common_invalid_params_with_special_symbols, Integer.valueOf(q52), Integer.valueOf(p52), "\"'\\;:<@");
        } else {
            z10 = true;
            str = null;
        }
        if (!"none".equals(o5(this.f69000x2.getNumber()))) {
            boolean equals = RequiredType.MUST.equals(o5(this.f69000x2.getAreaCode()));
            int q53 = q5(this.f69000x2.getNumber(), 3);
            int p53 = p5(this.f69000x2.getNumber(), equals ? 19 : 32);
            z11 = (RequiredType.OPTIONAL.equals(o5(this.f69000x2.getNumber())) && TextUtils.isEmpty(this.E3.getText())) || (B5(this.E3.getText(), q53, p53) && y5(this.E3.getText()));
            str2 = getString(R.string.common_invalid_params_with_special_symbols, Integer.valueOf(q53), Integer.valueOf(p53), "\"'\\;:<@");
        } else {
            z11 = true;
            str2 = null;
        }
        if (((vs) this.Y).f86053w.getVisibility() != 0) {
            TPTextField tPTextField = this.E3;
            if (z11) {
                tPTextField.setError((CharSequence) null);
                return true;
            }
            tPTextField.setError((CharSequence) str2);
            return false;
        } else if (z10 && z11) {
            ((vs) this.Y).f86055y.setVisibility(8);
            return true;
        } else if (z10) {
            ((vs) this.Y).f86055y.setVisibility(0);
            ((vs) this.Y).f86055y.setText(str2);
            return false;
        } else if (z11) {
            ((vs) this.Y).f86055y.setVisibility(0);
            ((vs) this.Y).f86055y.setText(str);
            return false;
        } else {
            ((vs) this.Y).f86055y.setVisibility(0);
            ((vs) this.Y).f86055y.setText(R.string.telephone_number_area_code_phone_number_valid_tip);
            return false;
        }
    }

    private boolean E5(View view) {
        return view.getVisibility() == 0;
    }

    /* access modifiers changed from: private */
    public boolean F4() {
        if (!"none".equals(m5(this.f69000x2.getAuthId())) && (!RequiredType.OPTIONAL.equals(m5(this.f69000x2.getAuthId())) || !TextUtils.isEmpty(((vs) this.Y).f86037g.getText()))) {
            int q52 = q5(P4(this.f69000x2.getAuthId()), 1);
            int O4 = O4(this.f69000x2.getAuthId());
            if (!B5(((vs) this.Y).f86037g.getText(), q52, O4)) {
                ((vs) this.Y).f86037g.setError((CharSequence) getString(R.string.common_invalid_params_exceed_limit, Integer.valueOf(O4)));
                return false;
            }
        }
        ((vs) this.Y).f86037g.setError((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F5() {
        if (this.f68998w2 == null) {
            y4();
        } else {
            Q5();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public boolean G4() {
        if (!z5() || this.f69000x2.isAdvanced()) {
            return C5(B4(((vs) this.Y).f86045o.getText()));
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean H4() {
        return E4() && D4() && L4() && F4() && I4() && K4() && J4() && G4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H5(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberFragment", "lambda$initView$1", new Object[]{view}))) {
            d6(this.f68998w2);
        }
    }

    /* access modifiers changed from: private */
    public boolean I4() {
        if ("none".equals(o5(this.f69000x2.getPassword()))) {
            return true;
        }
        return B5(((vs) this.Y).f86047q.getText(), RequiredType.MUST.equals(o5(this.f69000x2.getPassword())) ? 1 : 0, 64);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I5(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberFragment", "lambda$initView$2", new Object[]{view}))) {
            this.f68999w3 = false;
            w5();
            ((vs) this.Y).f86049s.setVisibility(8);
            ((vs) this.Y).f86048r.setVisibility(0);
            u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
            q2(Integer.valueOf(R.string.talkback_back));
            r5(this.E3);
            s6();
        }
    }

    /* access modifiers changed from: private */
    public boolean J4() {
        if (!z5() || this.f69000x2.isAdvanced()) {
            return C5(B4(((vs) this.Y).J.getText()));
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J5(CompoundButton compoundButton, boolean z10, boolean z11) {
        PhoneNumberBean phoneNumberBean;
        if (z11 && (phoneNumberBean = this.f68998w2) != null) {
            h2(Boolean.valueOf(z10 != phoneNumberBean.isRegViaOutProxy()));
        }
    }

    /* access modifiers changed from: private */
    public boolean K4() {
        if (!z5() || this.f69000x2.isAdvanced()) {
            return C5(B4(((vs) this.Y).D.getText()));
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K5(List list, AdapterView adapterView, View view, int i10, long j10) {
        ((vs) this.Y).C.getContent().setText(((TPSimplePopupMenuItem) list.get(i10)).l());
        PhoneNumberBean phoneNumberBean = this.f68998w2;
        h2(Boolean.valueOf((phoneNumberBean == null || !phoneNumberBean.getAddress().equals(((TPSimplePopupMenuItem) list.get(i10)).l())) && E4() && F4() && I4() && K4() && J4() && G4()));
    }

    /* access modifiers changed from: private */
    public boolean L4() {
        if (!D5() || "none".equals(m5(this.f69000x2.getSecondAddress())) || A5(this.f69000x2.getSecondAddressDefaultList())) {
            return true;
        }
        if (RequiredType.OPTIONAL.equals(m5(this.f69000x2.getSecondAddress())) && TextUtils.isEmpty(((vs) this.Y).G.getText())) {
            return true;
        }
        return B5(((vs) this.Y).G.getText(), q5(P4(this.f69000x2.getSecondAddress()), 1), p5(P4(this.f69000x2.getSecondAddress()), 42));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L5(PhoneNumberBean phoneNumberBean, DialogInterface dialogInterface, int i10) {
        this.E4.V(phoneNumberBean.getId());
        dismiss();
    }

    private void M4() {
        ((vs) this.Y).f86036f.setText("");
        ((vs) this.Y).f86051u.setText("");
        ((vs) this.Y).f86056z.setText("");
        ((vs) this.Y).B.setText("");
        ((vs) this.Y).G.setText("");
        ((vs) this.Y).f86037g.setText("");
        ((vs) this.Y).f86047q.setText("");
        ((vs) this.Y).D.setText("");
        ((vs) this.Y).I.setText("");
        ((vs) this.Y).J.setText("");
        ((vs) this.Y).f86044n.setText("");
        ((vs) this.Y).f86045o.setText("");
        ((vs) this.Y).E.getActionSwitch().setChecked(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M5(List list, AdapterView adapterView, View view, int i10, long j10) {
        ((vs) this.Y).f86046p.getContent().setText(((TPSimplePopupMenuItem) list.get(i10)).l());
        PhoneNumberBean phoneNumberBean = this.f68998w2;
        h2(Boolean.valueOf((phoneNumberBean == null || !phoneNumberBean.getOutProxy().equals(((TPSimplePopupMenuItem) list.get(i10)).l())) && E4() && D4() && L4() && F4() && I4() && K4() && J4()));
    }

    /* access modifiers changed from: private */
    public void N4() {
        if (this.f68999w3) {
            dismiss();
            return;
        }
        ((vs) this.Y).f86049s.setVisibility(0);
        ((vs) this.Y).f86048r.setVisibility(8);
        u2(Integer.valueOf(this.V1));
        q2(Integer.valueOf(this.f68995b2));
        this.f68999w3 = true;
        w5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N5(List list, AdapterView adapterView, View view, int i10, long j10) {
        ((vs) this.Y).K.getContent().setText(((TPSimplePopupMenuItem) list.get(i10)).l());
        PhoneNumberBean phoneNumberBean = this.f68998w2;
        h2(Boolean.valueOf((phoneNumberBean == null || !phoneNumberBean.getProxy().equals(((TPSimplePopupMenuItem) list.get(i10)).l())) && E4() && D4() && L4() && F4() && I4() && K4() && G4()));
    }

    private int O4(VoipIspBean.CompoundRuleBean compoundRuleBean) {
        if (compoundRuleBean == null) {
            return 64;
        }
        if (compoundRuleBean.getCurrentRule() != null && compoundRuleBean.getCurrentRule().getSizes() != null && compoundRuleBean.getCurrentRule().getSizes().getMax() != null) {
            return compoundRuleBean.getCurrentRule().getSizes().getMax().intValue();
        }
        if (compoundRuleBean.getAppendRule() == null || compoundRuleBean.getAppendRule().getPrefix() == null) {
            return 64;
        }
        return 64 - compoundRuleBean.getAppendRule().getPrefix().length();
    }

    private VoipIspBean.RuleBean P4(VoipIspBean.CompoundRuleBean compoundRuleBean) {
        if (compoundRuleBean == null) {
            return null;
        }
        return compoundRuleBean.getCurrentRule();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P5(View view) {
        this.O2 = true;
        this.f68999w3 = true;
        w5();
        k6((VoipIspBean) view.getTag());
    }

    private VoipIspBean.CompoundRuleBean Q4() {
        VoipIspBean.CompoundRuleBean compoundRuleBean = new VoipIspBean.CompoundRuleBean();
        compoundRuleBean.setCurrentRule(new VoipIspBean.RuleBean(RequiredType.MUST));
        return compoundRuleBean;
    }

    private void Q5() {
        if (H4()) {
            PhoneNumberBean e52 = e5();
            if (!e52.equals(this.f68998w2)) {
                this.E4.T(e52);
            }
        }
    }

    private VoipIspBean.CompoundRuleBean R4() {
        VoipIspBean.CompoundRuleBean compoundRuleBean = new VoipIspBean.CompoundRuleBean();
        compoundRuleBean.setCurrentRule(new VoipIspBean.RuleBean(RequiredType.OPTIONAL));
        return compoundRuleBean;
    }

    public static TelephoneNumberFragment R5(boolean z10, PhoneNumberBean phoneNumberBean, String str, p pVar, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f68993pc, z10);
        bundle.putSerializable(f68991cc, phoneNumberBean);
        bundle.putString(f68992dc, str);
        bundle.putBoolean(f68990ad, z11);
        TelephoneNumberFragment telephoneNumberFragment = new TelephoneNumberFragment();
        telephoneNumberFragment.setArguments(bundle);
        telephoneNumberFragment.E4 = pVar;
        return telephoneNumberFragment;
    }

    private PhoneNumberBean.CodecBean S4() {
        PhoneNumberBean.CodecBean codecBean = new PhoneNumberBean.CodecBean();
        codecBean.setgDot711MuLaw(1);
        codecBean.setgDot711ALaw(2);
        codecBean.setG726Dot32(3);
        codecBean.setG729ADotB(4);
        codecBean.setgDot722(11);
        codecBean.setxDotTPDotT38(500);
        return codecBean;
    }

    private String S5(String str, VoipIspBean.CompoundRuleBean compoundRuleBean) {
        if (str == null || compoundRuleBean == null || compoundRuleBean.getAppendRule() == null) {
            return str;
        }
        VoipIspBean.RuleBean appendRule = compoundRuleBean.getAppendRule();
        if (appendRule.getPrefix() != null) {
            str = U5(str, appendRule.getPrefix());
        }
        if (appendRule.getPostfix() != null) {
            str = T5(str, appendRule.getPostfix());
        }
        if (appendRule.getRuleList() != null) {
            HashSet hashSet = new HashSet(appendRule.getRuleList());
            if (hashSet.contains(VoipIspBean.RuleParamType.AREA_CODE)) {
                str = V5(str, k5(appendRule.getAreaFilter(), this.f68998w2.getAreaCode()));
            }
            if (hashSet.contains("number")) {
                str = V5(str, this.f68998w2.getNumber());
            }
            if (hashSet.contains(VoipIspBean.RuleParamType.AUTH_ID)) {
                str = V5(str, this.f68998w2.getAuthId());
            }
        }
        return appendRule.getValue() != null ? V5(str, appendRule.getValue()) : str;
    }

    private VoipIspBean.CompoundRuleBean T4() {
        VoipIspBean.CompoundRuleBean compoundRuleBean = new VoipIspBean.CompoundRuleBean();
        compoundRuleBean.setCandidateList(new ArrayList(Collections.singletonList(f68994sa)));
        return compoundRuleBean;
    }

    private String T5(String str, String str2) {
        return (str == null || str2 == null || !str.endsWith(str2)) ? str : str.substring(0, str.indexOf(str2));
    }

    private VoipIspBean U4() {
        VoipIspBean voipIspBean = new VoipIspBean();
        voipIspBean.setType("custom");
        voipIspBean.setAreaCode(new VoipIspBean.RuleBean("none"));
        voipIspBean.setNumber(new VoipIspBean.RuleBean(RequiredType.MUST));
        voipIspBean.setAddress(Q4());
        voipIspBean.setAuthId(R4());
        voipIspBean.setPassword(new VoipIspBean.RuleBean(RequiredType.OPTIONAL));
        voipIspBean.setRegPort(B4(P9));
        voipIspBean.setProxy(T4());
        voipIspBean.setProxyPort(B4(P9));
        voipIspBean.setOutProxyList(new ArrayList(Collections.singletonList(f68994sa)));
        voipIspBean.setOutProxyPort(B4(P9));
        voipIspBean.setRegViaOutProxy(true);
        voipIspBean.setCodecBean(S4());
        return voipIspBean;
    }

    private String U5(String str, String str2) {
        return (str == null || str2 == null || !str.startsWith(str2)) ? str : str.substring(str2.length());
    }

    private void V4() {
        if (getArguments() != null) {
            this.f68998w2 = (PhoneNumberBean) getArguments().getSerializable(f68991cc);
            this.f68997v2 = getArguments().getString(f68992dc);
            this.f68996i2 = getArguments().getBoolean(f68993pc, true);
            this.M3 = getArguments().getBoolean(f68990ad, false);
        }
    }

    private String V5(String str, String str2) {
        if (str == null || str2 == null || !str.contains(str2)) {
            return str;
        }
        int indexOf = str.indexOf(str2);
        return str.substring(0, indexOf) + str.substring(indexOf + str2.length());
    }

    private VoipIspBean W4() {
        VoipIspInfoBean.IspInfoBean ispInfoBean = this.f69001y2.get(this.f68997v2);
        if (!(ispInfoBean == null || ispInfoBean.getIspList() == null)) {
            List<VoipIspBean> ispList = ispInfoBean.getIspList();
            if (!ispList.isEmpty()) {
                Collections.sort(ispList, new p());
                return ispList.get(0);
            }
        }
        return null;
    }

    private String X4(PhoneNumberBean phoneNumberBean) {
        return p6(this.f69000x2.getExtension(), phoneNumberBean, this.f69000x2.getAuthIdAppendRule() == null ? null : this.f69000x2.getAuthIdAppendRule().getPrefix());
    }

    /* access modifiers changed from: private */
    public void X5(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberFragment", "showAddressPopupWindow", new Object[]{view})) && A5(this.f69000x2.getAddressDefaultList())) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = new ArrayList(this.f69000x2.getAddressDefaultList()).iterator();
            while (it2.hasNext()) {
                arrayList.add(new TPSimplePopupMenuItem((String) it2.next(), 0));
            }
            new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new s(this, arrayList)).l(d0.f9815c).s();
        }
    }

    private VoipIspBean Y4() {
        PhoneNumberBean phoneNumberBean = this.f68998w2;
        if (phoneNumberBean == null) {
            return null;
        }
        if ("custom".equals(phoneNumberBean.getType())) {
            return U4();
        }
        VoipIspInfoBean.IspInfoBean ispInfoBean = this.f69001y2.get(this.f68997v2);
        if (ispInfoBean != null) {
            for (VoipIspBean next : ispInfoBean.getIspList()) {
                if (next.getName().equals(this.f68998w2.getName())) {
                    return next;
                }
            }
        }
        this.V2 = true;
        return null;
    }

    private void Y5() {
        if (!"none".equals(m5(this.f69000x2.getAddress()))) {
            List<String> addressDefaultList = this.f69000x2.getAddressDefaultList();
            if (addressDefaultList == null || addressDefaultList.isEmpty()) {
                ((vs) this.Y).C.setVisibility(8);
                ((vs) this.Y).B.setVisibility(0);
            } else if (addressDefaultList.size() > 1) {
                ((vs) this.Y).C.setVisibility(0);
                ((vs) this.Y).B.setVisibility(8);
                ((vs) this.Y).C.setContentText(addressDefaultList.get(0));
            } else {
                ((vs) this.Y).C.setVisibility(8);
                ((vs) this.Y).B.setVisibility(0);
                ((vs) this.Y).B.setText(addressDefaultList.get(0));
                String postfix = (this.f69000x2.getAddress() == null || this.f69000x2.getAddress().getAppendRule() == null) ? "" : this.f69000x2.getAddress().getAppendRule().getPostfix();
                TPTextField tPTextField = ((vs) this.Y).B;
                if (TextUtils.isEmpty(postfix)) {
                    postfix = null;
                }
                tPTextField.setSuffixText(postfix);
                ((vs) this.Y).B.setHint(D5() ? R.string.telephone_number_primary_register_address : R.string.telephone_number_register_address);
            }
        } else {
            ((vs) this.Y).C.setVisibility(8);
            ((vs) this.Y).B.setVisibility(8);
        }
        e6(((vs) this.Y).B, m5(this.f69000x2.getAddress()));
    }

    private String Z4(PhoneNumberBean phoneNumberBean) {
        String str = "";
        if ("none".equals(m5(this.f69000x2.getAddress())) && this.f69000x2.getAddress().getAppendRule() == null) {
            return (this.f69000x2.getRegList() == null || this.f69000x2.getRegList().isEmpty()) ? str : this.f69000x2.getRegList().get(0);
        }
        StringBuilder sb2 = new StringBuilder();
        if (A5(this.f69000x2.getAddressDefaultList())) {
            str = ((vs) this.Y).C.getContent().getText().toString();
        } else if (E5(((vs) this.Y).B)) {
            str = ((vs) this.Y).B.getText();
        }
        A4(sb2, str);
        A4(sb2, q6(this.f69000x2.getAddress(), phoneNumberBean, (String) null));
        return sb2.toString();
    }

    private void Z5() {
        int i10 = 0;
        ((vs) this.Y).f86033c.setVisibility(this.f69000x2.isAdvanced() ? 0 : 8);
        ((vs) this.Y).F.setVisibility(this.f69000x2.isAdvanced() ? 0 : 8);
        T t10 = this.Y;
        TPListSectionView tPListSectionView = ((vs) t10).f86034d;
        if (!E5(((vs) t10).K) && !E5(((vs) this.Y).J) && !E5(((vs) this.Y).f86046p) && !E5(((vs) this.Y).f86045o)) {
            i10 = 8;
        }
        tPListSectionView.setVisibility(i10);
        ((vs) this.Y).E.getActionSwitch().setChecked(this.f69000x2.isRegViaOutProxy());
    }

    private String a5() {
        return (this.f69000x2.getAreaCode() == null || this.f69000x2.getAreaCode().getValue() == null) ? ((vs) this.Y).f86036f.getText() : this.f69000x2.getAreaCode().getValue();
    }

    private void a6() {
        TPTextField tPTextField;
        if (!"none".equals(o5(this.f69000x2.getAreaCode()))) {
            ((vs) this.Y).f86053w.setVisibility(0);
            ((vs) this.Y).f86056z.setVisibility(8);
            tPTextField = ((vs) this.Y).f86051u;
        } else if (this.f69000x2.getAreaCode() == null || this.f69000x2.getAreaCode().getValue() == null) {
            ((vs) this.Y).f86053w.setVisibility(8);
            ((vs) this.Y).f86056z.setVisibility(0);
            tPTextField = ((vs) this.Y).f86056z;
        } else {
            ((vs) this.Y).f86053w.setVisibility(8);
            ((vs) this.Y).f86056z.setVisibility(0);
            T t10 = this.Y;
            this.E3 = ((vs) t10).f86056z;
            ((vs) t10).f86056z.setPrefixText(this.f69000x2.getAreaCode().getValue());
            e6(((vs) this.Y).f86056z, o5(this.f69000x2.getNumber()));
        }
        this.E3 = tPTextField;
        e6(((vs) this.Y).f86056z, o5(this.f69000x2.getNumber()));
    }

    private String b5(PhoneNumberBean phoneNumberBean) {
        return q6(this.f69000x2.getAuthId(), phoneNumberBean, E5(((vs) this.Y).f86037g) ? ((vs) this.Y).f86037g.getText() : "");
    }

    private void b6() {
        TPTextField tPTextField;
        String str = "";
        if (!"none".equals(m5(this.f69000x2.getAuthId()))) {
            if (this.f69000x2.getAuthId() == null || this.f69000x2.getAuthId().getCurrentRule() == null || this.f69000x2.getAuthId().getCurrentRule().getPrefix() == null) {
                tPTextField = ((vs) this.Y).f86037g;
            } else {
                ((vs) this.Y).f86037g.getPrefixTextView().setVisibility(0);
                tPTextField = ((vs) this.Y).f86037g;
                str = this.f69000x2.getAuthId().getCurrentRule().getPrefix();
            }
            tPTextField.setPrefixText(str);
            ((vs) this.Y).f86037g.setVisibility(0);
        } else {
            ((vs) this.Y).f86037g.setVisibility(8);
            ((vs) this.Y).f86037g.setPrefixText(str);
        }
        e6(((vs) this.Y).f86037g, m5(this.f69000x2.getAuthId()));
    }

    private String c5() {
        return this.f69000x2.isAdvanced() ? ((vs) this.Y).f86045o.getText() : String.valueOf(this.f69000x2.getOutProxyPort());
    }

    private void c6() {
        T t10 = this.Y;
        this.E3 = ((vs) t10).f86056z;
        ((vs) t10).f86053w.setVisibility(8);
        ((vs) this.Y).f86056z.setVisibility(0);
        ((vs) this.Y).C.setVisibility(8);
        ((vs) this.Y).B.setVisibility(0);
        ((vs) this.Y).B.setHint((int) R.string.telephone_number_register_address);
        ((vs) this.Y).B.setSuffixText((CharSequence) null);
        ((vs) this.Y).G.setVisibility(8);
        ((vs) this.Y).G.setSuffixText((CharSequence) null);
        ((vs) this.Y).f86037g.setPrefixText("");
        ((vs) this.Y).f86037g.setVisibility(0);
        ((vs) this.Y).f86047q.setVisibility(0);
        ((vs) this.Y).f86047q.setEndIconVisible(true);
        ((vs) this.Y).f86033c.setVisibility(0);
        ((vs) this.Y).F.setVisibility(0);
        ((vs) this.Y).K.setVisibility(8);
        ((vs) this.Y).I.setVisibility(0);
        ((vs) this.Y).f86046p.setVisibility(8);
        ((vs) this.Y).f86044n.setVisibility(0);
        ((vs) this.Y).f86034d.setVisibility(0);
    }

    private String d5() {
        return A5(this.f69000x2.getOutProxyList()) ? ((vs) this.Y).f86046p.getContent().getText().toString() : ((vs) this.Y).f86044n.getText();
    }

    private void d6(PhoneNumberBean phoneNumberBean) {
        new x2.b(requireContext()).m(R.string.telephone_number_delete_content).B(R.string.common_delete, new m(this, phoneNumberBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(true).O();
    }

    private PhoneNumberBean e5() {
        boolean z10;
        PhoneNumberBean phoneNumberBean = new PhoneNumberBean();
        PhoneNumberBean phoneNumberBean2 = this.f68998w2;
        if (phoneNumberBean2 != null) {
            phoneNumberBean.setId(phoneNumberBean2.getId());
        }
        phoneNumberBean.setStatus("registering");
        phoneNumberBean.setName(this.f69000x2.getName());
        phoneNumberBean.setType(this.f69000x2.getType());
        if (z5()) {
            phoneNumberBean.setAreaCode(a5());
            phoneNumberBean.setNumber(this.E3.getText());
            phoneNumberBean.setAuthId(b5(phoneNumberBean));
            phoneNumberBean.setAddress(Z4(phoneNumberBean));
            if (D5()) {
                phoneNumberBean.setSecAddress(i5(phoneNumberBean));
            }
            phoneNumberBean.setPassword(((vs) this.Y).f86047q.getText());
            phoneNumberBean.setRegPort(h5());
            phoneNumberBean.setProxy(f5(phoneNumberBean));
            phoneNumberBean.setProxyPort(g5());
            phoneNumberBean.setOutProxy(d5());
            phoneNumberBean.setOutProxyPort(c5());
            z10 = j5();
        } else {
            phoneNumberBean.setAreaCode("");
            String text = this.E3.getText();
            Objects.requireNonNull(text);
            phoneNumberBean.setNumber(text);
            phoneNumberBean.setAddress(((vs) this.Y).B.getText());
            phoneNumberBean.setAuthId(((vs) this.Y).f86037g.getText());
            phoneNumberBean.setPassword(((vs) this.Y).f86047q.getText());
            phoneNumberBean.setRegPort(((vs) this.Y).D.getText());
            phoneNumberBean.setProxy(((vs) this.Y).I.getText());
            phoneNumberBean.setProxyPort(((vs) this.Y).J.getText());
            phoneNumberBean.setOutProxy(((vs) this.Y).f86044n.getText());
            phoneNumberBean.setOutProxyPort(((vs) this.Y).f86045o.getText());
            z10 = ((vs) this.Y).E.getActionSwitch().isChecked();
        }
        phoneNumberBean.setRegViaOutProxy(z10);
        phoneNumberBean.setExtension(X4(phoneNumberBean));
        phoneNumberBean.setCodec(this.f69000x2.getCodecBean());
        return phoneNumberBean;
    }

    private void e6(TPTextField tPTextField, String str) {
        int i10;
        String str2;
        if (tPTextField != null) {
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -79017120:
                    if (str.equals(RequiredType.OPTIONAL)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 3363337:
                    if (str.equals(RequiredType.MUST)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    i10 = R.string.common_optional;
                    break;
                case 1:
                    i10 = R.string.common_required;
                    break;
                case 2:
                    str2 = "";
                    break;
                default:
                    return;
            }
            str2 = getString(i10);
            tPTextField.setPlaceholderText(str2);
        }
    }

    private String f5(PhoneNumberBean phoneNumberBean) {
        StringBuilder sb2 = new StringBuilder();
        A4(sb2, (this.f69000x2.getProxy() == null || this.f69000x2.getProxy().getAppendRule() == null) ? A5(this.f69000x2.getProxyCandidateList()) ? ((vs) this.Y).K.getContent().getText().toString() : E5(((vs) this.Y).I) ? ((vs) this.Y).I.getText() : "" : q6(this.f69000x2.getProxy(), phoneNumberBean, (String) null));
        return sb2.toString();
    }

    private void f6() {
        ((vs) this.Y).f86041k.setContentText(z5() ? this.f69000x2.getName() : getString(R.string.client_type_other));
    }

    private String g5() {
        return this.f69000x2.isAdvanced() ? ((vs) this.Y).J.getText() : String.valueOf(this.f69000x2.getProxyPort());
    }

    private void g6() {
        if (!"none".equals(o5(this.f69000x2.getNumber()))) {
            a6();
            return;
        }
        ((vs) this.Y).f86053w.setVisibility(8);
        ((vs) this.Y).f86056z.setVisibility(8);
        this.E3 = ((vs) this.Y).f86056z;
    }

    private String h5() {
        return this.f69000x2.isAdvanced() ? ((vs) this.Y).D.getText() : String.valueOf(this.f69000x2.getRegPort());
    }

    /* access modifiers changed from: private */
    public void h6(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberFragment", "showOutProxyPopupWindow", new Object[]{view})) && A5(this.f69000x2.getOutProxyList())) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = new ArrayList(this.f69000x2.getOutProxyList()).iterator();
            while (it2.hasNext()) {
                arrayList.add(new TPSimplePopupMenuItem((String) it2.next(), 0));
            }
            new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new r(this, arrayList)).l(d0.f9815c).s();
        }
    }

    private String i5(PhoneNumberBean phoneNumberBean) {
        String str = "";
        if ("none".equals(m5(this.f69000x2.getSecondAddress())) && this.f69000x2.getSecondAddress().getAppendRule() == null) {
            return (this.f69000x2.getSecondRegList() == null || this.f69000x2.getSecondRegList().isEmpty()) ? str : this.f69000x2.getSecondRegList().get(0);
        }
        StringBuilder sb2 = new StringBuilder();
        if (E5(((vs) this.Y).G)) {
            str = ((vs) this.Y).G.getText();
        }
        A4(sb2, str);
        A4(sb2, q6(this.f69000x2.getSecondAddress(), phoneNumberBean, (String) null));
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i6() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            boolean r0 = r0.isAdvanced()
            r1 = 1
            r2 = 0
            r3 = 8
            if (r0 == 0) goto L_0x001f
        L_0x000c:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f86046p
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86044n
            r0.setVisibility(r2)
            goto L_0x006a
        L_0x001f:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getProxyCandidateList()
            boolean r0 = r4.A5(r0)
            if (r0 != 0) goto L_0x004b
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            boolean r0 = r4.A5(r0)
            if (r0 == 0) goto L_0x0038
            goto L_0x004b
        L_0x0038:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f86046p
            r0.setVisibility(r3)
        L_0x0041:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86044n
            r0.setVisibility(r3)
            goto L_0x006a
        L_0x004b:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            if (r0 == 0) goto L_0x000c
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            int r0 = r0.size()
            if (r0 > r1) goto L_0x0060
            goto L_0x000c
        L_0x0060:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f86046p
            r0.setVisibility(r2)
            goto L_0x0041
        L_0x006a:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            if (r0 == 0) goto L_0x00a3
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x00a3
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r3 = r4.f69000x2
            java.util.List r3 = r3.getOutProxyList()
            int r3 = r3.size()
            if (r3 != r1) goto L_0x0094
            T r1 = r4.Y
            gk.vs r1 = (gk.vs) r1
            com.tplink.design.text.TPTextField r1 = r1.f86044n
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.setText(r0)
            goto L_0x00a3
        L_0x0094:
            T r1 = r4.Y
            gk.vs r1 = (gk.vs) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f86046p
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.setContentText((java.lang.String) r0)
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonenumber.view.TelephoneNumberFragment.i6():void");
    }

    private boolean j5() {
        if (this.f69000x2.isAdvanced()) {
            return ((vs) this.Y).E.getActionSwitch().isChecked();
        }
        return true;
    }

    private void j6() {
        if (!"none".equals(o5(this.f69000x2.getPassword()))) {
            boolean z10 = false;
            ((vs) this.Y).f86047q.setVisibility(0);
            TPTextField tPTextField = ((vs) this.Y).f86047q;
            if (this.f69000x2.getPassword() == null || !Boolean.TRUE.equals(this.f69000x2.getPassword().getHideEntry())) {
                z10 = true;
            }
            tPTextField.setEndIconVisible(z10);
        } else {
            ((vs) this.Y).f86047q.setVisibility(8);
        }
        e6(((vs) this.Y).f86047q, o5(this.f69000x2.getPassword()));
    }

    private String k5(Boolean bool, String str) {
        return (bool == null || !bool.booleanValue() || str == null) ? str : str.replaceAll("^(0+)", "");
    }

    private void k6(VoipIspBean voipIspBean) {
        this.f69000x2 = voipIspBean;
        ((vs) this.Y).f86049s.setVisibility(0);
        ((vs) this.Y).f86048r.setVisibility(8);
        u2(Integer.valueOf(this.V1));
        q2(Integer.valueOf(this.f68995b2));
        this.V2 = false;
        M4();
        s5();
        o6();
        v5();
    }

    private String l5(String str, String str2, String str3) {
        return (str == null || str2 == null || !str2.equals(str3) || !str.startsWith(str3)) ? str : U5(str, str2);
    }

    /* access modifiers changed from: private */
    public void l6(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberFragment", "showProxyPopupWindow", new Object[]{view})) && A5(this.f69000x2.getProxyCandidateList())) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = new ArrayList(this.f69000x2.getProxyCandidateList()).iterator();
            while (it2.hasNext()) {
                arrayList.add(new TPSimplePopupMenuItem((String) it2.next(), 0));
            }
            new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new q(this, arrayList)).l(d0.f9815c).s();
        }
    }

    private String m5(VoipIspBean.CompoundRuleBean compoundRuleBean) {
        if (compoundRuleBean == null || compoundRuleBean.getCurrentRule() == null) {
            return null;
        }
        return compoundRuleBean.getCurrentRule().getRequired();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m6() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            boolean r0 = r0.isAdvanced()
            r1 = 1
            r2 = 0
            r3 = 8
            if (r0 == 0) goto L_0x001f
        L_0x000c:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.K
            r0.setVisibility(r3)
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.I
            r0.setVisibility(r2)
            goto L_0x0064
        L_0x001f:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getProxyCandidateList()
            boolean r0 = r4.A5(r0)
            if (r0 != 0) goto L_0x004b
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            boolean r0 = r4.A5(r0)
            if (r0 == 0) goto L_0x0038
            goto L_0x004b
        L_0x0038:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.K
            r0.setVisibility(r3)
        L_0x0041:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.I
            r0.setVisibility(r3)
            goto L_0x0064
        L_0x004b:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getProxyCandidateList()
            if (r0 == 0) goto L_0x000c
            int r0 = r0.size()
            if (r0 > r1) goto L_0x005a
            goto L_0x000c
        L_0x005a:
            T r0 = r4.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.K
            r0.setVisibility(r2)
            goto L_0x0041
        L_0x0064:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r4.f69000x2
            java.util.List r0 = r0.getProxyCandidateList()
            if (r0 == 0) goto L_0x009d
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x009d
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r3 = r4.f69000x2
            java.util.List r3 = r3.getProxyCandidateList()
            int r3 = r3.size()
            if (r3 != r1) goto L_0x008e
            T r1 = r4.Y
            gk.vs r1 = (gk.vs) r1
            com.tplink.design.text.TPTextField r1 = r1.I
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.setText(r0)
            goto L_0x009d
        L_0x008e:
            T r1 = r4.Y
            gk.vs r1 = (gk.vs) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.K
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.setContentText((java.lang.String) r0)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonenumber.view.TelephoneNumberFragment.m6():void");
    }

    private String n5(Boolean bool, List<String> list, PhoneNumberBean phoneNumberBean) {
        StringBuilder sb2 = new StringBuilder();
        HashSet hashSet = new HashSet(list);
        if (hashSet.contains(VoipIspBean.RuleParamType.AREA_CODE)) {
            A4(sb2, k5(bool, phoneNumberBean.getAreaCode()));
        }
        if (hashSet.contains("number")) {
            A4(sb2, phoneNumberBean.getNumber());
        }
        if (hashSet.contains(VoipIspBean.RuleParamType.AUTH_ID)) {
            A4(sb2, phoneNumberBean.getAuthId());
        }
        return sb2.toString();
    }

    private void n6() {
        String str = null;
        if (!D5() || "none".equals(m5(this.f69000x2.getSecondAddress()))) {
            ((vs) this.Y).G.setSuffixText((CharSequence) null);
            ((vs) this.Y).G.setVisibility(8);
            return;
        }
        List<String> secondAddressDefaultList = this.f69000x2.getSecondAddressDefaultList();
        ((vs) this.Y).G.setVisibility(0);
        String postfix = (this.f69000x2.getSecondAddress() == null || this.f69000x2.getSecondAddress().getAppendRule() == null) ? "" : this.f69000x2.getSecondAddress().getAppendRule().getPostfix();
        TPTextField tPTextField = ((vs) this.Y).G;
        if (!TextUtils.isEmpty(postfix)) {
            str = postfix;
        }
        tPTextField.setSuffixText(str);
        if (secondAddressDefaultList != null) {
            ((vs) this.Y).G.setText(secondAddressDefaultList.get(0));
        }
        e6(((vs) this.Y).G, m5(this.f69000x2.getSecondAddress()));
    }

    private String o5(VoipIspBean.RuleBean ruleBean) {
        return ruleBean == null ? "none" : ruleBean.getRequired();
    }

    private void o6() {
        f6();
        if (z5()) {
            a6();
            g6();
            Y5();
            n6();
            b6();
            j6();
            m6();
            i6();
            Z5();
            return;
        }
        c6();
    }

    private int p5(VoipIspBean.RuleBean ruleBean, int i10) {
        return (ruleBean == null || ruleBean.getSizes() == null || ruleBean.getSizes().getMax() == null) ? i10 : ruleBean.getSizes().getMax().intValue();
    }

    private String p6(VoipIspBean.RuleBean ruleBean, PhoneNumberBean phoneNumberBean, String str) {
        if (ruleBean == null) {
            return phoneNumberBean.getAreaCode() + phoneNumberBean.getNumber();
        }
        StringBuilder sb2 = new StringBuilder();
        if (ruleBean.getPrefix() != null) {
            sb2.insert(0, ruleBean.getPrefix());
        }
        if (ruleBean.getRuleList() != null) {
            HashSet hashSet = new HashSet(ruleBean.getRuleList());
            if (hashSet.contains(VoipIspBean.RuleParamType.AREA_CODE)) {
                A4(sb2, k5(ruleBean.getAreaFilter(), phoneNumberBean.getAreaCode()));
            }
            if (hashSet.contains("number")) {
                A4(sb2, phoneNumberBean.getNumber());
            }
            if (hashSet.contains(VoipIspBean.RuleParamType.AUTH_ID)) {
                A4(sb2, l5(phoneNumberBean.getAuthId(), str, ruleBean.getPrefix()));
            }
        }
        return sb2.toString();
    }

    private int q5(VoipIspBean.RuleBean ruleBean, int i10) {
        return (ruleBean == null || ruleBean.getSizes() == null || ruleBean.getSizes().getMin() == null) ? i10 : ruleBean.getSizes().getMin().intValue();
    }

    private String q6(VoipIspBean.CompoundRuleBean compoundRuleBean, PhoneNumberBean phoneNumberBean, String str) {
        return (compoundRuleBean == null || compoundRuleBean.getAppendRule() == null) ? str : r6(compoundRuleBean.getAppendRule(), phoneNumberBean, str);
    }

    private void r5(View view) {
        InputMethodManager inputMethodManager;
        if (getActivity() != null && (inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private String r6(VoipIspBean.RuleBean ruleBean, PhoneNumberBean phoneNumberBean, String str) {
        if (ruleBean == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (ruleBean.getPrefix() != null) {
            sb2.insert(0, ruleBean.getPrefix());
        }
        if (ruleBean.getValue() != null) {
            str = ruleBean.getValue();
        }
        A4(sb2, str);
        if (ruleBean.getRuleList() != null) {
            A4(sb2, n5(ruleBean.getAreaFilter(), ruleBean.getRuleList(), phoneNumberBean));
        }
        if (ruleBean.getPostfix() != null) {
            A4(sb2, ruleBean.getPostfix());
        }
        return sb2.toString();
    }

    private void s5() {
        ((vs) this.Y).D.setText(P9);
        ((vs) this.Y).I.setText(f68994sa);
        ((vs) this.Y).J.setText(P9);
        ((vs) this.Y).f86044n.setText(f68994sa);
        ((vs) this.Y).f86045o.setText(P9);
    }

    private void s6() {
        ArrayList arrayList = new ArrayList();
        VoipIspInfoBean.IspInfoBean ispInfoBean = this.f69001y2.get(this.f68997v2);
        if (ispInfoBean != null) {
            arrayList.addAll(ispInfoBean.getIspList());
        }
        Collections.sort(arrayList, new v());
        arrayList.add(U4());
        com.tplink.tpm5.component.more.voip.telephonenumber.adapter.j jVar = new com.tplink.tpm5.component.more.voip.telephonenumber.adapter.j(arrayList, this.f69000x2);
        jVar.k(new w(this));
        ((vs) this.Y).L.setAdapter(jVar);
    }

    private void t5() {
        if (this.f68997v2 == null) {
            this.f68997v2 = this.E4.B();
        }
        VoipIspBean Y4 = Y4();
        this.f69000x2 = Y4;
        if (!this.V2 && Y4 == null) {
            this.f69000x2 = W4();
        }
        if (this.f69000x2 == null) {
            this.f69000x2 = U4();
        }
    }

    private void u5() {
        VoipIspInfoBean voipIspInfoBean = (VoipIspInfoBean) kk.a.a(getContext(), "telephone_number.json", VoipIspInfoBean.class);
        if (voipIspInfoBean != null && voipIspInfoBean.getDslIspInfoMap() != null) {
            this.f69001y2 = voipIspInfoBean.getDslIspInfoMap();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02f2, code lost:
        if (r6.f68998w2.getOutProxyPort() == null) goto L_0x02fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0158, code lost:
        if (r0 != null) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0180, code lost:
        if (r0 != null) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0197, code lost:
        if (r6.f68998w2.getOutProxy() != null) goto L_0x0199;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01d7, code lost:
        if (r6.f68998w2.getOutProxy() != null) goto L_0x0199;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0220, code lost:
        if (r6.f68998w2.getOutProxyPort() != null) goto L_0x02f5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v5() {
        /*
            r6 = this;
            boolean r0 = r6.O2
            if (r0 != 0) goto L_0x0311
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r0 = r6.f68998w2
            if (r0 != 0) goto L_0x000a
            goto L_0x0311
        L_0x000a:
            boolean r0 = r6.V2
            if (r0 != 0) goto L_0x0039
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            java.lang.String r0 = r0.getType()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r1 = r6.f68998w2
            java.lang.String r1 = r1.getType()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0038
            boolean r0 = r6.z5()
            if (r0 == 0) goto L_0x0039
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            java.lang.String r0 = r0.getName()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r1 = r6.f68998w2
            java.lang.String r1 = r1.getName()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0039
        L_0x0038:
            return
        L_0x0039:
            boolean r0 = r6.z5()
            java.lang.String r1 = "5060"
            java.lang.String r2 = ""
            java.lang.String r3 = "0.0.0.0"
            if (r0 == 0) goto L_0x0224
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86036f
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAreaCode()
            if (r4 != 0) goto L_0x0055
            r4 = r2
            goto L_0x005b
        L_0x0055:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAreaCode()
        L_0x005b:
            r0.setText(r4)
            com.tplink.design.text.TPTextField r0 = r6.E3
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getNumber()
            if (r4 != 0) goto L_0x0069
            goto L_0x006f
        L_0x0069:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getNumber()
        L_0x006f:
            r0.setText(r2)
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r0 = r0.getAddress()
            java.lang.String r0 = r6.m5(r0)
            java.lang.String r2 = "none"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00c3
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            java.util.List r0 = r0.getAddressDefaultList()
            boolean r0 = r6.A5(r0)
            if (r0 == 0) goto L_0x00aa
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.C
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAddress()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r5 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r5 = r5.getAddress()
            java.lang.String r4 = r6.S5(r4, r5)
            r0.setContentText((java.lang.String) r4)
            goto L_0x00c3
        L_0x00aa:
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.B
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAddress()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r5 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r5 = r5.getAddress()
            java.lang.String r4 = r6.S5(r4, r5)
            r0.setText(r4)
        L_0x00c3:
            boolean r0 = r6.D5()
            if (r0 == 0) goto L_0x00f2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r0 = r0.getSecondAddress()
            java.lang.String r0 = r6.m5(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00f2
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.G
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getSecAddress()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r5 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r5 = r5.getSecondAddress()
            java.lang.String r4 = r6.S5(r4, r5)
            r0.setText(r4)
        L_0x00f2:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r0 = r0.getAuthId()
            java.lang.String r0 = r6.m5(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x011b
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86037g
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAuthId()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r5 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r5 = r5.getAuthId()
            java.lang.String r4 = r6.S5(r4, r5)
            r0.setText(r4)
        L_0x011b:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$RuleBean r0 = r0.getPassword()
            java.lang.String r0 = r6.o5(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x013a
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86047q
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getPassword()
            r0.setText(r2)
        L_0x013a:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r0 = r6.f68998w2
            java.lang.String r0 = r0.getProxy()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r2 = r6.f69000x2
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean$CompoundRuleBean r2 = r2.getProxy()
            java.lang.String r0 = r6.S5(r0, r2)
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r2 = r6.f69000x2
            boolean r2 = r2.isAdvanced()
            if (r2 == 0) goto L_0x0160
            T r2 = r6.Y
            gk.vs r2 = (gk.vs) r2
            com.tplink.design.text.TPTextField r2 = r2.I
            if (r0 == 0) goto L_0x015b
            goto L_0x015c
        L_0x015b:
            r0 = r3
        L_0x015c:
            r2.setText(r0)
            goto L_0x0183
        L_0x0160:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r2 = r6.f69000x2
            java.util.List r2 = r2.getProxyCandidateList()
            boolean r2 = r6.A5(r2)
            if (r2 == 0) goto L_0x017a
            T r2 = r6.Y
            gk.vs r2 = (gk.vs) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.K
            if (r0 == 0) goto L_0x0175
            goto L_0x0176
        L_0x0175:
            r0 = r3
        L_0x0176:
            r2.setContentText((java.lang.String) r0)
            goto L_0x0183
        L_0x017a:
            T r2 = r6.Y
            gk.vs r2 = (gk.vs) r2
            com.tplink.design.text.TPTextField r2 = r2.I
            if (r0 == 0) goto L_0x015b
            goto L_0x015c
        L_0x0183:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            boolean r0 = r0.isAdvanced()
            if (r0 == 0) goto L_0x01a3
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86044n
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxy()
            if (r2 == 0) goto L_0x019f
        L_0x0199:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r3 = r2.getOutProxy()
        L_0x019f:
            r0.setText(r3)
            goto L_0x01da
        L_0x01a3:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            java.util.List r0 = r0.getOutProxyList()
            boolean r0 = r6.A5(r0)
            if (r0 == 0) goto L_0x01cb
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f86046p
            android.widget.TextView r0 = r0.getContent()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxy()
            if (r2 == 0) goto L_0x01c7
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r3 = r2.getOutProxy()
        L_0x01c7:
            r0.setText(r3)
            goto L_0x01da
        L_0x01cb:
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86044n
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxy()
            if (r2 == 0) goto L_0x019f
            goto L_0x0199
        L_0x01da:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean r0 = r6.f69000x2
            boolean r0 = r0.isAdvanced()
            if (r0 == 0) goto L_0x0311
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.D
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getRegPort()
            if (r2 == 0) goto L_0x01f7
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getRegPort()
            goto L_0x01f8
        L_0x01f7:
            r2 = r1
        L_0x01f8:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.J
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxyPort()
            if (r2 == 0) goto L_0x0210
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxyPort()
            goto L_0x0211
        L_0x0210:
            r2 = r1
        L_0x0211:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86045o
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxyPort()
            if (r2 == 0) goto L_0x02fb
            goto L_0x02f5
        L_0x0224:
            com.tplink.design.text.TPTextField r0 = r6.E3
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getNumber()
            if (r4 != 0) goto L_0x0230
            r4 = r2
            goto L_0x0236
        L_0x0230:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getNumber()
        L_0x0236:
            r0.setText(r4)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.B
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAddress()
            if (r4 != 0) goto L_0x0249
            r4 = r2
            goto L_0x024f
        L_0x0249:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAddress()
        L_0x024f:
            r0.setText(r4)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86037g
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAuthId()
            if (r4 != 0) goto L_0x0262
            r4 = r2
            goto L_0x0268
        L_0x0262:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getAuthId()
        L_0x0268:
            r0.setText(r4)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86047q
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r4 = r6.f68998w2
            java.lang.String r4 = r4.getPassword()
            if (r4 != 0) goto L_0x027a
            goto L_0x0280
        L_0x027a:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getPassword()
        L_0x0280:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.D
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getRegPort()
            if (r2 != 0) goto L_0x0293
            r2 = r1
            goto L_0x0299
        L_0x0293:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getRegPort()
        L_0x0299:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.I
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxy()
            if (r2 != 0) goto L_0x02ac
            r2 = r3
            goto L_0x02b2
        L_0x02ac:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxy()
        L_0x02b2:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.J
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxyPort()
            if (r2 != 0) goto L_0x02c5
            r2 = r1
            goto L_0x02cb
        L_0x02c5:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getProxyPort()
        L_0x02cb:
            r0.setText(r2)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86044n
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxy()
            if (r2 != 0) goto L_0x02dd
            goto L_0x02e3
        L_0x02dd:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r3 = r2.getOutProxy()
        L_0x02e3:
            r0.setText(r3)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.text.TPTextField r0 = r0.f86045o
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r2 = r6.f68998w2
            java.lang.String r2 = r2.getOutProxyPort()
            if (r2 != 0) goto L_0x02f5
            goto L_0x02fb
        L_0x02f5:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r1 = r6.f68998w2
            java.lang.String r1 = r1.getOutProxyPort()
        L_0x02fb:
            r0.setText(r1)
            T r0 = r6.Y
            gk.vs r0 = (gk.vs) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.E
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean r1 = r6.f68998w2
            boolean r1 = r1.isRegViaOutProxy()
            r0.setChecked(r1)
        L_0x0311:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonenumber.view.TelephoneNumberFragment.v5():void");
    }

    private void w5() {
        if (this.f68999w3) {
            C2(Integer.valueOf(this.f68998w2 == null ? R.string.telephone_number_add : R.string.voip_telephone_number_edit));
            o2(Integer.valueOf(R.string.common_save));
            return;
        }
        C2(Integer.valueOf(R.string.telephone_number_provider));
        i2(Boolean.TRUE);
    }

    private void x5() {
        TPTextField tPTextField = ((vs) this.Y).I;
        boolean D = this.E4.D();
        int i10 = R.string.telephone_number_domain;
        tPTextField.setHint(D ? R.string.telephone_number_domain : R.string.telephone_number_sip_proxy);
        TPTwoLineItemView tPTwoLineItemView = ((vs) this.Y).K;
        if (!this.E4.D()) {
            i10 = R.string.telephone_number_sip_proxy;
        }
        tPTwoLineItemView.setTitleText(i10);
        ((vs) this.Y).f86040j.setVisibility(this.f68998w2 == null ? 8 : 0);
        ((vs) this.Y).f86039i.setOnClickListener(new x(this));
        ((vs) this.Y).f86041k.setOnClickListener(new y(this));
        ((vs) this.Y).C.setOnClickListener(new z(this));
        ((vs) this.Y).K.setOnClickListener(new a0(this));
        ((vs) this.Y).f86046p.setOnClickListener(new n(this));
        ((vs) this.Y).E.getActionSwitch().setOnUserCheckedChangeListener(new o(this));
    }

    private void y4() {
        if (H4()) {
            this.E4.r(e5());
        }
    }

    private boolean y5(String str) {
        return Pattern.compile("[^\\\\:\"'<@;]*$").matcher(str).matches();
    }

    private void z4() {
        ((vs) this.Y).f86036f.addTextChangedListener(new d());
        if (((vs) this.Y).f86036f.getEditText() != null) {
            ((vs) this.Y).f86036f.getEditText().setSelection(((vs) this.Y).f86036f.getEditText().length());
        }
        ((vs) this.Y).f86051u.addTextChangedListener(new e());
        if (((vs) this.Y).f86051u.getEditText() != null) {
            ((vs) this.Y).f86051u.getEditText().setSelection(((vs) this.Y).f86051u.getEditText().length());
        }
        ((vs) this.Y).f86056z.addTextChangedListener(new f());
        if (((vs) this.Y).f86056z.getEditText() != null) {
            ((vs) this.Y).f86056z.getEditText().setSelection(((vs) this.Y).f86056z.getEditText().length());
        }
        ((vs) this.Y).B.addTextChangedListener(new g());
        if (((vs) this.Y).B.getEditText() != null) {
            ((vs) this.Y).B.getEditText().setSelection(((vs) this.Y).B.getEditText().length());
        }
        ((vs) this.Y).G.addTextChangedListener(new h());
        if (((vs) this.Y).G.getEditText() != null) {
            ((vs) this.Y).G.getEditText().setSelection(((vs) this.Y).G.getEditText().length());
        }
        ((vs) this.Y).f86037g.addTextChangedListener(new i());
        if (((vs) this.Y).f86037g.getEditText() != null) {
            ((vs) this.Y).f86037g.getEditText().setSelection(((vs) this.Y).f86037g.getEditText().length());
        }
        ((vs) this.Y).f86047q.addTextChangedListener(new j());
        if (((vs) this.Y).f86047q.getEditText() != null) {
            ((vs) this.Y).f86047q.getEditText().setSelection(((vs) this.Y).f86047q.getEditText().length());
        }
        ((vs) this.Y).D.addTextChangedListener(new k());
        if (((vs) this.Y).D.getEditText() != null) {
            ((vs) this.Y).D.getEditText().setSelection(((vs) this.Y).D.getEditText().length());
        }
        ((vs) this.Y).J.addTextChangedListener(new l());
        if (((vs) this.Y).J.getEditText() != null) {
            ((vs) this.Y).J.getEditText().setSelection(((vs) this.Y).J.getEditText().length());
        }
        ((vs) this.Y).f86045o.addTextChangedListener(new a());
        if (((vs) this.Y).f86045o.getEditText() != null) {
            ((vs) this.Y).f86045o.getEditText().setSelection(((vs) this.Y).f86045o.getEditText().length());
        }
        ((vs) this.Y).I.addTextChangedListener(new b());
        if (((vs) this.Y).I.getEditText() != null) {
            ((vs) this.Y).I.getEditText().setSelection(((vs) this.Y).I.getEditText().length());
        }
        ((vs) this.Y).f86044n.addTextChangedListener(new c());
        if (((vs) this.Y).f86044n.getEditText() != null) {
            ((vs) this.Y).f86044n.getEditText().setSelection(((vs) this.Y).f86044n.getEditText().length());
        }
    }

    private boolean z5() {
        return "isp".equals(this.f69000x2.getType()) && !this.V2;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C4 */
    public vs G2(@NonNull View view, @Nullable Bundle bundle) {
        return vs.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        int i10;
        super.L2(bundle);
        V4();
        boolean z10 = this.f68996i2;
        if (!z10) {
            this.V1 = R.drawable.mp_svg_nav_arrow_start;
            i10 = R.string.talkback_back;
        } else {
            this.V1 = R.drawable.mp_svg_nav_cross;
            i10 = R.string.talkback_close;
        }
        this.f68995b2 = i10;
        Y1(!z10 ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        w5();
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(this.V1));
        q2(Integer.valueOf(this.f68995b2));
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_telephone_number));
        w2(new t(this));
        m2(new u(this));
    }

    public void W5(m mVar) {
        this.M4 = mVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        N4();
        return true;
    }

    public void onDestroyView() {
        super.onDestroyView();
        requireActivity().getWindow().clearFlags(8192);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        r5(this.E3);
        m mVar = this.M4;
        if (mVar != null) {
            mVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        if (this.E4 == null) {
            this.E4 = (p) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(p.class);
        }
        x5();
        u5();
        t5();
        M4();
        s5();
        o6();
        v5();
        z4();
    }
}
