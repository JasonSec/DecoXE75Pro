package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.bf;
import gk.hh;
import gk.ze;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class y0 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: m  reason: collision with root package name */
    private static final int f72399m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final int f72400n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f72401o = 2;

    /* renamed from: p  reason: collision with root package name */
    private static final int f72402p = 3;

    /* renamed from: a  reason: collision with root package name */
    private final Context f72403a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72404b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72405c;

    /* renamed from: d  reason: collision with root package name */
    private final List<ClientCategoryBean> f72406d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<ClientCategoryBean> f72407e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final Map<Integer, ClientCategoryBean> f72408f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private int f72409g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f72410h;

    /* renamed from: i  reason: collision with root package name */
    private int f72411i = -1;

    /* renamed from: j  reason: collision with root package name */
    private d f72412j;

    /* renamed from: k  reason: collision with root package name */
    private a f72413k;

    /* renamed from: l  reason: collision with root package name */
    private sb.c f72414l;

    public interface a {
        void a(View view);
    }

    public static class b extends j.b {

        /* renamed from: d  reason: collision with root package name */
        private static final String f72415d = "priority";

        /* renamed from: e  reason: collision with root package name */
        private static final String f72416e = "client_type";

        /* renamed from: f  reason: collision with root package name */
        private static final String f72417f = "client_detail_type";

        /* renamed from: g  reason: collision with root package name */
        private static final String f72418g = "name";

        /* renamed from: h  reason: collision with root package name */
        private static final String f72419h = "client_ip";

        /* renamed from: i  reason: collision with root package name */
        private static final String f72420i = "download_speed";

        /* renamed from: j  reason: collision with root package name */
        private static final String f72421j = "upload_speed";

        /* renamed from: k  reason: collision with root package name */
        private static final String f72422k = "signal_level";

        /* renamed from: l  reason: collision with root package name */
        private static final String f72423l = "in_hnat";

        /* renamed from: m  reason: collision with root package name */
        private static final String f72424m = "space_id";

        /* renamed from: n  reason: collision with root package name */
        private static final String f72425n = "link_agent";

        /* renamed from: o  reason: collision with root package name */
        private static final String f72426o = "position";

        /* renamed from: p  reason: collision with root package name */
        private static final String f72427p = "offline_count";

        /* renamed from: q  reason: collision with root package name */
        private static final String f72428q = "client_sort_title";

        /* renamed from: r  reason: collision with root package name */
        private static final String f72429r = "client_sort_title_orientation";

        /* renamed from: s  reason: collision with root package name */
        private static final String f72430s = "client_connection";

        /* renamed from: a  reason: collision with root package name */
        private final List<ClientCategoryBean> f72431a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ClientCategoryBean> f72432b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f72433c;

        public b(List<ClientCategoryBean> list, List<ClientCategoryBean> list2, boolean z10) {
            this.f72431a = list;
            this.f72432b = list2;
            this.f72433c = z10;
        }

        private boolean f(NetworkDeviceBean networkDeviceBean, NetworkDeviceBean networkDeviceBean2) {
            if (networkDeviceBean.isIotDevice() && networkDeviceBean2.isIotDevice()) {
                return (networkDeviceBean2.getIotClient() == null || networkDeviceBean.getIotClient() == null || networkDeviceBean.getIotClient().isFirstConnected() == null || networkDeviceBean2.getIotClient().isFirstConnected() == null || networkDeviceBean.getIotClient().isFirstConnected().equals(networkDeviceBean2.getIotClient().isFirstConnected())) ? false : true;
            }
            if (networkDeviceBean.isIotDevice() || networkDeviceBean2.isIotDevice()) {
                return false;
            }
            return (networkDeviceBean.getClientBean() == null || networkDeviceBean2.getClientBean() == null || networkDeviceBean.getClientBean().isFirstConnected() == null || networkDeviceBean2.getClientBean().isFirstConnected() == null || networkDeviceBean.getClientBean().isFirstConnected().equals(networkDeviceBean2.getClientBean().isFirstConnected())) ? false : true;
        }

        public boolean a(int i10, int i11) {
            ClientCategoryBean clientCategoryBean = this.f72431a.get(i10);
            ClientCategoryBean clientCategoryBean2 = this.f72432b.get(i11);
            if (i11 == 0 || i10 != i11 || ((this.f72433c && (i10 == this.f72431a.size() - 1 || i11 == this.f72432b.size() - 1)) || (!this.f72433c && (i10 == this.f72431a.size() - 2 || i11 == this.f72432b.size() - 2)))) {
                return false;
            }
            if (clientCategoryBean.g()) {
                return true;
            }
            if (clientCategoryBean.h()) {
                return clientCategoryBean.c() == clientCategoryBean2.c();
            }
            if (!clientCategoryBean.i()) {
                NetworkDeviceBean b10 = clientCategoryBean.b();
                NetworkDeviceBean b11 = clientCategoryBean2.b();
                if (!Objects.equals(b10.getIp(), b11.getIp()) || !Objects.equals(b10.getName(), b11.getName()) || b10.getClientContentType() != b11.getClientContentType() || !Objects.equals(b10.getClientType(), b11.getClientType())) {
                    return false;
                }
                if (b10.getDownSpeed() != b11.getDownSpeed() && b11.getClientContentType() == 0) {
                    return false;
                }
                if ((b10.getUpSpeed() == b11.getUpSpeed() || b11.getClientContentType() != 0) && b10.isEnablePriority() == b11.isEnablePriority() && b10.isCameraSecurityBlocked() == b11.isCameraSecurityBlocked() && b10.isSpeedLimitEnabled() == b11.isSpeedLimitEnabled() && b10.isBlocked() == b11.isBlocked() && b10.getInHnat() == b11.getInHnat() && Objects.equals(b10.getSpaceId(), b11.getSpaceId()) && b10.isOnline() == b11.isOnline() && b10.getSignalLevel() == b11.getSignalLevel() && b10.isLinkedAgentDevice() == b11.isLinkedAgentDevice() && !f(b10, b11)) {
                    return b10.isIotDevice() || b11.isIotDevice() || b11.getClientBean() == null || !b11.getClientBean().diffClientDetailSettings(b10.getClientBean());
                }
                return false;
            } else if (clientCategoryBean.f() == clientCategoryBean2.f() && clientCategoryBean.a().size() == clientCategoryBean2.a().size()) {
                return Objects.equals(clientCategoryBean.e(), clientCategoryBean2.e());
            } else {
                return false;
            }
        }

        public boolean b(int i10, int i11) {
            ClientCategoryBean clientCategoryBean = this.f72431a.get(i10);
            ClientCategoryBean clientCategoryBean2 = this.f72432b.get(i11);
            NetworkDeviceBean b10 = clientCategoryBean.b();
            NetworkDeviceBean b11 = clientCategoryBean2.b();
            if (clientCategoryBean.g()) {
                return clientCategoryBean2.g();
            }
            if (clientCategoryBean.h()) {
                return clientCategoryBean2.h();
            }
            if (clientCategoryBean.i()) {
                return clientCategoryBean2.i();
            }
            if (!clientCategoryBean2.g() && !clientCategoryBean2.h() && !clientCategoryBean2.i() && b10 != null && b11 != null) {
                if (b10.isIotDevice() && b11.isIotDevice()) {
                    return b10.getIotClient().isSameClient(b11.getIotClient());
                }
                if (!b10.isIotDevice() && !b11.isIotDevice()) {
                    return Objects.equals(b10.getMac(), b11.getMac());
                }
            }
            return false;
        }

        @Nullable
        public Object c(int i10, int i11) {
            ClientCategoryBean clientCategoryBean = this.f72431a.get(i10);
            ClientCategoryBean clientCategoryBean2 = this.f72432b.get(i11);
            Bundle bundle = new Bundle();
            if (clientCategoryBean.h()) {
                bundle.putInt(f72427p, clientCategoryBean2.c());
            } else if (clientCategoryBean.i()) {
                if (!(clientCategoryBean.f() == clientCategoryBean2.f() && clientCategoryBean.a().size() == clientCategoryBean2.a().size())) {
                    bundle.putString(f72428q, clientCategoryBean2.d());
                }
                if (!Objects.equals(clientCategoryBean.e(), clientCategoryBean2.e())) {
                    bundle.putBoolean(f72429r, clientCategoryBean2.e().booleanValue());
                }
            } else {
                NetworkDeviceBean b10 = clientCategoryBean.b();
                NetworkDeviceBean b11 = clientCategoryBean2.b();
                if (!(b10 == null || b11 == null)) {
                    if (!Objects.equals(b10.getIp(), b11.getIp())) {
                        bundle.putString(f72419h, b11.getIp());
                    }
                    if (f(b10, b11)) {
                        bundle.putBoolean(f72430s, true);
                    }
                    if (!Objects.equals(b10.getClientType(), b11.getClientType())) {
                        bundle.putString("client_type", b11.getClientType());
                    }
                    if (b10.getClientContentType() != b11.getClientContentType()) {
                        bundle.putInt(f72417f, b11.getClientContentType());
                    }
                    if (!(b10.isCameraSecurityBlocked() == b11.isCameraSecurityBlocked() && b10.isEnablePriority() == b11.isEnablePriority() && b10.isSpeedLimitEnabled() == b11.isSpeedLimitEnabled() && b10.isBlocked() == b11.isBlocked())) {
                        bundle.putBoolean(f72415d, b11.isEnablePriority());
                    }
                    if (!Objects.equals(b10.getName(), b11.getName())) {
                        bundle.putString(f72418g, b11.getName());
                    }
                    if (b11.getClientContentType() == 0 && b10.getDownSpeed() != b11.getDownSpeed()) {
                        bundle.putInt(f72420i, b11.getDownSpeed());
                    }
                    if (b11.getClientContentType() == 0 && b10.getUpSpeed() != b11.getUpSpeed()) {
                        bundle.putInt(f72421j, b11.getUpSpeed());
                    }
                    if (b10.getInHnat() != b11.getInHnat()) {
                        bundle.putBoolean(f72423l, b11.getInHnat());
                    }
                    if (b10.getSignalLevel() != b11.getSignalLevel()) {
                        bundle.putInt(f72422k, b11.getSignalLevel());
                    }
                    if (b10.getSpaceId() != null && !b10.getSpaceId().equals(b11.getSpaceId())) {
                        bundle.putString(f72424m, b11.getSpaceId());
                    }
                    if (b10.isLinkedAgentDevice() != b11.isLinkedAgentDevice()) {
                        bundle.putBoolean(f72425n, b11.isLinkedAgentDevice());
                    }
                    if (i11 == 0 || i10 != i11 || ((this.f72433c && (i10 == this.f72431a.size() - 1 || i11 == this.f72432b.size() - 1)) || (!this.f72433c && (i10 == this.f72431a.size() - 2 || i11 == this.f72432b.size() - 2)))) {
                        bundle.putBoolean(f72426o, true);
                    }
                }
            }
            return bundle;
        }

        public int d() {
            return this.f72432b.size();
        }

        public int e() {
            return this.f72431a.size();
        }
    }

    static class c extends RecyclerView.a0 {
        ze I;

        public c(@NonNull ze zeVar) {
            super(zeVar.getRoot());
            this.I = zeVar;
        }
    }

    public interface d {
        void a(View view);

        void b(View view);

        void c(View view);

        void d(View view);

        void e(View view) {
        }
    }

    static class e extends RecyclerView.a0 {
        hh I;

        public e(View view) {
            super(view);
            this.I = hh.a(view);
        }
    }

    static class f extends RecyclerView.a0 {
        bf I;

        public f(View view) {
            super(view);
            this.I = bf.a(view);
        }
    }

    public y0(Context context, boolean z10) {
        this.f72403a = context;
        this.f72404b = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(NetworkDeviceBean networkDeviceBean, View view) {
        if (this.f72414l == null) {
            this.f72414l = new sb.c();
        }
        if (this.f72414l.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientListAdapter", "lambda$handleClientViewHolder$6", new Object[]{view})) || this.f72412j == null) {
            return;
        }
        if (networkDeviceBean.isOnline()) {
            this.f72412j.b(view);
        } else {
            this.f72412j.d(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B(NetworkDeviceBean networkDeviceBean, View view) {
        if (this.f72412j == null) {
            return true;
        }
        if (networkDeviceBean.isOnline()) {
            this.f72412j.a(view);
            return true;
        }
        this.f72412j.c(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(View view) {
        d dVar;
        if (this.f72414l == null) {
            this.f72414l = new sb.c();
        }
        if (!this.f72414l.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientListAdapter", "lambda$handleOfflineEntryViewHolder$5", new Object[]{view})) && (dVar = this.f72412j) != null) {
            dVar.e(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(ClientCategoryBean clientCategoryBean, f fVar, View view) {
        int i10;
        ImageView imageView;
        if (this.f72414l == null) {
            this.f72414l = new sb.c();
        }
        if (!this.f72414l.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientListAdapter", "lambda$handleTitleViewHolder$2", new Object[]{view}))) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(clientCategoryBean.e())) {
                clientCategoryBean.q(Boolean.FALSE);
                imageView = fVar.I.f80767b;
                i10 = R.drawable.mp_svg_arrow_down;
            } else {
                clientCategoryBean.q(bool);
                imageView = fVar.I.f80767b;
                i10 = R.drawable.mp_svg_arrow_end;
            }
            imageView.setImageResource(i10);
            this.f72408f.put(Integer.valueOf(clientCategoryBean.f()), clientCategoryBean);
            K(new ArrayList(this.f72407e), this.f72409g, this.f72410h, (Boolean) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E(ClientCategoryBean clientCategoryBean) {
        Context context;
        int i10;
        String[] strArr = new String[2];
        strArr[0] = clientCategoryBean.d();
        if (Boolean.TRUE.equals(clientCategoryBean.e())) {
            context = this.f72403a;
            i10 = R.string.client_list_title_collapse_value;
        } else {
            context = this.f72403a;
            i10 = R.string.client_list_title_expanded_value;
        }
        strArr[1] = context.getString(i10);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F(ClientCategoryBean clientCategoryBean) {
        Context context;
        int i10;
        if (Boolean.TRUE.equals(clientCategoryBean.e())) {
            context = this.f72403a;
            i10 = R.string.client_list_title_collapse_hint;
        } else {
            context = this.f72403a;
            i10 = R.string.client_list_title_expand_hint;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G(e eVar, NetworkDeviceBean networkDeviceBean) {
        return this.f72405c ? this.f72403a.getString(R.string.talkback_refreshing) : r(eVar, networkDeviceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H() {
        return this.f72403a.getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    private void I(TPTwoLineItemView tPTwoLineItemView) {
        TextView textView = (TextView) tPTwoLineItemView.findViewById(this.f72411i);
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void L(RecyclerView.a0 a0Var, int i10) {
        int i11;
        View view;
        int size = this.f72410h ? this.f72406d.size() - 1 : this.f72406d.size() - 2;
        if (i10 == 0 && i10 == size) {
            view = a0Var.f13134a;
            i11 = R.drawable.mp_shape_card_background_both_corner;
        } else {
            view = a0Var.f13134a;
            i11 = i10 == 0 ? R.drawable.mp_shape_card_background_top_corner : i10 == size ? R.drawable.mp_shape_card_background_bottom_corner : R.drawable.mp_shape_card_background_no_corner;
        }
        view.setBackgroundResource(i11);
    }

    private void M(e eVar, NetworkDeviceBean networkDeviceBean) {
        String str;
        TextView textView;
        eVar.I.f82442b.getContent().setContentDescription((CharSequence) null);
        if (networkDeviceBean.getClientContentType() == 1) {
            eVar.I.f82442b.getContent().setVisibility(0);
            String ip2 = networkDeviceBean.getIp();
            if (!((networkDeviceBean.getIp() != null && !networkDeviceBean.getIp().isEmpty()) || networkDeviceBean.getIotClient() == null || networkDeviceBean.getIotClient().getIp() == null)) {
                ip2 = networkDeviceBean.getIotClient().getIp();
            }
            eVar.I.f82442b.setContentText(ip2);
            textView = eVar.I.f82442b.getContent();
            str = g.t(new String[]{this.f72403a.getString(R.string.advanced_ip), ip2}, Boolean.TRUE);
        } else if (networkDeviceBean.getClientContentType() == 2) {
            eVar.I.f82442b.getContent().setVisibility(0);
            eVar.I.f82442b.setContentText(networkDeviceBean.getMac());
            textView = eVar.I.f82442b.getContent();
            str = g.t(new String[]{this.f72403a.getString(R.string.address_detail_mac_address), networkDeviceBean.getMac()}, Boolean.TRUE);
        } else if (this.f72404b) {
            eVar.I.f82442b.getContent().setVisibility(0);
            if (!networkDeviceBean.isIotDevice() || networkDeviceBean.getDownSpeed() >= 0 || networkDeviceBean.getUpSpeed() >= 0) {
                R(eVar, networkDeviceBean);
                return;
            }
            eVar.I.f82442b.setContentText((int) R.string.m6_monthly_report_smart_device_item_title);
            eVar.I.f82442b.getContent().setContentDescription((CharSequence) null);
            return;
        } else {
            eVar.I.f82442b.getContent().setVisibility(8);
            return;
        }
        textView.setContentDescription(str);
    }

    private void N(e eVar, NetworkDeviceBean networkDeviceBean) {
        if (!networkDeviceBean.isOnline() || !x(networkDeviceBean)) {
            eVar.I.f82442b.setLabelText((String) null);
        } else {
            eVar.I.f82442b.setLabelText((int) R.string.common_me);
        }
    }

    private void O(e eVar, NetworkDeviceBean networkDeviceBean) {
        ClientBean clientBean = networkDeviceBean.getClientBean();
        IotClientBean iotClient = networkDeviceBean.getIotClient();
        if (networkDeviceBean.isOnline()) {
            if (x(networkDeviceBean)) {
                eVar.I.f82442b.setLabelText((int) R.string.common_me);
                if (clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) {
                    o(eVar.I.f82442b);
                    return;
                }
            } else if ((clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) || (networkDeviceBean.isIotDevice() && iotClient != null && Boolean.TRUE.equals(iotClient.isFirstConnected()))) {
                eVar.I.f82442b.setLabelText((int) R.string.common_new);
                eVar.I.f82442b.getLabel().setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
                TextView label = eVar.I.f82442b.getLabel();
                Context context = this.f72403a;
                label.setTextColor(ContextCompat.getColor(context, nk.b.c(context.getTheme(), R.attr.colorOnLabelSecondaryContainer)));
            }
            I(eVar.I.f82442b);
        }
        eVar.I.f82442b.setLabelText((String) null);
        I(eVar.I.f82442b);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P(com.tplink.tpm5.component.network.client.adapter.y0.e r5, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r6) {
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
            gk.hh r1 = r5.I
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82442b
            r1.setStartIcon((int) r0)
            boolean r0 = r6.isBlocked()
            if (r0 == 0) goto L_0x004c
            android.content.Context r6 = r4.f72403a
            r0 = 2131233246(0x7f0809de, float:1.8082624E38)
        L_0x0047:
            android.graphics.drawable.Drawable r6 = e.a.b(r6, r0)
            goto L_0x0071
        L_0x004c:
            boolean r0 = r6.isCameraSecurityBlocked()
            if (r0 == 0) goto L_0x0058
            android.content.Context r6 = r4.f72403a
            r0 = 2131233658(0x7f080b7a, float:1.808346E38)
            goto L_0x0047
        L_0x0058:
            boolean r0 = r6.isEnablePriority()
            if (r0 == 0) goto L_0x0064
            android.content.Context r6 = r4.f72403a
            r0 = 2131234027(0x7f080ceb, float:1.8084208E38)
            goto L_0x0047
        L_0x0064:
            boolean r6 = r6.isSpeedLimitEnabled()
            if (r6 == 0) goto L_0x0070
            android.content.Context r6 = r4.f72403a
            r0 = 2131234026(0x7f080cea, float:1.8084206E38)
            goto L_0x0047
        L_0x0070:
            r6 = 0
        L_0x0071:
            if (r6 == 0) goto L_0x009a
            android.graphics.drawable.LayerDrawable r0 = new android.graphics.drawable.LayerDrawable
            r1 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            gk.hh r2 = r5.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f82442b
            android.widget.ImageView r2 = r2.getStartIcon()
            android.graphics.drawable.Drawable r2 = r2.getDrawable()
            r3 = 0
            r1[r3] = r2
            r2 = 1
            r1[r2] = r6
            r0.<init>(r1)
            r6 = 8388693(0x800055, float:1.1755063E-38)
            r0.setLayerGravity(r2, r6)
            gk.hh r5 = r5.I
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82442b
            r5.setStartIcon((android.graphics.drawable.Drawable) r0)
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.y0.P(com.tplink.tpm5.component.network.client.adapter.y0$e, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean):void");
    }

    private void Q(e eVar, NetworkDeviceBean networkDeviceBean) {
        String str;
        String str2;
        if (networkDeviceBean.isLinkedAgentDevice()) {
            eVar.I.f82442b.setContentText((String) null);
            return;
        }
        if (networkDeviceBean.getDownSpeed() < 0) {
            str = this.f72403a.getString(R.string.common_speed_no_info);
        } else {
            str = this.f72403a.getString(FlowUnitUtils.o(networkDeviceBean.getDownSpeed()), new Object[]{FlowUnitUtils.n((double) networkDeviceBean.getDownSpeed())});
        }
        SpannableStringBuilder y10 = com.tplink.tpm5.util.spannable.d.H().y(this.f72403a, str, R.drawable.svg_network_download, true);
        if (networkDeviceBean.getUpSpeed() < 0) {
            str2 = this.f72403a.getString(R.string.common_speed_no_info);
        } else {
            str2 = this.f72403a.getString(FlowUnitUtils.o(networkDeviceBean.getUpSpeed()), new Object[]{FlowUnitUtils.n((double) networkDeviceBean.getUpSpeed())});
        }
        eVar.I.f82442b.setContentText((CharSequence) y10.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(com.tplink.tpm5.util.spannable.d.H().y(this.f72403a, str2, R.drawable.svg_network_upload, true)));
        TextView content = eVar.I.f82442b.getContent();
        Context context = this.f72403a;
        Object[] objArr = {q7.t(context, str)};
        Context context2 = this.f72403a;
        content.setContentDescription(g.s(context.getString(R.string.client_list_connection_download_speed_label, objArr), context2.getString(R.string.client_list_connection_upload_speed_label, new Object[]{q7.t(context2, str2)})));
    }

    private void R(e eVar, NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.getInHnat()) {
            com.tplink.tpm5.util.spannable.d H = com.tplink.tpm5.util.spannable.d.H();
            Context context = this.f72403a;
            eVar.I.f82442b.setContentText((CharSequence) H.y(context, context.getString(R.string.network_device_speeding_up), R.mipmap.ic_speeding_up, true));
            eVar.I.f82442b.getContent().setContentDescription(this.f72403a.getString(R.string.network_device_speeding_up));
            return;
        }
        Q(eVar, networkDeviceBean);
    }

    private void T(e eVar, int i10) {
        L(eVar, i10);
        boolean z10 = true;
        if (i10 >= this.f72406d.size() - 1 || (!this.f72410h && this.f72406d.get(i10 + 1).h())) {
            z10 = false;
        }
        eVar.I.f82442b.K(z10);
    }

    private void V(e eVar, ClientCategoryBean clientCategoryBean) {
        NetworkDeviceBean b10 = clientCategoryBean.b();
        eVar.f13134a.setTag(b10);
        P(eVar, b10);
        if (b10.isOnline()) {
            eVar.I.f82442b.getTitle().setText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(b10.getName(), b10.getClientType()), this.f72403a));
            ClientBean clientBean = b10.getClientBean();
            IotClientBean iotClient = b10.getIotClient();
            LinkedDeviceBean linkedDeviceInfo = (!b10.isIotDevice() || b10.getIotClient() == null) ? clientBean != null ? clientBean.getLinkedDeviceInfo() : null : x.n(b10.getIotClient().getLinked_device_info());
            if (linkedDeviceInfo == null || s(linkedDeviceInfo) == -1) {
                eVar.I.f82442b.getEndIcon().setVisibility(8);
            } else {
                eVar.I.f82442b.getEndIcon().setImageResource(s(linkedDeviceInfo));
                eVar.I.f82442b.getEndIcon().setVisibility(0);
            }
            M(eVar, b10);
            if (x(b10)) {
                eVar.I.f82442b.setLabelText((int) R.string.common_me);
                if (clientBean != null && Boolean.TRUE.equals(clientBean.isFirstConnected())) {
                    o(eVar.I.f82442b);
                }
            } else if ((clientBean == null || !Boolean.TRUE.equals(clientBean.isFirstConnected())) && (!b10.isIotDevice() || iotClient == null || !Boolean.TRUE.equals(iotClient.isFirstConnected()))) {
                eVar.I.f82442b.setLabelText((String) null);
            } else {
                eVar.I.f82442b.setLabelText((int) R.string.common_new);
                eVar.I.f82442b.getLabel().setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
                TextView label = eVar.I.f82442b.getLabel();
                Context context = this.f72403a;
                label.setTextColor(ContextCompat.getColor(context, nk.b.c(context.getTheme(), R.attr.colorOnLabelSecondaryContainer)));
            }
            I(eVar.I.f82442b);
        } else {
            eVar.I.f82442b.setLabelText((String) null);
            eVar.I.f82442b.getContent().setVisibility(0);
            eVar.I.f82442b.setContentText(b10.getMac());
            eVar.I.f82442b.getContent().setContentDescription(g.t(new String[]{this.f72403a.getString(R.string.address_detail_mac_address), b10.getMac()}, Boolean.TRUE));
            eVar.I.f82442b.getEndIcon().setVisibility(8);
            eVar.I.f82442b.getTitle().setText(com.tplink.tpm5.util.extensions.b.n(new ClientBean(b10.getName(), b10.getClientType()), this.f72403a));
        }
        g.g(eVar.I.f82442b).r(new u0(this, eVar, b10)).h(new v0(this));
        a aVar = this.f72413k;
        if (aVar != null) {
            aVar.a(eVar.I.f82442b);
        }
    }

    private void W(c cVar) {
        TPBlankView tPBlankView;
        int i10;
        if (this.f72410h) {
            cVar.I.getRoot().setBlankLabel((int) R.string.network_offline_client_empty);
            tPBlankView = cVar.I.getRoot();
            i10 = R.mipmap.mp_ill_list_empty;
        } else {
            cVar.I.getRoot().setBlankLabel((int) R.string.network_online_client_empty);
            tPBlankView = cVar.I.getRoot();
            i10 = R.mipmap.mp_ill_list_client_empty;
        }
        tPBlankView.setBlankImage(i10);
    }

    private void X(e eVar, ClientCategoryBean clientCategoryBean) {
        eVar.I.f82442b.setTitleText((int) R.string.client_offline_clients_title);
        eVar.I.f82442b.setEndIcon((int) R.drawable.mp_svg_arrow_end);
        eVar.I.f82442b.setContentText(String.valueOf(clientCategoryBean.c()));
        eVar.I.f82442b.getContent().setContentDescription((CharSequence) null);
        eVar.I.f82442b.K(false);
    }

    private void Y(f fVar, ClientCategoryBean clientCategoryBean) {
        fVar.I.f80768c.setText(clientCategoryBean.d());
        fVar.I.f80767b.setImageResource(Boolean.TRUE.equals(clientCategoryBean.e()) ? R.drawable.mp_svg_arrow_end : R.drawable.mp_svg_arrow_down);
    }

    private void o(TPTwoLineItemView tPTwoLineItemView) {
        if (tPTwoLineItemView.findViewById(this.f72411i) == null) {
            TPTextView tPTextView = new TPTextView(tPTwoLineItemView.getContext());
            int generateViewId = View.generateViewId();
            this.f72411i = generateViewId;
            tPTextView.setId(generateViewId);
            tPTextView.setTextAppearance(nk.b.c(tPTwoLineItemView.getContext().getTheme(), R.attr.textAppearanceBody2));
            tPTextView.setLayoutParams(new ConstraintLayout.b(tPTwoLineItemView.getLabel().getLayoutParams()));
            tPTextView.setText(R.string.common_new);
            tPTextView.setBackgroundResource(R.drawable.shape_label_secondary_container_bg);
            Context context = this.f72403a;
            tPTextView.setTextColor(ContextCompat.getColor(context, nk.b.c(context.getTheme(), R.attr.colorOnLabelSecondaryContainer)));
            ConstraintLayout constraintLayout = (ConstraintLayout) tPTwoLineItemView.findViewById(R.id.title_group);
            constraintLayout.addView(tPTextView);
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.H(constraintLayout);
            cVar.K(tPTextView.getId(), 3, R.id.label, 3);
            cVar.K(tPTextView.getId(), 4, R.id.label, 4);
            cVar.L(tPTextView.getId(), 6, R.id.label, 7, 8);
            cVar.K(tPTextView.getId(), 7, R.id.title_group, 7);
            cVar.K(R.id.label, 7, tPTextView.getId(), 6);
            cVar.r(constraintLayout);
            tPTwoLineItemView.setActionMode(0);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void p(com.tplink.tpm5.component.network.client.adapter.y0.e r5, android.os.Bundle r6, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r7, int r8) {
        /*
            r4 = this;
            java.util.Set r6 = r6.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0008:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00ed
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r0.hashCode()
            switch(r1) {
                case -2048936972: goto L_0x0091;
                case -1904089573: goto L_0x0086;
                case -1345508215: goto L_0x007c;
                case -1165461084: goto L_0x0072;
                case -616575187: goto L_0x0067;
                case -173671634: goto L_0x005d;
                case 3373707: goto L_0x0053;
                case 747804969: goto L_0x0048;
                case 987342288: goto L_0x003e;
                case 1168962176: goto L_0x0034;
                case 1579688914: goto L_0x0028;
                case 1938754195: goto L_0x001d;
                default: goto L_0x001b;
            }
        L_0x001b:
            goto L_0x009b
        L_0x001d:
            java.lang.String r1 = "in_hnat"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 3
            goto L_0x009c
        L_0x0028:
            java.lang.String r1 = "client_connection"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 10
            goto L_0x009c
        L_0x0034:
            java.lang.String r1 = "link_agent"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 4
            goto L_0x009c
        L_0x003e:
            java.lang.String r1 = "download_speed"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 5
            goto L_0x009c
        L_0x0048:
            java.lang.String r1 = "position"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 8
            goto L_0x009c
        L_0x0053:
            java.lang.String r1 = "name"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 7
            goto L_0x009c
        L_0x005d:
            java.lang.String r1 = "client_type"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 1
            goto L_0x009c
        L_0x0067:
            java.lang.String r1 = "signal_level"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 11
            goto L_0x009c
        L_0x0072:
            java.lang.String r1 = "priority"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 0
            goto L_0x009c
        L_0x007c:
            java.lang.String r1 = "upload_speed"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 6
            goto L_0x009c
        L_0x0086:
            java.lang.String r1 = "client_ip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 9
            goto L_0x009c
        L_0x0091:
            java.lang.String r1 = "client_detail_type"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 2
            goto L_0x009c
        L_0x009b:
            r0 = -1
        L_0x009c:
            switch(r0) {
                case 0: goto L_0x00e8;
                case 1: goto L_0x00e8;
                case 2: goto L_0x00e3;
                case 3: goto L_0x00e3;
                case 4: goto L_0x00e3;
                case 5: goto L_0x00e3;
                case 6: goto L_0x00e3;
                case 7: goto L_0x00c3;
                case 8: goto L_0x00be;
                case 9: goto L_0x00b9;
                case 10: goto L_0x00b4;
                default: goto L_0x009f;
            }
        L_0x009f:
            gk.hh r0 = r5.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82442b
            android.widget.ImageView r0 = r0.getEndIcon()
            int r1 = r7.getSignalLevel()
            int r1 = com.tplink.tpm5.util.extensions.b.E(r1)
            r0.setImageResource(r1)
            goto L_0x0008
        L_0x00b4:
            r4.O(r5, r7)
            goto L_0x0008
        L_0x00b9:
            r4.N(r5, r7)
            goto L_0x0008
        L_0x00be:
            r4.T(r5, r8)
            goto L_0x0008
        L_0x00c3:
            gk.hh r0 = r5.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82442b
            android.widget.TextView r0 = r0.getTitle()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r1 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            java.lang.String r2 = r7.getName()
            java.lang.String r3 = r7.getClientType()
            r1.<init>(r2, r3)
            android.content.Context r2 = r4.f72403a
            java.lang.String r1 = com.tplink.tpm5.util.extensions.b.n(r1, r2)
            r0.setText(r1)
            goto L_0x0008
        L_0x00e3:
            r4.M(r5, r7)
            goto L_0x0008
        L_0x00e8:
            r4.P(r5, r7)
            goto L_0x0008
        L_0x00ed:
            gk.hh r6 = r5.I
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f82442b
            com.tplink.design.util.accessibility.d r6 = com.tplink.design.util.accessibility.g.g(r6)
            com.tplink.tpm5.component.network.client.adapter.w0 r8 = new com.tplink.tpm5.component.network.client.adapter.w0
            r8.<init>(r4, r5, r7)
            com.tplink.design.util.accessibility.d r6 = r6.r(r8)
            com.tplink.tpm5.component.network.client.adapter.x0 r7 = new com.tplink.tpm5.component.network.client.adapter.x0
            r7.<init>(r4)
            r6.h(r7)
            com.tplink.tpm5.component.network.client.adapter.y0$a r6 = r4.f72413k
            if (r6 == 0) goto L_0x0111
            gk.hh r5 = r5.I
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f82442b
            r6.a(r5)
        L_0x0111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.y0.p(com.tplink.tpm5.component.network.client.adapter.y0$e, android.os.Bundle, com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean, int):void");
    }

    private String q(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null) {
            return "";
        }
        LinkedDeviceBean linkedDeviceInfo = (!networkDeviceBean.isIotDevice() || networkDeviceBean.getIotClient() == null) ? networkDeviceBean.getClientBean() != null ? networkDeviceBean.getClientBean().getLinkedDeviceInfo() : null : x.n(networkDeviceBean.getIotClient().getLinked_device_info());
        if (linkedDeviceInfo == null) {
            return "";
        }
        if (linkedDeviceInfo.getConnectionType().contains(EnumConnectionType.WIRED)) {
            return this.f72403a.getString(R.string.client_list_connection_type_wired_label);
        }
        return g.s(this.f72403a.getString(R.string.client_list_connection_type_wireless_label), this.f72403a.getString(R.string.client_list_connection_signal_strength_label, new Object[]{Integer.valueOf(linkedDeviceInfo.getPrioritySignal())}));
    }

    private String r(e eVar, NetworkDeviceBean networkDeviceBean) {
        TextView textView = (TextView) eVar.I.f82442b.findViewById(this.f72411i);
        String str = "";
        String string = (textView == null || textView.getVisibility() != 0) ? str : this.f72403a.getString(R.string.client_list_new_label);
        String[] strArr = new String[6];
        strArr[0] = networkDeviceBean.getName();
        strArr[1] = (!networkDeviceBean.isOnline() || !x(networkDeviceBean)) ? str : this.f72403a.getString(R.string.client_list_me_label);
        strArr[2] = string;
        if (networkDeviceBean.isEnablePriority()) {
            str = this.f72403a.getString(R.string.device_clients_ai_chose);
        }
        strArr[3] = str;
        strArr[4] = q(networkDeviceBean);
        CharSequence contentDescription = eVar.I.f82442b.getContent().getContentDescription();
        TextView content = eVar.I.f82442b.getContent();
        strArr[5] = (contentDescription != null ? content.getContentDescription() : content.getText()).toString();
        return g.s(strArr);
    }

    private void t(e eVar, int i10, List<Object> list) {
        NetworkDeviceBean b10 = this.f72406d.get(i10).b();
        eVar.f13134a.setTag(b10);
        if (list.isEmpty()) {
            onBindViewHolder(eVar, i10);
        } else {
            p(eVar, (Bundle) list.get(0), b10, i10);
        }
        T(eVar, i10);
        eVar.f13134a.setOnClickListener(new o0(this, b10));
        eVar.f13134a.setOnLongClickListener(new p0(this, b10));
    }

    private void u(c cVar, int i10) {
        onBindViewHolder(cVar, i10);
        cVar.f13134a.setBackgroundResource(R.drawable.mp_shape_card_background_both_corner);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.I.getRoot().getLayoutParams();
        if (i10 == getItemCount() - 1) {
            marginLayoutParams.setMargins(0, 0, 0, this.f72403a.getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_64));
        } else {
            marginLayoutParams.setMargins(0, 0, 0, 0);
        }
        cVar.I.getRoot().setLayoutParams(marginLayoutParams);
    }

    private void v(e eVar, int i10, List<Object> list) {
        ClientCategoryBean clientCategoryBean = this.f72406d.get(i10);
        if (list.isEmpty()) {
            onBindViewHolder(eVar, i10);
        } else {
            for (String equals : ((Bundle) list.get(0)).keySet()) {
                if ("offline_count".equals(equals)) {
                    eVar.I.f82442b.setContentText(String.valueOf(clientCategoryBean.c()));
                    eVar.I.f82442b.getContent().setContentDescription((CharSequence) null);
                }
            }
        }
        eVar.f13134a.setBackgroundResource(R.drawable.mp_shape_card_background_both_corner);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) eVar.I.getRoot().getLayoutParams();
        marginLayoutParams.setMargins(0, this.f72403a.getResources().getDimensionPixelOffset(R.dimen.tpds_card_view_spacing), 0, 0);
        eVar.I.getRoot().setLayoutParams(marginLayoutParams);
        eVar.I.f82442b.setOnClickListener(new q0(this));
    }

    private void w(f fVar, int i10, List<Object> list) {
        ClientCategoryBean clientCategoryBean = this.f72406d.get(i10);
        this.f72408f.put(Integer.valueOf(clientCategoryBean.f()), clientCategoryBean);
        if (list.isEmpty()) {
            onBindViewHolder(fVar, i10);
        } else {
            for (String next : ((Bundle) list.get(0)).keySet()) {
                if ("client_sort_title".equals(next)) {
                    fVar.I.f80768c.setText(clientCategoryBean.d());
                } else if ("client_sort_title_orientation".equals(next)) {
                    fVar.I.f80767b.setImageResource(Boolean.TRUE.equals(clientCategoryBean.e()) ? R.drawable.mp_svg_arrow_end : R.drawable.mp_svg_arrow_down);
                }
            }
        }
        fVar.I.f80769d.setOnClickListener(new r0(this, clientCategoryBean, fVar));
        L(fVar, i10);
        g.g(fVar.I.f80769d).g().r(new s0(this, clientCategoryBean)).h(new t0(this, clientCategoryBean));
    }

    private boolean x(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean.isIotDevice()) {
            return false;
        }
        return ExtensionsKt.C(this.f72403a, networkDeviceBean.getMac(), networkDeviceBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y(e eVar, NetworkDeviceBean networkDeviceBean) {
        return this.f72405c ? this.f72403a.getString(R.string.talkback_refreshing) : r(eVar, networkDeviceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z() {
        return this.f72403a.getString(R.string.network_scaffold_device_card_view_detail_hint);
    }

    public void J(a aVar) {
        this.f72413k = aVar;
    }

    public void K(List<ClientCategoryBean> list, int i10, boolean z10, Boolean bool) {
        Boolean valueOf;
        if (this.f72409g != i10) {
            this.f72408f.clear();
            this.f72409g = i10;
        }
        if (bool != null) {
            this.f72404b = bool.booleanValue();
        }
        this.f72410h = z10;
        ArrayList arrayList = new ArrayList();
        this.f72407e.clear();
        this.f72407e.addAll(list);
        Iterator<ClientCategoryBean> it2 = this.f72407e.iterator();
        while (true) {
            boolean z11 = true;
            if (it2.hasNext()) {
                ClientCategoryBean next = it2.next();
                if (next.i()) {
                    if (this.f72406d.isEmpty()) {
                        valueOf = Boolean.FALSE;
                    } else {
                        ClientCategoryBean clientCategoryBean = this.f72408f.get(Integer.valueOf(next.f()));
                        if (clientCategoryBean == null || !clientCategoryBean.e().booleanValue()) {
                            z11 = false;
                        }
                        valueOf = Boolean.valueOf(z11);
                    }
                    next.q(valueOf);
                }
                arrayList.add(next);
                if (next.i() && (this.f72406d.isEmpty() || !Boolean.TRUE.equals(next.e()))) {
                    arrayList.addAll(next.a());
                }
            } else {
                j.c(new b(this.f72406d, arrayList, this.f72410h), true).e(this);
                this.f72406d.clear();
                this.f72406d.addAll(arrayList);
                return;
            }
        }
    }

    public void S(d dVar) {
        this.f72412j = dVar;
    }

    public void U(boolean z10) {
        this.f72405c = z10;
    }

    public int getItemCount() {
        return this.f72406d.size();
    }

    public int getItemViewType(int i10) {
        ClientCategoryBean clientCategoryBean = this.f72406d.get(i10);
        if (clientCategoryBean.g()) {
            return 3;
        }
        if (clientCategoryBean.i()) {
            return 0;
        }
        return clientCategoryBean.h() ? 2 : 1;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        ClientCategoryBean clientCategoryBean = this.f72406d.get(i10);
        if (clientCategoryBean.g()) {
            W((c) a0Var);
        } else if (clientCategoryBean.h()) {
            X((e) a0Var, clientCategoryBean);
        } else if (clientCategoryBean.i()) {
            Y((f) a0Var, clientCategoryBean);
        } else {
            V((e) a0Var, clientCategoryBean);
        }
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10, @NonNull List<Object> list) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            w((f) a0Var, i10, list);
        } else if (itemViewType == 1) {
            t((e) a0Var, i10, list);
        } else if (itemViewType == 2) {
            v((e) a0Var, i10, list);
        } else if (itemViewType == 3) {
            u((c) a0Var, i10);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 3 ? new c(ze.d(LayoutInflater.from(this.f72403a), viewGroup, false)) : i10 == 0 ? new f(bf.d(LayoutInflater.from(this.f72403a), viewGroup, false).getRoot()) : i10 == 2 ? new e(hh.d(LayoutInflater.from(this.f72403a), viewGroup, false).getRoot()) : new e(hh.d(LayoutInflater.from(this.f72403a), viewGroup, false).getRoot());
    }

    public int s(LinkedDeviceBean linkedDeviceBean) {
        Integer num = (Integer) com.tplink.tpm5.util.extensions.b.l(linkedDeviceBean).first;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
