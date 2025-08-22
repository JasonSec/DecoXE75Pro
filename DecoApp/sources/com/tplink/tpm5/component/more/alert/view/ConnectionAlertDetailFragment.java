package com.tplink.tpm5.component.more.alert.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import bg.c;
import cg.y;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import gk.wn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import sb.d;
import x2.b;

public class ConnectionAlertDetailFragment extends BaseMvvmModalSheet<wn> {
    private static final String O2 = "connection_alert_client_list";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f61126y2 = "connection_alert_item";
    private c V1;

    /* renamed from: b2  reason: collision with root package name */
    private ConnectionAlertBean f61127b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<ConnectionAlertBean> f61128i2;

    /* renamed from: v2  reason: collision with root package name */
    private y f61129v2;

    /* renamed from: w2  reason: collision with root package name */
    private a f61130w2;

    /* renamed from: x2  reason: collision with root package name */
    private sb.c f61131x2;

    public interface a {
        void a(NotificationClientBean notificationClientBean);
    }

    private void E3(boolean z10) {
        ((wn) this.Y).f86239b.setNestedScrollingEnabled(!z10);
        ((wn) this.Y).f86252o.setNestedScrollingEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void G3() {
        if (this.f61127b2 != null || ((wn) this.Y).f86252o.getVisibility() == 0) {
            dismiss();
        } else {
            a4(this.f61128i2);
        }
    }

    private void H3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.address_select_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_next));
        w2(new a(this));
        m2(new d(this));
        S1(Integer.valueOf(R.layout.sheet_connection_alert_detail));
    }

    private void I3() {
        ArrayList arrayList;
        c cVar = new c(new ArrayList());
        this.V1 = cVar;
        cVar.n(new h(this));
        ((wn) this.Y).f86252o.setAdapter(this.V1);
        ((wn) this.Y).f86249l.getActionRadio().setClickable(false);
        ((wn) this.Y).f86248k.getActionRadio().setClickable(false);
        ((wn) this.Y).f86244g.getActionRadio().setClickable(false);
        ((wn) this.Y).f86250m.getActionRadio().setClickable(false);
        ((wn) this.Y).f86250m.getContent().setSingleLine(false);
        ((wn) this.Y).f86247j.getActionRadio().setClickable(false);
        ((wn) this.Y).f86247j.getContent().setSingleLine(false);
        ((wn) this.Y).f86249l.setOnClickListener(new i(this));
        ((wn) this.Y).f86248k.setOnClickListener(new j(this));
        ((wn) this.Y).f86244g.setOnClickListener(new k(this));
        ((wn) this.Y).f86250m.setOnClickListener(new l(this));
        ((wn) this.Y).f86247j.setOnClickListener(new b(this));
        ((wn) this.Y).f86241d.setOnClickListener(new c(this));
        if (getArguments() != null) {
            this.f61127b2 = (ConnectionAlertBean) getArguments().getParcelable("connection_alert_item");
            arrayList = getArguments().getParcelableArrayList(O2);
        } else {
            arrayList = null;
        }
        ConnectionAlertBean connectionAlertBean = this.f61127b2;
        if (connectionAlertBean == null) {
            a4(this.f61128i2);
            this.f61129v2.B(arrayList);
        } else {
            W3(connectionAlertBean);
        }
        b4();
    }

    private boolean J3() {
        ConnectionAlertBean connectionAlertBean = this.f61127b2;
        if (connectionAlertBean != null) {
            if (!Integer.valueOf(((wn) this.Y).f86250m.I() ? 1 : 2).equals(connectionAlertBean.k().getAlertMethod())) {
                return true;
            }
            List<Integer> clientStatusList = this.f61127b2.k().getClientStatusList();
            return ((wn) this.Y).f86249l.I() ? !clientStatusList.contains(0) || clientStatusList.contains(1) : ((wn) this.Y).f86248k.I() ? !clientStatusList.contains(1) || clientStatusList.contains(0) : !clientStatusList.contains(0) || !clientStatusList.contains(1);
        } else if (((wn) this.Y).f86249l.I() || ((wn) this.Y).f86248k.I() || ((wn) this.Y).f86244g.I()) {
            return ((wn) this.Y).f86250m.I() || ((wn) this.Y).f86247j.I();
        } else {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3() {
        int i10;
        List list;
        int i11;
        if (((wn) this.Y).f86252o.getVisibility() == 0) {
            W3(this.f61127b2);
            return;
        }
        ConnectionAlertBean connectionAlertBean = this.f61127b2;
        int i12 = 2;
        if (connectionAlertBean == null) {
            ConnectionAlertBean h10 = this.V1.h();
            Integer valueOf = Integer.valueOf(((wn) this.Y).f86250m.I() ? 1 : 2);
            if (((wn) this.Y).f86244g.I()) {
                this.f61129v2.x(h10, valueOf);
                list = Arrays.asList(new Integer[]{0, 1});
            } else {
                if (((wn) this.Y).f86249l.I()) {
                    this.f61129v2.w(h10, valueOf);
                    i11 = 0;
                } else {
                    this.f61129v2.v(h10, valueOf);
                    i11 = 1;
                }
                list = Collections.singletonList(i11);
            }
            if (this.f61130w2 != null) {
                this.f61130w2.a(new NotificationClientBean(h10.t(), valueOf, list));
            }
        } else {
            Integer alertMethod = connectionAlertBean.k().getAlertMethod();
            if (((wn) this.Y).f86250m.I()) {
                i12 = 1;
            }
            Integer valueOf2 = Integer.valueOf(i12);
            List<Integer> clientStatusList = this.f61127b2.k().getClientStatusList();
            Collections.sort(clientStatusList);
            ArrayList arrayList = new ArrayList();
            if (((wn) this.Y).f86249l.I()) {
                i10 = 0;
            } else {
                if (!((wn) this.Y).f86248k.I()) {
                    arrayList.add(0);
                }
                i10 = 1;
            }
            arrayList.add(i10);
            boolean z10 = !arrayList.equals(clientStatusList);
            y yVar = this.f61129v2;
            ConnectionAlertBean connectionAlertBean2 = this.f61127b2;
            if (valueOf2.equals(alertMethod)) {
                valueOf2 = null;
            }
            if (!z10) {
                arrayList = null;
            }
            yVar.a0(connectionAlertBean2, valueOf2, arrayList);
            a aVar = this.f61130w2;
            if (aVar != null) {
                aVar.a(this.f61127b2.k());
            }
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        boolean z10 = true;
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.V1.h() == null) {
                z10 = false;
            }
            h2(Boolean.valueOf(z10));
            if (this.V1.h() != null && W0() != null) {
                W0().getEndOptionView().sendAccessibilityEvent(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$2", new Object[]{view}))) {
            if (!((wn) this.Y).f86249l.I()) {
                Z3(true, false);
            }
            h2(Boolean.valueOf(J3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$3", new Object[]{view}))) {
            if (!((wn) this.Y).f86248k.I()) {
                Z3(false, true);
            }
            h2(Boolean.valueOf(J3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$4", new Object[]{view}))) {
            if (!((wn) this.Y).f86244g.I()) {
                Z3(true, true);
            }
            h2(Boolean.valueOf(J3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$5", new Object[]{view}))) {
            if (!((wn) this.Y).f86250m.I()) {
                Y3(true, false);
            }
            h2(Boolean.valueOf(J3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$6", new Object[]{view}))) {
            if (!((wn) this.Y).f86247j.I()) {
                Y3(false, true);
            }
            h2(Boolean.valueOf(J3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f61131x2 == null) {
            this.f61131x2 = new sb.c();
        }
        if (!this.f61131x2.b(d.b("com/tplink/tpm5/component/more/alert/view/ConnectionAlertDetailFragment", "lambda$initView$7", new Object[]{view}))) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        this.f61129v2.y(this.f61127b2.k().getClientId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            dismiss();
        }
    }

    public static ConnectionAlertDetailFragment U3(ConnectionAlertBean connectionAlertBean, List<NotificationClientBean> list) {
        Bundle bundle = new Bundle();
        if (connectionAlertBean != null) {
            bundle.putParcelable("connection_alert_item", connectionAlertBean);
        }
        if (list != null) {
            bundle.putParcelableArrayList(O2, (ArrayList) list);
        }
        ConnectionAlertDetailFragment connectionAlertDetailFragment = new ConnectionAlertDetailFragment();
        connectionAlertDetailFragment.setArguments(bundle);
        return connectionAlertDetailFragment;
    }

    private void W3(ConnectionAlertBean connectionAlertBean) {
        Integer valueOf = Integer.valueOf(R.string.common_done);
        Integer valueOf2 = Integer.valueOf(R.string.talkback_back);
        Integer valueOf3 = Integer.valueOf(R.drawable.mp_svg_nav_arrow_start);
        if (connectionAlertBean == null) {
            C2(Integer.valueOf(R.string.connection_alert_create_action));
            u2(valueOf3);
            q2(valueOf2);
            o2(valueOf);
            ((wn) this.Y).f86240c.setVisibility(8);
            if (W0() != null) {
                g.b(W0().getTitleView());
            }
        } else {
            D2(connectionAlertBean.getName() == null ? getString(R.string.common_unknown_device) : connectionAlertBean.getName());
            u2(valueOf3);
            q2(valueOf2);
            o2(valueOf);
            ((wn) this.Y).f86240c.setVisibility(0);
            NotificationClientBean k10 = connectionAlertBean.k();
            List<Integer> clientStatusList = k10.getClientStatusList();
            boolean z10 = true;
            Z3(clientStatusList.contains(0), clientStatusList.contains(1));
            boolean z11 = k10.getAlertMethod().intValue() == 1;
            if (k10.getAlertMethod().intValue() != 2) {
                z10 = false;
            }
            Y3(z11, z10);
        }
        ((wn) this.Y).f86251n.setVisibility(8);
        ((wn) this.Y).f86252o.setVisibility(8);
        ((wn) this.Y).f86239b.setVisibility(0);
        E3(false);
        if (e7.c.o(getContext())) {
            ((wn) this.Y).f86250m.setContentText((int) R.string.alert_action_push_notifications_notice);
        } else {
            ((wn) this.Y).f86250m.setContentText((CharSequence) Html.fromHtml(getString(R.string.advanced_notify_when_disable_tip)));
        }
        h2(Boolean.valueOf(J3()));
    }

    private void X3() {
        b m02 = new b(requireContext()).J(R.string.alert_action_delete).B(R.string.common_delete, new g(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null);
        Object[] objArr = new Object[1];
        objArr[0] = this.f61127b2.getName() == null ? getString(R.string.common_unknown_device) : this.f61127b2.getName();
        m02.n(getString(R.string.alert_action_delete_tip, objArr)).O();
    }

    private void Y3(boolean z10, boolean z11) {
        ((wn) this.Y).f86250m.setActionChecked(z10);
        ((wn) this.Y).f86247j.setActionChecked(z11);
    }

    private void Z3(boolean z10, boolean z11) {
        if (!z10 || !z11) {
            ((wn) this.Y).f86244g.setActionChecked(false);
            ((wn) this.Y).f86249l.setActionChecked(z10);
            ((wn) this.Y).f86248k.setActionChecked(z11);
            return;
        }
        ((wn) this.Y).f86244g.setActionChecked(true);
        ((wn) this.Y).f86249l.setActionChecked(false);
        ((wn) this.Y).f86248k.setActionChecked(false);
    }

    private void a4(List<ConnectionAlertBean> list) {
        C2(Integer.valueOf(R.string.address_select_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_next));
        h2(Boolean.valueOf(this.V1.h() != null));
        ((wn) this.Y).f86239b.setVisibility(8);
        ((wn) this.Y).f86240c.setVisibility(8);
        E3(true);
        if (list == null || list.isEmpty()) {
            ((wn) this.Y).f86252o.setVisibility(8);
            ((wn) this.Y).f86251n.setVisibility(0);
            ((wn) this.Y).f86251n.setBlankLabel(list == null ? R.string.alert_client_list_none_tip : R.string.alert_client_list_empty_tip);
            return;
        }
        ((wn) this.Y).f86251n.setVisibility(8);
        ((wn) this.Y).f86252o.setVisibility(0);
        this.V1.o(list);
    }

    private void b4() {
        this.f61129v2.A().j(getViewLifecycleOwner(), new e(this));
        this.f61129v2.E().j(getViewLifecycleOwner(), new f(this));
    }

    /* access modifiers changed from: private */
    public void c4(List<ConnectionAlertBean> list) {
        if (list == null) {
            ((wn) this.Y).f86252o.setVisibility(8);
            ((wn) this.Y).f86251n.setVisibility(0);
            ((wn) this.Y).f86251n.setLoading(true);
            return;
        }
        ((wn) this.Y).f86251n.setLoading(false);
        this.f61128i2 = list;
        a4(list);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: F3 */
    public wn G2(@NonNull View view, @Nullable Bundle bundle) {
        return wn.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        H3();
    }

    public void V3(a aVar) {
        this.f61130w2 = aVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        G3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f61129v2 = (y) new w0((a1) requireActivity(), (w0.b) new i(getActivity())).a(y.class);
        I3();
    }
}
