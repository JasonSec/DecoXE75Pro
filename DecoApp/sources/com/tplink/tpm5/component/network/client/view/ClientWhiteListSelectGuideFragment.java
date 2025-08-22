package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.t;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.b0;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.nn;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class ClientWhiteListSelectGuideFragment extends BaseMvvmModalSheet<nn> {
    private final List<SelectClientBean> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private final List<SelectClientBean> f72651b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    private t f72652i2;

    /* renamed from: v2  reason: collision with root package name */
    private b0 f72653v2;

    /* renamed from: w2  reason: collision with root package name */
    private h4 f72654w2;

    /* renamed from: x2  reason: collision with root package name */
    private a f72655x2 = null;

    /* renamed from: y2  reason: collision with root package name */
    private c f72656y2;

    public interface a {
        void onFinish();
    }

    private void F3() {
        if (this.f72653v2.g0(this.V1.size())) {
            g4(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72653v2.W())));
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
            this.f72653v2.y(arrayList);
        }
    }

    private void H3() {
        int size = this.V1.size();
        Button button = ((nn) this.Y).f83944b;
        if (size > 0) {
            button.setText(getString(R.string.block_list_add, String.valueOf(size)));
            ((nn) this.Y).f83944b.setEnabled(true);
        } else {
            button.setText(getString(R.string.common_add));
            ((nn) this.Y).f83944b.setEnabled(false);
        }
        if (size == 1) {
            ((nn) this.Y).f83944b.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
            return;
        }
        ((nn) this.Y).f83944b.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(size)));
    }

    private void I3() {
        if (!this.f72654w2.h().isEmpty()) {
            this.f72653v2.B(requireContext(), this.f72651b2, true);
            this.f72652i2.notifyDataSetChanged();
            b4();
            H3();
            return;
        }
        this.f72654w2.l();
    }

    private void J3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        q2(Integer.valueOf(R.string.talkback_back));
        U1(Boolean.FALSE);
        V1(new g8(this));
        b2(new h8(this));
        S1(Integer.valueOf(R.layout.sheet_client_white_list_select_guide));
    }

    private void K3() {
        t tVar = new t(getContext(), this.f72651b2);
        this.f72652i2 = tVar;
        tVar.setHasStableIds(true);
        ((nn) this.Y).f83947e.setAdapter(this.f72652i2);
        ((nn) this.Y).f83947e.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f72652i2.m(new l8(this));
        ((nn) this.Y).f83948f.setOnClickListener(new m8(this));
        ((nn) this.Y).f83944b.setOnClickListener(new n8(this));
        ((nn) this.Y).f83945c.setBlankActionClickListener(new o8(this));
        if (this.f72653v2.d0()) {
            C2(Integer.valueOf(R.string.blacklist_add_client_select_clients));
            ((nn) this.Y).f83950h.setVisibility(8);
            u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
            q2(Integer.valueOf(R.string.talkback_back));
        } else {
            C2((Integer) null);
            ((nn) this.Y).f83950h.setVisibility(0);
            u2((Integer) null);
            k2((Integer) null);
        }
        if (this.f72653v2.e0(requireContext()) || !this.f72653v2.f0()) {
            ((nn) this.Y).f83951i.setVisibility(0);
        } else {
            ((nn) this.Y).f83951i.setVisibility(8);
        }
        ((nn) this.Y).f83951i.setOnClickListener(new p8(this));
        g.g(((nn) this.Y).f83948f).g();
        g.g(((nn) this.Y).f83944b).r(new q8(this));
    }

    private boolean L3(ClientBean clientBean) {
        return ExtensionsKt.C(requireContext(), clientBean.getMac(), clientBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(TPModalBottomSheet tPModalBottomSheet) {
        a aVar = this.f72655x2;
        if (aVar != null) {
            aVar.onFinish();
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3() {
        this.f72652i2.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f72656y2 == null) {
            this.f72656y2 = new c();
        }
        if (!this.f72656y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            SelectClientBean selectClientBean = (SelectClientBean) view.getTag();
            if (selectClientBean.isSelected() || !this.f72653v2.g0(this.V1.size() + 1)) {
                selectClientBean.setSelected(true ^ selectClientBean.isSelected());
                if (((nn) this.Y).f83947e.isComputingLayout()) {
                    ((nn) this.Y).f83947e.postDelayed(new f8(this), 50);
                } else {
                    this.f72652i2.notifyDataSetChanged();
                }
                if (!selectClientBean.isSelected()) {
                    ((nn) this.Y).f83948f.setText(R.string.m6_automation_add_new_task_trigger_select_all);
                }
                b4();
                H3();
                return;
            }
            g4(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72653v2.W())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f72656y2 == null) {
            this.f72656y2 = new c();
        }
        if (!this.f72656y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            a4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f72656y2 == null) {
            this.f72656y2 = new c();
        }
        if (!this.f72656y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectGuideFragment", "lambda$initView$5", new Object[]{view}))) {
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.f72656y2 == null) {
            this.f72656y2 = new c();
        }
        if (!this.f72656y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectGuideFragment", "lambda$initView$6", new Object[]{view}))) {
            c4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.f72656y2 == null) {
            this.f72656y2 = new c();
        }
        if (!this.f72656y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientWhiteListSelectGuideFragment", "lambda$initView$7", new Object[]{view}))) {
            c4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3() {
        Object[] objArr = new Object[1];
        objArr[0] = getString(this.V1.size() > 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, String.valueOf(this.V1.size()));
        return getString(R.string.vpn_client_add_vpn, objArr);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 V3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(Boolean bool) {
        if (bool == null) {
            b.l(requireContext());
            return;
        }
        b.d();
        if (bool.booleanValue()) {
            a aVar = this.f72655x2;
            if (aVar != null) {
                aVar.onFinish();
            }
            dismiss();
            return;
        }
        TPSnackBar.p(((nn) this.Y).getRoot(), getString(R.string.switch_to_allow_list_mode_failed), new i8());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(List list) {
        if (list != null) {
            List<SelectClientBean> list2 = this.f72651b2;
            if (list2 == null || list2.isEmpty()) {
                this.f72653v2.B(requireContext(), this.f72651b2, true);
                this.f72652i2.notifyDataSetChanged();
                b4();
                H3();
                f4();
            }
        }
    }

    public static ClientWhiteListSelectGuideFragment Z3() {
        return new ClientWhiteListSelectGuideFragment();
    }

    private void a4() {
        if (!getString(R.string.m6_automation_add_new_task_trigger_select_all).contentEquals(((nn) this.Y).f83948f.getText())) {
            ((nn) this.Y).f83948f.setText(R.string.m6_automation_add_new_task_trigger_select_all);
            for (SelectClientBean selected : this.f72651b2) {
                selected.setSelected(false);
            }
            if (!this.f72651b2.isEmpty() && this.f72651b2.get(0).getClientBean() != null && L3(this.f72651b2.get(0).getClientBean())) {
                this.f72651b2.get(0).setSelected(true);
            }
        } else if (this.f72653v2.g0(this.f72651b2.size())) {
            g4(getString(R.string.allowlist_limit_reached, Integer.valueOf(this.f72653v2.W())));
            return;
        } else {
            ((nn) this.Y).f83948f.setText(R.string.m6_automation_add_new_task_trigger_deselect_all);
            for (SelectClientBean selected2 : this.f72651b2) {
                selected2.setSelected(true);
            }
        }
        b4();
        H3();
        this.f72652i2.notifyDataSetChanged();
    }

    private void b4() {
        this.V1.clear();
        for (SelectClientBean next : this.f72651b2) {
            if (next.isSelected()) {
                this.V1.add(next);
            }
        }
    }

    private void c4() {
        AccessControlModeBean accessControlModeBean = new AccessControlModeBean();
        accessControlModeBean.setAccessControlMode(AccessControlModeBean.Mode.WHITE_LIST);
        accessControlModeBean.setGuestNetworkAccess(Boolean.FALSE);
        accessControlModeBean.setNewDeviceNotify(Boolean.TRUE);
        this.f72653v2.H0(accessControlModeBean);
    }

    private void e4() {
        this.f72654w2.m().j(getViewLifecycleOwner(), new j8(this));
        this.f72653v2.H().j(getViewLifecycleOwner(), new k8(this));
    }

    private void f4() {
        TextView textView;
        int i10;
        if (this.f72651b2.isEmpty()) {
            ((nn) this.Y).f83946d.setVisibility(8);
            ((nn) this.Y).f83948f.setVisibility(8);
            ((nn) this.Y).f83945c.setVisibility(0);
            ((nn) this.Y).f83944b.setVisibility(8);
            textView = ((nn) this.Y).f83949g;
            i10 = R.string.allow_list_mode_select_client_empty_tip;
        } else {
            ((nn) this.Y).f83946d.setVisibility(0);
            ((nn) this.Y).f83948f.setVisibility(0);
            ((nn) this.Y).f83945c.setVisibility(8);
            ((nn) this.Y).f83944b.setVisibility(0);
            if (this.f72653v2.d0()) {
                if (this.f72653v2.e0(requireContext()) || !this.f72653v2.f0()) {
                    textView = ((nn) this.Y).f83949g;
                    i10 = R.string.allow_list_mode_first_select_client_tip_remote;
                } else {
                    textView = ((nn) this.Y).f83949g;
                    i10 = R.string.allow_list_mode_first_select_client_tip;
                }
            } else if (this.f72653v2.e0(requireContext()) || !this.f72653v2.f0()) {
                textView = ((nn) this.Y).f83949g;
                i10 = R.string.add_these_clients_to_allow_list_tip_without_self;
            } else {
                textView = ((nn) this.Y).f83949g;
                i10 = R.string.allow_list_mode_select_client_tip;
            }
        }
        textView.setText(i10);
    }

    private void g4(String str) {
        new x2.b(requireContext()).n(str).B(R.string.common_ok, new r8()).O();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: G3 */
    public nn G2(@NonNull View view, @Nullable Bundle bundle) {
        return nn.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        J3();
    }

    public void d4(a aVar) {
        this.f72655x2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w0 w0Var = new w0((a1) requireActivity(), (w0.b) new i((Fragment) this));
        this.f72654w2 = (h4) w0Var.a(h4.class);
        this.f72653v2 = (b0) w0Var.a(b0.class);
        K3();
        e4();
        I3();
        f4();
    }
}
