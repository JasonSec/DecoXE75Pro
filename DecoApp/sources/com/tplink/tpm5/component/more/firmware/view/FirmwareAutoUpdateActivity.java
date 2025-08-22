package com.tplink.tpm5.component.more.firmware.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AutoUpdateInfoAnalysisBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.viewmodel.i;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.zyyoona7.wheel.WheelView;
import gk.a3;
import java.util.ArrayList;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class FirmwareAutoUpdateActivity extends BaseActivity {
    private final ArrayList<String> Q = new ArrayList<>();
    private final ArrayList<String> S = new ArrayList<>();
    private a3 W;
    private i X;
    private MenuItem Y;
    private int Z = 180;

    /* renamed from: b1  reason: collision with root package name */
    private int f62908b1 = 300;

    /* renamed from: i1  reason: collision with root package name */
    private c f62909i1;

    /* access modifiers changed from: private */
    public /* synthetic */ String A2() {
        return getString(this.W.f80421h.getVisibility() == 0 ? R.string.more_system_auto_upgrade_schedule_expanded_hint : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(AutoUpdateBean autoUpdateBean) {
        if (autoUpdateBean != null) {
            MenuItem menuItem = this.Y;
            if (menuItem == null || !menuItem.isEnabled()) {
                int i10 = 0;
                boolean z10 = autoUpdateBean.getEnableAutoUpdate() != null && autoUpdateBean.getEnableAutoUpdate().booleanValue();
                this.W.f80417d.getActionSwitch().setChecked(z10);
                this.W.f80419f.setVisibility(z10 ? 0 : 8);
                TextView textView = this.W.f80420g;
                if (!z10) {
                    i10 = 8;
                }
                textView.setVisibility(i10);
                if (!(autoUpdateBean.getTimeBegin() == null || autoUpdateBean.getTimeEnd() == null)) {
                    this.Z = autoUpdateBean.getTimeBegin().intValue();
                    this.f62908b1 = autoUpdateBean.getTimeEnd().intValue();
                }
                G2(true);
                v2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(Boolean bool) {
        if (bool != null) {
            ExtensionsKt.a0(this.Y, false);
            if (bool.booleanValue()) {
                finish();
            } else {
                b.D(getString(R.string.advanced_setting_failed), this.W.getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 0;
        this.W.f80419f.setVisibility(z10 ? 0 : 8);
        TextView textView = this.W.f80420g;
        if (!z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        if (z11) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f62909i1 == null) {
            this.f62909i1 = new c();
        }
        if (!this.f62909i1.b(d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareAutoUpdateActivity", "lambda$subscribe$3", new Object[]{view}))) {
            u2();
        }
    }

    private void F2() {
        ExtensionsKt.a0(this.Y, true);
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
        autoUpdateBean.setEnableAutoUpdate(Boolean.valueOf(this.W.f80417d.getActionSwitch().isChecked()));
        autoUpdateBean.setTimeBegin(Integer.valueOf(this.Z % 1440));
        autoUpdateBean.setTimeEnd(Integer.valueOf(this.f62908b1 % 1440));
        this.X.x(autoUpdateBean);
        sk.c.k().v(a.b.G0, a.C0470a.f59106d4, new AutoUpdateInfoAnalysisBean(autoUpdateBean).toString());
    }

    private void G2(boolean z10) {
        String str;
        String str2;
        if (PlatformUtils.h(this)) {
            str2 = getString(R.string.firmware_auto_update_time_select, new Object[]{jk.a.x(this.Z), jk.a.x(this.f62908b1)});
            str = getString(R.string.parent_control_time_control_to, new Object[]{jk.a.x(this.Z), jk.a.x(this.f62908b1)});
        } else {
            str2 = getString(R.string.firmware_auto_update_time_select, new Object[]{jk.a.I(this, this.Z / 60), jk.a.I(this, this.f62908b1 / 60)});
            str = getString(R.string.parent_control_time_control_to, new Object[]{jk.a.I(this, this.Z / 60), jk.a.I(this, this.f62908b1 / 60)});
        }
        this.W.f80418e.setContentText(str2);
        this.W.f80418e.getContent().setContentDescription(str);
        this.W.f80421h.setContentDescription(str);
        if (z10) {
            this.W.f80421h.setSelectedPosition(this.Q.indexOf(str2));
        }
        g.g(this.W.f80418e).r(new h(this, str)).h(new i(this));
    }

    private void H2() {
        this.X.l().j(this, new d(this));
        this.X.k().j(this, new e(this));
        this.W.f80417d.getActionSwitch().setOnUserCheckedChangeListener(new f(this));
        this.W.f80418e.setOnClickListener(new g(this));
    }

    private void u2() {
        TPWheelView tPWheelView = this.W.f80421h;
        tPWheelView.setVisibility(tPWheelView.getVisibility() == 0 ? 8 : 0);
    }

    private void v2() {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(this.X.q(this.W.f80417d.getActionSwitch().isChecked(), this.Z, this.f62908b1));
        }
    }

    private void w2() {
        l2(R.string.firmware_auto_update);
        this.X.j();
        x2();
        this.W.f80421h.setData(this.Q);
        this.W.f80421h.setFocusable(true);
        this.W.f80421h.setOnItemSelectedListener(new c(this));
        G2(true);
    }

    private void x2() {
        String str;
        ArrayList<String> arrayList;
        this.Q.clear();
        this.S.clear();
        for (int i10 = 0; i10 < 24; i10++) {
            if (PlatformUtils.h(this)) {
                int i11 = i10 * 60;
                int i12 = (i10 + 2) * 60;
                this.Q.add(getString(R.string.firmware_auto_update_time_select, new Object[]{jk.a.x(i11), jk.a.x(i12)}));
                arrayList = this.S;
                str = getString(R.string.parent_control_time_control_to, new Object[]{jk.a.x(i11), jk.a.x(i12)});
            } else {
                int i13 = i10 + 2;
                this.Q.add(getString(R.string.firmware_auto_update_time_select, new Object[]{jk.a.I(this, i10), jk.a.I(this, i13)}));
                arrayList = this.S;
                str = getString(R.string.parent_control_time_control_to, new Object[]{jk.a.I(this, i10), jk.a.I(this, i13)});
            }
            arrayList.add(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.W.f80421h.setContentDescription(this.S.get(i10));
        this.Z = i10 * 60;
        this.f62908b1 = (i10 + 2) * 60;
        G2(false);
        v2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z2(String str) {
        return g.s(this.W.f80418e.getTitle().getText().toString(), str, getString(this.W.f80421h.getVisibility() == 0 ? R.string.client_list_title_expanded_value : R.string.client_list_title_collapse_value));
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.X.q(this.W.f80417d.getActionSwitch().isChecked(), this.Z, this.f62908b1);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(i.class);
        w2();
        H2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.Y = menu.findItem(R.id.common_save);
        v2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            F2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        a3 c10 = a3.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}
