package com.tplink.tpm5.component.more.vlan.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.more.iptv.view.IPTVSettingActivity;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.viewmodel.i;
import gk.ce;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import sb.c;
import sb.d;

public class VlanSettingFragment extends BaseFragment<ce> implements View.OnFocusChangeListener {
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public ce f65827l;

    /* renamed from: m  reason: collision with root package name */
    private i f65828m;

    /* renamed from: n  reason: collision with root package name */
    private MenuItem f65829n;

    /* renamed from: o  reason: collision with root package name */
    private EnumVLANMode f65830o = null;

    /* renamed from: p  reason: collision with root package name */
    private boolean f65831p = false;

    /* renamed from: q  reason: collision with root package name */
    private final ArrayList<String> f65832q = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final Map<String, i.c> f65833r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    private final TextWatcher f65834s = new a();

    /* renamed from: t  reason: collision with root package name */
    private final TextWatcher f65835t = new b();

    /* renamed from: u  reason: collision with root package name */
    private c f65836u;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            i.c cVar = (i.c) VlanSettingFragment.this.f65833r.get(VlanSettingFragment.this.f65827l.f81032h.getContent().getText().toString());
            int x12 = VlanSettingFragment.this.c2(editable.toString());
            if (!(cVar == null || cVar.p() == null)) {
                cVar.u(x12);
            }
            if (editable.length() == 0 || VlanSettingFragment.this.N1()) {
                str = null;
                if (editable.length() == 0) {
                    if (VlanSettingFragment.this.f65827l.f81033i.getText().length() == 0) {
                        VlanSettingFragment.this.f65827l.f81033i.setError((CharSequence) null);
                    } else {
                        if (VlanSettingFragment.this.O1()) {
                            tPTextField = VlanSettingFragment.this.f65827l.f81027c;
                            str = VlanSettingFragment.this.getString(R.string.advanced_vlan_id_and_priority_required);
                        }
                        VlanSettingFragment.this.E1();
                    }
                }
                tPTextField = VlanSettingFragment.this.f65827l.f81027c;
            } else {
                tPTextField = VlanSettingFragment.this.f65827l.f81027c;
                str = VlanSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 1, 4094);
            }
            tPTextField.setError((CharSequence) str);
            VlanSettingFragment.this.E1();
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
            i.c cVar = (i.c) VlanSettingFragment.this.f65833r.get(VlanSettingFragment.this.f65827l.f81032h.getContent().getText().toString());
            int x12 = VlanSettingFragment.this.c2(editable.toString());
            if (!(cVar == null || cVar.p() == null)) {
                cVar.v(x12);
            }
            if (editable.length() == 0 || VlanSettingFragment.this.O1()) {
                str = null;
                if (editable.length() == 0) {
                    if (VlanSettingFragment.this.f65827l.f81027c.getText().length() == 0) {
                        VlanSettingFragment.this.f65827l.f81027c.setError((CharSequence) null);
                    } else {
                        if (VlanSettingFragment.this.N1()) {
                            tPTextField = VlanSettingFragment.this.f65827l.f81033i;
                            str = VlanSettingFragment.this.getString(R.string.advanced_vlan_id_and_priority_required);
                        }
                        VlanSettingFragment.this.E1();
                    }
                }
                tPTextField = VlanSettingFragment.this.f65827l.f81033i;
            } else {
                tPTextField = VlanSettingFragment.this.f65827l.f81033i;
                str = VlanSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 0, 7);
            }
            tPTextField.setError((CharSequence) str);
            VlanSettingFragment.this.E1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void B1() {
        if (Q0()) {
            Y1();
        } else if (getActivity() != null) {
            getActivity().finish();
        }
    }

    private void D1(boolean z10) {
        MenuItem menuItem = this.f65829n;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public void E1() {
        boolean z10 = false;
        boolean z11 = this.f65827l.f81027c.getVisibility() != 0 || (this.f65827l.f81027c.getText().length() != 0 && N1());
        boolean z12 = this.f65827l.f81033i.getVisibility() != 0 || (this.f65827l.f81033i.getText().length() != 0 && O1());
        boolean z13 = this.f65833r.get(this.f65827l.f81032h.getContent().getText().toString()) != null;
        if (z11 && z12 && z13 && Q0()) {
            z10 = true;
        }
        D1(z10);
    }

    private g<Intent> F1() {
        return registerForActivityResult(new b.n(), new n(this));
    }

    private void G1(g<Intent> gVar) {
        Intent intent = new Intent(getActivity(), VlanModeSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(VlanSettingActivity.S, this.f65827l.f81032h.getContent().getText().toString());
        bundle.putStringArrayList(VlanSettingActivity.W, this.f65832q);
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    private void H1(Intent intent) {
        i.c cVar;
        String stringExtra = intent.getStringExtra(VlanSettingActivity.S);
        if (!TextUtils.isEmpty(stringExtra) && (cVar = this.f65833r.get(stringExtra)) != null) {
            e2(cVar.p(), cVar.q(), cVar.r(), this.f65827l.f81039o.I());
            E1();
        }
    }

    /* access modifiers changed from: private */
    public void I1(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else if (num.intValue() == -3602) {
            com.tplink.design.dialog.b.d();
            a2();
        } else if (num.intValue() == -3603) {
            com.tplink.design.dialog.b.d();
            X1();
        } else {
            int intValue = num.intValue();
            com.tplink.design.dialog.b.d();
            nk.b.D(getString(intValue == -3604 ? R.string.common_vpi_vci_conflict_with : R.string.common_save_failed), getView());
        }
    }

    private void J1() {
        K1(this.f65827l.f81027c);
        K1(this.f65827l.f81033i);
    }

    private void K1(TPTextField tPTextField) {
        InputMethodManager inputMethodManager;
        if (tPTextField != null && getActivity() != null && (inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(tPTextField.getWindowToken(), 0);
        }
    }

    private void L1() {
        this.f65827l.f81042r.f22378b.setTitle((int) R.string.quicksetup_vlan_setting_vlan);
        if (this.f65828m.x0()) {
            this.f65827l.f81041q.getRoot().setVisibility(0);
        }
        j1(this.f65827l.f81042r.f22378b);
        g<Intent> F1 = F1();
        this.f65827l.f81038n.setActionChecked(false);
        this.f65827l.f81038n.setClickable(this.f65828m.r0());
        this.f65827l.f81038n.setActionCheckedChangeListener(new h(this));
        this.f65827l.f81032h.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
        this.f65827l.f81032h.setEnabled(this.f65828m.r0());
        this.f65827l.f81032h.setOnClickListener(new i(this, F1));
        V1(this.f65827l.f81027c.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 1, 4094));
        this.f65827l.f81027c.setEnabled(this.f65828m.r0());
        this.f65827l.f81027c.addTextChangedListener(this.f65834s);
        this.f65827l.f81027c.setOnFocusChangeListener(this);
        this.f65827l.f81035k.setVisibility(this.f65828m.f0() ? 0 : 8);
        this.f65827l.f81029e.K(this.f65828m.v0());
        V1(this.f65827l.f81033i.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 0, 7));
        this.f65827l.f81033i.setEnabled(this.f65828m.r0());
        this.f65827l.f81033i.addTextChangedListener(this.f65835t);
        this.f65827l.f81033i.setOnFocusChangeListener(this);
        this.f65827l.f81039o.setEnabled(this.f65828m.r0());
        this.f65827l.f81039o.setActionCheckedChangeListener(new j(this));
    }

    private void M1() {
        this.f65832q.clear();
        for (i.c next : this.f65828m.B()) {
            String j10 = next.j();
            this.f65832q.add(j10);
            this.f65833r.put(j10, next);
        }
    }

    /* access modifiers changed from: private */
    public boolean N1() {
        if (this.f65827l.f81027c.getVisibility() != 0) {
            return true;
        }
        return this.f65828m.s0(Integer.valueOf(c2(this.f65827l.f81027c.getText())));
    }

    /* access modifiers changed from: private */
    public boolean O1() {
        if (this.f65827l.f81033i.getVisibility() != 0) {
            return true;
        }
        return this.f65828m.w0(Integer.valueOf(c2(this.f65827l.f81033i.getText())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            H1(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65828m.x0()) {
            Z1(z10, z11);
            return;
        }
        e1(this.f65827l.getRoot());
        this.f65827l.f81038n.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(g gVar, View view) {
        if (this.f65836u == null) {
            this.f65836u = new c();
        }
        if (!this.f65836u.b(d.b("com/tplink/tpm5/component/more/vlan/view/VlanSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f65828m.x0()) {
                e1(this.f65827l.getRoot());
                return;
            }
            this.f65831p = true;
            G1(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65828m.x0()) {
            if (!this.f65831p && z11) {
                this.f65831p = true;
            }
            E1();
            return;
        }
        e1(this.f65827l.getRoot());
        this.f65827l.f81039o.setActionChecked(true ^ z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(DialogInterface dialogInterface, int i10) {
        O0(IPTVSettingActivity.class);
    }

    private void U1() {
        int i10;
        int i11;
        String str;
        int i12;
        boolean I = this.f65827l.f81038n.I();
        boolean I2 = this.f65827l.f81039o.I();
        String str2 = null;
        int i13 = -1;
        if (I) {
            i.c cVar = this.f65833r.get(this.f65827l.f81032h.getContent().getText().toString());
            if (cVar != null) {
                i13 = cVar.q();
                i12 = cVar.r();
                if (cVar.p() != null) {
                    str2 = cVar.p().getVlanIspName();
                }
            } else {
                i12 = -1;
            }
            if (this.f65828m.h0()) {
                X1();
                return;
            }
            str = str2;
            i10 = i12;
            i11 = i13;
        } else {
            str = null;
            i11 = -1;
            i10 = -1;
        }
        this.f65828m.J0(I, str, i11, i10, I2);
    }

    private void V1(EditText editText, String str) {
        if (editText != null) {
            editText.setHint(str);
        }
    }

    private void W1(EditText editText) {
        if (editText != null && editText.getText() != null) {
            editText.setSelection(editText.getText().length());
        }
    }

    private void X1() {
        new x2.b(requireContext()).m(R.string.advanced_enable_vlan_conflict_with_iptv_tip).B(R.string.common_change, new m(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void Y1() {
        c1();
    }

    private void Z1(boolean z10, boolean z11) {
        if (this.f65833r.size() <= 1) {
            M1();
        }
        i.c cVar = this.f65833r.get(this.f65827l.f81032h.getContent().getText().toString());
        if (cVar != null) {
            this.f65830o = cVar.p();
        }
        EnumVLANMode enumVLANMode = this.f65830o;
        int i10 = 0;
        boolean z12 = enumVLANMode == EnumVLANMode.CUSTOM;
        boolean z13 = z10 && enumVLANMode != null;
        this.f65827l.f81031g.setVisibility(z10 ? 0 : 8);
        TextView textView = this.f65827l.f81030f;
        if (!this.f65828m.i0() || !z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        b2(z13, z12);
        if (!z10) {
            J1();
        }
        if (!this.f65831p && z11) {
            this.f65831p = true;
        }
        E1();
    }

    private void a2() {
        new x2.b(requireContext()).m(R.string.advanced_vlan_vlan_id_conflict_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void b2(boolean z10, boolean z11) {
        View view;
        int i10 = 8;
        if (z10) {
            this.f65827l.f81040p.setVisibility(0);
            this.f65827l.f81036l.setVisibility(0);
            this.f65827l.f81029e.setVisibility(z11 ? 8 : 0);
            this.f65827l.f81027c.setVisibility(z11 ? 0 : 8);
            if (z11) {
                this.f65827l.f81027c.requestFocus();
            }
            if (!this.f65828m.v0() || !z11) {
                this.f65827l.f81034j.setVisibility(8);
                this.f65827l.f81033i.setVisibility(8);
                this.f65827l.f81039o.setVisibility(8);
                view = this.f65827l.f81028d;
            } else {
                this.f65827l.f81033i.setVisibility(0);
                this.f65827l.f81039o.setVisibility(this.f65828m.q0() ? 0 : 8);
                MaterialDivider materialDivider = this.f65827l.f81034j;
                if (this.f65828m.q0()) {
                    i10 = 0;
                }
                materialDivider.setVisibility(i10);
                this.f65827l.f81028d.setVisibility(0);
                return;
            }
        } else {
            this.f65827l.f81040p.setVisibility(8);
            view = this.f65827l.f81036l;
        }
        view.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public int c2(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            return -1;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007c, code lost:
        if (r3.equals(r4.getVlanIspName()) != false) goto L_0x0080;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d2(com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r7) {
        /*
            r6 = this;
            boolean r0 = r6.f65831p
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 0
            if (r7 == 0) goto L_0x00a0
            java.lang.Boolean r1 = r7.getEnable()
            boolean r1 = r1.booleanValue()
            java.lang.Boolean r2 = r7.getEnableQTag()
            if (r2 == 0) goto L_0x001f
            java.lang.Boolean r2 = r7.getEnableQTag()
            boolean r2 = r2.booleanValue()
            goto L_0x0024
        L_0x001f:
            if (r1 != 0) goto L_0x0023
            r2 = 1
            goto L_0x0024
        L_0x0023:
            r2 = r0
        L_0x0024:
            gk.ce r3 = r6.f65827l
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f81038n
            r3.setActionChecked(r1)
            if (r1 == 0) goto L_0x00a7
            int r1 = r7.getVlanId()
            java.lang.String r3 = r7.getIspName()
            java.lang.Integer r4 = r7.getPriority()
            if (r4 == 0) goto L_0x0044
            java.lang.Integer r7 = r7.getPriority()
            int r7 = r7.intValue()
            goto L_0x0045
        L_0x0044:
            r7 = -1
        L_0x0045:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE
            java.lang.String r5 = r4.getVlanIspName()
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x0052
            goto L_0x0080
        L_0x0052:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.MALAYSIA_TM_UNIFI
            java.lang.String r5 = r4.getVlanIspName()
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x005f
            goto L_0x0080
        L_0x005f:
            if (r3 == 0) goto L_0x0070
            java.util.Map<java.lang.String, com.tplink.tpm5.component.more.vlan.viewmodel.i$c> r4 = r6.f65833r
            java.lang.Object r4 = r4.get(r3)
            com.tplink.tpm5.component.more.vlan.viewmodel.i$c r4 = (com.tplink.tpm5.component.more.vlan.viewmodel.i.c) r4
            if (r4 == 0) goto L_0x0070
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = r4.p()
            goto L_0x0080
        L_0x0070:
            if (r3 == 0) goto L_0x007f
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            java.lang.String r5 = r4.getVlanIspName()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r4 = 0
        L_0x0080:
            r6.e2(r4, r1, r7, r2)
            gk.ce r7 = r6.f65827l
            android.widget.TextView r7 = r7.f81030f
            com.tplink.tpm5.component.more.vlan.viewmodel.i r1 = r6.f65828m
            boolean r1 = r1.i0()
            if (r1 == 0) goto L_0x009a
            gk.ce r1 = r6.f65827l
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f81038n
            boolean r1 = r1.I()
            if (r1 == 0) goto L_0x009a
            goto L_0x009c
        L_0x009a:
            r0 = 8
        L_0x009c:
            r7.setVisibility(r0)
            goto L_0x00a7
        L_0x00a0:
            gk.ce r7 = r6.f65827l
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f81038n
            r7.setActionChecked(r0)
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanSettingFragment.d2(com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean):void");
    }

    private void e2(EnumVLANMode enumVLANMode, int i10, int i11, boolean z10) {
        boolean z11 = false;
        if (enumVLANMode == null) {
            this.f65827l.f81032h.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
            b2(false, false);
            return;
        }
        boolean z12 = enumVLANMode == EnumVLANMode.CUSTOM;
        boolean s02 = this.f65828m.s0(Integer.valueOf(i10));
        boolean w02 = this.f65828m.w0(Integer.valueOf(i11));
        if (!this.f65828m.v0() ? z12 || i10 != -1 : z12 || !(i10 == -1 || i11 == -1)) {
            z11 = true;
        }
        b2(z11, z12);
        this.f65827l.f81039o.setActionChecked(z10);
        if (z12) {
            this.f65827l.f81032h.setContentText((int) R.string.location_custom);
            if (s02) {
                this.f65827l.f81027c.setText(String.valueOf(i10));
            } else {
                this.f65827l.f81027c.setText("");
            }
            W1(this.f65827l.f81027c.getEditText());
            if (w02) {
                this.f65827l.f81033i.setText(String.valueOf(i11));
            } else {
                this.f65827l.f81033i.setText("");
            }
            W1(this.f65827l.f81033i.getEditText());
            return;
        }
        this.f65827l.f81032h.setContentText(this.f65828m.w(enumVLANMode));
        this.f65827l.f81029e.setContentText(String.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public ce q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f65827l = ce.d(layoutInflater, viewGroup, false);
        this.f65828m = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(i.class);
        M1();
        L1();
        return this.f65827l;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return this.f65828m.t0(this.f65827l.f81038n.I(), this.f65833r.get(this.f65827l.f81032h.getContent().getText().toString()), this.f65827l.f81039o.I());
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65828m.J().j(getViewLifecycleOwner(), new k(this));
        this.f65828m.L().j(getViewLifecycleOwner(), new l(this));
    }

    public boolean m() {
        B1();
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f65829n = findItem;
        findItem.setEnabled(false);
        this.f65829n.setVisible(this.f65828m.r0());
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public void onFocusChange(View view, boolean z10) {
        if (z10 && !this.f65831p) {
            this.f65831p = true;
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.f65828m.x0()) {
                e1(this.f65827l.getRoot());
            } else {
                J1();
                U1();
            }
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        B1();
        return true;
    }
}
