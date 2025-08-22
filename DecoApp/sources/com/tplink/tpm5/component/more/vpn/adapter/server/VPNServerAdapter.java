package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import gk.gi;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001d\u001fB5\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017\u0012\u0006\u0010!\u001a\u00020\u0011\u0012\u0006\u0010#\u001a\u00020\u0011\u0012\u0006\u0010%\u001a\u00020\u0011\u0012\u0006\u0010'\u001a\u00020\u0011¢\u0006\u0004\b+\u0010,J\u001c\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\b\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\t\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\n\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\u000e\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u001c\u0010\u0015\u001a\u00020\u00062\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0014\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017J\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010'\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010*\u001a\u00020\u001a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$b;", "holder", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "Lkotlin/d1;", "m", "l", "u", "r", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientBean;", "clientList", "t", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "position", "w", "getItemCount", "", "serverList", "z", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$a;", "listener", "y", "a", "Ljava/util/List;", "b", "I", "openMaxClient", "c", "pptpMaxClient", "d", "l2tpMaxClient", "e", "wireGuardClient", "f", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$a;", "onItemClickListener", "<init>", "(Ljava/util/List;IIII)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNServerAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: g  reason: collision with root package name */
    private static c f69378g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<VPNServerBean> f69379a;

    /* renamed from: b  reason: collision with root package name */
    private final int f69380b;

    /* renamed from: c  reason: collision with root package name */
    private final int f69381c;

    /* renamed from: d  reason: collision with root package name */
    private final int f69382d;

    /* renamed from: e  reason: collision with root package name */
    private final int f69383e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public a f69384f;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "Lkotlin/d1;", "a", "", "isChecked", "d", "b", "Landroid/view/View$OnLongClickListener;", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull VPNServerBean vPNServerBean);

        void b(@NotNull VPNServerBean vPNServerBean, boolean z10);

        @NotNull
        View.OnLongClickListener c(@NotNull VPNServerBean vPNServerBean);

        void d(@NotNull VPNServerBean vPNServerBean, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/gi;", "I", "Lgk/gi;", "S", "()Lgk/gi;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter;Lgk/gi;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        @NotNull
        private final gi I;
        final /* synthetic */ VPNServerAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull VPNServerAdapter vPNServerAdapter, gi giVar) {
            super(giVar.getRoot());
            f0.p(giVar, "view");
            this.J = vPNServerAdapter;
            this.I = giVar;
        }

        @NotNull
        public final gi S() {
            return this.I;
        }
    }

    public VPNServerAdapter(@NotNull List<VPNServerBean> list, int i10, int i11, int i12, int i13) {
        f0.p(list, "serverList");
        this.f69379a = list;
        this.f69380b = i10;
        this.f69381c = i11;
        this.f69382d = i12;
        this.f69383e = i13;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void l(com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter.b r11, com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r12) {
        /*
            r10 = this;
            java.util.List r0 = r12.getClientList()
            gk.gi r1 = r11.S()
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.getRoot()
            android.content.Context r1 = r1.getContext()
            gk.gi r2 = r11.S()
            android.widget.TextView r2 = r2.f82176e
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0026
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L_0x0024
            goto L_0x0026
        L_0x0024:
            r6 = r4
            goto L_0x0027
        L_0x0026:
            r6 = r5
        L_0x0027:
            r7 = 2131960882(0x7f132432, float:1.9558445E38)
            if (r6 == 0) goto L_0x0039
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r6[r4] = r8
            java.lang.String r6 = r1.getString(r7, r6)
            goto L_0x005f
        L_0x0039:
            int r6 = r0.size()
            if (r6 != r5) goto L_0x004f
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            r6[r4] = r7
            r7 = 2131960873(0x7f132429, float:1.9558427E38)
            java.lang.String r6 = r1.getString(r7, r6)
            goto L_0x005f
        L_0x004f:
            java.lang.Object[] r6 = new java.lang.Object[r5]
            int r8 = r0.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6[r4] = r8
            java.lang.String r6 = r1.getString(r7, r6)
        L_0x005f:
            r2.setText(r6)
            if (r3 == 0) goto L_0x006d
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r2 = r4
            goto L_0x006e
        L_0x006d:
            r2 = r5
        L_0x006e:
            if (r2 == 0) goto L_0x007c
            gk.gi r2 = r11.S()
            android.widget.TextView r2 = r2.f82177f
            r3 = 8
            r2.setVisibility(r3)
            goto L_0x0095
        L_0x007c:
            gk.gi r2 = r11.S()
            android.widget.TextView r2 = r2.f82177f
            r2.setVisibility(r4)
            gk.gi r2 = r11.S()
            android.widget.TextView r2 = r2.f82177f
            r3 = 2131960921(0x7f132459, float:1.9558524E38)
            java.lang.String r3 = r1.getString(r3)
            r2.setText(r3)
        L_0x0095:
            gk.gi r2 = r11.S()
            android.widget.TextView r2 = r2.f82179h
            java.lang.String r3 = r12.getType()
            r6 = 2
            r7 = 2131960923(0x7f13245b, float:1.9558528E38)
            if (r3 == 0) goto L_0x011b
            int r8 = r3.hashCode()
            r9 = -1391810702(0xffffffffad0aa772, float:-7.881572E-12)
            if (r8 == r9) goto L_0x00fa
            r9 = -1263171990(0xffffffffb4b5866a, float:-3.3811676E-7)
            if (r8 == r9) goto L_0x00da
            r9 = -361755912(0xffffffffea700af8, float:-7.25485E25)
            if (r8 == r9) goto L_0x00b9
            goto L_0x011b
        L_0x00b9:
            java.lang.String r8 = "pptpvpn"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x00c2
            goto L_0x011b
        L_0x00c2:
            java.lang.Object[] r3 = new java.lang.Object[r6]
            int r6 = r10.f69381c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3[r4] = r6
            r4 = 2131958793(0x7f131c09, float:1.9554208E38)
            java.lang.String r4 = r1.getString(r4)
            r3[r5] = r4
            java.lang.String r1 = r1.getString(r7, r3)
            goto L_0x0132
        L_0x00da:
            java.lang.String r8 = "openvpn"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x011b
            java.lang.Object[] r3 = new java.lang.Object[r6]
            int r6 = r10.f69380b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3[r4] = r6
            r4 = 2131960914(0x7f132452, float:1.955851E38)
            java.lang.String r4 = r1.getString(r4)
            r3[r5] = r4
            java.lang.String r1 = r1.getString(r7, r3)
            goto L_0x0132
        L_0x00fa:
            java.lang.String r8 = "l2tpvpn"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x0103
            goto L_0x011b
        L_0x0103:
            java.lang.Object[] r3 = new java.lang.Object[r6]
            int r6 = r10.f69382d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3[r4] = r6
            r4 = 2131960912(0x7f132450, float:1.9558506E38)
            java.lang.String r4 = r1.getString(r4)
            r3[r5] = r4
            java.lang.String r1 = r1.getString(r7, r3)
            goto L_0x0132
        L_0x011b:
            java.lang.Object[] r3 = new java.lang.Object[r6]
            int r6 = r10.f69383e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3[r4] = r6
            r4 = 2131960974(0x7f13248e, float:1.9558632E38)
            java.lang.String r4 = r1.getString(r4)
            r3[r5] = r4
            java.lang.String r1 = r1.getString(r7, r3)
        L_0x0132:
            r2.setText(r1)
            com.tplink.tpm5.component.more.vpn.adapter.server.ClientListAdapter r1 = new com.tplink.tpm5.component.more.vpn.adapter.server.ClientListAdapter
            java.lang.String r2 = r12.getType()
            if (r2 != 0) goto L_0x013f
            java.lang.String r2 = ""
        L_0x013f:
            if (r0 != 0) goto L_0x0146
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0146:
            r1.<init>(r2, r0)
            gk.gi r11 = r11.S()
            androidx.recyclerview.widget.RecyclerView r11 = r11.f82175d
            r11.setAdapter(r1)
            com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter$a r11 = r10.f69384f
            if (r11 == 0) goto L_0x0165
            if (r11 != 0) goto L_0x015e
            java.lang.String r11 = "onItemClickListener"
            kotlin.jvm.internal.f0.S(r11)
            r11 = 0
        L_0x015e:
            android.view.View$OnLongClickListener r11 = r11.c(r12)
            r1.j(r11)
        L_0x0165:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter.l(com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter$b, com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void m(com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter.b r12, com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r13) {
        /*
            r11 = this;
            java.util.List r0 = r13.getClientList()
            gk.gi r1 = r12.S()
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.getRoot()
            android.content.Context r1 = r1.getContext()
            gk.gi r2 = r12.S()
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f82181j
            java.lang.String r3 = r13.getName()
            r2.setTitleText((java.lang.String) r3)
            java.lang.String r3 = r13.getType()
            java.lang.String r4 = "pptpvpn"
            java.lang.String r5 = "openvpn"
            java.lang.String r6 = "l2tpvpn"
            r7 = -361755912(0xffffffffea700af8, float:-7.25485E25)
            r8 = -1263171990(0xffffffffb4b5866a, float:-3.3811676E-7)
            r9 = -1391810702(0xffffffffad0aa772, float:-7.881572E-12)
            if (r3 == 0) goto L_0x005d
            int r10 = r3.hashCode()
            if (r10 == r9) goto L_0x0052
            if (r10 == r8) goto L_0x0048
            if (r10 == r7) goto L_0x003d
            goto L_0x005d
        L_0x003d:
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0044
            goto L_0x005d
        L_0x0044:
            r3 = 2131958793(0x7f131c09, float:1.9554208E38)
            goto L_0x0060
        L_0x0048:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x005d
            r3 = 2131960914(0x7f132452, float:1.955851E38)
            goto L_0x0060
        L_0x0052:
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x0059
            goto L_0x005d
        L_0x0059:
            r3 = 2131952011(0x7f13018b, float:1.9540453E38)
            goto L_0x0060
        L_0x005d:
            r3 = 2131960974(0x7f13248e, float:1.9558632E38)
        L_0x0060:
            r2.setContentText((int) r3)
            java.lang.Boolean r2 = r13.getEnable()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            r3 = 8
            if (r2 == 0) goto L_0x00d1
            gk.gi r1 = r12.S()
            android.widget.TextView r1 = r1.f82180i
            java.lang.String r2 = ""
            r1.setText(r2)
            gk.gi r1 = r12.S()
            com.tplink.design.card.TPConstraintCardView r1 = r1.f82174c
            r2 = 0
            r1.setVisibility(r2)
            gk.gi r1 = r12.S()
            androidx.recyclerview.widget.RecyclerView r1 = r1.f82175d
            r1.setVisibility(r3)
            java.lang.String r1 = r13.getType()
            if (r1 == 0) goto L_0x00bd
            int r10 = r1.hashCode()
            if (r10 == r9) goto L_0x00b3
            if (r10 == r8) goto L_0x00aa
            if (r10 == r7) goto L_0x00a0
            goto L_0x00bd
        L_0x00a0:
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00a7
            goto L_0x00bd
        L_0x00a7:
            int r1 = r11.f69381c
            goto L_0x00bf
        L_0x00aa:
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00bd
            int r1 = r11.f69380b
            goto L_0x00bf
        L_0x00b3:
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x00ba
            goto L_0x00bd
        L_0x00ba:
            int r1 = r11.f69382d
            goto L_0x00bf
        L_0x00bd:
            int r1 = r11.f69383e
        L_0x00bf:
            if (r0 == 0) goto L_0x00f3
            int r4 = r0.size()
            if (r4 < r1) goto L_0x00f3
            gk.gi r1 = r12.S()
            android.widget.TextView r1 = r1.f82179h
            r1.setVisibility(r2)
            goto L_0x00fc
        L_0x00d1:
            gk.gi r2 = r12.S()
            android.widget.TextView r2 = r2.f82180i
            r4 = 2131953196(0x7f13062c, float:1.9542856E38)
            java.lang.String r1 = r1.getString(r4)
            r2.setText(r1)
            gk.gi r1 = r12.S()
            com.tplink.design.card.TPConstraintCardView r1 = r1.f82174c
            r1.setVisibility(r3)
            gk.gi r1 = r12.S()
            androidx.recyclerview.widget.RecyclerView r1 = r1.f82175d
            r1.setVisibility(r3)
        L_0x00f3:
            gk.gi r1 = r12.S()
            android.widget.TextView r1 = r1.f82179h
            r1.setVisibility(r3)
        L_0x00fc:
            com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter$a r1 = r11.f69384f
            if (r1 == 0) goto L_0x0138
            gk.gi r1 = r12.S()
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82181j
            com.tplink.tpm5.component.more.vpn.adapter.server.e r2 = new com.tplink.tpm5.component.more.vpn.adapter.server.e
            r2.<init>(r11, r13)
            r1.setOnClickListener(r2)
            gk.gi r1 = r12.S()
            android.widget.TextView r1 = r1.f82180i
            com.tplink.tpm5.component.more.vpn.adapter.server.f r2 = new com.tplink.tpm5.component.more.vpn.adapter.server.f
            r2.<init>(r11, r13)
            r1.setOnClickListener(r2)
            gk.gi r1 = r12.S()
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82181j
            com.tplink.tpm5.component.more.vpn.adapter.server.g r2 = new com.tplink.tpm5.component.more.vpn.adapter.server.g
            r2.<init>(r11, r13)
            r1.setOnLongClickListener(r2)
            gk.gi r13 = r12.S()
            android.widget.TextView r13 = r13.f82177f
            com.tplink.tpm5.component.more.vpn.adapter.server.h r1 = new com.tplink.tpm5.component.more.vpn.adapter.server.h
            r1.<init>(r11, r12, r0)
            r13.setOnClickListener(r1)
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter.m(com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter$b, com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean):void");
    }

    /* access modifiers changed from: private */
    public static final void n(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean, View view) {
        if (f69378g == null) {
            f69378g = new c();
        }
        if (!f69378g.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter", "bindServerView$lambda$1", new Object[]{view}))) {
            f0.p(vPNServerAdapter, "this$0");
            f0.p(vPNServerBean, "$server");
            a aVar = vPNServerAdapter.f69384f;
            if (aVar == null) {
                f0.S("onItemClickListener");
                aVar = null;
            }
            aVar.a(vPNServerBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void o(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean, View view) {
        if (f69378g == null) {
            f69378g = new c();
        }
        if (!f69378g.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter", "bindServerView$lambda$2", new Object[]{view}))) {
            f0.p(vPNServerAdapter, "this$0");
            f0.p(vPNServerBean, "$server");
            a aVar = vPNServerAdapter.f69384f;
            if (aVar == null) {
                f0.S("onItemClickListener");
                aVar = null;
            }
            aVar.a(vPNServerBean);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean p(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean, View view) {
        f0.p(vPNServerAdapter, "this$0");
        f0.p(vPNServerBean, "$server");
        a aVar = vPNServerAdapter.f69384f;
        if (aVar == null) {
            f0.S("onItemClickListener");
            aVar = null;
        }
        aVar.d(vPNServerBean, f0.g(vPNServerBean.getEnable(), Boolean.TRUE));
        return true;
    }

    /* access modifiers changed from: private */
    public static final void q(VPNServerAdapter vPNServerAdapter, b bVar, List list, View view) {
        if (f69378g == null) {
            f69378g = new c();
        }
        if (!f69378g.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter", "bindServerView$lambda$4", new Object[]{view}))) {
            f0.p(vPNServerAdapter, "this$0");
            f0.p(bVar, "$holder");
            vPNServerAdapter.t(bVar, list);
        }
    }

    private final void r(b bVar, VPNServerBean vPNServerBean) {
        j jVar;
        TPConstraintCardView tPConstraintCardView;
        List<ClientBean> clientList = vPNServerBean.getClientList();
        Context context = bVar.S().getRoot().getContext();
        f0.o(context, "context");
        boolean q10 = g.q(context);
        bVar.S().f82177f.setClickable(!q10);
        if (q10) {
            tPConstraintCardView = bVar.S().f82174c;
            jVar = new j(this, bVar, clientList);
        } else {
            tPConstraintCardView = bVar.S().f82174c;
            jVar = null;
        }
        tPConstraintCardView.setOnClickListener(jVar);
        TPConstraintCardView tPConstraintCardView2 = bVar.S().f82174c;
        f0.o(tPConstraintCardView2, "holder.binding.vpnServerClientsCard");
        g.g(tPConstraintCardView2).r(new VPNServerAdapter$handleClientAccessibility$2(bVar, clientList, context)).h(new VPNServerAdapter$handleClientAccessibility$3(clientList, bVar, context));
    }

    /* access modifiers changed from: private */
    public static final void s(VPNServerAdapter vPNServerAdapter, b bVar, List list, View view) {
        if (f69378g == null) {
            f69378g = new c();
        }
        if (!f69378g.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter", "handleClientAccessibility$lambda$6", new Object[]{view}))) {
            f0.p(vPNServerAdapter, "this$0");
            f0.p(bVar, "$holder");
            vPNServerAdapter.t(bVar, list);
        }
    }

    private final void t(b bVar, List<ClientBean> list) {
        TextView textView;
        int i10;
        Collection collection = list;
        boolean z10 = true;
        if (collection == null || collection.isEmpty()) {
            bVar.S().f82177f.setVisibility(8);
            bVar.S().f82175d.setVisibility(8);
            return;
        }
        Context context = bVar.S().getRoot().getContext();
        RecyclerView recyclerView = bVar.S().f82175d;
        f0.o(recyclerView, "holder.binding.vpnServerClientsRv");
        if (recyclerView.getVisibility() != 8) {
            z10 = false;
        }
        if (z10) {
            bVar.S().f82175d.setVisibility(0);
            textView = bVar.S().f82177f;
            i10 = R.string.vpn_server_hide;
        } else {
            bVar.S().f82175d.setVisibility(8);
            textView = bVar.S().f82177f;
            i10 = R.string.vpn_server_show;
        }
        textView.setText(context.getString(i10));
    }

    private final void u(b bVar, VPNServerBean vPNServerBean) {
        i iVar;
        ConstraintLayout constraintLayout;
        Context context = bVar.S().getRoot().getContext();
        f0.o(context, "context");
        boolean q10 = g.q(context);
        bVar.S().f82181j.setClickable(!q10);
        bVar.S().f82181j.setLongClickable(!q10);
        bVar.S().f82180i.setClickable(!q10);
        if (q10) {
            constraintLayout = bVar.S().f82178g;
            iVar = new i(this, vPNServerBean);
        } else {
            constraintLayout = bVar.S().f82178g;
            iVar = null;
        }
        constraintLayout.setOnClickListener(iVar);
        ConstraintLayout constraintLayout2 = bVar.S().f82178g;
        f0.o(constraintLayout2, "holder.binding.vpnServerCv");
        com.tplink.design.util.accessibility.d g10 = g.g(constraintLayout2);
        String string = context.getString(R.string.common_delete);
        f0.o(string, "context.getString(R.string.common_delete)");
        g10.q(R.string.common_delete, string, new VPNServerAdapter$handleServerAccessibility$2(this, vPNServerBean)).r(new VPNServerAdapter$handleServerAccessibility$3(vPNServerBean, bVar, context)).h(new VPNServerAdapter$handleServerAccessibility$4(context)).g();
    }

    /* access modifiers changed from: private */
    public static final void v(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean, View view) {
        if (f69378g == null) {
            f69378g = new c();
        }
        if (!f69378g.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/VPNServerAdapter", "handleServerAccessibility$lambda$5", new Object[]{view}))) {
            f0.p(vPNServerAdapter, "this$0");
            f0.p(vPNServerBean, "$server");
            a aVar = vPNServerAdapter.f69384f;
            if (aVar == null) {
                f0.S("onItemClickListener");
                aVar = null;
            }
            aVar.a(vPNServerBean);
        }
    }

    public int getItemCount() {
        return this.f69379a.size();
    }

    /* renamed from: w */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        VPNServerBean vPNServerBean = this.f69379a.get(i10);
        m(bVar, vPNServerBean);
        l(bVar, vPNServerBean);
        u(bVar, vPNServerBean);
        r(bVar, vPNServerBean);
    }

    @NotNull
    /* renamed from: x */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        gi d10 = gi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…, parent, false\n        )");
        return new b(this, d10);
    }

    public final void y(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69384f = aVar;
    }

    public final void z(@NotNull List<VPNServerBean> list) {
        f0.p(list, "serverList");
        this.f69379a = list;
        notifyDataSetChanged();
    }
}
