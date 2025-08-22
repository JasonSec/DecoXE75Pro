package com.tplink.tpm5.component.more.iptv.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVMode;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean;
import com.tplink.tpm5.component.more.iptv.viewmodel.h;
import gk.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import sb.c;
import sb.d;

public class IPTVSettingActivity extends BaseActivity implements View.OnFocusChangeListener {

    /* renamed from: x1  reason: collision with root package name */
    public static final String f63533x1 = "iptvModeList";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f63534y1 = "iptvCurrentMode";
    /* access modifiers changed from: private */
    public p Q;
    private h S;
    private MenuItem W;
    private boolean X = false;
    private final ArrayList<String> Y = new ArrayList<>();
    /* access modifiers changed from: private */
    public final Map<String, h.a> Z = new HashMap();

    /* renamed from: b1  reason: collision with root package name */
    private final TextWatcher f63535b1 = new a();

    /* renamed from: i1  reason: collision with root package name */
    private final TextWatcher f63536i1 = new b();

    /* renamed from: v1  reason: collision with root package name */
    private c f63537v1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            h.a aVar = (h.a) IPTVSettingActivity.this.Z.get(IPTVSettingActivity.this.Q.f84298c.getContent().getText().toString());
            if (aVar != null) {
                try {
                    aVar.f(Integer.parseInt(editable.toString()));
                } catch (NumberFormatException unused) {
                    td.a.A("setCustomModeVlanId");
                }
            }
            if (editable.length() == 0 || IPTVSettingActivity.this.K2()) {
                IPTVSettingActivity.this.Q.f84304i.setError((CharSequence) null);
            } else {
                IPTVSettingActivity.this.V2();
            }
            IPTVSettingActivity.this.C2();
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
            h.a aVar = (h.a) IPTVSettingActivity.this.Z.get(IPTVSettingActivity.this.Q.f84298c.getContent().getText().toString());
            if (aVar != null) {
                try {
                    aVar.g(Integer.parseInt(editable.toString()));
                } catch (NumberFormatException unused) {
                    td.a.A("setCustomModeVlanPriority");
                }
            }
            if (editable.length() == 0 || IPTVSettingActivity.this.L2()) {
                IPTVSettingActivity.this.Q.f84307l.setError((CharSequence) null);
            } else {
                IPTVSettingActivity.this.W2();
            }
            IPTVSettingActivity.this.C2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A2(boolean z10) {
        int i10 = 0;
        if (this.S.s()) {
            this.Q.f84303h.setVisibility(0);
            this.Q.f84303h.setText(z10 ? R.string.advanced_iptv_vlan_id_note : R.string.advanced_iptv_feature_tip);
            return;
        }
        TextView textView = this.Q.f84303h;
        if (z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void B2(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public void C2() {
        B2(K2() && L2() && O1());
    }

    private g<Intent> D2() {
        return registerForActivityResult(new b.n(), new g(this));
    }

    private void E2(g<Intent> gVar) {
        this.X = true;
        Intent intent = new Intent(this, IPTVModeSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(f63534y1, this.Q.f84298c.getContent().getText().toString());
        bundle.putStringArrayList(f63533x1, this.Y);
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public void F2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            finish();
        } else {
            int intValue = num.intValue();
            com.tplink.design.dialog.b.d();
            if (intValue == -3701) {
                U2();
            } else {
                nk.b.D(getString(R.string.common_save_failed), this.Q.getRoot());
            }
        }
    }

    private void G2(Intent intent) {
        h.a aVar;
        String stringExtra = intent.getStringExtra(f63534y1);
        if (!TextUtils.isEmpty(stringExtra) && (aVar = this.Z.get(stringExtra)) != null) {
            Y2(aVar);
            C2();
        }
    }

    private void H2() {
        for (h.a next : this.S.n()) {
            this.Y.add(next.c());
            this.Z.put(next.c(), next);
        }
    }

    private void I2() {
        boolean q10 = this.S.t() ? !this.S.p() && !this.S.q() : this.S.q();
        this.Q.f84302g.setEnabled(q10);
        this.Q.f84307l.setEnabled(q10);
        this.Q.f84304i.setEnabled(q10);
    }

    private void J2() {
        l2(R.string.advanced_iptv_title);
        int i10 = 0;
        if (this.S.q()) {
            this.Q.f84310o.getRoot().setVisibility(0);
        }
        g<Intent> D2 = D2();
        this.Q.f84302g.setActionChecked(false);
        this.Q.f84302g.setActionCheckedChangeListener(new e(this));
        TPTwoLineItemView tPTwoLineItemView = this.Q.f84298c;
        EnumIPTVMode enumIPTVMode = EnumIPTVMode.SINGAPORE_SINGTEL;
        tPTwoLineItemView.setContentText(enumIPTVMode.getMode());
        this.Q.f84298c.setOnClickListener(new f(this, D2));
        this.Q.f84306k.setContentText(String.valueOf(enumIPTVMode.getVlanId()));
        this.Q.f84308m.setContentText(String.valueOf(enumIPTVMode.getVlanPriority()));
        Q2(this.Q.f84304i.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{2, 4094}));
        this.Q.f84304i.setOnFocusChangeListener(this);
        this.Q.f84304i.addTextChangedListener(this.f63535b1);
        Q2(this.Q.f84307l.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{0, 7}));
        this.Q.f84307l.setOnFocusChangeListener(this);
        this.Q.f84307l.addTextChangedListener(this.f63536i1);
        TextView textView = this.Q.f84299d;
        if (!this.S.t() || !this.S.p()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        I2();
    }

    /* access modifiers changed from: private */
    public boolean K2() {
        if (this.Q.f84300e.getVisibility() != 0 || this.Q.f84304i.getVisibility() != 0) {
            return true;
        }
        try {
            int parseInt = Integer.parseInt(this.Q.f84304i.getText());
            if (parseInt >= 2 && parseInt <= 4094) {
                return true;
            }
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean L2() {
        if (this.Q.f84300e.getVisibility() != 0 || this.Q.f84307l.getVisibility() != 0) {
            return true;
        }
        try {
            int parseInt = Integer.parseInt(this.Q.f84307l.getText());
            if (parseInt >= 0 && parseInt <= 7) {
                return true;
            }
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            G2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (this.S.q()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f84302g.setActionChecked(!z10);
            return;
        }
        T2(z10, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(g gVar, View view) {
        if (this.f63537v1 == null) {
            this.f63537v1 = new c();
        }
        if (!this.f63537v1.b(d.b("com/tplink/tpm5/component/more/iptv/view/IPTVSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.q()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                E2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(DialogInterface dialogInterface, int i10) {
        R2(false);
    }

    private void Q2(EditText editText, String str) {
        if (editText != null) {
            editText.setHint(str);
        }
    }

    private void R2(boolean z10) {
        EnumIPTVMode enumIPTVMode;
        EnumIPTVType enumIPTVType;
        Integer num;
        Integer num2;
        boolean I = this.Q.f84302g.I();
        h.a aVar = I ? this.Z.get(this.Q.f84298c.getContent().getText().toString()) : null;
        if (aVar != null) {
            enumIPTVType = aVar.e();
            enumIPTVMode = aVar.d();
        } else {
            enumIPTVType = null;
            enumIPTVMode = null;
        }
        if (enumIPTVMode == EnumIPTVMode.CUSTOM) {
            num2 = aVar.a();
            num = aVar.b();
        } else {
            num2 = null;
            num = null;
        }
        if (!z10 || !this.S.r(enumIPTVType)) {
            this.S.j(I, enumIPTVType, enumIPTVMode, num2, num);
        } else {
            S2();
        }
    }

    private void S2() {
        new x2.b(this).m(R.string.advanced_iptv_vlan_id_conflict_tip).B(R.string.common_ok, new b(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void T2(boolean z10, boolean z11) {
        A2(z10);
        int i10 = 8;
        this.Q.f84297b.setVisibility(z10 ? 0 : 8);
        h.a aVar = this.Z.get(this.Q.f84298c.getContent().getText().toString());
        boolean z12 = z10 && (aVar == null || aVar.e() != EnumIPTVType.BRIDGE);
        TPConstraintCardView tPConstraintCardView = this.Q.f84300e;
        if (z12) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        if (!this.X && z11) {
            this.X = true;
        }
        C2();
    }

    private void U2() {
        new x2.b(this).m(R.string.advanced_iptv_vlan_id_conflict_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void V2() {
        if (this.Q.f84304i.getVisibility() == 0) {
            this.Q.f84304i.setError((CharSequence) getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{2, 4094}));
        }
    }

    /* access modifiers changed from: private */
    public void W2() {
        if (this.Q.f84307l.getVisibility() == 0) {
            this.Q.f84307l.setError((CharSequence) getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{0, 7}));
        }
    }

    private void X2(EnumIPTVType enumIPTVType, String str, String str2, String str3) {
        if (enumIPTVType == EnumIPTVType.BRIDGE) {
            this.Q.f84298c.setContentText((int) R.string.advanced_bridge_ipv6);
            this.Q.f84300e.setVisibility(8);
        } else if (str != null) {
            if (this.Q.f84302g.I()) {
                this.Q.f84300e.setVisibility(0);
            }
            if (EnumIPTVMode.CUSTOM.getMode().equals(str)) {
                this.Q.f84298c.setContentText((int) R.string.location_custom);
                this.Q.f84306k.setVisibility(8);
                this.Q.f84308m.setVisibility(8);
                TPTextField tPTextField = this.Q.f84304i;
                if (str2 == null) {
                    str2 = "";
                }
                tPTextField.setText(str2);
                this.Q.f84304i.setVisibility(0);
                if (this.Q.f84304i.getEditText() != null) {
                    this.Q.f84304i.getEditText().setSelection(this.Q.f84304i.getEditText().length());
                }
                TPTextField tPTextField2 = this.Q.f84307l;
                if (str3 == null) {
                    str3 = "";
                }
                tPTextField2.setText(str3);
                this.Q.f84307l.setVisibility(0);
                this.Q.f84305j.setVisibility(0);
                if (this.Q.f84307l.getEditText() != null) {
                    this.Q.f84307l.getEditText().setSelection(this.Q.f84307l.getEditText().length());
                    return;
                }
                return;
            }
            this.Q.f84298c.setContentText(str);
            this.Q.f84304i.setVisibility(8);
            this.Q.f84307l.setVisibility(8);
            this.Q.f84305j.setVisibility(8);
            this.Q.f84306k.setVisibility(0);
            this.Q.f84308m.setVisibility(0);
            this.Q.f84306k.setContentText(str2);
            this.Q.f84308m.setContentText(str3);
        }
    }

    private void Y2(h.a aVar) {
        String str;
        String str2;
        String str3 = null;
        if (aVar.d() != null) {
            String mode = aVar.d().getMode();
            str = aVar.d().getVlanId() != null ? String.valueOf(aVar.d().getVlanId()) : null;
            if (aVar.d().getVlanPriority() != null) {
                str3 = String.valueOf(aVar.d().getVlanPriority());
            }
            String str4 = str3;
            str3 = mode;
            str2 = str4;
        } else {
            str2 = null;
            str = null;
        }
        X2(aVar.e(), str3, str, str2);
        if (EnumIPTVMode.CUSTOM.getMode().equals(str3)) {
            this.Q.f84304i.requestFocus();
        }
    }

    /* access modifiers changed from: private */
    public void Z2(IPTVBean iPTVBean) {
        if (!this.X) {
            if (iPTVBean == null) {
                this.Q.f84302g.setActionChecked(false);
                return;
            }
            this.Q.f84302g.setActionChecked(iPTVBean.isEnable());
            X2(iPTVBean.getType(), iPTVBean.getMode(), String.valueOf(iPTVBean.getVlanId()), String.valueOf(iPTVBean.getVlanPriority()));
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.S.u(this.X, this.Q.f84302g.I() ? this.Z.get(this.Q.f84298c.getContent().getText().toString()) : null);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S.m().j(this, new c(this));
        this.S.l().j(this, new d(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.W = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public void onFocusChange(View view, boolean z10) {
        if (z10 && !this.X) {
            this.X = true;
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            com.tplink.libtputility.platform.a.m(this);
            if (this.S.q()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                R2(true);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p c10 = p.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        this.S = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        H2();
        J2();
        this.S.k();
    }
}
