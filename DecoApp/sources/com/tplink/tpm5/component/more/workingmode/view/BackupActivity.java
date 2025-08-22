package com.tplink.tpm5.component.more.workingmode.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.antenas.view.ExternalAntennasActivity;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.view.FixedWanPortActivity;
import com.tplink.tpm5.component.more.fixedwanport.view.FixedWanPortFragment;
import com.tplink.tpm5.component.more.pin.view.PinManagementActivity;
import com.tplink.tpm5.component.more.sms.view.SmsActivity;
import com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.viewmodel.s;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.e0;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class BackupActivity extends BaseActivity<e0> implements View.OnClickListener {
    private s Q;
    private BackupBean S;
    private e0 W;
    private com.tplink.tpm5.component.more.workingmode.adapter.a X;
    private c Y;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f71972a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature[] r0 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f71972a = r0
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.OFFLINE_DETECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.INTERNET     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.DATA_SETTING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.SMS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.PIN_MANAGEMENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f71972a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean.SettingFeature.FIXED_WAN_PORT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.view.BackupActivity.a.<clinit>():void");
        }
    }

    private void A2(boolean z10) {
        int i10 = 8;
        if (!z10 || !this.Q.C()) {
            if (this.S == null) {
                this.S = new BackupBean();
            }
            this.S.setEnable(z10);
            RecyclerView recyclerView = this.W.f81476d;
            if (this.S.isEnable()) {
                i10 = 0;
            }
            recyclerView.setVisibility(i10);
            this.W.f81477e.K(this.S.isEnable());
            this.Q.g0(this.S);
            return;
        }
        this.W.f81477e.getActionLoading().setVisibility(0);
        this.W.f81477e.getActionSwitch().setVisibility(8);
        this.Q.z();
    }

    private void B2() {
        FixedWanPortBean f10 = this.Q.A().f();
        if (f10 == null || f10.getFixedWanPortValue() < 0) {
            Q2();
        } else {
            K1(FixedWanPortActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public void C2(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                Q2();
            } else {
                b.D(getString(R.string.common_failed), this.W.getRoot());
                T2(this.Q.s());
            }
            this.W.f81477e.getActionLoading().setVisibility(8);
            this.W.f81477e.getActionSwitch().setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void D2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            b.D(getString(R.string.common_failed), this.W.getRoot());
            if (this.S == null) {
                this.S = new BackupBean();
            }
            this.S.setEnable(!this.W.f81477e.I());
            this.W.f81477e.setActionChecked(this.S.isEnable());
            this.W.f81476d.setVisibility(this.S.isEnable() ? 0 : 8);
            this.W.f81477e.K(this.S.isEnable());
        }
    }

    private void E2() {
        com.tplink.tpm5.component.more.workingmode.adapter.a aVar = new com.tplink.tpm5.component.more.workingmode.adapter.a(new ArrayList());
        this.X = aVar;
        aVar.h(this);
        this.W.f81476d.setAdapter(this.X);
        this.W.f81477e.setActionCheckedChangeListener(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z10 && this.Q.K()) {
            this.W.f81477e.setActionChecked(false);
            O2();
        } else if (z10 || !this.Q.N()) {
            A2(z10);
        } else {
            this.W.f81477e.setActionChecked(true);
            P2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        this.W.f81477e.setActionChecked(true);
        A2(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        this.W.f81477e.setActionChecked(false);
        A2(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2() {
        T2(this.Q.s());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(List list) {
        if (list != null) {
            this.X.i(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Boolean bool) {
        S2(bool != null && bool.booleanValue());
        U2(this.Q.P());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        ExtensionsKt.w(this);
    }

    private void O2() {
        new x2.b(this).m(R.string.internet_backup_backup_conflict_tip).B(R.string.common_continue, new a(this)).r(R.string.common_cancel, new d()).O();
    }

    private void P2() {
        new x2.b(this).m(R.string.internet_backup_close_warning_tip).B(R.string.advanced_notify_disable, new k(this)).r(R.string.common_cancel, new l()).O();
    }

    private void Q2() {
        FixedWanPortFragment S3 = FixedWanPortFragment.S3(1, this.Q.D());
        S3.show(B0(), FixedWanPortFragment.class.getName());
        S3.U3(new j(this));
    }

    private void R2() {
        this.Q.t().j(this, new e(this));
        this.Q.H().j(this, new f(this));
        this.Q.u().j(this, new g(this));
        this.Q.B().j(this, new h(this));
        this.Q.E().j(this, new i(this));
    }

    private void S2(boolean z10) {
        TextView textView;
        int i10;
        if (z10) {
            this.W.f81477e.setEnabled(true);
            textView = this.W.f81475c;
            i10 = 8;
        } else {
            i10 = 0;
            this.W.f81477e.setEnabled(false);
            textView = this.W.f81475c;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void T2(BackupBean backupBean) {
        if (backupBean != null) {
            this.S = backupBean;
            int i10 = BackupBean.BackupType.MOBILE_5G.equals(backupBean.getType()) ? R.string.working_mode_backup_5g : R.string.working_mode_backup_lte;
            this.W.f81477e.getTitle().setText(i10);
            l2(i10);
            this.W.f81477e.setActionChecked(this.S.isEnable());
            this.W.f81476d.setVisibility(this.S.isEnable() ? 0 : 8);
            this.W.f81477e.K(this.S.isEnable());
        }
    }

    private void U2(boolean z10) {
        TextView textView;
        int i10;
        if (this.Q.O()) {
            this.W.f81475c.setText(d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new b(this)));
            this.W.f81475c.setMovementMethod(d.H().I());
            return;
        }
        if (z10) {
            textView = this.W.f81475c;
            i10 = R.string.advanced_feature_disable_hint;
        } else {
            textView = this.W.f81475c;
            i10 = R.string.advanced_feature_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (s) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(s.class);
        E2();
        R2();
        this.Q.e0();
        this.Q.I();
    }

    public void onClick(@NonNull View view) {
        Class cls;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/more/workingmode/view/BackupActivity", "onClick", new Object[]{view}))) {
            switch (a.f71972a[((BackupSettingItemBean.SettingFeature) view.getTag()).ordinal()]) {
                case 1:
                    cls = OfflineDetectionActivity.class;
                    break;
                case 2:
                    cls = BackupInternetSettingActivity.class;
                    break;
                case 3:
                    cls = BackupDataSettingActivity.class;
                    break;
                case 4:
                    cls = SmsActivity.class;
                    break;
                case 5:
                    cls = PinManagementActivity.class;
                    break;
                case 6:
                    cls = ExternalAntennasActivity.class;
                    break;
                case 7:
                    B2();
                    return;
                default:
                    return;
            }
            K1(cls);
        }
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: z2 */
    public e0 t1(@androidx.annotation.Nullable Bundle bundle) {
        e0 c10 = e0.c(getLayoutInflater());
        this.W = c10;
        return c10;
    }
}
