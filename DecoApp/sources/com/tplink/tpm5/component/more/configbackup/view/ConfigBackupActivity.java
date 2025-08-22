package com.tplink.tpm5.component.more.configbackup.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupAutoResult;
import gk.t1;
import sb.c;
import sb.d;
import sg.x;
import x2.b;

public class ConfigBackupActivity extends BaseMvvmActivity<t1> {
    private x M;
    private c P;

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                if (((t1) this.J).f85401b.getActionSwitch().r()) {
                    this.M.u0(Boolean.TRUE);
                }
                if (((t1) this.J).f85403d.getActionLoading().getVisibility() == 0) {
                    this.M.v0(true);
                    this.M.A(false);
                    return;
                }
                return;
            }
            if (((t1) this.J).f85401b.getActionSwitch().r()) {
                ((t1) this.J).f85401b.getActionSwitch().setStateLoading(false);
                ((t1) this.J).f85401b.getActionSwitch().toggle();
                K2();
            }
            if (((t1) this.J).f85403d.getActionLoading().getVisibility() == 0) {
                ((t1) this.J).f85403d.getActionLoading().setVisibility(8);
                ((t1) this.J).f85403d.setEnabled(true);
            }
        }
    }

    private void B2() {
        ((t1) this.J).f85404e.setText(a.H().r(this, R.string.config_backup_content, getString(R.string.common_learn_more), true, C1(16842907), C1(R.attr.textColorLinkVariant), new j(this)));
        ((t1) this.J).f85404e.setMovementMethod(a.H().I());
    }

    private void C2() {
        B2();
        ((t1) this.J).f85401b.getActionSwitch().setOnUserCheckedChangeListener(new f(this));
        ((t1) this.J).f85401b.getActionSwitch().setStateLoading(true);
        K2();
        ((t1) this.J).f85403d.getActionLoading().setVisibility(8);
        ((t1) this.J).f85403d.setEnabled(true);
        ((t1) this.J).f85403d.setOnClickListener(new g(this));
        g.g(((t1) this.J).f85406g).t();
        getWindow().setStatusBarColor(ContextCompat.getColor(this, C1(R.attr.colorSurface)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(ConfigBackupBean configBackupBean, View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/more/configbackup/view/ConfigBackupActivity", "lambda$handleLastUpdateData$4", new Object[]{view}))) {
            ((t1) this.J).f85402c.setVisibility(8);
            configBackupBean.setConfigFileStatus(1);
            this.M.x0(configBackupBean, 1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        M2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((t1) this.J).f85401b.getActionSwitch().setStateLoading(true);
            K2();
            this.M.w0(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/more/configbackup/view/ConfigBackupActivity", "lambda$initView$1", new Object[]{view}))) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        v2();
    }

    private void K2() {
        if (g.q(this)) {
            ((t1) this.J).f85401b.getActionSwitch().setClickable(false);
        }
    }

    private void L2() {
        this.M.G();
        this.M.K().j(this, new m(this));
        this.M.J().j(this, new n(this));
        this.M.H().j(this, new b(this));
        this.M.I().j(this, new c(this));
        this.M.L().j(this, new d(this));
        this.M.O().j(this, new e(this));
    }

    private void M2() {
        new TPModalBottomSheet.Builder().A(R.drawable.mp_svg_nav_cross).x(R.string.common_close).f(R.layout.sheet_config_backup_content).t(new h()).g(new i()).L(B0(), "TPModalBottomSheet");
    }

    private void N2() {
        new ConfigBackupPrivacyFragment().show(B0(), ConfigBackupPrivacyFragment.class.getName());
    }

    private void O2() {
        P2();
        new b(this).L(R.layout.layout_backup_error_dlg).B(R.string.config_backup_device_delete_retry_action, new k(this)).r(R.string.common_cancel, new l()).O();
    }

    private void P2() {
        if (((t1) this.J).f85401b.getActionSwitch().r()) {
            ((t1) this.J).f85401b.getActionSwitch().setStateLoading(false);
            K2();
        }
        if (((t1) this.J).f85403d.getActionLoading().getVisibility() == 0) {
            ((t1) this.J).f85403d.getActionLoading().setVisibility(8);
            ((t1) this.J).f85403d.setEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public void u2(k<ConfigBackupAutoResult> kVar) {
        if (kVar != null) {
            if (kVar.c() != null) {
                ((t1) this.J).f85401b.getActionSwitch().setChecked(kVar.c().isEnable());
            }
            if (kVar.j() || kVar.g()) {
                ((t1) this.J).f85401b.getActionSwitch().setStateLoading(false);
                K2();
            }
        }
    }

    private void v2() {
        ((t1) this.J).f85403d.getActionLoading().setVisibility(0);
        ((t1) this.J).f85403d.setEnabled(false);
        this.M.P();
    }

    /* access modifiers changed from: private */
    public void w2(Boolean bool) {
        if (bool != null && !Boolean.TRUE.equals(bool)) {
            N2();
        }
    }

    /* access modifiers changed from: private */
    public void x2(Boolean bool) {
        if (bool == null) {
            ((t1) this.J).f85401b.getActionSwitch().setStateLoading(true);
            K2();
            return;
        }
        ((t1) this.J).f85401b.getActionSwitch().setStateLoading(false);
        K2();
        if (!Boolean.TRUE.equals(bool)) {
            TPSnackBar.u(getString(R.string.common_failed), ((t1) this.J).getRoot());
            ((t1) this.J).f85401b.getActionSwitch().toggle();
        } else if (((t1) this.J).f85401b.I()) {
            p.t().b0(this.M.R());
        }
    }

    /* access modifiers changed from: private */
    public void y2(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 1) {
                ((t1) this.J).f85403d.getActionLoading().setVisibility(0);
                ((t1) this.J).f85403d.setEnabled(false);
            } else if (intValue == 2) {
                O2();
            } else if (intValue == 3) {
                P2();
                TPSnackBar.u(getString(R.string.config_backup_success_toast), ((t1) this.J).getRoot());
            } else if (intValue == 4) {
                ((t1) this.J).f85403d.getActionLoading().setVisibility(8);
                ((t1) this.J).f85403d.setEnabled(true);
                TPSnackBar.u(getString(R.string.config_backup_success_toast), ((t1) this.J).getRoot());
                p.t().G0(this.M.R(), "backup");
            }
        }
    }

    /* access modifiers changed from: private */
    public void z2(ConfigBackupBean configBackupBean) {
        if (configBackupBean != null) {
            String n10 = jk.a.n(this, configBackupBean.getBackupTime());
            ((t1) this.J).f85405f.setText(String.format("%s: %s", new Object[]{getString(R.string.last_backup), n10}));
            ((t1) this.J).f85405f.setVisibility(0);
            if (2 == configBackupBean.getConfigFileStatus()) {
                ((t1) this.J).f85402c.setVisibility(0);
                ((t1) this.J).f85409j.setText(getString(R.string.config_backup_auto_fail_toast, new Object[]{jk.a.i(this, configBackupBean.getBackupTime())}));
                ((t1) this.J).f85408i.setOnClickListener(new a(this, configBackupBean));
                return;
            }
            ((t1) this.J).f85402c.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (x) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x.class);
        C2();
        L2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: t2 */
    public t1 t1(@Nullable Bundle bundle) {
        return t1.c(getLayoutInflater());
    }
}
