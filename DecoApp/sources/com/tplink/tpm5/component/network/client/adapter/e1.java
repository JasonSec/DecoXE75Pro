package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.j;
import com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ub.b;
import ub.c;

public class e1 extends b<NetworkDeviceBean> {

    /* renamed from: f  reason: collision with root package name */
    private final List<NetworkDeviceBean> f72241f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f72242g;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f72243h;

    public static class a extends j.b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f72244c = "priority";

        /* renamed from: d  reason: collision with root package name */
        private static final String f72245d = "client_type";

        /* renamed from: e  reason: collision with root package name */
        private static final String f72246e = "name";

        /* renamed from: f  reason: collision with root package name */
        private static final String f72247f = "client_ip";

        /* renamed from: g  reason: collision with root package name */
        private static final String f72248g = "client_mac";

        /* renamed from: h  reason: collision with root package name */
        private static final String f72249h = "signal_level";

        /* renamed from: i  reason: collision with root package name */
        private static final String f72250i = "space_id";

        /* renamed from: a  reason: collision with root package name */
        private final List<NetworkDeviceBean> f72251a;

        /* renamed from: b  reason: collision with root package name */
        private final List<NetworkDeviceBean> f72252b;

        public a(List<NetworkDeviceBean> list, List<NetworkDeviceBean> list2) {
            this.f72251a = list;
            this.f72252b = list2;
        }

        public boolean a(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f72251a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f72252b.get(i11);
            return i10 == i11 && Objects.equals(networkDeviceBean.getName(), networkDeviceBean2.getName()) && Objects.equals(networkDeviceBean.getNameWithColor(), networkDeviceBean2.getNameWithColor()) && Objects.equals(networkDeviceBean.getIp(), networkDeviceBean2.getIp()) && Objects.equals(networkDeviceBean.getIpWithColor(), networkDeviceBean2.getIpWithColor()) && Objects.equals(networkDeviceBean.getMacWithColor(), networkDeviceBean2.getMacWithColor()) && Objects.equals(networkDeviceBean.getClientType(), networkDeviceBean2.getClientType()) && networkDeviceBean.isEnablePriority() == networkDeviceBean2.isEnablePriority() && networkDeviceBean.isCameraSecurityBlocked() == networkDeviceBean2.isCameraSecurityBlocked() && networkDeviceBean.isSpeedLimitEnabled() == networkDeviceBean2.isSpeedLimitEnabled() && networkDeviceBean.isBlocked() == networkDeviceBean2.isBlocked() && Objects.equals(networkDeviceBean.getSpaceId(), networkDeviceBean2.getSpaceId()) && networkDeviceBean.getSignalLevel() == networkDeviceBean2.getSignalLevel();
        }

        public boolean b(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f72251a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f72252b.get(i11);
            if (!(i10 != i11 || networkDeviceBean == null || networkDeviceBean2 == null)) {
                if (networkDeviceBean.isIotDevice() && networkDeviceBean2.isIotDevice()) {
                    return networkDeviceBean.getIotClient().isSameClient(networkDeviceBean2.getIotClient());
                }
                if (!networkDeviceBean.isIotDevice() && !networkDeviceBean2.isIotDevice()) {
                    return Objects.equals(networkDeviceBean.getMac(), networkDeviceBean2.getMac());
                }
            }
            return false;
        }

        @Nullable
        public Object c(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f72251a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f72252b.get(i11);
            Bundle bundle = new Bundle();
            if (!(networkDeviceBean == null || networkDeviceBean2 == null)) {
                if (!Objects.equals(networkDeviceBean.getClientType(), networkDeviceBean2.getClientType())) {
                    bundle.putString("client_type", networkDeviceBean2.getClientType());
                }
                if (!Objects.equals(networkDeviceBean.getIp(), networkDeviceBean2.getIp()) || !Objects.equals(networkDeviceBean.getIpWithColor(), networkDeviceBean2.getIpWithColor())) {
                    bundle.putString(f72247f, networkDeviceBean2.getIp());
                }
                if (!Objects.equals(networkDeviceBean.getMac(), networkDeviceBean2.getMac()) || !Objects.equals(networkDeviceBean.getMacWithColor(), networkDeviceBean2.getMacWithColor())) {
                    bundle.putString("client_mac", networkDeviceBean2.getMac());
                }
                if (!(networkDeviceBean.isCameraSecurityBlocked() == networkDeviceBean2.isCameraSecurityBlocked() && networkDeviceBean.isEnablePriority() == networkDeviceBean2.isEnablePriority() && networkDeviceBean.isSpeedLimitEnabled() == networkDeviceBean2.isSpeedLimitEnabled() && networkDeviceBean.isBlocked() == networkDeviceBean2.isBlocked())) {
                    bundle.putBoolean(f72244c, networkDeviceBean2.isEnablePriority());
                }
                if (!Objects.equals(networkDeviceBean.getName(), networkDeviceBean2.getName()) || !Objects.equals(networkDeviceBean.getNameWithColor(), networkDeviceBean2.getNameWithColor())) {
                    bundle.putString(f72246e, networkDeviceBean2.getName());
                }
                if (networkDeviceBean.getSignalLevel() != networkDeviceBean2.getSignalLevel()) {
                    bundle.putInt(f72249h, networkDeviceBean2.getSignalLevel());
                }
                if (networkDeviceBean.getSpaceId() != null && !networkDeviceBean.getSpaceId().equals(networkDeviceBean2.getSpaceId())) {
                    bundle.putString(f72250i, networkDeviceBean2.getSpaceId());
                }
            }
            return bundle;
        }

        public int d() {
            return this.f72252b.size();
        }

        public int e() {
            return this.f72251a.size();
        }
    }

    public e1(List<NetworkDeviceBean> list, Context context) {
        super(list, (b.c) null);
        ArrayList arrayList = new ArrayList();
        this.f72241f = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
        this.f72242g = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(com.tplink.design.list.TPListItemView r5, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r6) {
        /*
            r4 = this;
            boolean r0 = r6.isIotDevice()
            if (r0 == 0) goto L_0x001e
            boolean r0 = r6.isOnline()
            if (r0 == 0) goto L_0x0015
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.getIotClient()
            int r0 = com.tplink.tpm5.util.extensions.b.z(r0)
            goto L_0x0035
        L_0x0015:
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.getIotClient()
            int r0 = com.tplink.tpm5.util.extensions.b.B(r0)
            goto L_0x0035
        L_0x001e:
            boolean r0 = r6.isOnline()
            if (r0 == 0) goto L_0x002d
            java.lang.String r0 = r6.getClientType()
            int r0 = com.tplink.tpm5.util.extensions.b.q(r0)
            goto L_0x0035
        L_0x002d:
            java.lang.String r0 = r6.getClientType()
            int r0 = com.tplink.tpm5.util.extensions.b.r(r0)
        L_0x0035:
            r5.setStartIcon((int) r0)
            boolean r0 = r6.isBlocked()
            if (r0 == 0) goto L_0x0048
            android.content.Context r6 = r4.f72242g
            r0 = 2131233246(0x7f0809de, float:1.8082624E38)
        L_0x0043:
            android.graphics.drawable.Drawable r6 = e.a.b(r6, r0)
            goto L_0x006d
        L_0x0048:
            boolean r0 = r6.isCameraSecurityBlocked()
            if (r0 == 0) goto L_0x0054
            android.content.Context r6 = r4.f72242g
            r0 = 2131233658(0x7f080b7a, float:1.808346E38)
            goto L_0x0043
        L_0x0054:
            boolean r0 = r6.isEnablePriority()
            if (r0 == 0) goto L_0x0060
            android.content.Context r6 = r4.f72242g
            r0 = 2131234027(0x7f080ceb, float:1.8084208E38)
            goto L_0x0043
        L_0x0060:
            boolean r6 = r6.isSpeedLimitEnabled()
            if (r6 == 0) goto L_0x006c
            android.content.Context r6 = r4.f72242g
            r0 = 2131234026(0x7f080cea, float:1.8084206E38)
            goto L_0x0043
        L_0x006c:
            r6 = 0
        L_0x006d:
            if (r6 == 0) goto L_0x008e
            android.graphics.drawable.LayerDrawable r0 = new android.graphics.drawable.LayerDrawable
            r1 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            android.widget.ImageView r2 = r5.getStartIcon()
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            r3 = 0
            r1[r3] = r2
            r2 = 1
            r1[r2] = r6
            r0.<init>(r1)
            r6 = 8388693(0x800055, float:1.1755063E-38)
            r0.setLayerGravity(r2, r6)
            r5.setStartIcon((android.graphics.drawable.Drawable) r0)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.e1.A(com.tplink.design.list.TPListItemView, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean):void");
    }

    private void C(NetworkDeviceBean networkDeviceBean, TPListItemView tPListItemView) {
        LinkedDeviceBean linkedDeviceInfo = (!networkDeviceBean.isIotDevice() || networkDeviceBean.getIotClient() == null) ? networkDeviceBean.getClientBean() != null ? networkDeviceBean.getClientBean().getLinkedDeviceInfo() : null : x.n(networkDeviceBean.getIotClient().getLinked_device_info());
        if (linkedDeviceInfo == null || r(linkedDeviceInfo) == -1) {
            tPListItemView.getEndIcon().setVisibility(8);
            return;
        }
        tPListItemView.getEndIcon().setImageResource(r(linkedDeviceInfo));
        tPListItemView.getEndIcon().setVisibility(0);
    }

    private String o(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null) {
            return "";
        }
        LinkedDeviceBean linkedDeviceInfo = (!networkDeviceBean.isIotDevice() || networkDeviceBean.getIotClient() == null) ? networkDeviceBean.getClientBean() != null ? networkDeviceBean.getClientBean().getLinkedDeviceInfo() : null : x.n(networkDeviceBean.getIotClient().getLinked_device_info());
        if (linkedDeviceInfo == null) {
            return "";
        }
        if (linkedDeviceInfo.getConnectionType().contains(EnumConnectionType.WIRED)) {
            return this.f72242g.getString(R.string.client_list_connection_type_wired_label);
        }
        return g.s(this.f72242g.getString(R.string.client_list_connection_type_wireless_label), this.f72242g.getString(R.string.client_list_connection_signal_strength_label, new Object[]{Integer.valueOf(linkedDeviceInfo.getPrioritySignal())}));
    }

    private String p(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null || xd.b.i(networkDeviceBean.getIp())) {
            return "";
        }
        return g.t(new String[]{this.f72242g.getString(R.string.advanced_ip), networkDeviceBean.getIp()}, Boolean.TRUE);
    }

    private String q(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null || xd.b.i(networkDeviceBean.getMac())) {
            return "";
        }
        return g.t(new String[]{this.f72242g.getString(R.string.address_detail_mac_address), networkDeviceBean.getMac()}, Boolean.TRUE);
    }

    private int r(LinkedDeviceBean linkedDeviceBean) {
        Integer num = (Integer) com.tplink.tpm5.util.extensions.b.l(linkedDeviceBean).first;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    private void s(c cVar, int i10, Bundle bundle) {
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.T(R.id.item);
        NetworkDeviceBean networkDeviceBean = this.f72241f.get(i10);
        for (String next : bundle.keySet()) {
            next.hashCode();
            char c10 = 65535;
            switch (next.hashCode()) {
                case -1165461084:
                    if (next.equals("priority")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -173671634:
                    if (next.equals(AddressReservationFragment.f32368u)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3373707:
                    if (next.equals("name")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1102768859:
                    if (next.equals(com.tplink.tpm5.util.extensions.b.f79475b)) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    A(tPTwoLineItemView, networkDeviceBean);
                    break;
                case 1:
                    tPTwoLineItemView.setStartIcon(com.tplink.tpm5.util.extensions.b.r(networkDeviceBean.getClientType()));
                    break;
                case 2:
                    tPTwoLineItemView.setTitleText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(networkDeviceBean.getName(), networkDeviceBean.getClientType()), this.f72242g));
                    break;
                case 3:
                    tPTwoLineItemView.setContentText(networkDeviceBean.getMac());
                    break;
            }
        }
    }

    private void t(c cVar, int i10, Bundle bundle) {
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) cVar.T(R.id.item);
        NetworkDeviceBean networkDeviceBean = this.f72241f.get(i10);
        for (String next : bundle.keySet()) {
            next.hashCode();
            char c10 = 65535;
            switch (next.hashCode()) {
                case -1904089573:
                    if (next.equals("client_ip")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1165461084:
                    if (next.equals("priority")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -616575187:
                    if (next.equals("signal_level")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -173671634:
                    if (next.equals(AddressReservationFragment.f32368u)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3373707:
                    if (next.equals("name")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1102768859:
                    if (next.equals(com.tplink.tpm5.util.extensions.b.f79475b)) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    tPThreeLineItemView.getDetail().setText(networkDeviceBean.getIp());
                    break;
                case 1:
                    A(tPThreeLineItemView, networkDeviceBean);
                    break;
                case 2:
                    C(networkDeviceBean, tPThreeLineItemView);
                    break;
                case 3:
                    tPThreeLineItemView.setStartIcon(com.tplink.tpm5.util.extensions.b.q(networkDeviceBean.getClientType()));
                    break;
                case 4:
                    tPThreeLineItemView.setTitleText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(networkDeviceBean.getName(), networkDeviceBean.getClientType()), this.f72242g));
                    break;
                case 5:
                    tPThreeLineItemView.setContentText(networkDeviceBean.getMac());
                    break;
            }
        }
    }

    private void u(View view, NetworkDeviceBean networkDeviceBean) {
        g.g(view).r(new c1(this, networkDeviceBean)).h(new d1(this));
    }

    private boolean v(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.isIotDevice()) {
            return false;
        }
        return ExtensionsKt.C(this.f72242g, networkDeviceBean.getMac(), networkDeviceBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w(NetworkDeviceBean networkDeviceBean) {
        String[] strArr = new String[5];
        strArr[0] = networkDeviceBean.getName();
        strArr[1] = (!networkDeviceBean.isOnline() || !v(networkDeviceBean)) ? "" : this.f72242g.getString(R.string.client_list_me_label);
        strArr[2] = o(networkDeviceBean);
        strArr[3] = q(networkDeviceBean);
        strArr[4] = p(networkDeviceBean);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x() {
        return this.f72242g.getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    public void B(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList(list);
        if (this.f72241f.isEmpty() || list.isEmpty()) {
            this.f72241f.clear();
            this.f72241f.addAll(arrayList);
            notifyDataSetChanged();
            return;
        }
        j.c(new a(this.f72241f, arrayList), true).e(this);
        this.f72241f.clear();
        this.f72241f.addAll(arrayList);
    }

    public int getItemCount() {
        return this.f72241f.size();
    }

    public int getItemViewType(int i10) {
        return this.f72241f.get(i10).isOnline() ? 0 : 1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: com.tplink.design.list.TPThreeLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: com.tplink.design.list.TPTwoLineItemView} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0070, code lost:
        if (r8 != null) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00ca, code lost:
        if (r8 != null) goto L_0x00cc;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: h */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull ub.c r7, int r8) {
        /*
            r6 = this;
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r6.f72241f
            java.lang.Object r0 = r0.get(r8)
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r0 = (com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean) r0
            android.view.View r1 = r7.f13134a
            r1.setTag(r0)
            boolean r1 = r0.isOnline()
            r2 = 0
            r3 = 0
            r4 = 2131299840(0x7f090e00, float:1.8217693E38)
            r5 = 1
            android.view.View r7 = r7.T(r4)
            if (r1 == 0) goto L_0x0073
            com.tplink.design.list.TPThreeLineItemView r7 = (com.tplink.design.list.TPThreeLineItemView) r7
            r6.A(r7, r0)
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r1 = r6.f72241f
            int r1 = r1.size()
            int r1 = r1 - r5
            if (r8 >= r1) goto L_0x002c
            r3 = r5
        L_0x002c:
            r7.K(r3)
            android.widget.TextView r8 = r7.getTitle()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r1 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r3 = r0.getName()
            java.lang.String r4 = r0.getClientType()
            r1.<init>(r3, r4)
            android.content.Context r3 = r6.f72242g
            java.lang.String r1 = com.tplink.tpm5.util.extensions.b.n(r1, r3)
            r8.setText(r1)
            r6.C(r0, r7)
            java.lang.String r8 = r0.getMac()
            r7.setContentText((java.lang.String) r8)
            android.widget.TextView r8 = r7.getDetail()
            java.lang.String r1 = r0.getIp()
            r8.setText(r1)
            boolean r8 = r6.v(r0)
            if (r8 == 0) goto L_0x006b
            r8 = 2131953168(0x7f130610, float:1.95428E38)
            r7.setLabelText((int) r8)
            goto L_0x006e
        L_0x006b:
            r7.setLabelText((java.lang.String) r2)
        L_0x006e:
            android.view.View$OnClickListener r8 = r6.f72243h
            if (r8 == 0) goto L_0x00cf
            goto L_0x00cc
        L_0x0073:
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            r6.A(r7, r0)
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r1 = r6.f72241f
            int r1 = r1.size()
            int r1 = r1 - r5
            if (r8 >= r1) goto L_0x0082
            r3 = r5
        L_0x0082:
            r7.K(r3)
            r7.setLabelText((java.lang.String) r2)
            java.lang.String r8 = r0.getMac()
            r7.setContentText((java.lang.String) r8)
            android.widget.ImageView r8 = r7.getEndIcon()
            r1 = 8
            r8.setVisibility(r1)
            boolean r8 = r0.isIotDevice()
            if (r8 == 0) goto L_0x00a7
            com.tplink.apps.data.iot.client.model.base.IotClientBean r8 = r0.getIotClient()
            int r8 = com.tplink.tpm5.util.extensions.b.B(r8)
            goto L_0x00af
        L_0x00a7:
            java.lang.String r8 = r0.getClientType()
            int r8 = com.tplink.tpm5.util.extensions.b.r(r8)
        L_0x00af:
            r7.setStartIcon((int) r8)
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r8 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = r0.getClientType()
            r8.<init>(r1, r2)
            android.content.Context r1 = r6.f72242g
            java.lang.String r8 = com.tplink.tpm5.util.extensions.b.n(r8, r1)
            r7.setTitleText((java.lang.String) r8)
            android.view.View$OnClickListener r8 = r6.f72243h
            if (r8 == 0) goto L_0x00cf
        L_0x00cc:
            r7.setOnClickListener(r8)
        L_0x00cf:
            r6.u(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.e1.onBindViewHolder(ub.c, int):void");
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater;
        int i11;
        if (i10 == 0) {
            layoutInflater = LayoutInflater.from(viewGroup.getContext());
            i11 = R.layout.tpds_layout_list_item_three_line;
        } else {
            layoutInflater = LayoutInflater.from(viewGroup.getContext());
            i11 = R.layout.tpds_layout_list_item_two_line;
        }
        return c.S(layoutInflater.inflate(i11, viewGroup, false));
    }

    /* renamed from: y */
    public void onBindViewHolder(@NonNull c cVar, int i10, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            onBindViewHolder(cVar, i10);
            return;
        }
        Bundle bundle = (Bundle) list.get(0);
        if (getItemViewType(i10) == 0) {
            t(cVar, i10, bundle);
        } else {
            s(cVar, i10, bundle);
        }
        u(cVar.T(R.id.item), this.f72241f.get(i10));
    }

    public void z(View.OnClickListener onClickListener) {
        this.f72243h = onClickListener;
    }
}
