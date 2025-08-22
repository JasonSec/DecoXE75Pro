package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.t;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.mn;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class ClientWhiteListSelectFragment extends BaseMvvmModalSheet<mn> {
    private final List<SelectClientBean> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private final List<SelectClientBean> f72646b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    private t f72647i2;

    /* renamed from: v2  reason: collision with root package name */
    private b0 f72648v2;

    /* renamed from: w2  reason: collision with root package name */
    private h4 f72649w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f72650x2;

    private void A3() {
        Boolean bool;
        int size = this.V1.size();
        if (size > 0) {
            n2(getString(R.string.block_list_add, String.valueOf(size)));
            bool = Boolean.TRUE;
        } else {
            n2(getString(R.string.common_add));
            bool = Boolean.FALSE;
        }
        h2(bool);
    }

    private void B3() {
        if (!this.f72649w2.h().isEmpty()) {
            this.f72648v2.B(requireContext(), this.f72646b2, false);
        } else {
            this.f72649w2.l();
        }
    }

    private void C3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        C2(Integer.valueOf(R.string.blacklist_add_client_select_clients));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        U1(bool);
        V1(new z7(this));
        S1(Integer.valueOf(R.layout.sheet_client_white_list_select));
    }

    private void D3() {
        t tVar = new t(getContext(), this.f72646b2);
        this.f72647i2 = tVar;
        ((mn) this.Y).f83778d.setAdapter(tVar);
        this.f72647i2.m(new d8(this));
        ((mn) this.Y).f83779e.setOnClickListener(new e8(this));
        g.g(((mn) this.Y).f83779e).g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3() {
        this.f72647i2.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f72650x2 == null) {
            this.f72650x2 = new c();
        }
        if (!this.f72650x2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectFragment", "lambda$initView$2", new Object[]{view}))) {
            SelectClientBean selectClientBean = (SelectClientBean) view.getTag();
            if (selectClientBean.isSelected() || !this.f72648v2.g0(this.V1.size() + 1)) {
                selectClientBean.setSelected(true ^ selectClientBean.isSelected());
                if (((mn) this.Y).f83778d.isComputingLayout()) {
                    ((mn) this.Y).f83778d.postDelayed(new c8(this), 50);
                } else {
                    this.f72647i2.notifyDataSetChanged();
                }
                if (!selectClientBean.isSelected()) {
                    ((mn) this.Y).f83779e.setText(R.string.m6_automation_add_new_task_trigger_select_all);
                }
                M3();
                A3();
                return;
            }
            P3(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72648v2.W())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f72650x2 == null) {
            this.f72650x2 = new c();
        }
        if (!this.f72650x2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectFragment", "lambda$initView$3", new Object[]{view}))) {
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(List list) {
        if (list != null) {
            this.f72648v2.B(requireContext(), this.f72646b2, false);
            this.f72647i2.notifyDataSetChanged();
            O3();
        }
    }

    public static ClientWhiteListSelectFragment K3() {
        return new ClientWhiteListSelectFragment();
    }

    private void L3() {
        if (!getString(R.string.m6_automation_add_new_task_trigger_select_all).contentEquals(((mn) this.Y).f83779e.getText())) {
            ((mn) this.Y).f83779e.setText(R.string.m6_automation_add_new_task_trigger_select_all);
            for (SelectClientBean next : this.f72646b2) {
                if (next.getClientBean() != null && !ExtensionsKt.C(requireContext(), next.getClientBean().getMac(), next.getClientBean().getIp())) {
                    next.setSelected(false);
                }
            }
        } else if (this.f72648v2.g0(this.f72646b2.size())) {
            P3(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72648v2.W())));
            return;
        } else {
            ((mn) this.Y).f83779e.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
            for (SelectClientBean selected : this.f72646b2) {
                selected.setSelected(true);
            }
        }
        M3();
        A3();
        this.f72647i2.notifyDataSetChanged();
    }

    private void M3() {
        this.V1.clear();
        for (SelectClientBean next : this.f72646b2) {
            if (next.isSelected()) {
                this.V1.add(next);
            }
        }
    }

    private void N3() {
        this.f72649w2.m().j(this, new a8(this));
    }

    private void O3() {
        if (this.f72646b2.isEmpty()) {
            ((mn) this.Y).f83777c.setVisibility(8);
            ((mn) this.Y).f83779e.setVisibility(8);
            ((mn) this.Y).f83776b.setVisibility(0);
            return;
        }
        ((mn) this.Y).f83777c.setVisibility(0);
        ((mn) this.Y).f83779e.setVisibility(0);
        ((mn) this.Y).f83776b.setVisibility(8);
    }

    private void P3(String str) {
        new b(requireContext()).n(str).B(R.string.common_ok, new b8()).O();
    }

    private void y3() {
        if (this.f72648v2.g0(this.V1.size())) {
            P3(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72648v2.W())));
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SelectClientBean next : this.V1) {
            ClientBlockBean clientBlockBean = new ClientBlockBean();
            if (next.isIotClient() && next.getIotDeviceBean() != null) {
                clientBlockBean.setName(next.getIotDeviceBean().getName());
                clientBlockBean.setMac(ExtensionsKt.o(next.getIotDeviceBean()));
            } else if (next.getClientBean() != null) {
                clientBlockBean.setName(next.getClientBean().getName());
                clientBlockBean.setMac(next.getClientBean().getMac());
                clientBlockBean.setClientType(next.getClientBean().getClientType());
            }
            arrayList.add(clientBlockBean);
        }
        if (!arrayList.isEmpty()) {
            this.f72648v2.z(arrayList);
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w0 w0Var = new w0((a1) requireActivity(), (w0.b) new i((Fragment) this));
        this.f72649w2 = (h4) w0Var.a(h4.class);
        this.f72648v2 = (b0) w0Var.a(b0.class);
        D3();
        N3();
        B3();
        O3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public mn G2(@NonNull View view, @Nullable Bundle bundle) {
        return mn.a(view);
    }
}
