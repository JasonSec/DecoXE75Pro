package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberSettingBean;
import com.tplink.tpm5.component.more.voip.telephonenumber.viewmodel.p;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import gk.n6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class TelephoneNumberSettingActivity extends BaseActivity {
    private final List<DslCountryBean.CountryBean> Q = new ArrayList();
    private n6 S;
    private p W;
    private String X;
    private c Y;

    private void q2() {
        DslCountryBean.CountryBean countryBean;
        Iterator<DslCountryBean.CountryBean> it2 = this.Q.iterator();
        while (true) {
            if (!it2.hasNext()) {
                countryBean = null;
                break;
            }
            countryBean = it2.next();
            if (countryBean.getCountry().equalsIgnoreCase(this.X)) {
                break;
            }
        }
        if (countryBean == null) {
            this.S.f83845b.setContentText(new Locale("", this.X).getDisplayCountry());
        } else {
            y2(countryBean);
        }
    }

    private void r2() {
        l2(R.string.advanced_title);
        this.S.f83845b.setOnClickListener(new c0(this, registerForActivityResult(new b.n(), new b0(this))));
    }

    private void s2(g<Intent> gVar) {
        Intent intent = new Intent(this, RegionChooseActivity.class);
        intent.putExtra(RegionChooseActivity.f68986b1, this.X);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            y2((DslCountryBean.CountryBean) activityResult.b().getParcelableExtra(RegionChooseActivity.f68986b1));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(g gVar, View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/view/TelephoneNumberSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            s2(gVar);
        }
    }

    private void v2() {
        this.W.W(new PhoneNumberSettingBean(Boolean.valueOf(this.S.f83849f.getActionSwitch().isChecked()), Boolean.valueOf(this.S.f83848e.getActionSwitch().isChecked()), this.X));
    }

    private void w2() {
        this.W.z().j(this, new d0(this));
    }

    /* access modifiers changed from: private */
    public void x2(k<PhoneNumberSettingBean> kVar) {
        PhoneNumberSettingBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.S.f83849f.getActionSwitch().setChecked(c10.isViaIpv6());
            this.S.f83848e.getActionSwitch().setChecked(c10.isT38Support());
            this.X = c10.getCountry();
            q2();
        }
    }

    private void y2(DslCountryBean.CountryBean countryBean) {
        if (countryBean != null) {
            this.X = countryBean.getCountry();
            this.S.f83845b.setContentText(countryBean.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (p) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(p.class);
        w2();
        this.W.y();
    }

    public void onBackPressed() {
        v2();
        super.onBackPressed();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            v2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        n6 c10 = n6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        r2();
    }
}
