package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.d0;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.schedule.adapter.e;
import com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p9.e;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
public class SmartScheduleListActivity extends c<e> {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f42617b1 = "schedule_list";
    /* access modifiers changed from: private */
    public SmartClientScheduleViewModel S;
    private IotClientBean W;
    private com.tplink.apps.feature.smart.smartaction.schedule.adapter.e X;
    private final List<AutomationTaskBean> Y = new ArrayList();
    private c Z;

    class a implements e.b {
        a() {
        }

        public void a(AutomationTaskBean automationTaskBean) {
            SmartScheduleListActivity.this.S.n0(automationTaskBean);
        }

        public void b(AutomationTaskBean automationTaskBean) {
            SmartScheduleListActivity.this.S.o0(automationTaskBean);
        }

        public void c(AutomationTaskBean automationTaskBean) {
            SmartScheduleListActivity.this.S.n0(automationTaskBean);
        }
    }

    private void A2(int i10) {
        View findViewById = findViewById(c.g.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private void B2(View view, AutomationTaskBean automationTaskBean) {
        int i10 = automationTaskBean.is_enable() ? c.k.advanced_notify_disable : c.k.advanced_notify_enable;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(i10, 0));
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new t0(this, automationTaskBean)).l(d0.f9815c).s();
    }

    private void C2(String str) {
        new b(this).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void D2(List<AutomationTaskBean> list) {
        int i10;
        if (this.W != null) {
            this.Y.clear();
            Iterator<AutomationTaskBean> it2 = list.iterator();
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                AutomationTaskBean next = it2.next();
                if (Objects.equals(next.getAction_list().get(0).getIot_client_list().get(0).getIot_client_id(), this.W.getIot_client_id())) {
                    this.Y.add(next);
                }
            }
            ((p9.e) this.J).f51399d.setVisibility(this.Y.isEmpty() ? 8 : 0);
            TPBlankView tPBlankView = ((p9.e) this.J).f51397b;
            if (!this.Y.isEmpty()) {
                i10 = 8;
            }
            tPBlankView.setVisibility(i10);
            this.X.F(this.Y);
        }
    }

    private void q2() {
        String str;
        if (this.S.Q()) {
            onPageReadOnly(((p9.e) this.J).getRoot());
        } else if (this.S.R()) {
            if (this.S.M() <= 0) {
                str = String.format(getString(c.f.mp_iot_smart_automation_and_schedule_max_tip), new Object[]{Integer.valueOf(this.S.G())});
            } else {
                str = String.format(getString(c.f.mp_iot_add_iot_schedules_max_size_warning), new Object[]{Integer.valueOf(this.S.M())});
            }
            C2(str);
        } else {
            t2();
        }
    }

    private void s2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private void t2() {
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            SmartScheduleAddFragment.C4(iotClientBean).show(B0(), SmartScheduleAddFragment.class.getName());
        }
    }

    private void u2(AutomationTaskBean automationTaskBean) {
        Intent intent = new Intent(this, SmartScheduleEditActivity.class);
        Bundle bundle = new Bundle();
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
        }
        bundle.putSerializable("AutomationTaskBean", automationTaskBean);
        bundle.putSerializable(f42617b1, (Serializable) this.S.N());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void v2(Boolean bool) {
        if (Boolean.FALSE.equals(bool)) {
            TPSnackBar.u(getString(c.k.common_save_failed), ((p9.e) this.J).getRoot());
        }
    }

    private void w2() {
        A2(c.f.mp_iot_smart_device_schedule);
        com.tplink.apps.feature.smart.smartaction.schedule.adapter.e eVar = new com.tplink.apps.feature.smart.smartaction.schedule.adapter.e(this);
        this.X = eVar;
        eVar.setHasStableIds(true);
        ((p9.e) this.J).f51398c.setAdapter(this.X);
        ((p9.e) this.J).f51399d.setVisibility(8);
        ((p9.e) this.J).f51397b.setVisibility(0);
        this.X.D(new u0(this));
        this.X.E(new v0(this));
        this.X.i(new a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        AutomationTaskBean automationTaskBean;
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/apps/feature/smart/smartaction/schedule/view/SmartScheduleListActivity", "lambda$initView$0", new Object[]{view})) && (automationTaskBean = (AutomationTaskBean) view.getTag()) != null) {
            u2(automationTaskBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean y2(View view) {
        AutomationTaskBean automationTaskBean = (AutomationTaskBean) view.getTag();
        if (automationTaskBean == null) {
            return true;
        }
        B2(view, automationTaskBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(AutomationTaskBean automationTaskBean, AdapterView adapterView, View view, int i10, long j10) {
        if (this.S.Q()) {
            onPageReadOnly(((p9.e) this.J).getRoot());
            return;
        }
        SmartClientScheduleViewModel smartClientScheduleViewModel = this.S;
        if (i10 == 0) {
            smartClientScheduleViewModel.n0(automationTaskBean);
        } else {
            smartClientScheduleViewModel.o0(automationTaskBean);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientScheduleViewModel) new w0(this).a(SmartClientScheduleViewModel.class);
        s2();
        w2();
        this.S.I();
        this.S.O().j(this, new w0(this));
        this.S.L().j(this, new x0(this));
        this.S.K().j(this, new x0(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        q2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public p9.e t1(@Nullable Bundle bundle) {
        return p9.e.c(getLayoutInflater());
    }
}
