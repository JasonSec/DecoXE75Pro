package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.feature.smart.management.client.view.SmartClientDetailActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.searchview.TPModalSearchView;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.pp.view.FingAuthorizeFragment;
import com.tplink.tpm5.component.more.rebootschedule.view.RebootScheduleSettingActivity;
import com.tplink.tpm5.component.network.client.adapter.e1;
import com.tplink.tpm5.component.network.client.adapter.i1;
import com.tplink.tpm5.component.network.client.adapter.y0;
import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.viewmodel.o3;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import gk.gn;
import gk.h1;
import gk.in;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kj.e;
import kotlin.d1;
import sb.c;
import sb.d;
import z3.f;

public class ClientListActivity extends BaseActivity {
    private static final String V1 = "is_working_mode_reboot";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f72594b2 = "working_mode_reboot_time";

    /* renamed from: i2  reason: collision with root package name */
    private static final int f72595i2 = 10;

    /* renamed from: v2  reason: collision with root package name */
    private static c f72596v2;
    private o3 Q;
    private h1 S;
    private y0 W;
    private TPModalSearchView<NetworkDeviceBean> X;
    private e1 Y;
    private final List<NetworkDeviceBean> Z = new ArrayList();

    /* renamed from: b1  reason: collision with root package name */
    private final List<NetworkDeviceBean> f72597b1 = new ArrayList();

    /* renamed from: i1  reason: collision with root package name */
    private boolean f72598i1 = false;

    /* renamed from: v1  reason: collision with root package name */
    private Integer f72599v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private Snackbar f72600x1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private c f72601y1;

    class a implements y0.d {
        a() {
        }

        public void a(View view) {
            ClientListActivity.this.i4(view);
        }

        public void b(View view) {
            ClientListActivity.this.o3(view);
        }

        public void c(View view) {
            ClientListActivity.this.h4(view);
        }

        public void d(View view) {
            ClientListActivity.this.o3(view);
        }

        public void e(View view) {
            Intent intent = new Intent(ClientListActivity.this, ClientListActivity.class);
            intent.putExtra(com.tplink.tpm5.util.extensions.b.f79482i, true);
            ClientListActivity.this.startActivity(intent);
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            ClientListActivity.this.j3(str);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String A3() {
        return getString(R.string.client_sort_type_title);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(f fVar) {
        this.Q.x0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 C3(NetworkDeviceBean networkDeviceBean) {
        h3(networkDeviceBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 D3(NetworkDeviceBean networkDeviceBean) {
        l4(networkDeviceBean, networkDeviceBean.isBlocked());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 E3(NetworkDeviceBean networkDeviceBean) {
        e4(networkDeviceBean);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        NetworkDeviceBean networkDeviceBean = (NetworkDeviceBean) view.getTag();
        if (networkDeviceBean != null) {
            int i10 = R.string.common_block;
            f4(view, new Integer[]{Integer.valueOf(R.string.common_block), Integer.valueOf(R.string.common_unblocked), Integer.valueOf(R.string.common_delete)});
            if (!networkDeviceBean.isOnline()) {
                if (this.Q.V0(networkDeviceBean)) {
                    if (networkDeviceBean.isBlocked()) {
                        i10 = R.string.common_unblocked;
                    }
                    g.g(view).q(i10, getString(i10), new e5(this, networkDeviceBean));
                }
                if (!this.Q.c1()) {
                    g.g(view).q(R.string.common_delete, getString(R.string.common_delete), new f5(this, networkDeviceBean));
                }
            } else if (this.Q.V0(networkDeviceBean)) {
                g.g(view).q(R.string.common_block, getString(R.string.common_block), new d5(this, networkDeviceBean));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$showAvoidClientListFailedTipSheet$28", new Object[]{view}))) {
            K1(RebootScheduleSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void H3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f72596v2 == null) {
            f72596v2 = new c();
        }
        if (!f72596v2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$showAvoidClientListFailedTipSheet$29", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(TPModalBottomSheet tPModalBottomSheet, View view) {
        gn a10 = gn.a(view);
        a10.f82202e.setOnClickListener(new b5(this));
        a10.f82201d.setOnClickListener(new c5(tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(List list, NetworkDeviceBean networkDeviceBean, AdapterView adapterView, View view, int i10, long j10) {
        if (this.Q.c1()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        int intValue = ((Integer) (i10 < list.size() ? list.get(i10) : list.get(list.size() - 1))).intValue();
        if (intValue == 0) {
            l4(networkDeviceBean, networkDeviceBean.isBlocked());
        } else if (intValue == 1) {
            e4(networkDeviceBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(NetworkDeviceBean networkDeviceBean, AdapterView adapterView, View view, int i10, long j10) {
        h3(networkDeviceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59280g, a.C0470a.O0);
        this.Q.A2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(i1 i1Var, in inVar, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$showClientSortDialog$31", new Object[]{view}))) {
            int h10 = i1Var.h();
            if (this.f72599v1.intValue() != h10) {
                this.f72599v1 = Integer.valueOf(h10);
                this.Q.Z2();
                this.Q.J2(this.f72598i1, this.f72599v1.intValue());
                this.S.f82249c.setLoading(true);
                this.S.f82249c.setVisibility(0);
                t4();
            }
            inVar.f82731b.announceForAccessibility(getString(R.string.client_sort_announce_label, new Object[]{i1Var.i(this.f72599v1.intValue())}));
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(TPModalBottomSheet tPModalBottomSheet, View view) {
        in a10 = in.a(view);
        i1 i1Var = new i1(this, m3(), this.f72599v1.intValue(), this.Q.l1(), this.Q.a1());
        i1Var.setHasStableIds(true);
        a10.f82733d.setAdapter(i1Var);
        a10.f82731b.setOnClickListener(new j5(this, i1Var, a10, tPModalBottomSheet));
        g.g(a10.f82734e).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(boolean z10, NetworkDeviceBean networkDeviceBean, DialogInterface dialogInterface, int i10) {
        if (z10) {
            this.Q.V2(networkDeviceBean);
        } else if (this.Q.q1(1)) {
            nk.b.D(getString(R.string.blacklist_maximum_number_exceeded_warning), this.S.getRoot());
        } else {
            this.Q.e0(networkDeviceBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.D);
        this.Q.x2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 T3() {
        this.Q.H2();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 U3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.E(true);
        aVar.S(10);
        aVar.Q(-2);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_secondary));
        aVar.T(new e4(this));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(e eVar) {
        Integer num = this.f72599v1;
        if (num != null) {
            this.Q.X2(eVar, this.f72598i1, num.intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(Integer num) {
        this.f72599v1 = num;
        this.Q.Z2();
        t4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            i3();
            this.S.f82252f.setVisibility(0);
            this.S.f82250d.getRoot().setVisibility(8);
            p.t().p(a.c.f59449t4);
            return;
        }
        s3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            s3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(Void voidR) {
        nk.b.D(getString(R.string.common_save_failed), this.S.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4() {
        if (this.S.f82253g.canScrollVertically(-1)) {
            td.a.g("clientsRecycleView-ScrollState", String.valueOf(this.S.f82253g.getScrollState() == 0));
            td.a.g("clientsRecycleView-ComputingLayout", String.valueOf(this.S.f82253g.isComputingLayout()));
            this.S.f82253g.smoothScrollToPosition(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$updateFingNoticeView$14", new Object[]{view}))) {
            this.S.f82257k.setVisibility(8);
            this.Q.I2(System.currentTimeMillis());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4() {
        this.S.f82257k.setVisibility(8);
        this.Q.I2(System.currentTimeMillis());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$updateFingNoticeView$16", new Object[]{view}))) {
            p.t().B0();
            FingAuthorizeFragment H3 = FingAuthorizeFragment.H3(a.C0470a.f59149j5);
            H3.I3(new z4(this));
            H3.show(B0(), FingAuthorizeFragment.class.getSimpleName());
        }
    }

    private void e4(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.isIotDevice()) {
            if (networkDeviceBean.getIotClient() != null) {
                this.Q.F2(networkDeviceBean.getIotClient());
            }
        } else if (networkDeviceBean.getClientBean() != null) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.I0, a.c.f59460v3);
            this.Q.C2(networkDeviceBean);
        }
    }

    private void f4(View view, Integer[] numArr) {
        g.g(view).e(Arrays.asList(numArr));
    }

    private void g4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_help).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_client_list_failed_tip).g(new f4(this)).L(B0(), ClientListActivity.class.getName());
    }

    private void h3(NetworkDeviceBean networkDeviceBean) {
        if (this.Q.c1()) {
            onPageReadOnly(this.S.getRoot());
        } else {
            l4(networkDeviceBean, networkDeviceBean.isBlocked());
        }
    }

    /* access modifiers changed from: private */
    public void h4(View view) {
        NetworkDeviceBean networkDeviceBean = (NetworkDeviceBean) view.getTag();
        if (networkDeviceBean != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.Q.V0(networkDeviceBean)) {
                arrayList.add(new TPSimplePopupMenuItem(networkDeviceBean.isBlocked() ? R.string.common_unblocked : R.string.common_block, 0));
                arrayList2.add(0);
            }
            if (!this.Q.c1()) {
                arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
                arrayList2.add(1);
            }
            if (!arrayList.isEmpty()) {
                new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new u4(this, arrayList2, networkDeviceBean)).l(d0.f9815c).s();
            }
        }
    }

    private void i3() {
        Snackbar snackbar = this.f72600x1;
        if (snackbar != null) {
            snackbar.A();
            this.f72600x1 = null;
        }
    }

    /* access modifiers changed from: private */
    public void i4(View view) {
        NetworkDeviceBean networkDeviceBean = (NetworkDeviceBean) view.getTag();
        if (networkDeviceBean != null && this.Q.V0(networkDeviceBean)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_block, 0));
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new h4(this, networkDeviceBean)).l(d0.f9815c).s();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x001a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j3(java.lang.String r11) {
        /*
            r10 = this;
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r10.Z
            r0.clear()
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto L_0x0014
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r11 = r10.Z
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r10.f72597b1
            r11.addAll(r0)
            goto L_0x00b0
        L_0x0014:
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r10.f72597b1
            java.util.Iterator r0 = r0.iterator()
        L_0x001a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00b0
            java.lang.Object r1 = r0.next()
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r1 = (com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean) r1
            java.lang.String r2 = r1.getName()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0054
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r2 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r5 = r1.getName()
            java.lang.String r6 = r1.getClientType()
            r2.<init>(r5, r6)
            java.lang.String r2 = com.tplink.tpm5.util.extensions.b.n(r2, r10)
            java.lang.String r5 = r2.toLowerCase()
            java.lang.String r6 = r11.toLowerCase()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x0054
            android.text.SpannableString r2 = r10.l3(r2, r11)
            r5 = r2
            r2 = r3
            goto L_0x0056
        L_0x0054:
            r2 = 0
            r5 = r4
        L_0x0056:
            java.lang.String r6 = r1.getMac()
            if (r6 == 0) goto L_0x0075
            java.lang.String r6 = r1.getMac()
            java.lang.String r7 = r6.toLowerCase()
            java.lang.String r8 = r11.toLowerCase()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L_0x0075
            android.text.SpannableString r2 = r10.l3(r6, r11)
            r6 = r2
            r2 = r3
            goto L_0x0076
        L_0x0075:
            r6 = r4
        L_0x0076:
            boolean r7 = r10.f72598i1
            if (r7 != 0) goto L_0x0097
            java.lang.String r7 = r1.getIp()
            if (r7 == 0) goto L_0x0097
            java.lang.String r7 = r1.getIp()
            java.lang.String r8 = r7.toLowerCase()
            java.lang.String r9 = r11.toLowerCase()
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L_0x0097
            android.text.SpannableString r4 = r10.l3(r7, r11)
            goto L_0x0098
        L_0x0097:
            r3 = r2
        L_0x0098:
            if (r3 == 0) goto L_0x001a
            java.io.Serializable r1 = com.tplink.libtputility.serialize.a.a(r1)
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r1 = (com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean) r1
            r1.setNameWithColor(r5)
            r1.setMacWithColor(r6)
            r1.setIpWithColor(r4)
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r2 = r10.Z
            r2.add(r1)
            goto L_0x001a
        L_0x00b0:
            com.tplink.tpm5.component.network.client.adapter.e1 r11 = r10.Y
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r10.Z
            r11.B(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.view.ClientListActivity.j3(java.lang.String):void");
    }

    private void j4() {
        if (this.Q.c1()) {
            onPageReadOnly(this.S.getRoot());
            return;
        }
        sk.c.k().u(a.b.f59280g, a.C0470a.N0);
        new x2.b(this, 2132017987).m(R.string.network_client_list_clear_all).r(R.string.common_cancel, new j4()).B(R.string.voip_call_log_clear_text, new k4(this)).O();
    }

    private SpannableString k3(String str, String str2, SpannableString spannableString, int i10, int i11) {
        int indexOf = str.indexOf(str2, i10);
        if (indexOf == -1) {
            return spannableString;
        }
        int i12 = indexOf + i11;
        spannableString.setSpan(new ForegroundColorSpan(ik.b.c(this, R.color.color_client_main_text)), indexOf, i12, 33);
        return k3(str, str2, spannableString, i12, i11);
    }

    private void k4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.svg_client_sort_normal).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_client_sort_type).g(new i4(this)).L(B0(), ClientListActivity.class.getName());
    }

    private SpannableString l3(String str, String str2) {
        return k3(str.toLowerCase(), str2.toLowerCase(), new SpannableString(str), 0, str2.length());
    }

    private void l4(NetworkDeviceBean networkDeviceBean, boolean z10) {
        String str;
        boolean r12 = this.Q.r1();
        String name = networkDeviceBean.isIotDevice() ? networkDeviceBean.getName() : com.tplink.tpm5.util.extensions.b.n(new ClientBean(networkDeviceBean.getName(), networkDeviceBean.getClientType()), this);
        Object[] objArr = new Object[1];
        if (r12) {
            objArr[0] = name;
            str = getString(R.string.client_dia_add_to_allow_list, objArr);
        } else {
            objArr[0] = name;
            str = getString(R.string.network_client_unblock_tip, objArr);
        }
        String string = r12 ? getString(R.string.client_dia_remove_from_allow_list, new Object[]{name}) : getString(R.string.network_client_block_confirm, new Object[]{name});
        x2.b bVar = new x2.b(this);
        if (!z10) {
            str = string;
        }
        bVar.n(str).r(R.string.common_cancel, new x4()).B(z10 ? R.string.common_unblocked : R.string.common_block, new y4(this, z10, networkDeviceBean)).O();
    }

    private List<Integer> m3() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        arrayList.add(0);
        boolean z11 = this.f72598i1 && this.Q.b1();
        if (!this.f72598i1 && this.Q.h1()) {
            z10 = true;
        }
        if (!this.Q.e1() && (z10 || z11)) {
            arrayList.add(1);
        }
        if (!this.f72598i1) {
            arrayList.add(2);
        }
        arrayList.add(3);
        if (!this.f72598i1) {
            arrayList.add(4);
        }
        arrayList.add(5);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public void m4(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 1) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(V1, true);
            intent.putExtra(f72594b2, num);
            intent.addFlags(67108864);
            startActivity(intent);
            finish();
            return;
        }
        nk.b.D(getString(R.string.device_aria_reboot_fail), this.S.getRoot());
    }

    private SpannableString n3() {
        String string = getString(R.string.client_list_failed_reboot_now);
        String format = String.format("%s\n\n%s", new Object[]{getString(R.string.client_list_failed_obtain_description), string});
        return com.tplink.tpm5.util.spannable.d.H().q(this, format, format.indexOf(string), format.indexOf(string) + string.length(), true, nk.b.r(this), nk.b.u(this), new g5(this));
    }

    private void n4() {
        new x2.b(this).J(R.string.client_list_failed_reboot_title).m(R.string.dashboard_reboot_tip).r(R.string.common_cancel, new l4()).B(R.string.common_reboot, new m4(this)).O();
    }

    /* access modifiers changed from: private */
    public void o3(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "gotoClientDetailActivity", new Object[]{view}))) {
            NetworkDeviceBean networkDeviceBean = (NetworkDeviceBean) view.getTag();
            p.t().i2(networkDeviceBean);
            if (networkDeviceBean == null) {
                return;
            }
            if (networkDeviceBean.isIotDevice()) {
                q3(networkDeviceBean);
            } else {
                p3(networkDeviceBean);
            }
        }
    }

    private void o4() {
        Snackbar p10 = TPSnackBar.p(this.S.getRoot(), n3(), new k5(this));
        this.f72600x1 = p10;
        com.tplink.design.extentions.f.j(p10);
    }

    private void p3(NetworkDeviceBean networkDeviceBean) {
        Intent intent = new Intent(this, ClientDetailActivity.class);
        Bundle bundle = new Bundle();
        if (networkDeviceBean != null && networkDeviceBean.getClientBean() != null) {
            bundle.putSerializable("client", networkDeviceBean.getClientBean());
            bundle.putSerializable(com.tplink.tpm5.util.extensions.b.f79475b, networkDeviceBean.getClientBean().getMac());
            bundle.putBoolean("is_blocked", networkDeviceBean.isBlocked());
            bundle.putBoolean("is_camera_blocked", networkDeviceBean.isCameraSecurityBlocked());
            bundle.putBoolean("is_linked_to_agent_device", networkDeviceBean.isLinkedAgentDevice());
            if (networkDeviceBean.getClientBean().isFirstConnected() != null) {
                bundle.putBoolean("client_new_label", networkDeviceBean.getClientBean().isFirstConnected().booleanValue());
            }
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    private void p4() {
        String str;
        if (this.Y == null) {
            e1 e1Var = new e1(new ArrayList(), this);
            this.Y = e1Var;
            e1Var.z(new h5(this));
        }
        if (this.X == null) {
            TPModalSearchView<NetworkDeviceBean> tPModalSearchView = new TPModalSearchView<>();
            this.X = tPModalSearchView;
            tPModalSearchView.H0(R.mipmap.mp_ill_list_empty);
            this.X.I0(getString(R.string.search_empty_text));
            this.X.B0(R.drawable.mp_svg_nav_arrow_start);
            this.X.A0(R.string.talkback_back);
            this.X.V0(h.e(getResources(), R.color.tpds_text_color_primary, getTheme()));
            this.X.J0(h.e(getResources(), R.color.tpds_text_color_secondary, getTheme()));
            this.X.E0(R.drawable.abc_ic_clear_material);
            if (this.f72598i1) {
                str = String.format("%s, %s", new Object[]{getString(R.string.device_clients_name_title), getString(R.string.common_mac)});
            } else {
                str = String.format("%s, %s, %s", new Object[]{getString(R.string.device_clients_name_title), getString(R.string.common_ip), getString(R.string.common_mac)});
            }
            this.X.L0(str);
            this.X.P0(this.Y);
            this.X.K0(new i5(this));
            this.X.N0(new b());
        }
        this.X.show(B0(), "clientSearchView");
        p.t().n2(this.f72598i1);
    }

    private void q3(NetworkDeviceBean networkDeviceBean) {
        Intent intent = new Intent(this, SmartClientDetailActivity.class);
        Bundle bundle = new Bundle();
        if (networkDeviceBean != null && networkDeviceBean.getIotClient() != null) {
            bundle.putSerializable("iot_device", networkDeviceBean.getIotClient());
            bundle.putBoolean("is_blocked", networkDeviceBean.isBlocked());
            bundle.putBoolean("is_camera_blocked", networkDeviceBean.isCameraSecurityBlocked());
            if (networkDeviceBean.getIotClient().isFirstConnected() != null) {
                bundle.putBoolean("client_new_label", networkDeviceBean.getIotClient().isFirstConnected().booleanValue());
            }
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    private void q4() {
        o3 o3Var = (o3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o3.class);
        this.Q = o3Var;
        o3Var.R0(this.f72598i1);
        this.Q.z0().j(this, new p4(this));
        this.Q.E0().j(this, new a5(this));
        this.Q.C0().j(this, new l5(this));
        this.Q.y0().j(this, new o5(this));
        this.Q.w0().j(this, new p5(this));
        this.Q.G0().j(this, new q5(this));
        this.Q.I0().j(this, new r5(this));
        this.Q.H0().j(this, new s5(this));
        this.Q.D0().j(this, new t5(this));
    }

    /* access modifiers changed from: private */
    public void r3(Integer num) {
        g7.b bVar;
        Runnable w4Var;
        long j10;
        if (num != null) {
            int intValue = num.intValue();
            int i10 = R.string.client_offline_clients_title;
            if (intValue == 1) {
                this.Q.G2();
                this.S.f82252f.w();
                this.S.f82248b.getTitleLoading().setVisibility(4);
                StringBuilder sb2 = new StringBuilder();
                if (!this.f72598i1) {
                    i10 = R.string.dashboard_network_online_clients;
                }
                sb2.append(getString(i10));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(this.f72597b1.size())}));
                this.S.f82248b.getTitle().setText(sb2.toString());
                this.S.f82248b.announceForAccessibility(getString(R.string.client_list_refresh_complete_announce));
                this.W.U(false);
                return;
            }
            if (num.intValue() == -1) {
                this.S.f82248b.getTitleLoading().setVisibility(0);
                TextView title = this.S.f82248b.getTitle();
                if (!this.f72598i1) {
                    i10 = R.string.dashboard_network_online_clients;
                }
                title.setText(i10);
                bVar = this.M;
                w4Var = new v4(this);
                j10 = 8000;
            } else if (num.intValue() == -2) {
                this.S.f82248b.getTitleLoading().setVisibility(4);
                StringBuilder sb3 = new StringBuilder();
                if (!this.f72598i1) {
                    i10 = R.string.dashboard_network_online_clients;
                }
                sb3.append(getString(i10));
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb3.append(getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(this.f72597b1.size())}));
                this.S.f82248b.getTitle().setText(sb3.toString());
                bVar = this.M;
                w4Var = new w4(this);
                j10 = 1000;
            } else {
                return;
            }
            bVar.postDelayed(w4Var, j10);
            this.S.f82248b.announceForAccessibility(getString(R.string.client_list_refreshing_announce));
            this.W.U(true);
        }
    }

    /* access modifiers changed from: private */
    public void r4(kj.d dVar) {
        if (dVar != null && dVar.c() != null && this.f72599v1 != null) {
            List<NetworkDeviceBean> a10 = this.f72598i1 ? dVar.a() : dVar.b();
            this.f72597b1.clear();
            if (a10 != null) {
                this.f72597b1.addAll(a10);
            }
            boolean isEmpty = this.f72597b1.isEmpty();
            this.S.f82248b.getAction().setVisibility(isEmpty ? 8 : 0);
            if (this.S.f82248b.getTitleLoading().getVisibility() != 0) {
                StringBuilder sb2 = new StringBuilder();
                boolean z10 = this.f72598i1;
                int i10 = R.string.client_offline_clients_title;
                sb2.append(getString(z10 ? R.string.client_offline_clients_title : R.string.dashboard_network_online_clients));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(this.f72597b1.size())}));
                this.S.f82248b.getTitle().setText(sb2.toString());
                TextView title = this.S.f82248b.getTitle();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f72597b1.size());
                sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (!this.f72598i1) {
                    i10 = R.string.dashboard_network_online_clients;
                }
                sb3.append(getString(i10));
                title.setContentDescription(sb3.toString());
            }
            ArrayList arrayList = new ArrayList(dVar.c());
            if (isEmpty) {
                arrayList.clear();
                ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
                clientCategoryBean.k(true);
                arrayList.add(clientCategoryBean);
            }
            if (!this.f72598i1) {
                int size = dVar.a() == null ? 0 : dVar.a().size();
                ClientCategoryBean clientCategoryBean2 = new ClientCategoryBean();
                clientCategoryBean2.n(size);
                clientCategoryBean2.m(true);
                arrayList.add(clientCategoryBean2);
            }
            this.W.K(arrayList, this.f72599v1.intValue(), this.f72598i1, (Boolean) null);
            if (this.S.f82249c.getVisibility() == 0) {
                this.S.f82249c.setLoading(false);
                this.S.f82249c.setVisibility(8);
                this.S.f82251e.setVisibility(0);
                this.M.postDelayed(new g4(this), 100);
            }
        }
    }

    private void s3(boolean z10) {
        if (this.Q.P0()) {
            this.S.f82252f.setVisibility(0);
            this.S.f82250d.getRoot().setVisibility(8);
            if (this.Q.f1()) {
                return;
            }
            if (z10 || this.Q.m1()) {
                o4();
                this.Q.b3(z10);
                return;
            }
            return;
        }
        this.S.f82252f.setVisibility(8);
        this.S.f82250d.getRoot().setVisibility(0);
        if (this.Q.p1()) {
            this.S.f82250d.f86720e.setVisibility(0);
        } else {
            this.S.f82250d.f86720e.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void s4(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            this.S.f82257k.setVisibility(8);
        } else if (this.S.f82257k.getVisibility() != 0) {
            this.S.f82257k.setVisibility(0);
            g.g(this.S.f82254h).g();
            this.S.f82254h.setOnClickListener(new m5(this));
            this.S.f82255i.setOnClickListener(new n5(this));
        }
    }

    private void t3() {
        boolean z10 = this.f72598i1;
        int i10 = R.string.client_offline_clients_title;
        l2(z10 ? R.string.client_offline_clients_title : R.string.blacklist_add_client);
        this.S.f82252f.P(new n4(this));
        y0 y0Var = new y0(this, this.Q.n1());
        this.W = y0Var;
        this.S.f82253g.setAdapter(y0Var);
        this.W.S(new a());
        this.W.J(new o4(this));
        TextView title = this.S.f82248b.getTitle();
        if (!this.f72598i1) {
            i10 = R.string.dashboard_network_online_clients;
        }
        title.setText(i10);
        this.S.f82250d.f86719d.setOnClickListener(new q4(this));
        this.S.f82250d.f86720e.setOnClickListener(new r4(this));
        this.S.f82248b.getAction().setOnClickListener(new s4(this));
        this.S.f82249c.setLoading(true);
        g.g(this.S.f82248b.getAction()).g().r(new t4(this));
        g.g(this.S.f82248b.getTitle()).t();
    }

    private void t4() {
        p.t().k2(this.f72599v1.intValue(), this.f72597b1.size(), this.f72598i1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        n4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3() {
        r3(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3() {
        if (this.S.f82252f.g0()) {
            this.S.f82252f.w();
            r3(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$initView$10", new Object[]{view}))) {
            n4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$initView$11", new Object[]{view}))) {
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f72601y1 == null) {
            this.f72601y1 = new c();
        }
        if (!this.f72601y1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientListActivity", "lambda$initView$12", new Object[]{view})) && this.f72599v1 != null) {
            k4();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q4();
        t3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        int i10;
        if (this.Q.s1()) {
            getMenuInflater().inflate(R.menu.common_whitelist, menu);
            i10 = R.id.common_white;
        } else {
            getMenuInflater().inflate(R.menu.common_blacklist, menu);
            i10 = R.id.common_block;
        }
        MenuItem findItem = menu.findItem(i10);
        MenuItem findItem2 = menu.findItem(R.id.common_clear);
        boolean z10 = true;
        findItem.setVisible(!this.f72598i1 && ((this.Q.U0() && !this.Q.T0()) || this.Q.s1()));
        if (!this.f72598i1 || this.Q.c1() || !this.Q.Y0()) {
            z10 = false;
        }
        findItem2.setVisible(z10);
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        g7.b bVar = this.M;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages((Object) null);
        }
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Class cls;
        if (menuItem.getItemId() == R.id.common_white || menuItem.getItemId() == R.id.common_block) {
            if (this.Q.s1()) {
                p.t().f2(true);
                cls = ClientAccessControlActivity.class;
            } else {
                p.t().f2(false);
                cls = ClientBlockListActivity.class;
            }
            K1(cls);
            return true;
        } else if (menuItem.getItemId() == R.id.common_search) {
            p4();
            return true;
        } else if (menuItem.getItemId() != R.id.common_clear) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            j4();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        this.Q.L2();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.Q.w2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        h1 c10 = h1.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f72598i1 = extras.getBoolean(com.tplink.tpm5.util.extensions.b.f79482i, false);
        }
    }
}
