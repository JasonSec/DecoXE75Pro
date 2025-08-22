package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.fh;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class g extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73208a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f73209b;

    /* renamed from: c  reason: collision with root package name */
    private int f73210c = -1;

    /* renamed from: d  reason: collision with root package name */
    private final List<NetworkDeviceBean> f73211d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f73212e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnLongClickListener f73213f;

    public static class a extends j.b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f73214c = "priority";

        /* renamed from: d  reason: collision with root package name */
        private static final String f73215d = "client_type";

        /* renamed from: e  reason: collision with root package name */
        private static final String f73216e = "name";

        /* renamed from: f  reason: collision with root package name */
        private static final String f73217f = "download_speed";

        /* renamed from: g  reason: collision with root package name */
        private static final String f73218g = "upload_speed";

        /* renamed from: h  reason: collision with root package name */
        private static final String f73219h = "signal_level";

        /* renamed from: i  reason: collision with root package name */
        private static final String f73220i = "in_hnat";

        /* renamed from: j  reason: collision with root package name */
        private static final String f73221j = "space_id";

        /* renamed from: k  reason: collision with root package name */
        private static final String f73222k = "link_agent";

        /* renamed from: l  reason: collision with root package name */
        private static final String f73223l = "position";

        /* renamed from: m  reason: collision with root package name */
        private static final String f73224m = "client_connection";

        /* renamed from: a  reason: collision with root package name */
        private final List<NetworkDeviceBean> f73225a;

        /* renamed from: b  reason: collision with root package name */
        private final List<NetworkDeviceBean> f73226b;

        public a(List<NetworkDeviceBean> list, List<NetworkDeviceBean> list2) {
            this.f73225a = list;
            this.f73226b = list2;
        }

        private boolean f(NetworkDeviceBean networkDeviceBean, NetworkDeviceBean networkDeviceBean2) {
            if (networkDeviceBean.isIotDevice() && networkDeviceBean2.isIotDevice()) {
                return (networkDeviceBean2.getIotClient() == null || networkDeviceBean.getIotClient() == null || networkDeviceBean.getIotClient().isFirstConnected() == null || networkDeviceBean.getIotClient().isFirstConnected().equals(networkDeviceBean2.getIotClient().isFirstConnected())) ? false : true;
            }
            if (networkDeviceBean.isIotDevice() || networkDeviceBean2.isIotDevice()) {
                return false;
            }
            return (networkDeviceBean.getClientBean() == null || networkDeviceBean2.getClientBean() == null || networkDeviceBean.getClientBean().isFirstConnected() == null || networkDeviceBean.getClientBean().isFirstConnected().equals(networkDeviceBean2.getClientBean().isFirstConnected())) ? false : true;
        }

        public boolean a(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f73225a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f73226b.get(i11);
            if (networkDeviceBean.getName() != null && !networkDeviceBean.getName().equals(networkDeviceBean2.getName())) {
                return false;
            }
            if ((networkDeviceBean.getClientType() != null && !networkDeviceBean.getClientType().equals(networkDeviceBean2.getClientType())) || networkDeviceBean.getDownSpeed() != networkDeviceBean2.getDownSpeed() || networkDeviceBean.getUpSpeed() != networkDeviceBean2.getUpSpeed() || networkDeviceBean.isEnablePriority() != networkDeviceBean2.isEnablePriority() || networkDeviceBean.isCameraSecurityBlocked() != networkDeviceBean2.isCameraSecurityBlocked() || networkDeviceBean.isSpeedLimitEnabled() != networkDeviceBean2.isSpeedLimitEnabled() || networkDeviceBean.getInHnat() != networkDeviceBean2.getInHnat()) {
                return false;
            }
            if ((networkDeviceBean.getSpaceId() == null || networkDeviceBean.getSpaceId().equals(networkDeviceBean2.getSpaceId())) && networkDeviceBean.isBlocked() == networkDeviceBean2.isBlocked() && networkDeviceBean.getSignalLevel() == networkDeviceBean2.getSignalLevel() && networkDeviceBean.isLinkedAgentDevice() == networkDeviceBean2.isLinkedAgentDevice() && i10 != 1 && i11 != 1 && i10 != this.f73225a.size() - 1 && i11 != this.f73226b.size() - 1 && !f(networkDeviceBean, networkDeviceBean2)) {
                return (networkDeviceBean.isIotDevice() || networkDeviceBean2.isIotDevice() || networkDeviceBean2.getClientBean() == null || !networkDeviceBean2.getClientBean().diffClientDetailSettings(networkDeviceBean.getClientBean())) && i10 == i11;
            }
            return false;
        }

        public boolean b(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f73225a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f73226b.get(i11);
            return (!networkDeviceBean.isIotDevice() || !networkDeviceBean2.isIotDevice()) ? networkDeviceBean.getMac() != null && networkDeviceBean.getMac().equals(networkDeviceBean2.getMac()) : networkDeviceBean.getIotClient().isSameClient(networkDeviceBean2.getIotClient());
        }

        @Nullable
        public Object c(int i10, int i11) {
            NetworkDeviceBean networkDeviceBean = this.f73225a.get(i10);
            NetworkDeviceBean networkDeviceBean2 = this.f73226b.get(i11);
            Bundle bundle = new Bundle();
            if (!Objects.equals(networkDeviceBean.getClientType(), networkDeviceBean2.getClientType()) || !Objects.equals(networkDeviceBean.getCustomClientType(), networkDeviceBean2.getCustomClientType())) {
                bundle.putString("client_type", networkDeviceBean2.getClientType());
            }
            if (!(networkDeviceBean.isCameraSecurityBlocked() == networkDeviceBean2.isCameraSecurityBlocked() && networkDeviceBean.isEnablePriority() == networkDeviceBean2.isEnablePriority() && networkDeviceBean.isSpeedLimitEnabled() == networkDeviceBean2.isSpeedLimitEnabled() && networkDeviceBean.isBlocked() == networkDeviceBean2.isBlocked())) {
                bundle.putBoolean(f73214c, networkDeviceBean2.isEnablePriority());
            }
            if (networkDeviceBean.getName() != null && !networkDeviceBean.getName().equals(networkDeviceBean2.getName())) {
                bundle.putString(f73216e, networkDeviceBean2.getName());
            }
            if (networkDeviceBean.getDownSpeed() != networkDeviceBean2.getDownSpeed()) {
                bundle.putInt(f73217f, networkDeviceBean2.getDownSpeed());
            }
            if (networkDeviceBean.getUpSpeed() != networkDeviceBean2.getUpSpeed()) {
                bundle.putInt(f73218g, networkDeviceBean2.getUpSpeed());
            }
            if (networkDeviceBean.getInHnat() != networkDeviceBean2.getInHnat()) {
                bundle.putBoolean(f73220i, networkDeviceBean2.getInHnat());
            }
            if (networkDeviceBean.getSignalLevel() != networkDeviceBean2.getSignalLevel()) {
                bundle.putInt(f73219h, networkDeviceBean2.getSignalLevel());
            }
            if (networkDeviceBean.getSpaceId() != null && !networkDeviceBean.getSpaceId().equals(networkDeviceBean2.getSpaceId())) {
                bundle.putString(f73221j, networkDeviceBean2.getSpaceId());
            }
            if (networkDeviceBean.isLinkedAgentDevice() != networkDeviceBean2.isLinkedAgentDevice()) {
                bundle.putBoolean(f73222k, networkDeviceBean2.isLinkedAgentDevice());
            }
            if (i10 != i11) {
                bundle.putBoolean(f73223l, true);
            }
            if (f(networkDeviceBean, networkDeviceBean2)) {
                bundle.putBoolean(f73224m, true);
            }
            return bundle;
        }

        public int d() {
            return this.f73226b.size();
        }

        public int e() {
            return this.f73225a.size();
        }
    }

    static class b extends RecyclerView.a0 {
        fh I;

        b(fh fhVar) {
            super(fhVar.getRoot());
            this.I = fhVar;
        }
    }

    public g(Context context, boolean z10) {
        this.f73208a = context;
        this.f73209b = z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(com.tplink.tpm5.component.network.device.adapter.g.b r5, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r6) {
        /*
            r4 = this;
            boolean r0 = r6.isIotDevice()
            if (r0 == 0) goto L_0x000f
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r6.getIotClient()
            int r0 = com.tplink.tpm5.util.extensions.b.z(r0)
            goto L_0x0017
        L_0x000f:
            java.lang.String r0 = r6.getClientType()
            int r0 = com.tplink.tpm5.util.extensions.b.q(r0)
        L_0x0017:
            gk.fh r1 = r5.I
            com.tplink.design.list.TPTwoLineItemView r1 = r1.getRoot()
            r1.setStartIcon((int) r0)
            boolean r0 = r6.isBlocked()
            if (r0 == 0) goto L_0x0030
            android.content.Context r6 = r4.f73208a
            r0 = 2131233246(0x7f0809de, float:1.8082624E38)
        L_0x002b:
            android.graphics.drawable.Drawable r6 = e.a.b(r6, r0)
            goto L_0x0055
        L_0x0030:
            boolean r0 = r6.isCameraSecurityBlocked()
            if (r0 == 0) goto L_0x003c
            android.content.Context r6 = r4.f73208a
            r0 = 2131233658(0x7f080b7a, float:1.808346E38)
            goto L_0x002b
        L_0x003c:
            boolean r0 = r6.isEnablePriority()
            if (r0 == 0) goto L_0x0048
            android.content.Context r6 = r4.f73208a
            r0 = 2131234027(0x7f080ceb, float:1.8084208E38)
            goto L_0x002b
        L_0x0048:
            boolean r6 = r6.isSpeedLimitEnabled()
            if (r6 == 0) goto L_0x0054
            android.content.Context r6 = r4.f73208a
            r0 = 2131234026(0x7f080cea, float:1.8084206E38)
            goto L_0x002b
        L_0x0054:
            r6 = 0
        L_0x0055:
            if (r6 == 0) goto L_0x0082
            android.graphics.drawable.LayerDrawable r0 = new android.graphics.drawable.LayerDrawable
            r1 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            gk.fh r2 = r5.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.getRoot()
            android.widget.ImageView r2 = r2.getStartIcon()
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            r3 = 0
            r1[r3] = r2
            r2 = 1
            r1[r2] = r6
            r0.<init>(r1)
            r6 = 8388693(0x800055, float:1.1755063E-38)
            r0.setLayerGravity(r2, r6)
            gk.fh r5 = r5.I
            com.tplink.design.list.TPTwoLineItemView r5 = r5.getRoot()
            r5.setStartIcon((android.graphics.drawable.Drawable) r0)
        L_0x0082:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.g.A(com.tplink.tpm5.component.network.device.adapter.g$b, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean):void");
    }

    private void B(b bVar, NetworkDeviceBean networkDeviceBean) {
        String str;
        String str2;
        if (networkDeviceBean.isLinkedAgentDevice()) {
            bVar.I.getRoot().setContentText((String) null);
            return;
        }
        if (networkDeviceBean.getDownSpeed() < 0) {
            str = this.f73208a.getString(R.string.common_speed_no_info);
        } else {
            str = this.f73208a.getString(FlowUnitUtils.o(networkDeviceBean.getDownSpeed()), new Object[]{FlowUnitUtils.n((double) networkDeviceBean.getDownSpeed())});
        }
        SpannableStringBuilder y10 = d.H().y(this.f73208a, str, R.drawable.svg_network_download, true);
        if (networkDeviceBean.getUpSpeed() < 0) {
            str2 = this.f73208a.getString(R.string.common_speed_no_info);
        } else {
            str2 = this.f73208a.getString(FlowUnitUtils.o(networkDeviceBean.getUpSpeed()), new Object[]{FlowUnitUtils.n((double) networkDeviceBean.getUpSpeed())});
        }
        bVar.I.getRoot().setContentText((CharSequence) y10.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(d.H().y(this.f73208a, str2, R.drawable.svg_network_upload, true)));
        TextView content = bVar.I.getRoot().getContent();
        Context context = this.f73208a;
        Object[] objArr = {q7.t(context, str)};
        Context context2 = this.f73208a;
        content.setContentDescription(com.tplink.design.util.accessibility.g.s(context.getString(R.string.client_list_connection_download_speed_label, objArr), context2.getString(R.string.client_list_connection_upload_speed_label, new Object[]{q7.t(context2, str2)})));
    }

    private void C(b bVar, NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.getInHnat()) {
            d H = d.H();
            Context context = this.f73208a;
            bVar.I.getRoot().setContentText((CharSequence) H.y(context, context.getString(R.string.network_device_speeding_up), R.mipmap.ic_speeding_up, true));
            bVar.I.getRoot().getContent().setContentDescription(this.f73208a.getString(R.string.network_device_speeding_up));
            return;
        }
        B(bVar, networkDeviceBean);
    }

    private void i(TPTwoLineItemView tPTwoLineItemView) {
        if (tPTwoLineItemView.findViewById(this.f73210c) == null) {
            TextView textView = new TextView(tPTwoLineItemView.getContext());
            int generateViewId = View.generateViewId();
            this.f73210c = generateViewId;
            textView.setId(generateViewId);
            textView.setTextAppearance(nk.b.c(tPTwoLineItemView.getContext().getTheme(), R.attr.textAppearanceBody2));
            textView.setLayoutParams(new ConstraintLayout.b(tPTwoLineItemView.getLabel().getLayoutParams()));
            textView.setText(R.string.common_new);
            textView.setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
            textView.setTextColor(ContextCompat.getColor(this.f73208a, nk.b.c(tPTwoLineItemView.getContext().getTheme(), R.attr.colorOnLabelSecondaryContainer)));
            ConstraintLayout constraintLayout = (ConstraintLayout) tPTwoLineItemView.findViewById(R.id.title_group);
            constraintLayout.addView(textView);
            c cVar = new c();
            cVar.H(constraintLayout);
            cVar.K(textView.getId(), 3, R.id.label, 3);
            cVar.K(textView.getId(), 4, R.id.label, 4);
            cVar.L(textView.getId(), 6, R.id.label, 7, 8);
            cVar.K(textView.getId(), 7, R.id.title_group, 7);
            cVar.K(R.id.label, 7, textView.getId(), 6);
            cVar.r(constraintLayout);
            tPTwoLineItemView.setActionMode(0);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j(com.tplink.tpm5.component.network.device.adapter.g.b r5, android.os.Bundle r6, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r7, int r8) {
        /*
            r4 = this;
            java.util.Set r6 = r6.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0008:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00f4
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r0.hashCode()
            r2 = 0
            switch(r1) {
                case -1345508215: goto L_0x007a;
                case -1165461084: goto L_0x0070;
                case -616575187: goto L_0x0065;
                case -173671634: goto L_0x005b;
                case 3373707: goto L_0x0051;
                case 747804969: goto L_0x0047;
                case 987342288: goto L_0x003d;
                case 1168962176: goto L_0x0033;
                case 1579688914: goto L_0x0028;
                case 1938754195: goto L_0x001e;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0084
        L_0x001e:
            java.lang.String r1 = "in_hnat"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 5
            goto L_0x0085
        L_0x0028:
            java.lang.String r1 = "client_connection"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 8
            goto L_0x0085
        L_0x0033:
            java.lang.String r1 = "link_agent"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 6
            goto L_0x0085
        L_0x003d:
            java.lang.String r1 = "download_speed"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 3
            goto L_0x0085
        L_0x0047:
            java.lang.String r1 = "position"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 7
            goto L_0x0085
        L_0x0051:
            java.lang.String r1 = "name"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 2
            goto L_0x0085
        L_0x005b:
            java.lang.String r1 = "client_type"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 1
            goto L_0x0085
        L_0x0065:
            java.lang.String r1 = "signal_level"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 9
            goto L_0x0085
        L_0x0070:
            java.lang.String r1 = "priority"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = r2
            goto L_0x0085
        L_0x007a:
            java.lang.String r1 = "upload_speed"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0084
            r0 = 4
            goto L_0x0085
        L_0x0084:
            r0 = -1
        L_0x0085:
            switch(r0) {
                case 0: goto L_0x00ef;
                case 1: goto L_0x00d8;
                case 2: goto L_0x00ae;
                case 3: goto L_0x00a9;
                case 4: goto L_0x00a9;
                case 5: goto L_0x00a9;
                case 6: goto L_0x00a9;
                case 7: goto L_0x00a0;
                case 8: goto L_0x009b;
                default: goto L_0x0088;
            }
        L_0x0088:
            gk.fh r0 = r5.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.getRoot()
            android.widget.ImageView r0 = r0.getEndIcon()
            int r1 = r7.getSignalLevel()
            int r1 = com.tplink.tpm5.util.extensions.b.E(r1)
            goto L_0x00ea
        L_0x009b:
            r4.z(r5, r7)
            goto L_0x0008
        L_0x00a0:
            int r0 = r4.getItemCount()
            com.tplink.tpm5.util.extensions.ExtensionsKt.U(r5, r8, r0, r2)
            goto L_0x0008
        L_0x00a9:
            r4.x(r5, r7)
            goto L_0x0008
        L_0x00ae:
            gk.fh r0 = r5.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.getRoot()
            android.widget.TextView r0 = r0.getTitle()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r1 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r2 = r7.getName()
            java.lang.String r3 = r7.getClientType()
            r1.<init>(r2, r3)
            gk.fh r2 = r5.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            java.lang.String r1 = com.tplink.tpm5.util.extensions.b.n(r1, r2)
            r0.setText(r1)
            goto L_0x0008
        L_0x00d8:
            gk.fh r0 = r5.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.getRoot()
            android.widget.ImageView r0 = r0.getStartIcon()
            java.lang.String r1 = r7.getClientType()
            int r1 = com.tplink.tpm5.util.extensions.b.q(r1)
        L_0x00ea:
            r0.setImageResource(r1)
            goto L_0x0008
        L_0x00ef:
            r4.A(r5, r7)
            goto L_0x0008
        L_0x00f4:
            gk.fh r6 = r5.I
            com.tplink.design.list.TPTwoLineItemView r6 = r6.getRoot()
            com.tplink.design.util.accessibility.d r6 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.tpm5.component.network.device.adapter.c r8 = new com.tplink.tpm5.component.network.device.adapter.c
            r8.<init>(r4, r5, r7)
            com.tplink.design.util.accessibility.d r5 = r6.r(r8)
            com.tplink.tpm5.component.network.device.adapter.d r6 = new com.tplink.tpm5.component.network.device.adapter.d
            r6.<init>(r4)
            r5.h(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.g.j(com.tplink.tpm5.component.network.device.adapter.g$b, android.os.Bundle, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean, int):void");
    }

    private String k(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null) {
            return "";
        }
        LinkedDeviceBean linkedDeviceInfo = (!networkDeviceBean.isIotDevice() || networkDeviceBean.getIotClient() == null) ? networkDeviceBean.getClientBean() != null ? networkDeviceBean.getClientBean().getLinkedDeviceInfo() : null : x.n(networkDeviceBean.getIotClient().getLinked_device_info());
        if (linkedDeviceInfo == null) {
            return "";
        }
        if (linkedDeviceInfo.getConnectionType().contains(EnumConnectionType.WIRED)) {
            return this.f73208a.getString(R.string.client_list_connection_type_wired_label);
        }
        return com.tplink.design.util.accessibility.g.s(this.f73208a.getString(R.string.client_list_connection_type_wireless_label), this.f73208a.getString(R.string.client_list_connection_signal_strength_label, new Object[]{Integer.valueOf(linkedDeviceInfo.getPrioritySignal())}));
    }

    /* access modifiers changed from: private */
    @NonNull
    /* renamed from: l */
    public String r(b bVar, NetworkDeviceBean networkDeviceBean) {
        TextView textView = (TextView) bVar.I.getRoot().findViewById(this.f73210c);
        String str = "";
        String string = (textView == null || textView.getVisibility() != 0) ? str : this.f73208a.getString(R.string.client_list_new_label);
        String[] strArr = new String[6];
        strArr[0] = networkDeviceBean.getName();
        strArr[1] = (!networkDeviceBean.isOnline() || !o(networkDeviceBean)) ? str : this.f73208a.getString(R.string.client_list_me_label);
        strArr[2] = string;
        if (networkDeviceBean.isEnablePriority()) {
            str = this.f73208a.getString(R.string.device_clients_ai_chose);
        }
        strArr[3] = str;
        strArr[4] = k(networkDeviceBean);
        CharSequence contentDescription = bVar.I.getRoot().getContent().getContentDescription();
        TextView content = bVar.I.getRoot().getContent();
        strArr[5] = (contentDescription != null ? content.getContentDescription() : content.getText()).toString();
        return com.tplink.design.util.accessibility.g.s(strArr);
    }

    public static int m(LinkedDeviceBean linkedDeviceBean) {
        Integer num = (Integer) com.tplink.tpm5.util.extensions.b.l(linkedDeviceBean).first;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    private void n(b bVar, NetworkDeviceBean networkDeviceBean) {
        A(bVar, networkDeviceBean);
        bVar.I.getRoot().getTitle().setText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(networkDeviceBean.getName(), networkDeviceBean.getClientType()), bVar.I.getRoot().getContext()));
        LinkedDeviceBean linkedDeviceInfo = (!networkDeviceBean.isIotDevice() || networkDeviceBean.getIotClient() == null) ? networkDeviceBean.getClientBean() != null ? networkDeviceBean.getClientBean().getLinkedDeviceInfo() : null : x.n(networkDeviceBean.getIotClient().getLinked_device_info());
        if (linkedDeviceInfo == null || m(linkedDeviceInfo) == -1) {
            bVar.I.getRoot().getEndIcon().setVisibility(8);
        } else {
            bVar.I.getRoot().getEndIcon().setImageResource(m(linkedDeviceInfo));
            bVar.I.getRoot().getEndIcon().setVisibility(0);
        }
        if (this.f73209b) {
            bVar.I.getRoot().getContent().setVisibility(0);
            x(bVar, networkDeviceBean);
        } else {
            bVar.I.getRoot().getContent().setVisibility(8);
        }
        ClientBean clientBean = networkDeviceBean.getClientBean();
        IotClientBean iotClient = networkDeviceBean.getIotClient();
        if (o(networkDeviceBean)) {
            bVar.I.getRoot().setLabelText((int) R.string.common_me);
            if (clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) {
                i(bVar.I.getRoot());
                com.tplink.design.util.accessibility.g.g(bVar.I.getRoot()).r(new e(this, bVar, networkDeviceBean)).h(new f(this));
            }
        } else if ((clientBean == null || !Boolean.TRUE.equals(clientBean.isFirstConnected())) && (!networkDeviceBean.isIotDevice() || iotClient == null || !Boolean.TRUE.equals(iotClient.isFirstConnected()))) {
            bVar.I.getRoot().setLabelText((String) null);
        } else {
            bVar.I.getRoot().setLabelText((int) R.string.common_new);
            bVar.I.getRoot().getLabel().setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
            TextView label = bVar.I.getRoot().getLabel();
            Context context = this.f73208a;
            label.setTextColor(ContextCompat.getColor(context, nk.b.c(context.getTheme(), R.attr.colorOnLabelSecondaryContainer)));
        }
        w(bVar.I.getRoot());
        com.tplink.design.util.accessibility.g.g(bVar.I.getRoot()).r(new e(this, bVar, networkDeviceBean)).h(new f(this));
    }

    private boolean o(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.isIotDevice()) {
            return false;
        }
        return ExtensionsKt.C(this.f73208a, networkDeviceBean.getMac(), networkDeviceBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q() {
        return this.f73208a.getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s() {
        return this.f73208a.getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    private void w(TPTwoLineItemView tPTwoLineItemView) {
        TextView textView = (TextView) tPTwoLineItemView.findViewById(this.f73210c);
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void x(b bVar, NetworkDeviceBean networkDeviceBean) {
        if (!networkDeviceBean.isIotDevice() || networkDeviceBean.getDownSpeed() >= 0 || networkDeviceBean.getUpSpeed() >= 0) {
            C(bVar, networkDeviceBean);
        } else {
            bVar.I.getRoot().setContentText((int) R.string.m6_monthly_report_smart_device_item_title);
        }
    }

    private void z(b bVar, NetworkDeviceBean networkDeviceBean) {
        ClientBean clientBean = networkDeviceBean.getClientBean();
        IotClientBean iotClient = networkDeviceBean.getIotClient();
        if (networkDeviceBean.isOnline()) {
            if (o(networkDeviceBean)) {
                bVar.I.getRoot().setLabelText((int) R.string.common_me);
                if (clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) {
                    i(bVar.I.getRoot());
                    return;
                }
            } else if ((clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) || (networkDeviceBean.isIotDevice() && iotClient != null && Boolean.TRUE.equals(iotClient.isFirstConnected()))) {
                bVar.I.getRoot().setLabelText((int) R.string.common_new);
                bVar.I.getRoot().getLabel().setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
                TextView label = bVar.I.getRoot().getLabel();
                Context context = this.f73208a;
                label.setTextColor(ContextCompat.getColor(context, nk.b.c(context.getTheme(), R.attr.colorOnLabelSecondaryContainer)));
            }
            w(bVar.I.getRoot());
        }
        bVar.I.getRoot().setLabelText((String) null);
        w(bVar.I.getRoot());
    }

    public void D(View.OnClickListener onClickListener) {
        this.f73212e = onClickListener;
    }

    public void E(View.OnLongClickListener onLongClickListener) {
        this.f73213f = onLongClickListener;
    }

    public int getItemCount() {
        return this.f73211d.size();
    }

    /* renamed from: t */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        NetworkDeviceBean networkDeviceBean = this.f73211d.get(i10);
        bVar.f13134a.setTag(networkDeviceBean);
        n(bVar, networkDeviceBean);
        TPTwoLineItemView b10 = bVar.I.getRoot();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        b10.K(z10);
    }

    /* renamed from: u */
    public void onBindViewHolder(@NonNull b bVar, int i10, @NonNull List<Object> list) {
        NetworkDeviceBean networkDeviceBean = this.f73211d.get(i10);
        bVar.f13134a.setTag(networkDeviceBean);
        if (list.isEmpty()) {
            onBindViewHolder(bVar, i10);
        } else {
            j(bVar, (Bundle) list.get(0), networkDeviceBean, i10);
        }
        ExtensionsKt.U(bVar, i10, getItemCount(), 0);
        bVar.f13134a.setOnClickListener(this.f73212e);
        bVar.f13134a.setOnLongClickListener(this.f73213f);
    }

    @NonNull
    /* renamed from: v */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(fh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void y(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList(list);
        j.c(new a(this.f73211d, arrayList), false).e(this);
        this.f73211d.clear();
        this.f73211d.addAll(arrayList);
    }
}
