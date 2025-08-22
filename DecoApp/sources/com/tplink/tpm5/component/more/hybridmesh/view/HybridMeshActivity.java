package com.tplink.tpm5.component.more.hybridmesh.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.fixedwanport.view.AutoWanPortActivity;
import com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.viewmodel.z;
import com.tplink.tpm5.util.spannable.d;
import gk.e3;
import java.util.ArrayList;
import java.util.List;
import nk.b;

public class HybridMeshActivity extends BaseActivity<e3> implements View.OnClickListener {
    private com.tplink.tpm5.component.more.hybridmesh.adapter.a Q;
    private c S;
    private z W;
    private e3 X;
    private String Y = null;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f63118b1 = false;

    /* renamed from: i1  reason: collision with root package name */
    private sb.c f63119i1;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63120a;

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
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature[] r0 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63120a = r0
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.OFFLINE_DETECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.BACKUP_DECO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.INTERNET     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.DATA_SETTING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.SMS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.PIN_MANAGEMENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f63120a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean$SettingFeature r1 = com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshActivity.a.<clinit>():void");
        }
    }

    private void A2(boolean z10) {
        int i10 = 0;
        if (z10) {
            this.X.f81523c.setVisibility(8);
            this.X.f81524d.setVisibility(8);
            this.X.f81525e.setVisibility(8);
            this.X.f81527g.setVisibility(0);
            return;
        }
        this.X.f81523c.setVisibility(0);
        this.X.f81524d.setVisibility((!this.W.w() || this.Z) ? 0 : 8);
        Group group = this.X.f81525e;
        if (!this.W.w() || this.Z) {
            i10 = 8;
        }
        group.setVisibility(i10);
        this.X.f81527g.setVisibility(8);
    }

    private void B2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            if (this.W.v()) {
                this.X.f81526f.setActionChecked(false);
                R2();
                return;
            }
            this.W.G(true);
            this.X.f81526f.getActionSwitch().setStateLoading(true);
            this.X.f81526f.getActionSwitch().setClickable(false);
            if (this.W.w() && !this.f63118b1 && !this.Z) {
                T2();
            }
        } else if (this.W.y()) {
            this.X.f81526f.setActionChecked(true);
            S2();
        } else {
            this.W.G(false);
            this.X.f81526f.getActionSwitch().setStateLoading(true);
            this.X.f81526f.getActionSwitch().setClickable(false);
        }
    }

    private SpannableString C2() {
        return d.H().p(this, R.string.internet_backup_fixed_wan_port_note, getString(R.string.internet_backup_fixed_wan_port), true, b.h(this), b.k(this), new f(this));
    }

    private void D2(String str) {
        SetBackupDecoFragment.E3(str).show(B0(), SetBackupDecoFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void E2(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            this.X.f81526f.getActionSwitch().setStateLoading(false);
            this.X.f81526f.getActionSwitch().setClickable(false);
        } else if (num.intValue() == -6202) {
            this.X.f81526f.setActionChecked(false);
            this.X.f81526f.getActionSwitch().setStateLoading(false);
            this.X.f81526f.getActionSwitch().setClickable(false);
            D2((String) null);
        } else {
            this.X.f81526f.getActionSwitch().setStateLoading(false);
            this.X.f81526f.getActionSwitch().setClickable(false);
            b.D(getString(R.string.common_save_failed), this.X.getRoot());
        }
    }

    private void F2() {
        l2(R.string.internet_backup_hybrid_backup_title);
        if (this.W.x()) {
            this.X.f81531k.getRoot().setVisibility(0);
        }
        this.X.f81526f.getTitle().setText(R.string.internet_backup_hybrid_backup_title);
        this.X.f81526f.setActionCheckedChangeListener(new e(this));
        com.tplink.tpm5.component.more.hybridmesh.adapter.a aVar = new com.tplink.tpm5.component.more.hybridmesh.adapter.a(new ArrayList());
        this.Q = aVar;
        aVar.l(this);
        this.X.f81527g.setAdapter(this.Q);
        this.X.f81533m.setText(C2());
        this.X.f81533m.setMovementMethod(d.H().I());
        this.W.o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        startActivity(new Intent(this, AutoWanPortActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.W.x()) {
            onPageReadOnly(((e3) this.J).getRoot());
            this.X.f81526f.setActionChecked(!z10);
            return;
        }
        B2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DialogInterface dialogInterface, int i10) {
        this.X.f81526f.setActionChecked(true);
        this.W.G(true);
        this.X.f81526f.getActionSwitch().setStateLoading(true);
        this.X.f81526f.getActionSwitch().setClickable(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        this.X.f81526f.setActionChecked(false);
        this.W.G(false);
        this.X.f81526f.getActionSwitch().setStateLoading(true);
        this.X.f81526f.getActionSwitch().setClickable(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent(this, AutoWanPortActivity.class));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(HybridMeshInfoBean hybridMeshInfoBean) {
        c cVar;
        if (hybridMeshInfoBean != null) {
            this.f63118b1 = hybridMeshInfoBean.hasSetHybridMesh();
            this.X.f81526f.setActionChecked(hybridMeshInfoBean.isEnable());
            A2(hybridMeshInfoBean.isEnable());
            this.Y = hybridMeshInfoBean.getDeviceId();
            if (hybridMeshInfoBean.isEnable() && (cVar = this.S) != null) {
                cVar.dismiss();
            }
            if (!hybridMeshInfoBean.isEnable()) {
                TPConstraintCardView tPConstraintCardView = this.X.f81528h;
                tPConstraintCardView.setShapeAppearanceModel(this.Q.h(tPConstraintCardView.getResources()));
                this.X.f81526f.K(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(List list) {
        if (list != null) {
            this.Q.m(list);
        }
        if (!this.X.f81526f.I()) {
            return;
        }
        if (list == null || list.isEmpty()) {
            this.X.f81529i.setVisibility(0);
            this.X.f81527g.setVisibility(8);
            return;
        }
        if (list.size() != 1 || !((HybridMeshSettingItemBean) list.get(0)).g().equals(HybridMeshSettingItemBean.SettingFeature.BACKUP_DECO)) {
            this.X.f81529i.setVisibility(8);
        } else {
            this.X.f81529i.setVisibility(0);
        }
        this.X.f81527g.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(FixedWanPortBean fixedWanPortBean) {
        boolean z10 = true;
        this.Z = fixedWanPortBean != null && WanPortType.FIXED.equals(fixedWanPortBean.getWanPortType());
        if (this.X.f81527g.getVisibility() != 0) {
            z10 = false;
        }
        A2(z10);
    }

    private void R2() {
        new x2.b(this).m(R.string.internet_backup_backup_conflict_tip).B(R.string.common_continue, new a(this)).r(R.string.common_cancel, new d()).O();
    }

    private void S2() {
        new x2.b(this).m(R.string.internet_backup_close_warning_tip).B(R.string.advanced_notify_disable, new g(this)).r(R.string.common_cancel, new h()).O();
    }

    private void T2() {
        new x2.b(this).d(false).J(R.string.internet_backup_fixed_wan_port_title).n(getString(R.string.internet_backup_fixed_wan_port_note, new Object[]{getString(R.string.internet_backup_fixed_wan_port)})).B(R.string.client_list_failed_button_go_set, new i(this)).r(R.string.common_cancel, new j()).O();
    }

    private void U2() {
        if (this.S == null) {
            this.S = new x2.b(this).m(R.string.hybrid_mesh_re_disconnect_tips).B(R.string.common_ok, (DialogInterface.OnClickListener) null).a();
        }
        this.S.show();
    }

    private void V2() {
        this.W.t().j(this, new k(this));
        this.W.r().j(this, new l(this));
        this.W.s().j(this, new b(this));
        if (this.W.w()) {
            this.W.p().j(this, new c(this));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (z) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(z.class);
        F2();
        V2();
        this.W.F();
    }

    public void onClick(View view) {
        Class cls;
        if (this.f63119i1 == null) {
            this.f63119i1 = new sb.c();
        }
        if (!this.f63119i1.b(sb.d.b("com/tplink/tpm5/component/more/hybridmesh/view/HybridMeshActivity", "onClick", new Object[]{view}))) {
            if (this.W.x()) {
                onPageReadOnly(this.X.getRoot());
                return;
            }
            switch (a.f63120a[((HybridMeshSettingItemBean.SettingFeature) view.getTag()).ordinal()]) {
                case 1:
                    cls = HybridMeshOfflineDetectionActivity.class;
                    break;
                case 2:
                    D2(this.Y);
                    return;
                case 3:
                    cls = HybridMeshInternetSettingActivity.class;
                    break;
                case 4:
                    cls = HybridMeshDataSettingActivity.class;
                    break;
                case 5:
                    cls = HybridMeshSmsActivity.class;
                    break;
                case 6:
                    cls = HybridMeshPinManagementActivity.class;
                    break;
                case 7:
                    cls = HybridMeshExternalAntennasActivity.class;
                    break;
                default:
                    return;
            }
            K1(cls);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: z2 */
    public e3 t1(@Nullable Bundle bundle) {
        e3 c10 = e3.c(getLayoutInflater());
        this.X = c10;
        return c10;
    }
}
