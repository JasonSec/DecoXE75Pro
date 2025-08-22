package com.tplink.apps.feature.smart.management.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.management.space.bean.a;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import java.util.Objects;
import pb.b;
import v8.g;

@AndroidEntryPoint
public abstract class SmartClientBaseActivity extends a<g> {
    protected IotClientBean S;
    protected SmartClientViewModel W;
    private View X;
    protected MenuItem Y = null;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    protected boolean f40166b1;

    /* renamed from: i1  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f40167i1 = o2();

    private void A2() {
        View view;
        if (this.f40166b1 || z2() || !this.S.needUpdateIoTFirmware()) {
            view = ((g) this.J).f52222k.getRoot();
        } else {
            ((g) this.J).f52222k.getRoot().setVisibility(0);
            ((g) this.J).f52222k.getRoot().setSelected(true);
            ((g) this.J).f52222k.f52172c.setTextColor(getResources().getColor(b.e.tpds_white));
            ((g) this.J).f52222k.f52172c.setText(getString(this.S.getModule().equals(EnumIotModuleType.TAPO) ? c.h.mp_iot_tapo_iot_low_version : c.h.mp_iot_kasa_iot_low_version));
            view = ((g) this.J).f52222k.f52171b;
        }
        view.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(List list) {
        E2();
    }

    private void H2() {
        ((g) this.J).f52219h.setAnimation("lottie/smart/smart_light_close_meteor.json");
        ((g) this.J).f52219h.setRepeatCount(-1);
    }

    private void I2(CharSequence charSequence) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setTitle(charSequence);
        }
    }

    private androidx.activity.result.g<Intent> o2() {
        return registerForActivityResult(new b.n(), new u(this));
    }

    private void r2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.S = (IotClientBean) extras.getSerializable("iot_device");
            this.f40166b1 = extras.getBoolean("is_camera_blocked");
        }
    }

    private void w2() {
        Intent intent = new Intent(this, SmartClientDetailActivity.class);
        Bundle bundle = new Bundle();
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
            bundle.putBoolean("is_camera_blocked", this.f40166b1);
        }
        intent.putExtras(bundle);
        this.f40167i1.b(intent);
    }

    /* access modifiers changed from: protected */
    public void D2() {
        ((g) this.J).f52219h.setVisibility(0);
        ((g) this.J).f52219h.A();
    }

    /* access modifiers changed from: protected */
    public void E2() {
        IotClientBean N;
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null && (N = this.W.N(iotClientBean.getIot_client_id(), this.S.getModule())) != null) {
            this.S = N;
            x2();
            F2();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void F2();

    /* access modifiers changed from: protected */
    public void G2(boolean z10) {
        this.Z = z10;
    }

    /* access modifiers changed from: protected */
    public void J2() {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setIcon(this.Z ? c.f.mp_svg_nav_settings_surface : c.f.mp_svg_nav_settings);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        r2();
        x2();
        H2();
        y2();
        this.W.I().j(this, new v(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: m2 */
    public g t1(@Nullable Bundle bundle) {
        g c10 = g.c(getLayoutInflater());
        View inflate = getLayoutInflater().inflate(q2(), (ViewGroup) null);
        this.X = inflate;
        c10.f52215d.addView(inflate);
        return c10;
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((g) this.J).f52219h.setVisibility(8);
        ((g) this.J).f52219h.n();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_settings, menu);
        this.Y = menu.findItem(c.g.settings);
        J2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.settings) {
            return super.onOptionsItemSelected(menuItem);
        }
        w2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.W.C();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.W.U0(this.S);
    }

    /* access modifiers changed from: protected */
    public View p2() {
        return this.X;
    }

    /* access modifiers changed from: protected */
    public abstract int q2();

    /* access modifiers changed from: protected */
    public IotClientBean s2() {
        return this.S;
    }

    /* access modifiers changed from: protected */
    public void t2() {
        Intent intent = new Intent(this, MatterPairingCodeActivity.class);
        Bundle bundle = new Bundle();
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
        }
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void u2() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", this.S);
        R1("tplink://modular.platform/feature/smartaction/schedule_list", bundle);
    }

    /* access modifiers changed from: protected */
    public void v2() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", this.S);
        R1("tplink://modular.platform/feature/smartaction/automation_list", bundle);
    }

    /* access modifiers changed from: protected */
    public void x2() {
        if (this.S != null) {
            if (((g) this.J).f52223l.getTitle() == null || !Objects.equals(this.S.getName(), ((g) this.J).f52223l.getTitle().toString())) {
                I2(this.S.getName());
            }
            ((g) this.J).f52218g.setText(a.d(getApplication(), this.S.getSpace_id(), this.W.O()));
            ((g) this.J).f52214c.setVisibility((!this.f40166b1 || !z2()) ? 8 : 0);
            A2();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void y2();

    /* access modifiers changed from: protected */
    public boolean z2() {
        IotClientBean iotClientBean = this.S;
        return iotClientBean != null && iotClientBean.isOnline();
    }
}
