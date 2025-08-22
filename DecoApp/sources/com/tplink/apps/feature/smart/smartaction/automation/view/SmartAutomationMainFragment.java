package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n9.g;
import p9.g;
import pb.b;
import sb.c;
import sb.d;
import z3.f;

@AndroidEntryPoint
public class SmartAutomationMainFragment extends c<g> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f42370s = "TAG_SMART_DETAIL_EDIT";

    /* renamed from: o  reason: collision with root package name */
    private final List<AutomationTaskBean> f42371o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    private n9.g f42372p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public SmartAutomationViewModel f42373q;

    /* renamed from: r  reason: collision with root package name */
    private c f42374r;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            DialogFragment dialogFragment;
            List<Fragment> I0 = SmartAutomationMainFragment.this.getChildFragmentManager().I0();
            if (!I0.isEmpty() && I0.get(0) != null && (dialogFragment = (DialogFragment) I0.get(0)) != null && Objects.equals(dialogFragment.getTag(), SmartAutomationMainFragment.f42370s)) {
                dialogFragment.dismissAllowingStateLoss();
                SmartAutomationMainFragment smartAutomationMainFragment = SmartAutomationMainFragment.this;
                smartAutomationMainFragment.N1(smartAutomationMainFragment.f42373q.D());
                ((g) SmartAutomationMainFragment.this.f28066b).getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    class b implements g.a {
        b() {
        }

        public void a(AutomationTaskBean automationTaskBean) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            SmartAutomationMainFragment.this.f42373q.b0(automationTaskBean);
        }

        public void b(AutomationTaskBean automationTaskBean) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            SmartAutomationMainFragment.this.f42373q.b0(automationTaskBean);
        }

        public void c(AutomationTaskBean automationTaskBean) {
            SmartAutomationMainFragment.this.d2(automationTaskBean);
        }
    }

    private void J1() {
        if (this.f42373q.O()) {
            e1(((p9.g) this.f28066b).getRoot());
        } else if (this.f42373q.J()) {
            g2(String.format(getString(c.f.mp_iot_smart_automation_and_schedule_max_tip), new Object[]{25}));
        } else {
            Y0("CategoryButtonClicks", "ActionAutomation", "LabelAutomationAddAutomation");
            SmartAutomationSettingFragment.y4("automation_mode_create", (AutomationTaskBean) null).show(getChildFragmentManager(), SmartAutomationSettingFragment.class.getName());
        }
    }

    private void L1() {
        this.f42373q.y();
    }

    private void M1() {
        Y0("CategoryButtonClicks", "ActionAutomation", "LabelAutomationHistory");
        O0(SmartAutomationHistoryActivity.class);
    }

    /* access modifiers changed from: private */
    public void N1(AutomationTaskBean automationTaskBean) {
        SmartAutomationSettingFragment.y4("automation_mode_edit", automationTaskBean).show(getChildFragmentManager(), f42370s);
    }

    private void O1() {
        n9.g gVar = new n9.g(getContext(), this.f42371o);
        this.f42372p = gVar;
        gVar.setHasStableIds(true);
        ((p9.g) this.f28066b).f51424g.setAdapter(this.f42372p);
        this.f42372p.u(new y(this));
        this.f42372p.v(new z(this));
        this.f42372p.k(new b());
        h2();
        ((p9.g) this.f28066b).f51421d.setOnClickListener(new a0(this));
        ((p9.g) this.f28066b).f51423f.P(new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        AutomationTaskBean automationTaskBean;
        if (this.f42374r == null) {
            this.f42374r = new sb.c();
        }
        if (!this.f42374r.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationMainFragment", "lambda$initView$0", new Object[]{view})) && (automationTaskBean = (AutomationTaskBean) view.getTag()) != null) {
            Y0("CategoryButtonClicks", "ActionAutomation", "LabelAutomationAddAutomation");
            N1(automationTaskBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Q1(View view) {
        AutomationTaskBean automationTaskBean = (AutomationTaskBean) view.getTag();
        if (automationTaskBean == null) {
            return true;
        }
        f2(view, automationTaskBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f42374r == null) {
            this.f42374r = new sb.c();
        }
        if (!this.f42374r.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationMainFragment", "lambda$initView$2", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(f fVar) {
        L1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(AutomationListBean automationListBean) {
        if (((p9.g) this.f28066b).f51423f.g0()) {
            ((p9.g) this.f28066b).f51423f.w();
        }
        if (automationListBean != null) {
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(AutomationTaskBean automationTaskBean, DialogInterface dialogInterface, int i10) {
        this.f42373q.e0(Collections.singletonList(automationTaskBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f42374r == null) {
            this.f42374r = new sb.c();
        }
        if (!this.f42374r.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationMainFragment", "lambda$showEmptyView$10", new Object[]{view}))) {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f42374r == null) {
            this.f42374r = new sb.c();
        }
        if (!this.f42374r.b(d.b("com/tplink/apps/feature/smart/smartaction/automation/view/SmartAutomationMainFragment", "lambda$showEmptyView$11", new Object[]{view}))) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(AutomationTaskBean automationTaskBean, AdapterView adapterView, View view, int i10, long j10) {
        if (this.f42373q.O()) {
            e1(((p9.g) this.f28066b).getRoot());
        } else if (i10 == 0) {
            automationTaskBean.setIs_enable(!automationTaskBean.is_enable());
            this.f42373q.b0(automationTaskBean);
        } else {
            d2(automationTaskBean);
        }
    }

    private void b2() {
        ((p9.g) this.f28066b).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    /* access modifiers changed from: private */
    public void d2(AutomationTaskBean automationTaskBean) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.f.mp_iot_delete_automation_tips).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new r(this, automationTaskBean)).O();
    }

    private void e2(boolean z10) {
        int i10 = 0;
        ((p9.g) this.f28066b).f51419b.getRoot().setVisibility(z10 ? 0 : 8);
        ((p9.g) this.f28066b).f51422e.setVisibility(z10 ? 8 : 0);
        MaterialCardView materialCardView = ((p9.g) this.f28066b).f51420c;
        if (z10) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
        if (z10) {
            ((p9.g) this.f28066b).f51419b.f51504c.setBlankLabel(c.f.mp_iot_smart_automation_empty_content);
            ((p9.g) this.f28066b).f51419b.f51503b.setText(c.f.mp_iot_smart_automation_add);
            ((p9.g) this.f28066b).f51419b.f51503b.setOnClickListener(new w(this));
            ((p9.g) this.f28066b).f51419b.f51505d.setOnClickListener(new x(this));
        }
    }

    private void f2(View view, AutomationTaskBean automationTaskBean) {
        int i10 = automationTaskBean.is_enable() ? c.k.advanced_notify_disable : c.k.advanced_notify_enable;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(i10, 0));
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(getContext(), view).k(new TPSimplePopupAdapter(getContext(), arrayList)).o(new s(this, automationTaskBean)).l(d0.f9815c).s();
    }

    private void g2(String str) {
        new x2.b(getContext()).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void h2() {
        boolean z10;
        this.f42371o.clear();
        List<AutomationTaskBean> z11 = this.f42373q.z();
        ArrayList arrayList = new ArrayList();
        for (AutomationTaskBean next : z11) {
            if (!IoTSmartActionExtensionsKt.b(next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            z10 = true;
        } else {
            this.f42371o.addAll(arrayList);
            z10 = false;
        }
        e2(z10);
        Collections.sort(this.f42371o, new v());
        this.f42372p.notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public p9.g q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p9.g.d(layoutInflater, viewGroup, false);
    }

    public void c2() {
        this.f42373q.x().j(this, new q(this));
        this.f42373q.C().j(this, new t(this));
        this.f42373q.F().j(this, new u(this));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f42373q = (SmartAutomationViewModel) new w0(requireActivity()).a(SmartAutomationViewModel.class);
        O1();
        c2();
        if (bundle != null) {
            b2();
        }
    }

    /* access modifiers changed from: protected */
    public void o1() {
        L1();
    }
}
