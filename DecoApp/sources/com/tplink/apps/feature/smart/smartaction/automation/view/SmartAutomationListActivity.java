package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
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
import com.tplink.apps.feature.smart.smartaction.schedule.viewmodel.SmartClientScheduleViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import n9.g;
import p9.b;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartAutomationListActivity extends b<b> {
    /* access modifiers changed from: private */
    public SmartClientScheduleViewModel S;
    private final List<AutomationTaskBean> W = new ArrayList();
    private IotClientBean X;
    private g Y;
    private c Z;

    class a implements g.a {
        a() {
        }

        public void a(AutomationTaskBean automationTaskBean) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            SmartAutomationListActivity.this.S.l0(automationTaskBean);
        }

        public void b(AutomationTaskBean automationTaskBean) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            SmartAutomationListActivity.this.S.l0(automationTaskBean);
        }

        public void c(AutomationTaskBean automationTaskBean) {
            SmartAutomationListActivity.this.D2(automationTaskBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(AutomationTaskBean automationTaskBean, DialogInterface dialogInterface, int i10) {
        this.S.o0(automationTaskBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(AutomationTaskBean automationTaskBean, AdapterView adapterView, View view, int i10, long j10) {
        if (this.S.Q()) {
            onPageReadOnly(((b) this.J).getRoot());
        } else if (i10 == 0) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            this.S.l0(automationTaskBean);
        } else {
            D2(automationTaskBean);
        }
    }

    private void C2(int i10) {
        View findViewById = findViewById(c.g.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    /* access modifiers changed from: private */
    public void D2(AutomationTaskBean automationTaskBean) {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.f.mp_iot_delete_automation_tips).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new o(this, automationTaskBean)).O();
    }

    private void E2(View view, AutomationTaskBean automationTaskBean) {
        int i10 = automationTaskBean.is_enable() ? c.k.advanced_notify_disable : c.k.advanced_notify_enable;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(i10, 0));
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new l(this, automationTaskBean)).l(d0.f9815c).s();
    }

    private void F2(String str) {
        new x2.b(this).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void G2(List<AutomationTaskBean> list) {
        if (list != null && this.X != null) {
            this.W.clear();
            this.W.addAll(this.S.C(this.X, list));
            int i10 = 8;
            ((p9.b) this.J).f51350d.setVisibility(this.W.isEmpty() ? 8 : 0);
            TPBlankView tPBlankView = ((p9.b) this.J).f51348b;
            if (this.W.isEmpty()) {
                i10 = 0;
            }
            tPBlankView.setVisibility(i10);
            this.Y.notifyDataSetChanged();
        }
    }

    private void s2() {
        if (this.S.Q()) {
            onPageReadOnly(((p9.b) this.J).getRoot());
        } else if (this.S.P()) {
            F2(String.format(getString(c.f.mp_iot_smart_automation_and_schedule_max_tip), new Object[]{Integer.valueOf(this.S.G())}));
        } else {
            SmartAutomationSettingFragment.y4("automation_mode_create", (AutomationTaskBean) null).show(B0(), SmartAutomationSettingFragment.class.getName());
        }
    }

    private void u2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.X = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private void v2(AutomationTaskBean automationTaskBean) {
        SmartAutomationSettingFragment.y4("automation_mode_edit", automationTaskBean).show(B0(), SmartAutomationSettingFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void w2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (bool.booleanValue()) {
            this.S.I();
            com.tplink.design.dialog.b.d();
        } else {
            com.tplink.design.dialog.b.d();
            TPSnackBar.u(getString(c.k.common_save_failed), ((p9.b) this.J).getRoot());
        }
    }

    private void x2() {
        C2(c.f.mp_iot_m6_automation_function_title);
        g gVar = new g(this, this.W);
        this.Y = gVar;
        gVar.setHasStableIds(true);
        ((p9.b) this.J).f51349c.setAdapter(this.Y);
        this.Y.u(new m(this));
        this.Y.v(new n(this));
        this.Y.k(new a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationListActivity", "lambda$initView$0", new Object[]{view}))) {
            v2((AutomationTaskBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z2(View view) {
        AutomationTaskBean automationTaskBean = (AutomationTaskBean) view.getTag();
        if (automationTaskBean == null) {
            return true;
        }
        E2(view, automationTaskBean);
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientScheduleViewModel) new w0(this).a(SmartClientScheduleViewModel.class);
        u2();
        x2();
        this.S.H().j(this, new j(this));
        this.S.L().j(this, new k(this));
        this.S.K().j(this, new k(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        s2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: t2 */
    public p9.b t1(@Nullable Bundle bundle) {
        return p9.b.c(getLayoutInflater());
    }
}
