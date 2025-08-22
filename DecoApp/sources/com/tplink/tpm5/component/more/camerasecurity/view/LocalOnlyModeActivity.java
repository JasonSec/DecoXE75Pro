package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.adapter.o;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.LocalOnlyModeBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.i0;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.x3;
import kotlin.d1;
import sb.c;
import sb.d;
import x2.b;

public class LocalOnlyModeActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public x3 Q;
    private i0 S;
    private y W;
    private o X;
    boolean Y;
    private c Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/LocalOnlyModeActivity", "lambda$initView$2", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.S.s() == null || this.S.s().size() != 1) {
                this.S.F(str);
                this.Y = false;
                this.X.p(str);
                return;
            }
            this.Y = true;
            G2(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(String str, DialogInterface dialogInterface, int i10) {
        this.S.F(str);
        this.X.p(str);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 D2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() != 0) {
            TPSnackBar.p(this.Q.getRoot(), getString(R.string.camera_security_remove_failed), new h5());
            this.X.p("");
        } else if (this.Y) {
            finish();
        }
    }

    private void F2() {
        HomeModeAddFragment.H3(2).show(B0(), HomeModeAddFragment.class.getName());
    }

    private void G2(String str) {
        new b(this).J(R.string.camera_security_local_only_remove_all_title).m(R.string.camera_security_local_only_remove_all_message).B(R.string.common_remove, new d5(this, str)).r(R.string.common_cancel, new e5()).O();
    }

    private void H2() {
        this.S.t().j(this, new f5(this));
        this.S.q().j(this, new g5(this));
    }

    /* access modifiers changed from: private */
    public void I2(LocalOnlyModeBean localOnlyModeBean) {
        String str;
        TextView textView;
        int i10;
        if (localOnlyModeBean != null && localOnlyModeBean.isEnable() != null && localOnlyModeBean.getCameraList() != null) {
            this.W.y();
            if (localOnlyModeBean.isEnable().booleanValue()) {
                textView = this.Q.f86338g;
                if (localOnlyModeBean.getCameraList().size() > 1) {
                    str = getString(R.string.camera_security_home_mode_status_unavailable, new Object[]{Integer.valueOf(localOnlyModeBean.getCameraList().size())});
                    textView.setText(str);
                    this.Q.f86340i.getActionSwitch().setChecked(localOnlyModeBean.isEnable().booleanValue());
                    this.Q.f86337f.setAccessInternetEnable(!localOnlyModeBean.isEnable().booleanValue());
                    this.Q.f86342k.getTitle().setText(getString(R.string.camera_security_home_mode_added_cameras, new Object[]{Integer.valueOf(localOnlyModeBean.getCameraList().size())}));
                    this.X.q(this.S.r(localOnlyModeBean.getCameraList()));
                }
                i10 = R.string.camera_security_home_mode_status_unavailable_single;
            } else {
                textView = this.Q.f86338g;
                if (localOnlyModeBean.getCameraList().size() > 1) {
                    str = getString(R.string.camera_security_home_mode_status_available, new Object[]{Integer.valueOf(localOnlyModeBean.getCameraList().size())});
                    textView.setText(str);
                    this.Q.f86340i.getActionSwitch().setChecked(localOnlyModeBean.isEnable().booleanValue());
                    this.Q.f86337f.setAccessInternetEnable(!localOnlyModeBean.isEnable().booleanValue());
                    this.Q.f86342k.getTitle().setText(getString(R.string.camera_security_home_mode_added_cameras, new Object[]{Integer.valueOf(localOnlyModeBean.getCameraList().size())}));
                    this.X.q(this.S.r(localOnlyModeBean.getCameraList()));
                }
                i10 = R.string.camera_security_home_mode_status_available_single;
            }
            str = getString(i10);
            textView.setText(str);
            this.Q.f86340i.getActionSwitch().setChecked(localOnlyModeBean.isEnable().booleanValue());
            this.Q.f86337f.setAccessInternetEnable(!localOnlyModeBean.isEnable().booleanValue());
            this.Q.f86342k.getTitle().setText(getString(R.string.camera_security_home_mode_added_cameras, new Object[]{Integer.valueOf(localOnlyModeBean.getCameraList().size())}));
            this.X.q(this.S.r(localOnlyModeBean.getCameraList()));
        }
    }

    private void w2() {
        g.g(this.Q.f86341j).t();
        x3 x3Var = this.Q;
        g.x(x3Var.f86345n, x3Var.f86341j);
    }

    private void x2() {
        m2("");
        this.Q.f86333b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                LocalOnlyModeActivity.this.Q.f86344m.setAlpha(abs);
                LocalOnlyModeActivity.this.Q.f86343l.setAlpha(abs);
            }
        });
        this.Q.f86340i.getActionSwitch().setOnUserCheckedChangeListener(new a5(this));
        this.Q.f86342k.setActionListener(new b5(this));
        o oVar = new o(this);
        this.X = oVar;
        this.Q.f86335d.setAdapter(oVar);
        this.X.o(new c5(this));
        this.Q.f86337f.setMeshDevice(this.S.u());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.S.I(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/LocalOnlyModeActivity", "lambda$initView$1", new Object[]{view}))) {
            F2();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (i0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(i0.class);
        this.W = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        x2();
        H2();
        w2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_help, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_help) {
            CameraSecurityHelpFragment.x3(2).show(B0(), CameraSecurityHelpFragment.class.getName());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        x3 c10 = x3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
