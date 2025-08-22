package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.adapter.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import n8.b;
import o8.r;
import sb.d;

@AndroidEntryPoint
public class AllowListSelectClientsFragment extends n4<r> {

    /* renamed from: w3  reason: collision with root package name */
    private static final String f39234w3 = "ANTIVIRUS_SECURITY_TYPE";
    private c O2;
    private sb.c V2;

    /* renamed from: x2  reason: collision with root package name */
    private AntivirusSecurityType f39235x2 = AntivirusSecurityType.WEB_PROTECTION;

    /* renamed from: y2  reason: collision with root package name */
    private AntivirusAllowListViewModel f39236y2;

    private void C3() {
        if (getArguments() != null && getArguments().containsKey("ANTIVIRUS_SECURITY_TYPE")) {
            this.f39235x2 = (AntivirusSecurityType) getArguments().getSerializable("ANTIVIRUS_SECURITY_TYPE");
        }
    }

    private void D3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.k.blacklist_add_client_select_clients));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_add));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(c.d.sheet_allow_list_select_clients));
        V1(new h(this));
    }

    private void E3() {
        com.tplink.apps.feature.security.homeshield.adapter.c cVar = new com.tplink.apps.feature.security.homeshield.adapter.c(new ArrayList());
        this.O2 = cVar;
        cVar.setHasStableIds(true);
        this.O2.n(new f(this));
        ((r) this.Y).f49424d.setAdapter(this.O2);
        ((r) this.Y).f49424d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((r) this.Y).f49422b.setOnClickListener(new g(this));
        g.g(((r) this.Y).f49422b).g();
    }

    private void F3() {
        Boolean bool;
        int size = this.O2.h().size();
        if (size > 0) {
            n2(getString(c.k.block_list_add, String.valueOf(size)));
            bool = Boolean.TRUE;
        } else {
            n2(getString(c.k.common_add));
            bool = Boolean.FALSE;
        }
        h2(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(TPModalBottomSheet tPModalBottomSheet) {
        ArrayList arrayList = new ArrayList();
        for (b c10 : this.O2.h()) {
            arrayList.add(c10.c());
        }
        this.f39236y2.q(this.f39235x2, arrayList);
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        TPUnderlineButton tPUnderlineButton;
        int i10;
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AllowListSelectClientsFragment", "lambda$initView$1", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            b bVar = this.O2.g().get(intValue);
            boolean contains = this.O2.h().contains(bVar);
            if (contains || !this.f39236y2.D(this.f39235x2, this.O2.h().size() + 1)) {
                List<b> h10 = this.O2.h();
                if (contains) {
                    h10.remove(bVar);
                } else {
                    h10.add(bVar);
                }
                this.O2.notifyItemChanged(intValue);
                if (this.O2.h().size() == this.O2.getItemCount()) {
                    tPUnderlineButton = ((r) this.Y).f49422b;
                    i10 = c.k.m6_automation_add_new_task_trigger_deselect_all;
                } else {
                    tPUnderlineButton = ((r) this.Y).f49422b;
                    i10 = c.k.m6_automation_add_new_task_trigger_select_all;
                }
                tPUnderlineButton.setText(i10);
                F3();
                return;
            }
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AllowListSelectClientsFragment", "lambda$initView$2", new Object[]{view}))) {
            int i10 = c.k.m6_automation_add_new_task_trigger_select_all;
            boolean contentEquals = getString(i10).contentEquals(((r) this.Y).f49422b.getText());
            if (!contentEquals || !this.f39236y2.D(this.f39235x2, this.O2.getItemCount())) {
                this.O2.p(contentEquals);
                if (contentEquals) {
                    ((r) this.Y).f49422b.announceForAccessibility(getString(c.f.mp_security_all_clients_selected));
                    ((r) this.Y).f49422b.setText(c.k.m6_automation_add_new_task_trigger_deselect_all);
                } else {
                    ((r) this.Y).f49422b.announceForAccessibility(getString(c.f.mp_security_all_clients_deselected));
                    ((r) this.Y).f49422b.setText(i10);
                }
                F3();
                return;
            }
            L3();
        }
    }

    public static AllowListSelectClientsFragment K3(AntivirusSecurityType antivirusSecurityType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ANTIVIRUS_SECURITY_TYPE", antivirusSecurityType);
        AllowListSelectClientsFragment allowListSelectClientsFragment = new AllowListSelectClientsFragment();
        allowListSelectClientsFragment.setArguments(bundle);
        return allowListSelectClientsFragment;
    }

    private void M3() {
        this.f39236y2.A().j(this, new e(this));
    }

    /* access modifiers changed from: private */
    public void N3(List<b> list) {
        this.O2.o(list);
        if (this.O2.getItemCount() == 0) {
            ((r) this.Y).f49422b.setVisibility(8);
            ((r) this.Y).f49424d.setVisibility(8);
            ((r) this.Y).f49423c.setVisibility(0);
            return;
        }
        ((r) this.Y).f49422b.setVisibility(0);
        ((r) this.Y).f49424d.setVisibility(0);
        ((r) this.Y).f49423c.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public r G2(@NonNull View view, @Nullable Bundle bundle) {
        return r.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
    }

    public void L3() {
        new x2.b(requireContext()).n(getString(c.f.exceptions_add_limit_tip, Integer.valueOf(this.f39236y2.w(this.f39235x2)))).B(c.k.common_ok, new i()).O();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f39236y2 = (AntivirusAllowListViewModel) new w0(requireActivity()).a(AntivirusAllowListViewModel.class);
        C3();
        E3();
        M3();
    }
}
