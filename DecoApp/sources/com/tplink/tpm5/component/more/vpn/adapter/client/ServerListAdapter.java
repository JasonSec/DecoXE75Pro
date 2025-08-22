package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.jh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sb.d;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004$='*B%\u0012\u0006\u0010&\u001a\u00020\u001c\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019\u0012\u0006\u0010,\u001a\u00020)¢\u0006\u0004\b;\u0010<J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\u0014\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!R\u0016\u0010&\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b-\u0010.R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020\n0/j\b\u0012\u0004\u0012\u00020\n`08\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010+R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010%¨\u0006>"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "holder", "", "position", "Lkotlin/d1;", "n", "Lcom/tplink/design/list/TPTwoLineItemView;", "lineItem", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "server", "i", "j", "Lcom/tplink/design/list/e;", "r", "o", "s", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "onBindViewHolder", "getItemCount", "", "serverList", "v", "", "id", "t", "p", "q", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$b;", "listener", "u", "a", "Ljava/lang/String;", "currentId", "b", "Ljava/util/List;", "", "c", "Z", "isThirdPartyVPNSupported", "d", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$b;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "itemList", "f", "hasThirdPartyServer", "g", "I", "titlePosition", "h", "currentServer", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "ItemViewType", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ServerListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f69279i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    private static final float f69280j = 40.0f;

    /* renamed from: k  reason: collision with root package name */
    private static final float f69281k = 16.0f;

    /* renamed from: l  reason: collision with root package name */
    private static sb.c f69282l;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f69283a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<ServerSettingBean> f69284b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f69285c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public b f69286d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<ServerSettingBean> f69287e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f69288f;

    /* renamed from: g  reason: collision with root package name */
    private int f69289g = -1;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private String f69290h = "";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$ItemViewType;", "", "Companion", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    @Retention(RetentionPolicy.RUNTIME)
    private @interface ItemViewType {
        @NotNull
        public static final a Companion = a.f69291a;
        public static final int SERVER_VIEW = 0;
        public static final int TITLE_VIEW = -1;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$ItemViewType$a;", "", "", "b", "I", "SERVER_VIEW", "c", "TITLE_VIEW", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f69291a = new a();

            /* renamed from: b  reason: collision with root package name */
            public static final int f69292b = 0;

            /* renamed from: c  reason: collision with root package name */
            public static final int f69293c = -1;

            private a() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$a;", "", "", "MAX_ICON_SIZE", "F", "TITLE_VIEW_MARGIN", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$b;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "server", "", "oldServer", "newServer", "Lkotlin/d1;", "a", "b", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str, @NotNull String str2);

        void b(@NotNull ServerSettingBean serverSettingBean);

        void c(@NotNull ServerSettingBean serverSettingBean);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter$c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/jh;", "I", "Lgk/jh;", "S", "()Lgk/jh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter;Lgk/jh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class c extends RecyclerView.a0 {
        @NotNull
        private final jh I;
        final /* synthetic */ ServerListAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull ServerListAdapter serverListAdapter, jh jhVar) {
            super(jhVar.getRoot());
            f0.p(jhVar, "view");
            this.J = serverListAdapter;
            this.I = jhVar;
        }

        @NotNull
        public final jh S() {
            return this.I;
        }
    }

    public ServerListAdapter(@NotNull String str, @NotNull List<ServerSettingBean> list, boolean z10) {
        f0.p(str, "currentId");
        f0.p(list, "serverList");
        this.f69283a = str;
        this.f69284b = list;
        this.f69285c = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        r2.setStartIcon(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i(com.tplink.design.list.TPTwoLineItemView r2, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r3) {
        /*
            r1 = this;
            java.lang.String r3 = r3.getVendors()
            if (r3 == 0) goto L_0x0044
            int r0 = r3.hashCode()
            switch(r0) {
                case -1896108446: goto L_0x0034;
                case -220784900: goto L_0x0027;
                case 1472291215: goto L_0x001b;
                case 2127370337: goto L_0x000e;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0044
        L_0x000e:
            java.lang.String r0 = "nordvpn"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0017
            goto L_0x0044
        L_0x0017:
            r3 = 2131233849(0x7f080c39, float:1.8083847E38)
            goto L_0x0040
        L_0x001b:
            java.lang.String r0 = "surfshark"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0044
            r3 = 2131234037(0x7f080cf5, float:1.8084228E38)
            goto L_0x0040
        L_0x0027:
            java.lang.String r0 = "purevpn"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0030
            goto L_0x0044
        L_0x0030:
            r3 = 2131233922(0x7f080c82, float:1.8083995E38)
            goto L_0x0040
        L_0x0034:
            java.lang.String r0 = "ipvanish"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x003d
            goto L_0x0044
        L_0x003d:
            r3 = 2131233700(0x7f080ba4, float:1.8083545E38)
        L_0x0040:
            r2.setStartIcon((int) r3)
            goto L_0x0048
        L_0x0044:
            r3 = 0
            r2.setStartIcon((android.graphics.drawable.Drawable) r3)
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter.i(com.tplink.design.list.TPTwoLineItemView, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):void");
    }

    private final void j(TPTwoLineItemView tPTwoLineItemView, ServerSettingBean serverSettingBean) {
        tPTwoLineItemView.setOnClickListener(new d(this, serverSettingBean));
        tPTwoLineItemView.setOnLongClickListener(new e(this, serverSettingBean));
        tPTwoLineItemView.getEndIcon().setOnClickListener(new f(this, serverSettingBean));
    }

    /* access modifiers changed from: private */
    public static final void k(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean, View view) {
        if (f69282l == null) {
            f69282l = new sb.c();
        }
        if (!f69282l.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter", "bindServerListener$lambda$5$lambda$2", new Object[]{view}))) {
            f0.p(serverListAdapter, "this$0");
            f0.p(serverSettingBean, "$server");
            if (serverListAdapter.f69286d != null && !f0.g(serverSettingBean.getId(), serverListAdapter.f69283a)) {
                b bVar = serverListAdapter.f69286d;
                if (bVar == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    bVar = null;
                }
                String str = serverListAdapter.f69290h;
                String name = serverSettingBean.getName();
                if (name == null) {
                    name = "";
                }
                bVar.a(serverSettingBean, str, name);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean l(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean, View view) {
        f0.p(serverListAdapter, "this$0");
        f0.p(serverSettingBean, "$server");
        b bVar = serverListAdapter.f69286d;
        if (bVar == null) {
            return true;
        }
        if (bVar == null) {
            f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            bVar = null;
        }
        bVar.b(serverSettingBean);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void m(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean, View view) {
        if (f69282l == null) {
            f69282l = new sb.c();
        }
        if (!f69282l.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ServerListAdapter", "bindServerListener$lambda$5$lambda$4", new Object[]{view}))) {
            f0.p(serverListAdapter, "this$0");
            f0.p(serverSettingBean, "$server");
            b bVar = serverListAdapter.f69286d;
            if (bVar != null) {
                if (bVar == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    bVar = null;
                }
                bVar.c(serverSettingBean);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0082, code lost:
        r2 = r2.getString(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n(androidx.recyclerview.widget.RecyclerView.a0 r6, int r7) {
        /*
            r5 = this;
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean> r0 = r5.f69287e
            java.lang.Object r7 = r0.get(r7)
            java.lang.String r0 = "itemList[position]"
            kotlin.jvm.internal.f0.o(r7, r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r7 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean) r7
            java.lang.String r0 = "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemViewHolder"
            kotlin.jvm.internal.f0.n(r6, r0)
            com.tplink.design.list.e r6 = (com.tplink.design.list.e) r6
            com.tplink.design.list.TPTwoLineItemView r0 = r6.T()
            r1 = 1
            r0.setActionMode(r1)
            com.tplink.design.radio.TPRadioButton r2 = r0.getActionRadio()
            r3 = 0
            r2.setClickable(r3)
            r2 = 2131233678(0x7f080b8e, float:1.80835E38)
            r0.setEndIcon((int) r2)
            java.lang.String r2 = r7.getName()
            r0.setTitleText((java.lang.String) r2)
            java.lang.String r2 = r7.getType()
            if (r2 == 0) goto L_0x0087
            int r4 = r2.hashCode()
            switch(r4) {
                case -1847375948: goto L_0x0072;
                case -1391810702: goto L_0x0061;
                case -1263171990: goto L_0x0050;
                case -361755912: goto L_0x003f;
                default: goto L_0x003e;
            }
        L_0x003e:
            goto L_0x0087
        L_0x003f:
            java.lang.String r4 = "pptpvpn"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0048
            goto L_0x0087
        L_0x0048:
            android.content.Context r2 = r0.getContext()
            r4 = 2131958793(0x7f131c09, float:1.9554208E38)
            goto L_0x0082
        L_0x0050:
            java.lang.String r4 = "openvpn"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0059
            goto L_0x0087
        L_0x0059:
            android.content.Context r2 = r0.getContext()
            r4 = 2131960914(0x7f132452, float:1.955851E38)
            goto L_0x0082
        L_0x0061:
            java.lang.String r4 = "l2tpvpn"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x006a
            goto L_0x0087
        L_0x006a:
            android.content.Context r2 = r0.getContext()
            r4 = 2131952011(0x7f13018b, float:1.9540453E38)
            goto L_0x0082
        L_0x0072:
            java.lang.String r4 = "wireguardvpn"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x007b
            goto L_0x0087
        L_0x007b:
            android.content.Context r2 = r0.getContext()
            r4 = 2131960974(0x7f13248e, float:1.9558632E38)
        L_0x0082:
            java.lang.String r2 = r2.getString(r4)
            goto L_0x0089
        L_0x0087:
            java.lang.String r2 = ""
        L_0x0089:
            r0.setContentText((java.lang.String) r2)
            java.lang.String r2 = r7.getId()
            java.lang.String r4 = r5.f69283a
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r2 == 0) goto L_0x00a6
            r0.setActionChecked(r1)
            java.lang.String r0 = r7.getName()
            if (r0 != 0) goto L_0x00a3
            java.lang.String r0 = r5.f69290h
        L_0x00a3:
            r5.f69290h = r0
            goto L_0x00a9
        L_0x00a6:
            r0.setActionChecked(r3)
        L_0x00a9:
            com.tplink.design.list.TPTwoLineItemView r0 = r6.T()
            r5.i(r0, r7)
            com.tplink.design.list.TPTwoLineItemView r0 = r6.T()
            r5.j(r0, r7)
            r5.r(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter.n(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    private final void o(RecyclerView.a0 a0Var) {
        f0.n(a0Var, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter.TitleViewHolder");
        TextView textView = ((c) a0Var).S().f82969b;
        f0.o(textView, "holder.binding.speedLimitTitle");
        textView.setText(R.string.vpn_client_custom_vpn);
        g.g(textView).t();
        Context context = a0Var.f13134a.getContext();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.topMargin = com.tplink.libtputility.platform.a.b(context, (!this.f69285c || !this.f69288f) ? 0.0f : 16.0f);
        textView.setLayoutParams(bVar);
    }

    private final void r(e eVar, ServerSettingBean serverSettingBean) {
        boolean z10;
        TPTwoLineItemView tPTwoLineItemView;
        Context context = eVar.f13134a.getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            tPTwoLineItemView = eVar.T();
            z10 = false;
        } else {
            tPTwoLineItemView = eVar.T();
            z10 = true;
        }
        tPTwoLineItemView.setLongClickable(z10);
        eVar.T().getEndIcon().setClickable(z10);
        com.tplink.design.util.accessibility.d g10 = g.g(eVar.T()).g();
        String string = context.getString(R.string.common_view_details);
        f0.o(string, "context.getString(R.string.common_view_details)");
        com.tplink.design.util.accessibility.d q10 = g10.q(R.string.common_view_details, string, new ServerListAdapter$setAccessibility$1(this, serverSettingBean));
        String string2 = context.getString(R.string.common_delete);
        f0.o(string2, "context.getString(R.string.common_delete)");
        q10.q(R.string.common_delete, string2, new ServerListAdapter$setAccessibility$2(this, serverSettingBean));
    }

    private final void s(RecyclerView.a0 a0Var, int i10) {
        int itemCount;
        int i11 = this.f69289g;
        boolean z10 = true;
        if (i11 == -1) {
            f0.n(a0Var, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemViewHolder");
            TPTwoLineItemView T = ((e) a0Var).T();
            if (i10 + 1 >= getItemCount()) {
                z10 = false;
            }
            T.K(z10);
            itemCount = getItemCount();
        } else if (i10 < i11) {
            f0.n(a0Var, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemViewHolder");
            TPTwoLineItemView T2 = ((e) a0Var).T();
            if (i10 + 1 >= this.f69289g) {
                z10 = false;
            }
            T2.K(z10);
            itemCount = this.f69289g;
        } else if (i10 > i11) {
            f0.n(a0Var, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemViewHolder");
            ((e) a0Var).T().K(i10 + 1 < getItemCount());
            i10 = (i10 - this.f69289g) - 1;
            itemCount = (getItemCount() - this.f69289g) - 1;
        } else {
            a0Var.f13134a.setBackgroundResource(0);
            return;
        }
        ExtensionsKt.U(a0Var, i10, itemCount, 0);
    }

    public int getItemCount() {
        return this.f69287e.size();
    }

    public int getItemViewType(int i10) {
        String id2 = this.f69287e.get(i10).getId();
        return id2 == null || id2.length() == 0 ? -1 : 0;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        if (getItemViewType(i10) == 0) {
            n(a0Var, i10);
        } else {
            o(a0Var);
        }
        s(a0Var, i10);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == -1) {
            jh d10 = jh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d10, "inflate(\n               …  false\n                )");
            return new c(this, d10);
        }
        e a10 = e.J.a(viewGroup);
        a10.T().getStartIcon().setMaxWidth(com.tplink.libtputility.platform.a.b(viewGroup.getContext(), 40.0f));
        a10.T().getStartIcon().setMaxHeight(com.tplink.libtputility.platform.a.b(viewGroup.getContext(), 40.0f));
        return a10;
    }

    @NotNull
    public final String p() {
        return this.f69283a;
    }

    public final int q() {
        return this.f69284b.size();
    }

    public final void t(@NotNull String str) {
        f0.p(str, "id");
        this.f69283a = str;
        notifyDataSetChanged();
    }

    public final void u(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69286d = bVar;
    }

    public final void v(@NotNull List<ServerSettingBean> list) {
        List<ServerSettingBean> list2 = list;
        f0.p(list2, "serverList");
        this.f69288f = false;
        String str = "";
        if (this.f69285c) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            this.f69284b.clear();
            boolean z10 = false;
            for (ServerSettingBean next : list) {
                this.f69284b.add(next);
                if (f0.g(next.getId(), this.f69283a)) {
                    z10 = true;
                }
                String vendors = next.getVendors();
                if ((vendors == null || vendors.length() == 0) || f0.g(next.getVendors(), "custom")) {
                    arrayList2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
            if (!z10) {
                String id2 = list2.get(0).getId();
                if (id2 != null) {
                    str = id2;
                }
                this.f69283a = str;
            }
            this.f69288f = !arrayList.isEmpty();
            this.f69289g = arrayList2.isEmpty() ? -1 : arrayList.size();
            this.f69287e.clear();
            this.f69287e.addAll(arrayList);
            if (this.f69289g != -1) {
                this.f69287e.add(new ServerSettingBean((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null));
            }
            this.f69287e.addAll(arrayList2);
        } else {
            this.f69284b.clear();
            boolean z11 = false;
            for (ServerSettingBean next2 : list) {
                this.f69284b.add(next2);
                if (f0.g(next2.getId(), this.f69283a)) {
                    z11 = true;
                }
            }
            if (!z11) {
                String id3 = list2.get(0).getId();
                if (id3 != null) {
                    str = id3;
                }
                this.f69283a = str;
            }
            this.f69287e.clear();
            this.f69287e.addAll(list2);
        }
        notifyDataSetChanged();
    }
}
