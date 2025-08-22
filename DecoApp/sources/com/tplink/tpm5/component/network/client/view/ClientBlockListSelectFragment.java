package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.ClientRandomMacDialog;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.t;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.viewmodel.g0;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.en;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class ClientBlockListSelectFragment extends BaseMvvmModalSheet<en> {
    private final List<SelectClientBean> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private final List<SelectClientBean> f72563b2 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public t f72564i2;

    /* renamed from: v2  reason: collision with root package name */
    private g0 f72565v2;

    /* renamed from: w2  reason: collision with root package name */
    private h4 f72566w2;

    /* renamed from: x2  reason: collision with root package name */
    private String f72567x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f72568y2;

    class a implements ClientRandomMacDialog.a<SelectClientBean, t> {
        a() {
        }

        public int b() {
            return 0;
        }

        public RecyclerView c() {
            return ((en) ClientBlockListSelectFragment.this.Y).f81688d;
        }

        /* renamed from: g */
        public t f() {
            return ClientBlockListSelectFragment.this.f72564i2;
        }

        /* renamed from: h */
        public List<SelectClientBean> d(SelectClientBean selectClientBean) {
            return ClientBlockListSelectFragment.this.G3(selectClientBean);
        }

        /* renamed from: i */
        public void a(SelectClientBean selectClientBean) {
            ClientBlockListSelectFragment.this.I3(selectClientBean);
        }
    }

    private class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        /* synthetic */ b(ClientBlockListSelectFragment clientBlockListSelectFragment, a aVar) {
            this();
        }

        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (motionEvent.getY() - motionEvent2.getY() <= 5.0f || Math.abs(f11) <= ((float) com.tplink.tpm5.widget.chart.c.y())) {
                return false;
            }
            ((en) ClientBlockListSelectFragment.this.Y).f81691g.setVisibility(8);
            return false;
        }
    }

    private void E3() {
        if (this.f72565v2.v(this.V1.size())) {
            X3(getString(R.string.blocklist_limit_reached, Integer.valueOf(this.f72565v2.q())));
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
            this.f72565v2.g(arrayList);
            dismiss();
        }
    }

    private void F3() {
        int size = this.V1.size();
        if (size > 0) {
            n2(getString(R.string.block_list_add, String.valueOf(size)));
            h2(Boolean.TRUE);
            Object[] objArr = new Object[1];
            objArr[0] = getString(size > 1 ? R.string.online_clients_with_placeholder : R.string.online_client_with_placeholder, String.valueOf(size));
            f2(getString(R.string.vpn_client_add_vpn, objArr));
        } else {
            n2(getString(R.string.common_add));
            h2(Boolean.FALSE);
        }
        if (size == 1) {
            ((en) this.Y).getRoot().announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
        } else {
            ((en) this.Y).getRoot().announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(size)));
        }
    }

    /* access modifiers changed from: private */
    public List<SelectClientBean> G3(SelectClientBean selectClientBean) {
        if (selectClientBean.getClientBean() != null && !this.f72563b2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            String name = selectClientBean.getClientBean().getName();
            for (SelectClientBean next : this.f72563b2) {
                if (next.getClientBean() != null && name.equals(next.getClientBean().getName())) {
                    arrayList.add(next);
                }
            }
            if (arrayList.size() > 1) {
                q7.z(arrayList);
                return arrayList;
            }
        }
        return null;
    }

    private void H3() {
        List<ClientBean> h10 = this.f72566w2.h();
        if (!h10.isEmpty()) {
            this.f72565v2.h(requireContext(), this.f72563b2, h10);
            this.f72564i2.notifyDataSetChanged();
            return;
        }
        this.f72566w2.l();
    }

    /* access modifiers changed from: private */
    public void I3(SelectClientBean selectClientBean) {
        boolean isSelected = selectClientBean.isSelected();
        if (isSelected || !this.f72565v2.v(this.V1.size() + 1)) {
            selectClientBean.setSelected(!isSelected);
            Iterator<SelectClientBean> it2 = this.f72563b2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SelectClientBean next = it2.next();
                if (Objects.equals(next.getMac(), selectClientBean.getMac()) && Objects.equals(next.getName(), selectClientBean.getName())) {
                    next.setSelected(selectClientBean.isSelected());
                    break;
                }
            }
            this.f72564i2.notifyDataSetChanged();
            U3();
            F3();
            List<SelectClientBean> G3 = G3(selectClientBean);
            if (!this.f72565v2.u()) {
                if (G3 != null && M3()) {
                    ((en) this.Y).f81691g.setVisibility(0);
                    ((en) this.Y).f81690f.sendAccessibilityEvent(8);
                    ((en) this.Y).f81690f.setText(getString(R.string.block_list_random_mac_address_usual_tip, this.f72567x2));
                    if (!new HashSet(this.V1).containsAll(G3)) {
                        return;
                    }
                }
                ((en) this.Y).f81691g.setVisibility(8);
            } else if (G3 != null) {
                J3(selectClientBean);
                this.f72565v2.A();
            }
        } else {
            X3(getString(R.string.blocklist_limit_reached, Integer.valueOf(this.f72565v2.q())));
        }
    }

    private void J3(SelectClientBean selectClientBean) {
        ClientBlockListRandomMacDialog.P0(selectClientBean, new a()).show(getChildFragmentManager(), "ClientBlockListRandomMacDialog");
    }

    private void K3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        C2(Integer.valueOf(R.string.blacklist_add_client_select_clients));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        U1(bool);
        V1(new v1(this));
        S1(Integer.valueOf(R.layout.sheet_client_block_list_select));
    }

    private void L3() {
        t tVar = new t(getContext(), this.f72563b2);
        this.f72564i2 = tVar;
        tVar.setHasStableIds(true);
        ((en) this.Y).f81688d.setAdapter(this.f72564i2);
        ((en) this.Y).f81688d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((en) this.Y).f81689e.setOnClickListener(new s1(this));
        ((en) this.Y).f81691g.setOnTouchListener(new t1(new GestureDetector(getActivity(), new b(this, (a) null))));
        this.f72564i2.m(new u1(this));
    }

    private boolean M3() {
        if (this.V1.isEmpty()) {
            return false;
        }
        for (SelectClientBean next : this.V1) {
            if (next.getClientBean() == null) {
                return false;
            }
            String name = next.getClientBean().getName();
            Iterator<SelectClientBean> it2 = this.f72563b2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    SelectClientBean next2 = it2.next();
                    if (next2.getClientBean() != null && next2 != next && name.equals(next2.getClientBean().getName())) {
                        this.f72567x2 = name;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        E3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f72568y2 == null) {
            this.f72568y2 = new c();
        }
        if (!this.f72568y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientBlockListSelectFragment", "lambda$initView$1", new Object[]{view}))) {
            ((en) this.Y).f81691g.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f72568y2 == null) {
            this.f72568y2 = new c();
        }
        if (!this.f72568y2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientBlockListSelectFragment", "lambda$initView$3", new Object[]{view}))) {
            I3((SelectClientBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(List list) {
        if (list != null && this.f72563b2.isEmpty()) {
            this.f72565v2.h(requireContext(), this.f72563b2, list);
            this.f72564i2.notifyDataSetChanged();
            W3();
        }
    }

    public static ClientBlockListSelectFragment T3() {
        return new ClientBlockListSelectFragment();
    }

    private void U3() {
        this.V1.clear();
        for (SelectClientBean next : this.f72563b2) {
            if (next.isSelected()) {
                this.V1.add(next);
            }
        }
    }

    private void V3() {
        this.f72566w2.m().j(getViewLifecycleOwner(), new w1(this));
    }

    private void W3() {
        if (this.f72563b2.isEmpty()) {
            ((en) this.Y).f81687c.setVisibility(8);
            ((en) this.Y).f81686b.setVisibility(0);
            return;
        }
        ((en) this.Y).f81687c.setVisibility(0);
        ((en) this.Y).f81686b.setVisibility(8);
    }

    private void X3(String str) {
        new x2.b(requireContext()).n(str).B(R.string.common_ok, new x1()).O();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public en G2(@NonNull View view, @Nullable Bundle bundle) {
        return en.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        K3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w0 w0Var = new w0((a1) requireActivity(), (w0.b) new i((Fragment) this));
        this.f72566w2 = (h4) w0Var.a(h4.class);
        this.f72565v2 = (g0) w0Var.a(g0.class);
        L3();
        V3();
        H3();
        W3();
    }
}
