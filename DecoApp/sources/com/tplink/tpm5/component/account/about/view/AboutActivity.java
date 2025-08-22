package com.tplink.tpm5.component.account.about.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.media.o;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import gk.b;
import java.util.Calendar;
import sk.c;

public class AboutActivity extends BaseActivity {
    private static final int W = 2021;
    private b Q;
    private int S = 0;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        c.k().v("CategoryButtonClicks", a.C0470a.f59130h0, a.c.f59477y2);
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_terms));
        intent.putExtra("url", com.tplink.tpm5.b.V);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        c.k().v("CategoryButtonClicks", a.C0470a.f59130h0, a.c.f59483z2);
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
        intent.putExtra("url", com.tplink.tpm5.b.P);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        c.k().v("CategoryButtonClicks", a.C0470a.f59130h0, a.c.A2);
        K1(LicensesActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        c.k().v("CategoryButtonClicks", a.C0470a.f59130h0, a.c.B2);
        K1(PrivacySettingActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        int i10 = this.S + 1;
        this.S = i10;
        if (i10 >= 10 && com.tplink.libtputility.log.pure.a.i()) {
            this.S = 0;
            new o.a(this).g(true).e(new c(this)).a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(String str) {
        com.tplink.design.dialog.b.u(this, (Integer) null, "Log has been save in this folder: " + str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2() {
        com.tplink.design.dialog.b.d();
        nk.b.D(getString(R.string.iot_failed_to_choose_location), this.Q.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2() {
        String e10 = com.tplink.libtputility.log.pure.a.e(this, true, "TPLINK", "Deco");
        if (!TextUtils.isEmpty(e10)) {
            runOnUiThread(new k(this, e10));
        } else {
            runOnUiThread(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        String str;
        String m10 = PlatformUtils.m(this);
        StringBuilder sb2 = new StringBuilder();
        if (m10 == null || m10.isEmpty()) {
            return "";
        }
        for (int i10 = 0; i10 < m10.length(); i10++) {
            if (i10 > 0) {
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            if (m10.charAt(i10) == '.') {
                str = getString(R.string.account_about_point);
            } else {
                str = String.format("%c", new Object[]{Character.valueOf(m10.charAt(i10))});
            }
            sb2.append(str);
        }
        return getString(R.string.about_app_version, new Object[]{sb2.toString()});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J2() {
        return getString(R.string.account_about_copyright_tip, new Object[]{String.valueOf(Math.max(W, Calendar.getInstance().get(1)))});
    }

    /* access modifiers changed from: private */
    public void y2() {
        com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        new Thread(new a(this)).start();
    }

    private void z2() {
        g.g(this.Q.f80608c).r(new d(this));
        g.g(this.Q.f80607b).r(new e(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.common_about);
        this.Q.f80608c.setText(String.format(getString(R.string.about_app_version), new Object[]{PlatformUtils.m(this)}));
        this.Q.f80607b.setText(getString(R.string.about_copyright, new Object[]{String.valueOf(Math.max(W, Calendar.getInstance().get(1)))}));
        this.Q.f80613h.setOnClickListener(new f(this));
        this.Q.f80611f.setOnClickListener(new g(this));
        this.Q.f80610e.setOnClickListener(new h(this));
        this.Q.f80612g.setOnClickListener(new i(this));
        this.Q.f80608c.setOnClickListener(new j(this));
        z2();
    }
}
