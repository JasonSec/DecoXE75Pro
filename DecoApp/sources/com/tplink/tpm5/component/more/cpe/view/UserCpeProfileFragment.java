package com.tplink.tpm5.component.more.cpe.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.x1;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.dt;
import java.util.Objects;
import java.util.regex.Pattern;

public class UserCpeProfileFragment extends TPModalBottomSheet {
    private static final String V1 = "cpe_profile";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f62088b2 = "current_profile_id";
    private final CpeProfileBean X = new CpeProfileBean();
    private int Y;
    private boolean Z = false;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public CpeProfileBean f62089b1;

    /* renamed from: i1  reason: collision with root package name */
    private x1 f62090i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public dt f62091v1;

    /* renamed from: x1  reason: collision with root package name */
    private TPTopBar f62092x1;

    /* renamed from: y1  reason: collision with root package name */
    private sb.c f62093y1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (UserCpeProfileFragment.this.d3(editable.toString())) {
                UserCpeProfileFragment.this.f62091v1.f81432f.setError((CharSequence) null);
                UserCpeProfileFragment.this.f62089b1.setName(editable.toString());
            } else {
                UserCpeProfileFragment.this.f62091v1.f81432f.setError((CharSequence) UserCpeProfileFragment.this.getString(R.string.cpe_profile_profile_name_invalid));
            }
            UserCpeProfileFragment.this.c3();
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
            if (UserCpeProfileFragment.this.d3(editable.toString())) {
                UserCpeProfileFragment.this.f62091v1.f81428b.setError((CharSequence) null);
                UserCpeProfileFragment.this.f62089b1.setApn(editable.toString());
            } else {
                UserCpeProfileFragment.this.f62091v1.f81428b.setError((CharSequence) UserCpeProfileFragment.this.getString(R.string.cpe_profile_apn_invalid));
            }
            UserCpeProfileFragment.this.c3();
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
            if (UserCpeProfileFragment.this.e3(editable.toString())) {
                UserCpeProfileFragment.this.f62091v1.f81435i.setError((CharSequence) null);
                UserCpeProfileFragment.this.f62089b1.setUsername(editable.toString());
            } else {
                UserCpeProfileFragment.this.f62091v1.f81435i.setError((CharSequence) UserCpeProfileFragment.this.getString(R.string.quicksetup_ip_setting_username_invalid));
            }
            UserCpeProfileFragment.this.c3();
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
            if (UserCpeProfileFragment.this.e3(editable.toString())) {
                UserCpeProfileFragment.this.f62091v1.f81433g.setError((CharSequence) null);
                UserCpeProfileFragment.this.f62089b1.setPassword(editable.toString());
            } else {
                UserCpeProfileFragment.this.f62091v1.f81433g.setError((CharSequence) UserCpeProfileFragment.this.getString(R.string.wireless_psw_invalid));
            }
            UserCpeProfileFragment.this.c3();
            EditText editText = UserCpeProfileFragment.this.f62091v1.f81433g.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(editable.length());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(int[] iArr, DialogInterface dialogInterface, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        int i12 = iArr[0];
        if (i12 == 0) {
            this.f62089b1.setPdpType(CpeProfileBean.PdpType.IPV4);
            tPTwoLineItemView = this.f62091v1.f81434h;
            i11 = R.string.advanced_ipv4;
        } else if (i12 == 1) {
            this.f62089b1.setPdpType(CpeProfileBean.PdpType.IPV6);
            tPTwoLineItemView = this.f62091v1.f81434h;
            i11 = R.string.advanced_ipv6;
        } else {
            this.f62089b1.setPdpType("dual");
            tPTwoLineItemView = this.f62091v1.f81434h;
            i11 = R.string.cpe_profile_pdp_type_dual;
        }
        tPTwoLineItemView.setContentText(i11);
        c3();
    }

    public static UserCpeProfileFragment C3(CpeProfileBean cpeProfileBean, int i10) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(V1, cpeProfileBean);
        bundle.putInt(f62088b2, i10);
        UserCpeProfileFragment userCpeProfileFragment = new UserCpeProfileFragment();
        userCpeProfileFragment.setArguments(bundle);
        return userCpeProfileFragment;
    }

    private void D3() {
        com.tplink.libtputility.platform.a.m(requireActivity());
        if (this.Z) {
            this.f62090i1.n(this.f62089b1);
        } else {
            this.f62090i1.F(this.f62089b1);
        }
    }

    private void E3(boolean z10) {
        if (this.f62091v1.f81432f.getEditText() != null) {
            this.f62091v1.f81432f.getEditText().setFocusable(z10);
            this.f62091v1.f81432f.getEditText().setFocusableInTouchMode(z10);
        }
        this.f62091v1.f81434h.setEnabled(z10);
        this.f62091v1.f81429c.setEnabled(z10);
        if (this.f62091v1.f81428b.getEditText() != null) {
            this.f62091v1.f81428b.getEditText().setFocusable(z10);
            this.f62091v1.f81428b.getEditText().setFocusableInTouchMode(z10);
        }
        if (this.f62091v1.f81435i.getEditText() != null) {
            this.f62091v1.f81435i.getEditText().setFocusable(z10);
            this.f62091v1.f81435i.getEditText().setFocusableInTouchMode(z10);
        }
        if (this.f62091v1.f81433g.getEditText() != null) {
            this.f62091v1.f81433g.getEditText().setFocusable(z10);
            this.f62091v1.f81433g.getEditText().setFocusableInTouchMode(z10);
        }
        this.f62091v1.f81430d.setEnabled(z10);
        this.f62091v1.f81431e.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void F3(View view) {
        if (this.f62093y1 == null) {
            this.f62093y1 = new sb.c();
        }
        if (!this.f62093y1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/UserCpeProfileFragment", "showApnTypePopupWindow", new Object[]{view}))) {
            String[] strArr = {getString(R.string.common_dynamic), getString(R.string.common_static)};
            int[] iArr = {0};
            for (int i10 = 0; i10 < 2; i10++) {
                if (strArr[i10].contentEquals(this.f62091v1.f81429c.getContent().getText())) {
                    iArr[0] = i10;
                }
            }
            new x2.b(requireContext()).J(R.string.cpe_profile_apn_type).I(strArr, iArr[0], new n2(iArr)).B(R.string.common_ok, new o2(this, iArr)).r(R.string.common_cancel, new p2()).O();
        }
    }

    /* access modifiers changed from: private */
    public void G3(View view) {
        if (this.f62093y1 == null) {
            this.f62093y1 = new sb.c();
        }
        if (!this.f62093y1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/UserCpeProfileFragment", "showAuthTypePopupWindow", new Object[]{view}))) {
            String[] strArr = {getString(R.string.cpe_profile_authentication_type_pap), getString(R.string.cpe_profile_authentication_type_chap), getString(R.string.m6_iot_space_detail_display_none)};
            int[] iArr = {0};
            for (int i10 = 0; i10 < 3; i10++) {
                if (strArr[i10].contentEquals(this.f62091v1.f81430d.getContent().getText())) {
                    iArr[0] = i10;
                }
            }
            new x2.b(requireContext()).J(R.string.cpe_profile_authentication_type).I(strArr, iArr[0], new k2(iArr)).B(R.string.common_ok, new l2(this, iArr)).r(R.string.common_cancel, new m2()).O();
        }
    }

    private void H3() {
        new x2.b(requireContext()).m(R.string.cpe_profile_name_duplicate_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).d(true).O();
    }

    /* access modifiers changed from: private */
    public void I3(View view) {
        if (this.f62093y1 == null) {
            this.f62093y1 = new sb.c();
        }
        if (!this.f62093y1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/UserCpeProfileFragment", "showPdpTypePopupWindow", new Object[]{view}))) {
            String[] strArr = {getString(R.string.advanced_ipv4), getString(R.string.advanced_ipv6), getString(R.string.cpe_profile_pdp_type_dual)};
            int[] iArr = {0};
            for (int i10 = 0; i10 < 3; i10++) {
                if (strArr[i10].contentEquals(this.f62091v1.f81434h.getContent().getText())) {
                    iArr[0] = i10;
                }
            }
            new x2.b(requireContext()).J(R.string.cpe_profile_pdp_type).I(strArr, iArr[0], new q2(iArr)).B(R.string.common_ok, new r2(this, iArr)).r(R.string.common_cancel, new s2()).O();
        }
    }

    private void J3() {
        this.f62090i1.s().j(getViewLifecycleOwner(), new g2(this));
    }

    private boolean b3() {
        if ("dynamic".equals(this.f62089b1.getApnType())) {
            return true;
        }
        return d3(this.f62091v1.f81428b.getText());
    }

    /* access modifiers changed from: private */
    public void c3() {
        h2(Boolean.valueOf(n3() && o3()));
    }

    /* access modifiers changed from: private */
    public boolean d3(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return p3(str);
    }

    /* access modifiers changed from: private */
    public boolean e3(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return p3(str);
    }

    private void f3() {
        if (this.f62089b1.getId().equals(Integer.valueOf(this.Y))) {
            new x2.b(requireContext()).J(R.string.cpe_profile_delete_profile_title).m(R.string.cpe_profile_delete_profile_tips).B(R.string.common_ok, (DialogInterface.OnClickListener) null).d(true).O();
        } else {
            this.f62090i1.G(this.f62089b1);
        }
    }

    private int g3(String str) {
        return "dynamic".equals(str) ? R.string.common_dynamic : R.string.common_static;
    }

    private int h3(String str) {
        return CpeProfileBean.AuthenticationType.PAP.equals(str) ? R.string.cpe_profile_authentication_type_pap : CpeProfileBean.AuthenticationType.CHAP.equals(str) ? R.string.cpe_profile_authentication_type_chap : R.string.m6_iot_space_detail_display_none;
    }

    private int i3(String str) {
        return CpeProfileBean.PdpType.IPV4.equals(str) ? R.string.advanced_ipv4 : CpeProfileBean.PdpType.IPV6.equals(str) ? R.string.advanced_ipv6 : R.string.cpe_profile_pdp_type_dual;
    }

    /* access modifiers changed from: private */
    public void k3(ld.c<Integer> cVar) {
        int i10 = 0;
        if (cVar == null) {
            this.f62092x1.setEndOptionLoadingIndicatorVisible(true);
            E3(false);
        } else if (cVar.b() == 0) {
            this.f62092x1.setEndOptionLoadingIndicatorVisible(false);
            E3(true);
            h2(Boolean.FALSE);
            dismiss();
        } else {
            this.f62092x1.setEndOptionLoadingIndicatorVisible(false);
            E3(true);
            if (cVar.a().intValue() == -2) {
                H3();
                return;
            }
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    private void l3() {
        if (getArguments() != null) {
            this.f62089b1 = (CpeProfileBean) getArguments().getParcelable(V1);
            this.Y = getArguments().getInt(f62088b2);
        }
    }

    private void m3() {
        CpeProfileBean cpeProfileBean = this.f62089b1;
        int i10 = 8;
        if (cpeProfileBean == null) {
            CpeProfileBean cpeProfileBean2 = new CpeProfileBean();
            this.f62089b1 = cpeProfileBean2;
            this.Z = true;
            cpeProfileBean2.setType("custom");
            this.f62089b1.setPdpType(this.f62090i1.q());
            this.f62089b1.setApnType("static");
            this.f62089b1.setAuthenticationType("none");
            C2(Integer.valueOf(R.string.cpe_profile_add_profile_title));
            this.f62091v1.f81431e.setVisibility(8);
            this.f62091v1.f81434h.setContentText(i3(this.f62090i1.q()));
            this.f62091v1.f81429c.setContentText((int) R.string.common_static);
            this.f62091v1.f81430d.setContentText((int) R.string.m6_iot_space_detail_display_none);
        } else {
            this.f62091v1.f81432f.setText(cpeProfileBean.getName());
            EditText editText = this.f62091v1.f81432f.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.f62089b1.getName().length());
            this.f62091v1.f81434h.setContentText(i3(this.f62089b1.getPdpType()));
            this.f62091v1.f81429c.setContentText(g3(this.f62089b1.getApnType()));
            String str = "";
            this.f62091v1.f81428b.setText(this.f62089b1.getApn() == null ? str : this.f62089b1.getApn());
            this.f62091v1.f81435i.setText(this.f62089b1.getUsername() == null ? str : this.f62089b1.getUsername());
            TPTextField tPTextField = this.f62091v1.f81433g;
            if (this.f62089b1.getPassword() != null) {
                str = this.f62089b1.getPassword();
            }
            tPTextField.setText(str);
            this.f62091v1.f81430d.setContentText(h3(this.f62089b1.getAuthenticationType()));
            TPTextField tPTextField2 = this.f62091v1.f81428b;
            if (!"dynamic".equals(this.f62089b1.getApnType())) {
                i10 = 0;
            }
            tPTextField2.setVisibility(i10);
        }
        this.X.setId(this.f62089b1.getId());
        this.X.setType(this.f62089b1.getType());
        this.X.setName(this.f62089b1.getName());
        this.X.setPdpType(this.f62089b1.getPdpType());
        this.X.setApn(this.f62089b1.getApn());
        this.X.setApnType(this.f62089b1.getApnType());
        this.X.setUsername(this.f62089b1.getUsername());
        this.X.setPassword(this.f62089b1.getPassword());
        this.X.setAuthenticationType(this.f62089b1.getAuthenticationType());
        c3();
        this.f62091v1.f81434h.setOnClickListener(new u2(this));
        this.f62091v1.f81429c.setOnClickListener(new v2(this));
        this.f62091v1.f81430d.setOnClickListener(new h2(this));
        this.f62091v1.f81431e.setOnClickListener(new i2(this));
        this.f62091v1.f81432f.addTextChangedListener(new a());
        this.f62091v1.f81428b.addTextChangedListener(new b());
        this.f62091v1.f81435i.addTextChangedListener(new c());
        ExtensionsKt.g(this.f62091v1.f81433g);
        this.f62091v1.f81433g.addTextChangedListener(new d());
        EditText editText2 = this.f62091v1.f81433g.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = this.f62091v1.f81433g.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = this.f62091v1.f81433g.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new j2(this));
    }

    private boolean n3() {
        return this.Z || !this.X.equals(this.f62089b1);
    }

    private boolean o3() {
        return d3(this.f62091v1.f81432f.getText()) && b3() && e3(this.f62091v1.f81435i.getText()) && e3(this.f62091v1.f81433g.getText());
    }

    private boolean p3(String str) {
        return Pattern.compile("^[^`'\",\\s]{0,31}$").matcher(str).matches();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        if (this.f62093y1 == null) {
            this.f62093y1 = new sb.c();
        }
        if (!this.f62093y1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/UserCpeProfileFragment", "lambda$initView$1", new Object[]{view}))) {
            f3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean r3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.f62091v1.f81433g.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(TPModalBottomSheet tPModalBottomSheet) {
        D3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t3(int[] iArr, DialogInterface dialogInterface, int i10) {
        iArr[0] = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(int[] iArr, DialogInterface dialogInterface, int i10) {
        TPTextField tPTextField;
        int i11 = 0;
        if (iArr[0] == 0) {
            this.f62089b1.setApnType("dynamic");
            this.f62091v1.f81429c.setContentText((int) R.string.common_dynamic);
            tPTextField = this.f62091v1.f81428b;
            i11 = 8;
        } else {
            this.f62089b1.setApnType("static");
            this.f62091v1.f81429c.setContentText((int) R.string.common_static);
            tPTextField = this.f62091v1.f81428b;
        }
        tPTextField.setVisibility(i11);
        c3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(int[] iArr, DialogInterface dialogInterface, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        int i12 = iArr[0];
        if (i12 == 0) {
            this.f62089b1.setAuthenticationType(CpeProfileBean.AuthenticationType.PAP);
            tPTwoLineItemView = this.f62091v1.f81430d;
            i11 = R.string.cpe_profile_authentication_type_pap;
        } else if (i12 == 1) {
            this.f62089b1.setAuthenticationType(CpeProfileBean.AuthenticationType.CHAP);
            tPTwoLineItemView = this.f62091v1.f81430d;
            i11 = R.string.cpe_profile_authentication_type_chap;
        } else {
            this.f62089b1.setAuthenticationType("none");
            tPTwoLineItemView = this.f62091v1.f81430d;
            i11 = R.string.m6_iot_space_detail_display_none;
        }
        tPTwoLineItemView.setContentText(i11);
        c3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y3(int[] iArr, DialogInterface dialogInterface, int i10) {
        iArr[0] = i10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void z3(int[] iArr, DialogInterface dialogInterface, int i10) {
        iArr[0] = i10;
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        requireActivity().getWindow().addFlags(8192);
        this.f62091v1 = dt.a(view);
        this.f62092x1 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
        this.f62090i1 = (x1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(j3());
        l3();
        m3();
        J3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends x1> j3() {
        return x1.class;
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.location_custom));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_user_cpe_profile));
        V1(new t2(this));
        return super.onCreateDialog(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        requireActivity().getWindow().clearFlags(8192);
    }
}
