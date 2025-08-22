package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.adapter.p;
import com.tplink.tpm5.component.more.wireless.viewmodel.f3;
import com.tplink.tpm5.component.more.wireless.viewmodel.z1;
import gk.m3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sb.c;
import sb.d;

public class WirelessIoTAdvanceSettingActivity extends BaseActivity {
    private m3 Q = null;
    private z1 S = null;
    private String W;
    private String X;
    private String Y;
    private p Z;

    /* renamed from: b1  reason: collision with root package name */
    private p f71190b1;

    /* renamed from: i1  reason: collision with root package name */
    private c f71191i1;

    private String p2(String str) {
        return getString(R.string.wireless_encryption_simple_wpa2).equals(str) ? "wpa2" : getString(R.string.wireless_encryption_simple_wpa2_wpa).equals(str) ? "wpa2+wpa" : getString(R.string.wireless_encryption_simple_wpa3).equals(str) ? "wpa3" : getString(R.string.wireless_encryption_simple_wpa3_wpa2).equals(str) ? "wpa3+wpa2" : getString(R.string.wireless_encryption_simple_owe).equals(str) ? "owe" : getString(R.string.wireless_encryption_simple_none).equals(str) ? "none" : "";
    }

    private String q2(String str) {
        int i10;
        if (str == null) {
            return getString(R.string.wireless_encryption_wpa2);
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1020489334:
                if (str.equals("wpa3+wpa2")) {
                    c10 = 0;
                    break;
                }
                break;
            case 110461:
                if (str.equals("owe")) {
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
            case 3655818:
                if (str.equals("wpa2")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3655819:
                if (str.equals("wpa3")) {
                    c10 = 4;
                    break;
                }
                break;
            case 381799463:
                if (str.equals("wpa2+wpa")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1655064936:
                if (str.equals(f3.f71750x)) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = R.string.wireless_encryption_simple_wpa3_wpa2;
                break;
            case 1:
                i10 = R.string.wireless_encryption_simple_owe;
                break;
            case 2:
                i10 = R.string.wireless_encryption_simple_none;
                break;
            case 3:
                i10 = R.string.wireless_encryption_simple_wpa2;
                break;
            case 4:
            case 6:
                i10 = R.string.wireless_encryption_simple_wpa3;
                break;
            case 5:
                i10 = R.string.wireless_encryption_simple_wpa2_wpa;
                break;
            default:
                return getString(R.string.wireless_encryption_wpa2);
        }
        return getString(i10);
    }

    private void r2() {
        String stringExtra = getIntent().getStringExtra(z1.f71924x1);
        this.Y = stringExtra;
        if (z1.f71925y1.equals(stringExtra)) {
            this.X = getIntent().getStringExtra(z1.f71922i1);
        } else if (z1.V1.equals(this.Y)) {
            this.W = getIntent().getStringExtra(z1.f71923v1);
        }
    }

    private void s2(String str) {
        TextView textView;
        CharSequence string;
        if (z1.f71925y1.equals(this.Y)) {
            this.X = p2(str);
            this.f71190b1.m(str);
            int u10 = this.S.u(this.X);
            this.Q.f83643c.setText(u10);
            if (u10 == R.string.wireless_encryption_none_tip_new) {
                TextViewCompat.E(this.Q.f83643c, 2132018632);
                textView = this.Q.f83643c;
                string = getString(R.string.wireless_network_none_encryption_desc);
            } else if (u10 == R.string.wireless_brazil_none_encrypt_tip) {
                TextViewCompat.E(this.Q.f83643c, 2132018632);
                textView = this.Q.f83643c;
                string = textView.getText();
            } else {
                TextViewCompat.E(this.Q.f83643c, 2132018654);
                textView = this.Q.f83643c;
                string = getString(R.string.wireless_network_encryption_desc, new Object[]{textView.getText()});
            }
            textView.setContentDescription(string);
        } else if (z1.V1.equals(this.Y)) {
            this.W = str;
            this.Z.m(str);
        }
    }

    private void t2() {
        String str;
        ArrayList arrayList = new ArrayList();
        if (z1.f71925y1.equals(this.Y)) {
            l2(R.string.common_security);
            List<String> M0 = this.S.M0();
            for (int i10 = 0; i10 < M0.size(); i10++) {
                arrayList.add(q2(M0.get(i10)));
            }
            p pVar = new p(this, arrayList, this.S.i0());
            this.f71190b1 = pVar;
            this.Q.f83644d.setAdapter(pVar);
            this.f71190b1.n(new aa(this));
            str = q2(this.X);
        } else if (z1.V1.equals(this.Y)) {
            l2(R.string.iot_network_bands_setting_title);
            this.Q.f83643c.setText(R.string.iot_network_bands_setting_tip);
            p pVar2 = new p(this, Arrays.asList(new String[]{getString(R.string.wireless_select_band_2_4), getString(R.string.wireless_select_band_2_4_band_5)}));
            this.Z = pVar2;
            this.Q.f83644d.setAdapter(pVar2);
            this.Z.n(new ba(this));
            str = this.W;
        } else {
            return;
        }
        s2(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.f71191i1 == null) {
            this.f71191i1 = new c();
        }
        if (!this.f71191i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTAdvanceSettingActivity", "lambda$initView$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            s2(str);
            if (g.q(this) && getString(R.string.wireless_encryption_simple_none).equals(str)) {
                this.Q.getRoot().announceForAccessibility(getString(R.string.wireless_network_none_encryption_desc));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.f71191i1 == null) {
            this.f71191i1 = new c();
        }
        if (!this.f71191i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessIoTAdvanceSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            s2((String) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (z1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(z1.class);
        t2();
    }

    public void onBackPressed() {
        String str;
        String str2;
        Intent intent = new Intent();
        if (z1.f71925y1.equals(this.Y)) {
            str = z1.f71922i1;
            str2 = this.X;
        } else {
            if (z1.V1.equals(this.Y)) {
                str = z1.f71923v1;
                str2 = this.W;
            }
            setResult(-1, intent);
            super.onBackPressed();
        }
        intent.putExtra(str, str2);
        setResult(-1, intent);
        super.onBackPressed();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        m3 c10 = m3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        r2();
    }
}
