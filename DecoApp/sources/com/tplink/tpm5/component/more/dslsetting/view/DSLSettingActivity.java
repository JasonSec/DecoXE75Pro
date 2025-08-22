package com.tplink.tpm5.component.more.dslsetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.extentions.b;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import com.tplink.tpm5.component.more.dslsetting.viewmodel.c;
import com.tplink.tpm5.component.more.dslstatus.view.DslStatusActivity;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.r2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sb.d;

public class DSLSettingActivity extends BaseActivity implements b {
    private MenuItem Q;
    private c S;
    private DSLSettingBean W;
    private r2 X;
    private DSLSettingBean Y;
    private sb.c Z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f62625a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f62625a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f62625a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.dslsetting.view.DSLSettingActivity.a.<clinit>():void");
        }
    }

    private void A2() {
        startActivity(new Intent(this, DslStatusActivity.class));
    }

    private void B2() {
        l2(R.string.advanced_dsl_setting_title);
        this.X.f84907b.setOnClickListener(new g(this));
        this.X.f84908c.setOnClickListener(new h(this));
        this.X.f84910e.setActionCheckedChangeListener(new i(this));
        this.X.f84915j.setActionCheckedChangeListener(new j(this));
        this.X.f84914i.setActionCheckedChangeListener(new k(this));
        this.X.f84912g.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/dslsetting/view/DSLSettingActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.j()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                M2(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/dslsetting/view/DSLSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.j()) {
                onPageReadOnly(this.X.getRoot());
            } else {
                M2(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.S.j()) {
            j(compoundButton, z10, z11);
            return;
        }
        this.X.f84910e.getActionSwitch().setLoadingEnable(false);
        this.X.f84910e.getActionSwitch().setClickable(false);
        onPageReadOnly(this.X.getRoot());
        this.X.f84910e.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.S.j()) {
            j(compoundButton, z10, z11);
            return;
        }
        this.X.f84915j.getActionSwitch().setLoadingEnable(false);
        this.X.f84915j.getActionSwitch().setClickable(false);
        onPageReadOnly(this.X.getRoot());
        this.X.f84915j.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.S.j()) {
            j(compoundButton, z10, z11);
            return;
        }
        this.X.f84914i.getActionSwitch().setLoadingEnable(false);
        onPageReadOnly(this.X.getRoot());
        this.X.f84914i.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/dslsetting/view/DSLSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(boolean z10, Map map, String str) {
        if (!z10) {
            this.X.f84907b.setContentText(str);
        } else if (str != null && !str.equals(this.X.f84908c.getContent().getText().toString())) {
            this.X.f84908c.setContentText(str);
            if (!(map == null || map.get(str) == null)) {
                this.X.f84907b.setContentText((String) ((List) map.get(str)).get(0));
            }
        }
        y2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(Boolean bool) {
        P2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(Void voidR) {
        nk.b.D(getString(R.string.common_save_failed), this.X.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        ExtensionsKt.w(this);
    }

    private void M2(boolean z10) {
        if (this.W != null) {
            String string = getString(R.string.advanced_dsl_setting_annex_type);
            String charSequence = this.X.f84907b.getContent().getText().toString();
            Map<String, List<String>> modulationAnnexMap = this.W.getModulationAnnexMap();
            ArrayList arrayList = null;
            if (z10) {
                string = getString(R.string.advanced_dsl_setting_dsl_modulation);
                charSequence = this.X.f84908c.getContent().getText().toString();
                if (modulationAnnexMap != null) {
                    ArrayList arrayList2 = new ArrayList(modulationAnnexMap.keySet());
                    Collections.sort(arrayList2);
                    arrayList = new ArrayList(arrayList2);
                }
            } else if (modulationAnnexMap != null) {
                arrayList = (ArrayList) modulationAnnexMap.get(this.X.f84908c.getContent().getText().toString());
            }
            DSLSettingDialogFragment z32 = DSLSettingDialogFragment.z3(string, charSequence, arrayList);
            z32.show(B0(), DSLSettingDialogFragment.class.getName());
            z32.A3(new a(this, z10, modulationAnnexMap));
        }
    }

    private void N2() {
        this.S.g().j(this, new d(this));
        this.S.h().j(this, new e(this));
        this.S.i().j(this, new f(this));
    }

    private void O2(boolean z10, boolean z11) {
        this.X.f84908c.setEnabled(!z11);
        this.X.f84907b.setEnabled(!z11);
        this.X.f84910e.setEnabled(!z11);
        this.X.f84915j.setEnabled(!z11);
        if (z10) {
            ExtensionsKt.a0(this.Q, z11);
            return;
        }
        int i10 = 4;
        this.X.f84908c.getItemViewHelper().v(z11 ? 4 : 0);
        TPListItemViewHelper itemViewHelper = this.X.f84907b.getItemViewHelper();
        if (!z11) {
            i10 = 0;
        }
        itemViewHelper.v(i10);
        this.X.f84910e.getActionSwitch().setStateLoading(z11);
        this.X.f84910e.getActionSwitch().setClickable(false);
        this.X.f84915j.getActionSwitch().setStateLoading(z11);
        this.X.f84915j.getActionSwitch().setClickable(false);
        this.X.f84914i.getActionSwitch().setStateLoading(z11);
        this.X.f84914i.getActionSwitch().setClickable(false);
    }

    private void P2(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.S.j()) {
            this.X.f84913h.getRoot().setVisibility(0);
            this.X.f84911f.setVisibility(8);
            return;
        }
        this.X.f84913h.getRoot().setVisibility(8);
        if (this.S.l()) {
            this.X.f84911f.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.r(this), nk.b.u(this), new c(this)));
            this.X.f84911f.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.S.n()) {
                textView = this.X.f84911f;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.X.f84911f;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
        this.X.f84908c.getEndIcon().setVisibility(z10 ? 0 : 8);
        this.X.f84907b.getEndIcon().setVisibility(z10 ? 0 : 8);
        TextView textView2 = this.X.f84911f;
        if (z10) {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.X.f84908c.setEnabled(z10);
        this.X.f84907b.setEnabled(z10);
        this.X.f84910e.setEnabled(z10);
        this.X.f84915j.setEnabled(z10);
        this.X.f84914i.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void Q2(k<DSLSettingBean> kVar) {
        if (kVar != null) {
            this.X.f84912g.setVisibility(this.S.k() ? 0 : 8);
            boolean z10 = true;
            this.X.f84908c.F(true);
            this.X.f84907b.F(true);
            this.X.f84910e.F(true);
            this.X.f84910e.getActionSwitch().setClickable(false);
            this.X.f84915j.F(true);
            this.X.f84915j.getActionSwitch().setClickable(false);
            this.X.f84914i.F(true);
            this.X.f84914i.getActionSwitch().setClickable(false);
            int i10 = a.f62625a[kVar.e().ordinal()];
            if (i10 != 1) {
                boolean i11 = kVar.i();
                if (i10 != 2) {
                    O2(i11, false);
                    return;
                }
                O2(i11, true);
                MenuItem menuItem = this.Q;
                if (menuItem != null) {
                    menuItem.setEnabled(false);
                    return;
                }
                return;
            }
            DSLSettingBean c10 = kVar.c();
            this.W = c10;
            DSLSettingBean dSLSettingBean = this.Y;
            if (dSLSettingBean != null) {
                MenuItem menuItem2 = this.Q;
                if (menuItem2 != null) {
                    menuItem2.setEnabled(true);
                }
                c10 = dSLSettingBean;
            }
            if (c10.getModulation() != null) {
                this.X.f84908c.setContentText(c10.getModulation());
            }
            if (c10.getAnnex() != null) {
                this.X.f84907b.setContentText(c10.getAnnex());
            }
            if (c10.getBitSwap() != null) {
                this.X.f84910e.setActionChecked(c10.getBitSwap().booleanValue());
            }
            if (c10.getSra() != null) {
                this.X.f84915j.setActionChecked(c10.getSra().booleanValue());
                TPSingleLineItemView tPSingleLineItemView = this.X.f84915j;
                if (c10.getRocSos() == null && !this.S.k()) {
                    z10 = false;
                }
                tPSingleLineItemView.K(z10);
            }
            if (c10.getRocSos() != null) {
                this.X.f84914i.setVisibility(0);
                this.X.f84914i.setActionChecked(c10.getRocSos().booleanValue());
                this.X.f84914i.K(this.S.k());
            } else {
                this.X.f84914i.setVisibility(8);
            }
            O2(kVar.i(), false);
            if (kVar.i()) {
                finish();
            }
        }
    }

    private void y2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private void z2() {
        this.Y = (DSLSettingBean) com.tplink.libtpnetwork.resource.lifecycle.d.c(getIntent(), DSLSettingBean.class);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (this.W == null || TextUtils.isEmpty(this.X.f84908c.getContent().getText().toString()) || TextUtils.isEmpty(this.X.f84907b.getContent().getText().toString())) {
            return false;
        }
        return (this.W.getModulation().contentEquals(this.X.f84908c.getContent().getText().toString()) && this.W.getAnnex().contentEquals(this.X.f84907b.getContent().getText().toString()) && this.W.getBitSwap().booleanValue() == this.X.f84910e.I() && this.W.getSra().booleanValue() == this.X.f84915j.I() && (this.W.getRocSos() == null || this.W.getRocSos().booleanValue() == this.X.f84914i.I())) ? false : true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        N2();
        B2();
        this.S.f();
    }

    public void j(@NonNull CompoundButton compoundButton, boolean z10, boolean z11) {
        if (this.W != null && z11) {
            this.X.f84908c.F(false);
            this.X.f84907b.F(false);
            this.X.f84910e.F(false);
            this.X.f84910e.getActionSwitch().setClickable(false);
            this.X.f84915j.F(false);
            this.X.f84915j.getActionSwitch().setClickable(false);
            this.X.f84914i.F(false);
            this.X.f84914i.getActionSwitch().setClickable(false);
            this.X.f84912g.F(false);
            y2();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setVisible(this.S.m() || this.S.j());
        this.Q.setEnabled(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.S.j()) {
            onPageReadOnly(this.X.getRoot());
            return true;
        }
        DSLSettingBean dSLSettingBean = new DSLSettingBean();
        dSLSettingBean.setModulation(this.X.f84908c.getContent().getText().toString());
        dSLSettingBean.setAnnex(this.X.f84907b.getContent().getText().toString());
        dSLSettingBean.setBitSwap(Boolean.valueOf(this.X.f84910e.I()));
        dSLSettingBean.setSra(Boolean.valueOf(this.X.f84915j.I()));
        dSLSettingBean.setRocSos(this.X.f84914i.getVisibility() == 0 ? Boolean.valueOf(this.X.f84914i.I()) : null);
        this.S.q(dSLSettingBean);
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        r2 c10 = r2.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        z2();
    }
}
