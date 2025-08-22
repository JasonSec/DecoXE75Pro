package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationMainFragment;
import com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationSettingFragment;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutMainFragment;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.Nullable;
import x2.b;

@AndroidEntryPoint
public class SmartActionActivity extends a<p9.a> {
    private SmartAutomationViewModel S;
    private SmartShortcutViewModel W;

    class a extends FragmentStateAdapter {
        a(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? new SmartShortcutMainFragment() : new SmartAutomationMainFragment();
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void l2() {
        if (this.S.J()) {
            r2(String.format(getString(c.f.mp_iot_smart_automation_and_schedule_max_tip), new Object[]{25}));
            return;
        }
        W1("CategoryButtonClicks", "ActionAutomation", "LabelAutomationAddAutomation");
        SmartAutomationSettingFragment.y4("automation_mode_create", (AutomationTaskBean) null).show(B0(), SmartAutomationSettingFragment.class.getName());
    }

    private void m2() {
        if (this.W.M()) {
            r2(getString(c.f.mp_iot_m6_shortcut_create_normal_max, new Object[]{Integer.valueOf(this.W.w())}));
            return;
        }
        W1("CategoryButtonClicks", "ActionOneClick", "OneClickAddShortcut");
        SmartShortcutSettingFragment.h4(SmartShortcutSettingFragment.G5, (ShortcutSceneBean) null).show(B0(), SmartShortcutSettingFragment.class.getName());
    }

    private void o2() {
        ((p9.a) this.J).f51334c.setAdapter(new a(this));
    }

    private void p2() {
        o2();
        T t10 = this.J;
        new d(((p9.a) t10).f51333b, ((p9.a) t10).f51334c, new f()).a();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void q2(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? c.f.mp_iot_m6_dashboard_tab_shortcut : c.f.mp_iot_m6_dashboard_tab_automation);
    }

    private void r2(String str) {
        new b(this).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        p2();
        this.W = (SmartShortcutViewModel) new w0(this).a(SmartShortcutViewModel.class);
        this.S = (SmartAutomationViewModel) new w0(this).a(SmartAutomationViewModel.class);
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: n2 */
    public p9.a t1(@androidx.annotation.Nullable Bundle bundle) {
        return p9.a.c(getLayoutInflater());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.S.O()) {
            onPageReadOnly(((p9.a) this.J).getRoot());
            return true;
        }
        if (((p9.a) this.J).f51333b.getSelectedTabPosition() == 0) {
            m2();
        } else if (((p9.a) this.J).f51333b.getSelectedTabPosition() == 1) {
            l2();
        }
        return true;
    }
}
