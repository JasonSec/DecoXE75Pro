package com.tplink.tpm5.component.more.camerasecurity.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.o;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.j0;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import sb.c;
import sb.d;

public class BlockWhenConnectedActivity extends BaseActivity {
    private j0 Q;
    private y S;
    private o W;
    private MenuItem X;
    private List<String> Y = new ArrayList();
    private c Z;

    /* access modifiers changed from: private */
    public void A2(k<CameraSecurityBean> kVar) {
        if (kVar == null || kVar.c() == null || kVar.c().getHomeMode() == null || kVar.c().getHomeMode().getAutoBlock() == null || kVar.c().getHomeMode().getAutoBlock().getTriggerClientList() == null) {
            this.Q.f82777f.getTitle().setText(getString(R.string.camera_security_added_mobile_phone, new Object[]{0}));
        } else {
            HomeModeBean homeMode = kVar.c().getHomeMode();
            this.Q.f82777f.getTitle().setText(getString(R.string.camera_security_added_mobile_phone, new Object[]{Integer.valueOf(homeMode.getAutoBlock().getTriggerClientList().size())}));
            List<String> K = this.S.K(homeMode.getAutoBlock().getTriggerClientList());
            this.Y = K;
            this.W.q(this.S.N(K));
        }
        y2();
    }

    private void s2() {
        l2(R.string.camera_security_block_upon_arrive);
        o oVar = new o(this);
        this.W = oVar;
        this.Q.f82776e.setAdapter(oVar);
        this.W.o(new b1(this));
        this.Q.f82777f.setActionListener(new c1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenConnectedActivity", "lambda$initView$1", new Object[]{view}))) {
            this.Y.remove((String) view.getTag());
            this.W.q(this.S.N(this.Y));
            this.Q.f82777f.getTitle().setText(getString(R.string.camera_security_added_mobile_phone, new Object[]{Integer.valueOf(this.Y.size())}));
            y2();
            MenuItem menuItem = this.X;
            if (menuItem != null) {
                menuItem.setEnabled(this.S.X(this.Y));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockWhenConnectedActivity", "lambda$initView$2", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(List list) {
        this.Y.addAll(list);
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(this.S.X(this.Y));
        }
        this.W.q(this.S.N(this.Y));
        this.Q.f82777f.getTitle().setText(getString(R.string.camera_security_added_mobile_phone, new Object[]{Integer.valueOf(this.Y.size())}));
        y2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(Integer num) {
        String str;
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            finish();
            return;
        }
        if (num.intValue() == -5804) {
            str = getString(R.string.camera_security_limit_reached_v2, new Object[]{Integer.valueOf(this.S.D())});
        } else {
            str = getString(R.string.advanced_setting_failed);
        }
        b.D(str, this.Q.getRoot());
        ExtensionsKt.a0(this.X, false);
    }

    private void x2() {
        String name = BlockWhenConnectedFragment.class.getName();
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(name);
        if (s02 == null || !s02.isAdded()) {
            BlockWhenConnectedFragment J3 = BlockWhenConnectedFragment.J3(false, this.Y, false);
            J3.K3(new y0(this));
            u10.k(J3, name);
        } else {
            u10.T(s02);
        }
        u10.t();
    }

    private void y2() {
        int i10 = 8;
        this.Q.f82774c.setVisibility(this.Y.isEmpty() ? 8 : 0);
        TPBlankView tPBlankView = this.Q.f82775d;
        if (this.Y.isEmpty()) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    private void z2() {
        this.S.I().j(this, new z0(this));
        this.S.H().j(this, new a1(this));
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.S.X(this.Y);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        s2();
        z2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.X = findItem;
        findItem.setEnabled(this.S.X(this.Y));
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.S.H0(this.Y);
            ExtensionsKt.a0(this.X, true);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        j0 c10 = j0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
