package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.dialog.b;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.adapter.p;
import com.tplink.tpm5.component.more.wireless.bean.WirelessMloBandType;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.f3;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import gk.x7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class WirelessDetailSettingActivity extends BaseActivity {
    public static final String O2 = "select_item";
    public static final String V2 = "select_item_list";

    /* renamed from: b2  reason: collision with root package name */
    public static final int f71141b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f71142i2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f71143v2 = 3;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f71144w2 = 4;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f71145x2 = 5;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f71146y2 = 7;
    private int Q = 1;
    private String S = null;
    private c V1;
    private WirelessSettingAdvancedBean W;
    private boolean X = false;
    private int Y = -1;
    private List<String> Z;

    /* renamed from: b1  reason: collision with root package name */
    private List<String> f71147b1;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public MenuItem f71148i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public x7 f71149v1;

    /* renamed from: x1  reason: collision with root package name */
    private p f71150x1;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public r1 f71151y1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            int B1 = WirelessDetailSettingActivity.this.f71151y1.B1(WirelessDetailSettingActivity.this.B2(editable.toString()));
            if (B1 == -3501) {
                if (WirelessDetailSettingActivity.this.f71148i1 != null) {
                    WirelessDetailSettingActivity.this.f71148i1.setEnabled(false);
                }
                tPTextField = WirelessDetailSettingActivity.this.f71149v1.f86380f;
                str = WirelessDetailSettingActivity.this.getString(R.string.wireless_vlan_id_in_use);
            } else if (B1 == -6) {
                if (WirelessDetailSettingActivity.this.f71148i1 != null) {
                    WirelessDetailSettingActivity.this.f71148i1.setEnabled(false);
                }
                tPTextField = WirelessDetailSettingActivity.this.f71149v1.f86380f;
                WirelessDetailSettingActivity wirelessDetailSettingActivity = WirelessDetailSettingActivity.this;
                str = wirelessDetailSettingActivity.getString(R.string.wireless_vlan_id_range_error, new Object[]{Integer.valueOf(wirelessDetailSettingActivity.f71151y1.A1()), Integer.valueOf(WirelessDetailSettingActivity.this.f71151y1.z1())});
            } else if (WirelessDetailSettingActivity.this.f71148i1 != null) {
                WirelessDetailSettingActivity.this.f71148i1.setEnabled(WirelessDetailSettingActivity.this.O1());
                return;
            } else {
                return;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            WirelessDetailSettingActivity.this.f71149v1.f86380f.setErrorEnabled(false);
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private List<String> A2(List<String> list) {
        this.f71147b1 = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f71147b1.add(getString(this.f71151y1.t(list.get(i10))));
        }
        return this.f71147b1;
    }

    /* access modifiers changed from: private */
    public int B2(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    private void C2() {
        int intExtra = getIntent().getIntExtra("mode", 1);
        this.Q = intExtra;
        if (intExtra != 1) {
            if (intExtra == 2) {
                this.Z = getIntent().getStringArrayListExtra(V2);
                this.S = getIntent().getStringExtra(O2);
                return;
            } else if (intExtra == 3) {
                this.X = getIntent().getBooleanExtra(O2, false);
                return;
            } else if (intExtra == 4) {
                this.Y = getIntent().getIntExtra(O2, -1);
                return;
            } else if (!(intExtra == 5 || intExtra == 7)) {
                return;
            }
        }
        this.W = (WirelessSettingAdvancedBean) getIntent().getSerializableExtra(O2);
    }

    private void D2() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("url", f3.f71751y);
        startActivity(intent);
    }

    private void E2(String str) {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean;
        Boolean bool;
        int i10 = this.Q;
        if (i10 == 1) {
            if (getString(R.string.wireless_select_band_2_4_band_5).equals(str)) {
                WirelessSettingAdvancedBean wirelessSettingAdvancedBean2 = this.W;
                bool = Boolean.TRUE;
                wirelessSettingAdvancedBean2.setEnable2G4(bool);
                wirelessSettingAdvancedBean = this.W;
            } else if (getString(R.string.wireless_select_band_2_4).equals(str)) {
                this.W.setEnable2G4(Boolean.TRUE);
                wirelessSettingAdvancedBean = this.W;
                bool = Boolean.FALSE;
            } else if (getString(R.string.wireless_select_band_5).equals(str)) {
                this.W.setEnable2G4(Boolean.FALSE);
                wirelessSettingAdvancedBean = this.W;
                bool = Boolean.TRUE;
            } else {
                return;
            }
            wirelessSettingAdvancedBean.setEnable5G1(bool);
        } else if (i10 != 2) {
            if (i10 == 3) {
                this.X = getString(R.string.wireless_wifi_network_dedicated_backhaul).equals(str);
                S2();
            } else if (i10 == 4) {
                this.Y = y2(str);
                P2();
            } else if (i10 == 7) {
                this.W.setBand(WirelessMloBandType.getWirelessMloBand(this, str));
            }
        } else if ("wpa3".equals(this.Z.get(this.f71147b1.indexOf(str)))) {
            V2();
        } else {
            W2(str);
        }
    }

    private void F2() {
        int i10 = this.Q;
        if (i10 == 1) {
            O2();
        } else if (i10 == 2) {
            Q2();
        } else if (i10 == 3) {
            N2();
        } else if (i10 == 4) {
            P2();
        } else if (i10 == 5) {
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.W;
            T2(wirelessSettingAdvancedBean != null ? String.valueOf(wirelessSettingAdvancedBean.getVlanID()) : "");
        } else if (i10 == 7) {
            U2();
        }
        this.f71149v1.f86379e.setAdapter(this.f71150x1);
        p pVar = this.f71150x1;
        if (pVar != null) {
            pVar.n(new u6(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessDetailSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            E2((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessDetailSettingActivity", "lambda$showEncryptionSettingView$4", new Object[]{view}))) {
            E2((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessDetailSettingActivity", "lambda$showVlanSettingView$5", new Object[]{view}))) {
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        W2(getString(this.f71151y1.t("wpa3")));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        this.f71150x1.m(getString(this.f71151y1.t(this.S)));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L2(WirelessInfoBean wirelessInfoBean) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        if (r1 != 7) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void M2() {
        /*
            r4 = this;
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            int r1 = r4.Q
            r2 = 1
            java.lang.String r3 = "select_item"
            if (r1 == r2) goto L_0x002e
            r2 = 2
            if (r1 == r2) goto L_0x0028
            r2 = 3
            if (r1 == r2) goto L_0x0022
            r2 = 4
            if (r1 == r2) goto L_0x001c
            r2 = 5
            if (r1 == r2) goto L_0x002e
            r2 = 7
            if (r1 == r2) goto L_0x002e
            goto L_0x0033
        L_0x001c:
            int r1 = r4.Y
            r0.putExtra(r3, r1)
            goto L_0x0033
        L_0x0022:
            boolean r1 = r4.X
            r0.putExtra(r3, r1)
            goto L_0x0033
        L_0x0028:
            java.lang.String r1 = r4.S
            r0.putExtra(r3, r1)
            goto L_0x0033
        L_0x002e:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r1 = r4.W
            r0.putExtra(r3, r1)
        L_0x0033:
            r1 = -1
            r4.setResult(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessDetailSettingActivity.M2():void");
    }

    private void N2() {
        l2(R.string.wireless_use_6g_for_title);
        p pVar = new p(this, Arrays.asList(new String[]{getString(R.string.advanced_dedicated_backhaul_title), getString(R.string.wireless_wifi_network_dedicated_backhaul)}));
        this.f71150x1 = pVar;
        pVar.m(this.X ? getString(R.string.wireless_wifi_network_dedicated_backhaul) : getString(R.string.advanced_dedicated_backhaul_title));
        S2();
    }

    private void O2() {
        String str;
        p pVar;
        l2(R.string.common_band);
        p pVar2 = new p(this, Arrays.asList(new String[]{getString(R.string.wireless_select_band_2_4_band_5), getString(R.string.wireless_select_band_2_4), getString(R.string.wireless_select_band_5)}));
        this.f71150x1 = pVar2;
        pVar2.setHasStableIds(true);
        this.f71149v1.f86377c.setText(R.string.wireless_band_select_tip);
        this.f71149v1.f86377c.setVisibility(0);
        Boolean bool = Boolean.TRUE;
        boolean equals = bool.equals(this.W.getEnable2G4());
        boolean equals2 = bool.equals(this.W.getEnable5G1());
        if (equals && equals2) {
            pVar = this.f71150x1;
            str = getString(R.string.wireless_select_band_2_4_band_5);
        } else if (equals) {
            pVar = this.f71150x1;
            str = getString(R.string.wireless_select_band_2_4);
        } else if (equals2) {
            pVar = this.f71150x1;
            str = getString(R.string.wireless_select_band_5);
        } else {
            return;
        }
        pVar.m(str);
    }

    private void P2() {
        String[] strArr = {getString(R.string.common_hour), getString(R.string.common_four_hour), getString(R.string.thermostat_fan_time_hours, new Object[]{24}), getString(R.string.client_duration_always), getString(R.string.advanced_ipv6_address_type_auto)};
        l2(R.string.device_clients_better_time);
        this.f71149v1.f86377c.setVisibility(8);
        p pVar = new p(this, Arrays.asList(strArr));
        this.f71150x1 = pVar;
        pVar.m(z2(this.Y));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q2() {
        /*
            r5 = this;
            r0 = 2131953249(0x7f130661, float:1.9542964E38)
            r5.l2(r0)
            java.util.List<java.lang.String> r0 = r5.Z
            java.util.List r0 = r5.A2(r0)
            r5.f71147b1 = r0
            com.tplink.tpm5.component.more.wireless.adapter.p r1 = new com.tplink.tpm5.component.more.wireless.adapter.p
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r2 = r5.f71151y1
            boolean r2 = r2.i0()
            r1.<init>(r5, r0, r2)
            r5.f71150x1 = r1
            r0 = 1
            r1.setHasStableIds(r0)
            com.tplink.tpm5.component.more.wireless.adapter.p r1 = r5.f71150x1
            com.tplink.tpm5.component.more.wireless.view.v6 r2 = new com.tplink.tpm5.component.more.wireless.view.v6
            r2.<init>(r5)
            r1.n(r2)
            com.tplink.tpm5.component.more.wireless.adapter.p r1 = r5.f71150x1
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r2 = r5.f71151y1
            java.lang.String r3 = r5.S
            int r2 = r2.t(r3)
            java.lang.String r2 = r5.getString(r2)
            r1.m(r2)
            gk.x7 r1 = r5.f71149v1
            android.widget.TextView r1 = r1.f86377c
            r2 = 0
            r1.setVisibility(r2)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r5.f71151y1
            java.lang.String r3 = r5.S
            int r1 = r1.u(r3)
            gk.x7 r3 = r5.f71149v1
            android.widget.TextView r3 = r3.f86377c
            r3.setText(r1)
            r3 = 2131961168(0x7f132550, float:1.9559025E38)
            r4 = 2132018632(0x7f1405c8, float:1.9675576E38)
            if (r1 != r3) goto L_0x006f
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86377c
            androidx.core.widget.TextViewCompat.E(r0, r4)
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86377c
            r1 = 2131961223(0x7f132587, float:1.9559137E38)
            java.lang.String r1 = r5.getString(r1)
        L_0x006b:
            r0.setContentDescription(r1)
            goto L_0x00a4
        L_0x006f:
            r3 = 2131961139(0x7f132533, float:1.9558966E38)
            if (r1 != r3) goto L_0x0084
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86377c
            androidx.core.widget.TextViewCompat.E(r0, r4)
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86377c
            java.lang.CharSequence r1 = r0.getText()
            goto L_0x006b
        L_0x0084:
            gk.x7 r1 = r5.f71149v1
            android.widget.TextView r1 = r1.f86377c
            r3 = 2132018654(0x7f1405de, float:1.967562E38)
            androidx.core.widget.TextViewCompat.E(r1, r3)
            gk.x7 r1 = r5.f71149v1
            android.widget.TextView r1 = r1.f86377c
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.CharSequence r3 = r1.getText()
            r0[r2] = r3
            r3 = 2131961215(0x7f13257f, float:1.955912E38)
            java.lang.String r0 = r5.getString(r3, r0)
            r1.setContentDescription(r0)
        L_0x00a4:
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86378d
            java.lang.String r1 = "wpa3_switch"
            java.lang.String r3 = r5.S
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x00b6
            r1 = 2131961281(0x7f1325c1, float:1.9559254E38)
            goto L_0x00b9
        L_0x00b6:
            r1 = 2131961280(0x7f1325c0, float:1.9559252E38)
        L_0x00b9:
            r0.setText(r1)
            gk.x7 r0 = r5.f71149v1
            android.widget.TextView r0 = r0.f86378d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r5.f71151y1
            boolean r1 = r1.b0()
            if (r1 == 0) goto L_0x00c9
            goto L_0x00cb
        L_0x00c9:
            r2 = 8
        L_0x00cb:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessDetailSettingActivity.Q2():void");
    }

    /* access modifiers changed from: private */
    public void R2(Integer num) {
        if (num == null) {
            b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        int intValue = num.intValue();
        if (intValue == -3501) {
            nk.b.D(getString(R.string.wireless_vlan_id_in_use), this.f71149v1.getRoot());
            this.f71151y1.E1();
        } else if (intValue != 0) {
            nk.b.D(getString(R.string.wireless_failed_to_set_wireless), this.f71149v1.getRoot());
        } else {
            this.W.setVlanID(Integer.valueOf(B2(this.f71149v1.f86380f.getText())));
            M2();
            finish();
        }
    }

    private void S2() {
        int i10;
        TextView textView;
        this.f71149v1.f86377c.setVisibility(0);
        if (this.X) {
            textView = this.f71149v1.f86377c;
            i10 = R.string.wireless_6g_wifi_network_dedicated_backhaul_tips;
        } else {
            textView = this.f71149v1.f86377c;
            i10 = R.string.wireless_6g_dedicated_backhaul_tips;
        }
        textView.setText(i10);
    }

    private void T2(String str) {
        l2(R.string.quicksetup_vlan_setting_vlan_id);
        this.f71149v1.f86380f.setVisibility(0);
        this.f71149v1.f86381g.setVisibility(0);
        this.f71149v1.f86376b.setVisibility(8);
        this.f71149v1.f86377c.setVisibility(8);
        this.f71149v1.f86378d.setVisibility(8);
        this.f71149v1.f86380f.addTextChangedListener(new a());
        this.f71149v1.f86380f.setText(str);
        if (this.f71149v1.f86380f.getEditText() != null) {
            this.f71149v1.f86380f.getEditText().setSelection(this.f71149v1.f86380f.getText().length());
            this.f71149v1.f86381g.setOnClickListener(new t6(this));
        }
    }

    private void U2() {
        l2(R.string.common_band);
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.W;
        if (wirelessSettingAdvancedBean != null && wirelessSettingAdvancedBean.getBand() != null && this.W.getBandList() != null) {
            ArrayList arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            for (List next : this.W.getBandList()) {
                int bandToString = WirelessMloBandType.bandToString(next);
                if (bandToString != -1) {
                    arrayList.add(getString(bandToString));
                }
                if (next.containsAll(this.W.getBand()) && next.size() == this.W.getBand().size()) {
                    arrayList2 = next;
                }
            }
            p pVar = new p(this, arrayList);
            this.f71150x1 = pVar;
            pVar.setHasStableIds(true);
            this.f71149v1.f86377c.setVisibility(8);
            int bandToString2 = WirelessMloBandType.bandToString(arrayList2);
            if (bandToString2 != -1) {
                this.f71150x1.m(getString(bandToString2));
            }
        }
    }

    private void V2() {
        new x2.b(this, 2132017987).m(R.string.wireless_encryption_wpa3_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new y6(this)).r(R.string.common_cancel, new z6(this)).d(false).O();
    }

    private void W2(String str) {
        TextView textView;
        CharSequence string;
        String str2 = this.Z.get(this.f71147b1.indexOf(str));
        if (g.q(this) && "none".equals(str2)) {
            this.f71149v1.getRoot().announceForAccessibility(getString(R.string.wireless_network_none_encryption_desc));
        }
        this.S = this.Z.get(this.f71147b1.indexOf(str));
        this.f71149v1.f86377c.setVisibility(0);
        int u10 = this.f71151y1.u(this.S);
        this.f71149v1.f86377c.setText(u10);
        if (u10 == R.string.wireless_encryption_none_tip_new) {
            TextViewCompat.E(this.f71149v1.f86377c, 2132018632);
            textView = this.f71149v1.f86377c;
            string = getString(R.string.wireless_network_none_encryption_desc);
        } else if (u10 == R.string.wireless_brazil_none_encrypt_tip) {
            TextViewCompat.E(this.f71149v1.f86377c, 2132018632);
            textView = this.f71149v1.f86377c;
            string = textView.getText();
        } else {
            TextViewCompat.E(this.f71149v1.f86377c, 2132018654);
            textView = this.f71149v1.f86377c;
            string = getString(R.string.wireless_network_encryption_desc, new Object[]{textView.getText()});
        }
        textView.setContentDescription(string);
        this.f71149v1.f86378d.setText(f3.f71750x.equals(this.S) ? R.string.wireless_wpa3_enable_tip : R.string.wireless_wpa3_disable_tip);
    }

    private int y2(String str) {
        if (str.equals(getString(R.string.client_duration_always))) {
            return -1;
        }
        if (str.equals(getString(R.string.advanced_ipv6_address_type_auto))) {
            return 0;
        }
        if (str.equals(getString(R.string.common_hour))) {
            return 3600;
        }
        return str.equals(getString(R.string.common_four_hour)) ? 14400 : 86400;
    }

    private String z2(int i10) {
        if (i10 == -1) {
            return getString(R.string.client_duration_always);
        }
        if (i10 == 0) {
            return getString(R.string.advanced_ipv6_address_type_auto);
        }
        if (i10 == 3600) {
            return getString(R.string.common_hour);
        }
        if (i10 == 14400) {
            return getString(R.string.common_four_hour);
        }
        return getString(R.string.thermostat_fan_time_hours, new Object[]{Integer.valueOf(i10 / 3600)});
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (this.Q == 5) {
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.W;
            if (!this.f71149v1.f86380f.getText().equals(wirelessSettingAdvancedBean != null ? String.valueOf(wirelessSettingAdvancedBean.getVlanID()) : "")) {
                return true;
            }
        }
        return super.O1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        r1 r1Var = (r1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(r1.class);
        this.f71151y1 = r1Var;
        r1Var.D().j(this, new w6());
        this.f71151y1.z().j(this, new x6(this));
        F2();
    }

    public void onBackPressed() {
        WirelessSettingAdvancedBean wirelessSettingAdvancedBean;
        if (this.Q == 5 && O1()) {
            if (this.W.isCombineAdvance()) {
                Z1();
                return;
            }
            this.f71149v1.f86380f.clearFocus();
            int B2 = B2(this.f71149v1.f86380f.getText());
            if (this.f71151y1.B1(B2) == 0 && (wirelessSettingAdvancedBean = this.W) != null) {
                wirelessSettingAdvancedBean.setVlanID(Integer.valueOf(B2));
            }
        }
        M2();
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f71148i1 = findItem;
        boolean z10 = false;
        findItem.setEnabled(false);
        MenuItem menuItem = this.f71148i1;
        if (this.Q == 5 && this.W.isCombineAdvance()) {
            z10 = true;
        }
        menuItem.setVisible(z10);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        } else if (menuItem.getItemId() == R.id.common_save && this.Q == 5 && this.W.isCombineAdvance()) {
            this.f71149v1.f86380f.clearFocus();
            this.f71151y1.Q2(B2(this.f71149v1.f86380f.getText()));
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        x7 c10 = x7.c(getLayoutInflater());
        this.f71149v1 = c10;
        setContentView((View) c10.getRoot());
        C2();
    }
}
