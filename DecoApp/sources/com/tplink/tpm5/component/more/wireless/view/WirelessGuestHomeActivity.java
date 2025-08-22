package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import gk.y7;
import sb.c;
import sb.d;

public class WirelessGuestHomeActivity extends BaseActivity {
    private y7 Q = null;
    private r1 S = null;
    private g<Intent> W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.S.E();
        }
    }

    private g<Intent> B2() {
        return registerForActivityResult(new b.n(), new l7(this));
    }

    private void C2() {
        this.Q.f86617i.setVisibility(0);
        this.Q.f86616h.setVisibility(0);
        this.Q.f86612d.setVisibility(4);
        this.Q.f86614f.getRoot().setVisibility(8);
    }

    private void D2() {
        int i10 = this.S.j0() ? 0 : 8;
        this.Q.f86617i.setVisibility(i10);
        this.Q.f86616h.setVisibility(i10);
        this.Q.f86612d.setVisibility(this.S.j0() ? 4 : 0);
        if (!this.S.j0() && this.S.T()) {
            this.Q.f86614f.getRoot().setVisibility(0);
        } else {
            this.Q.f86614f.getRoot().setVisibility(8);
        }
    }

    private void E2() {
        if (this.S.T()) {
            onPageReadOnly(this.Q.getRoot());
        } else {
            new GuestNetworkTurnOnFragment().show(B0(), GuestNetworkTurnOnFragment.class.getName());
        }
    }

    private void F2(String str, Class<? extends Fragment> cls) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowMenu", this.Q.f86613e.getVisibility() == 8);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.wireless_content, cls, bundle, str);
        } else {
            s02.setArguments(bundle);
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: private */
    public void G2(EcoModeAdvancedBean ecoModeAdvancedBean) {
        if (ecoModeAdvancedBean != null) {
            boolean equals = Boolean.TRUE.equals(ecoModeAdvancedBean.getActive());
            PowerModeAdvancedBean powerModeBean = ecoModeAdvancedBean.getPowerModeBean();
            if (!this.S.R() ? !equals || powerModeBean == null || !"super_low_power".equals(powerModeBean.getType()) : !ecoModeAdvancedBean.isEcoAutoLevel3()) {
                D2();
            } else {
                C2();
            }
        }
    }

    private void t2() {
        Intent intent = new Intent(getPackageName() + ".apps.intent.action.VIEW", Uri.parse(this.S.Q() ? "tplink://modular.platform/feature/more/ecomode" : "tplink://modular.platform/feature/more/ecomode/general"));
        intent.setPackage(getPackageName());
        intent.putExtra("entry", a.c.f59419o4);
        this.W.b(intent);
    }

    /* access modifiers changed from: private */
    public void u2(Boolean bool) {
        View view;
        if (bool != null) {
            int i10 = 0;
            if (bool.booleanValue()) {
                this.Q.f86613e.setVisibility(0);
                this.Q.f86615g.setVisibility(8);
                int i11 = this.S.j0() ? 0 : 8;
                this.Q.f86617i.setVisibility(i11);
                this.Q.f86616h.setVisibility(i11);
                view = this.Q.f86612d;
                if (this.S.j0()) {
                    i10 = 8;
                }
            } else {
                this.S.K2();
                this.Q.f86613e.setVisibility(8);
                view = this.Q.f86615g;
            }
            view.setVisibility(i10);
            Class<WirelessGuestSettingSupport6GFragment> cls = WirelessGuestSettingSupport6GFragment.class;
            F2(cls.getName(), cls);
        }
    }

    /* access modifiers changed from: private */
    public void v2(Integer num) {
        if (num != null && num.intValue() == 0) {
            this.Q.f86613e.setVisibility(8);
            this.Q.f86615g.setVisibility(0);
        }
    }

    private void w2() {
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getBoolean("isFirstTurnOnGuestNetwork", false)) {
            E2();
        }
    }

    private void x2() {
        this.Q.f86614f.f81672b.setText(R.string.manager_permission_note_tip);
        this.Q.f86612d.setOnClickListener(new g7(this));
        this.Q.f86616h.setOnClickListener(new h7(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestHomeActivity", "lambda$initView$0", new Object[]{view}))) {
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestHomeActivity", "lambda$initView$1", new Object[]{view}))) {
            t2();
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59630y;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (r1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(r1.class);
        this.W = B2();
        x2();
        l2(R.string.wireless_guest_network);
        this.S.E();
        this.S.E1();
        this.S.v1();
        this.S.z().j(this, new i7(this));
        this.S.w1().j(this, new j7(this));
        if (this.S.Q()) {
            this.S.r().j(this, new k7(this));
        } else {
            D2();
        }
        w2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        y7 c10 = y7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
