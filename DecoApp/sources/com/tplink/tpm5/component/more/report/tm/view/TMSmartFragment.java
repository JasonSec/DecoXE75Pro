package com.tplink.tpm5.component.more.report.tm.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.c;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import ci.u;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.more.report.tm.adapter.i;
import com.tplink.tpm5.component.more.report.tm.adapter.j;
import com.tplink.tpm5.component.more.report.tm.repository.bo.AutomationBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.IotDeviceStatusBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ShortcutAutoInfoBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ShortcutAutomationBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ShortcutBean;
import com.tplink.tpm5.util.spannable.d;
import gk.ae;
import java.util.ArrayList;

public class TMSmartFragment extends BaseFragment<ae> {

    /* renamed from: o  reason: collision with root package name */
    public static final String f64548o = "iot_device_status_bean";

    /* renamed from: p  reason: collision with root package name */
    public static final String f64549p = "shortcut_automation_bean";

    /* renamed from: l  reason: collision with root package name */
    private IotDeviceStatusBean f64550l;

    /* renamed from: m  reason: collision with root package name */
    private ShortcutAutomationBean f64551m;

    /* renamed from: n  reason: collision with root package name */
    private u f64552n;

    private void p1() {
        c cVar = new c();
        cVar.H(((ae) this.f21616j).f80528f.f86199l);
        cVar.L(((ae) this.f21616j).f80528f.f86203p.getId(), 7, ((ae) this.f21616j).f80528f.f86199l.getId(), 7, a.b(requireContext(), 16.0f));
        cVar.L(((ae) this.f21616j).f80528f.f86203p.getId(), 4, ((ae) this.f21616j).f80528f.f86200m.getId(), 3, a.b(requireContext(), 8.0f));
        cVar.L(((ae) this.f21616j).f80528f.f86200m.getId(), 3, ((ae) this.f21616j).f80528f.f86203p.getId(), 4, a.b(requireContext(), 8.0f));
        cVar.L(((ae) this.f21616j).f80528f.f86200m.getId(), 6, ((ae) this.f21616j).f80528f.f86203p.getId(), 6, 0);
        cVar.L(((ae) this.f21616j).f80528f.f86200m.getId(), 7, ((ae) this.f21616j).f80528f.f86203p.getId(), 7, 0);
        cVar.r(((ae) this.f21616j).f80528f.f86199l);
    }

    private void q1() {
        if (getArguments() != null) {
            this.f64550l = (IotDeviceStatusBean) getArguments().getSerializable(f64548o);
            this.f64551m = (ShortcutAutomationBean) getArguments().getSerializable(f64549p);
        }
    }

    private CharSequence r1(int i10, @ColorRes int i11) {
        return d.H().f(requireContext(), i10 == 1 ? R.string.home_care_time_num : R.string.home_care_times_num, String.valueOf(i10), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 30.0f), i11);
    }

    private void s1() {
        String str;
        TextView textView;
        String str2;
        TextView textView2;
        if (this.f64551m == null) {
            ((ae) this.f21616j).f80528f.getRoot().setVisibility(8);
            return;
        }
        ((ae) this.f21616j).f80528f.getRoot().setVisibility(0);
        if (this.f64551m.getShortcut() == null) {
            this.f64551m.setShortcut(new ShortcutBean());
        }
        if (this.f64551m.getAutomation() == null) {
            this.f64551m.setAutomation(new AutomationBean());
        }
        if (this.f64551m.getShortcut().getInactiveList() == null) {
            this.f64551m.getShortcut().setInactiveList(new ArrayList());
        }
        if (this.f64551m.getAutomation().getInactiveList() == null) {
            this.f64551m.getAutomation().setInactiveList(new ArrayList());
        }
        ((ae) this.f21616j).f80528f.f86205r.setText(r1(this.f64551m.getShortcut().getExecuteCount(), B0(R.attr.colorPrimary)));
        ((ae) this.f21616j).f80528f.f86202o.setText(r1(this.f64551m.getAutomation().getExecuteCount(), B0(R.attr.highContrastTextColorPurple)));
        ((ae) this.f21616j).f80528f.f86194g.f48729b.setVisibility(8);
        ((ae) this.f21616j).f80528f.f86194g.f48731d.setVisibility(8);
        ((ae) this.f21616j).f80528f.f86192e.f48729b.setVisibility(8);
        ((ae) this.f21616j).f80528f.f86192e.f48731d.setVisibility(8);
        ShortcutAutoInfoBean mostPopular = this.f64551m.getShortcut().getMostPopular();
        TextView textView3 = ((ae) this.f21616j).f80528f.f86195h;
        if (mostPopular == null) {
            textView3.setVisibility(8);
            ((ae) this.f21616j).f80528f.f86194g.getRoot().setVisibility(8);
        } else {
            textView3.setVisibility(0);
            ((ae) this.f21616j).f80528f.f86194g.getRoot().setVisibility(0);
            ((ae) this.f21616j).f80528f.f86194g.f48732e.setText(mostPopular.getTitle());
        }
        ShortcutAutoInfoBean mostPopular2 = this.f64551m.getAutomation().getMostPopular();
        TextView textView4 = ((ae) this.f21616j).f80528f.f86193f;
        if (mostPopular2 == null) {
            textView4.setVisibility(8);
            ((ae) this.f21616j).f80528f.f86192e.getRoot().setVisibility(8);
        } else {
            textView4.setVisibility(0);
            ((ae) this.f21616j).f80528f.f86192e.getRoot().setVisibility(0);
            ((ae) this.f21616j).f80528f.f86192e.f48732e.setText(mostPopular2.getTitle());
        }
        if (mostPopular2 == null && mostPopular == null) {
            ((ae) this.f21616j).f80528f.f86191d.setVisibility(8);
        } else {
            ((ae) this.f21616j).f80528f.f86191d.setVisibility(0);
        }
        i iVar = new i();
        i iVar2 = new i();
        ((ae) this.f21616j).f80528f.f86197j.setAdapter(iVar);
        ((ae) this.f21616j).f80528f.f86190c.setAdapter(iVar2);
        iVar.e(this.f64551m.getShortcut().getInactiveList());
        iVar2.e(this.f64551m.getAutomation().getInactiveList());
        if (this.f64551m.getShortcut().getInactiveList().size() != 1) {
            textView = ((ae) this.f21616j).f80528f.f86196i;
            str = String.format(getString(R.string.report_shortcuts_not_executed_tip), new Object[]{Integer.valueOf(this.f64551m.getShortcut().getInactiveList().size())});
        } else {
            textView = ((ae) this.f21616j).f80528f.f86196i;
            str = String.format(getString(R.string.report_shortcut_not_executed_tip), new Object[]{Integer.valueOf(this.f64551m.getShortcut().getInactiveList().size())});
        }
        textView.setText(str);
        if (this.f64551m.getAutomation().getInactiveList().size() != 1) {
            textView2 = ((ae) this.f21616j).f80528f.f86189b;
            str2 = String.format(getString(R.string.report_automations_not_executed_tip), new Object[]{Integer.valueOf(this.f64551m.getAutomation().getInactiveList().size())});
        } else {
            textView2 = ((ae) this.f21616j).f80528f.f86189b;
            str2 = String.format(getString(R.string.report_automation_not_executed_tip), new Object[]{Integer.valueOf(this.f64551m.getAutomation().getInactiveList().size())});
        }
        textView2.setText(str2);
        if (this.f64551m.getShortcut().getInactiveList().isEmpty()) {
            ((ae) this.f21616j).f80528f.f86196i.setVisibility(8);
            ((ae) this.f21616j).f80528f.f86197j.setVisibility(8);
        } else {
            ((ae) this.f21616j).f80528f.f86196i.setVisibility(0);
            ((ae) this.f21616j).f80528f.f86197j.setVisibility(0);
        }
        if (this.f64551m.getAutomation().getInactiveList().isEmpty()) {
            ((ae) this.f21616j).f80528f.f86189b.setVisibility(8);
            ((ae) this.f21616j).f80528f.f86190c.setVisibility(8);
        } else {
            ((ae) this.f21616j).f80528f.f86189b.setVisibility(0);
            ((ae) this.f21616j).f80528f.f86190c.setVisibility(0);
        }
        if (!this.f64551m.getShortcut().getInactiveList().isEmpty() || !this.f64551m.getAutomation().getInactiveList().isEmpty()) {
            ((ae) this.f21616j).f80528f.f86198k.setVisibility(0);
        } else {
            ((ae) this.f21616j).f80528f.f86198k.setVisibility(8);
        }
    }

    private void t1() {
        if (this.f64550l == null) {
            ((ae) this.f21616j).f80534l.setVisibility(8);
            ((ae) this.f21616j).f80524b.setVisibility(8);
            ((ae) this.f21616j).f80529g.setVisibility(8);
            return;
        }
        ((ae) this.f21616j).f80534l.setVisibility(0);
        ((ae) this.f21616j).f80524b.setVisibility(0);
        ((ae) this.f21616j).f80529g.setVisibility(0);
        TextView textView = ((ae) this.f21616j).f80533k;
        d H = d.H();
        Context requireContext = requireContext();
        int i10 = this.f64550l.getIotTotalCount() != 1 ? R.string.m6_monthly_report_smart_devices_item_count_title : R.string.m6_monthly_report_smart_device_item_count_title;
        String valueOf = String.valueOf(this.f64550l.getIotTotalCount());
        AccessibilityManager accessibilityManager = AccessibilityManager.f58274a;
        textView.setText(H.e(requireContext, i10, valueOf, (int) (accessibilityManager.g() * 36.0f)));
        if (this.f64550l.getNewIotList() == null) {
            this.f64550l.setNewIotList(new ArrayList());
        }
        if (this.f64550l.getIssueIotList() == null) {
            this.f64550l.setIssueIotList(new ArrayList());
        }
        ((ae) this.f21616j).f80526d.setText(d.H().e(requireContext(), this.f64550l.getNewIotList().size() != 1 ? R.string.report_smart_new_devices_joined : R.string.report_smart_new_device_joined, String.valueOf(this.f64550l.getNewIotList().size()), (int) (accessibilityManager.g() * 36.0f)));
        this.f64552n.K(this.f64550l.getNewIotList());
        ((ae) this.f21616j).f80525c.setAdapter(new j(this.f64550l.getNewIotList(), false));
        ((ae) this.f21616j).f80531i.setText(d.H().e(requireContext(), this.f64550l.getIssueIotList().size() != 1 ? R.string.m6_monthly_report_smart_device_item_error_devices_title : R.string.m6_monthly_report_smart_device_item_error_device_title, String.valueOf(this.f64550l.getIssueIotList().size()), (int) (accessibilityManager.g() * 36.0f)));
        ((ae) this.f21616j).f80530h.setAdapter(new j(this.f64550l.getIssueIotList(), true));
    }

    private void u1() {
        t1();
        s1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64552n = (u) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(u.class);
        u1();
        g.g(((ae) this.f21616j).f80535m).t();
        g.g(((ae) this.f21616j).f80527e).t();
        g.g(((ae) this.f21616j).f80532j).t();
        g.g(((ae) this.f21616j).f80528f.f86206s).t();
        if (g.E(requireContext())) {
            p1();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public ae q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21616j = ae.d(layoutInflater, viewGroup, false);
        q1();
        return (ae) this.f21616j;
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((ae) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}
