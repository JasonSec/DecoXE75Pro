package com.tplink.apps.feature.lan.ip.dhcp.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.dhcp.adapter.PopMenuHookAdapter;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPModeFragment;
import com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.text.TPTextField;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\t*\u0007>BFJNRV\b\u0007\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001]B\u0007¢\u0006\u0004\bZ\u0010[J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J$\u0010'\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010(\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0014H\u0016J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010\"\u001a\u00020-H\u0016J\u0010\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0016J\b\u00102\u001a\u00020\fH\u0014J\b\u00103\u001a\u00020\u0004H\u0014J\b\u00104\u001a\u00020\u0004H\u0014R\u001b\u0010:\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006^"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/d;", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPModeFragment$b;", "Lkotlin/d1;", "R1", "Landroid/view/View;", "view", "c2", "S1", "W1", "e2", "", "Z1", "X1", "Y1", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "bean", "P1", "Q1", "", "enable", "k2", "isDHCPServerMode", "j2", "L1", "O1", "b2", "m2", "N1", "clickable", "l2", "a2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "K1", "l1", "mode", "J", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Q0", "g1", "f1", "Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel;", "o", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "mMenuDone", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$e", "q", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$e;", "lessTimeTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$g", "r", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$g;", "remoteServerAddressTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$i", "s", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$i;", "startIpTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$c", "t", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$c;", "gatewayTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$b", "u", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$b;", "endIpTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$f", "v", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$f;", "primaryDnsTextWatcher", "com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$h", "w", "Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$h;", "secondaryDnsTextWatcher", "<init>", "()V", "x", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class DHCPServerConfigFragment extends Hilt_DHCPServerConfigFragment<s7.d> implements DHCPModeFragment.b {
    public static final float A = 1.0f;
    private static sb.c B = null;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final a f31948x = new a((u) null);

    /* renamed from: y  reason: collision with root package name */
    public static final int f31949y = 1;

    /* renamed from: z  reason: collision with root package name */
    public static final float f31950z = 0.5f;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31951o = FragmentViewModelLazyKt.h(this, n0.d(DHCPServerViewModel.class), new DHCPServerConfigFragment$special$$inlined$activityViewModels$default$1(this), new DHCPServerConfigFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DHCPServerConfigFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f31952p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final e f31953q = new e(this);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final g f31954r = new g(this);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final i f31955s = new i(this);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final c f31956t = new c(this);
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final b f31957u = new b(this);
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final f f31958v = new f(this);
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final h f31959w = new h(this);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$a;", "", "", "FULL_TRANSPARENCY", "F", "HALF_TRANSPARENCY", "", "LEASE_TIME_MIN", "I", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$b", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31960a;

        b(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31960a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x00f8  */
        /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r8) {
            /*
                r7 = this;
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.c(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r2 = ""
                boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L_0x0040
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31960a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.f34830l
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                int r1 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_blank_notice
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_end_ip
                java.lang.String r5 = r0.getString(r5)
                r4[r2] = r5
                java.lang.String r0 = r0.getString(r1, r4)
            L_0x003b:
                r8.setError((java.lang.CharSequence) r0)
                goto L_0x00ef
            L_0x0040:
                if (r0 == 0) goto L_0x004b
                int r1 = r0.length()
                if (r1 != 0) goto L_0x0049
                goto L_0x004b
            L_0x0049:
                r1 = r2
                goto L_0x004c
            L_0x004b:
                r1 = r3
            L_0x004c:
                if (r1 == 0) goto L_0x00e5
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r4 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r4 = r4.M1()
                java.lang.String r4 = r4.D()
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r5 = r5.M1()
                java.lang.String r5 = r5.I()
                boolean r0 = r0.T(r1, r4, r5)
                if (r0 == 0) goto L_0x00a1
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                boolean r0 = r0.U(r1)
                if (r0 == 0) goto L_0x0083
                goto L_0x00a1
            L_0x0083:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x0090
                goto L_0x0097
            L_0x0090:
                java.lang.String r8 = java.lang.String.valueOf(r8)
                r0.F(r8)
            L_0x0097:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31960a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.f34830l
                r0 = 0
                goto L_0x003b
            L_0x00a1:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r8 = r8.M1()
                java.lang.String r8 = r8.D()
                int r8 = vd.b.a(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r0 = r0.I()
                int r0 = vd.b.a(r0)
                r8 = r8 & r0
                int r0 = ~r0
                r0 = r0 | r8
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r1 = r7.f31960a
                s7.d r1 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r1)
                com.tplink.design.text.TPTextField r1 = r1.f34830l
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r4 = r7.f31960a
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_ip_address_notice
                r6 = 2
                java.lang.Object[] r6 = new java.lang.Object[r6]
                int r8 = r8 + r3
                java.lang.String r8 = vd.b.b(r8)
                r6[r2] = r8
                int r0 = r0 - r3
                java.lang.String r8 = vd.b.b(r0)
                r6[r3] = r8
                java.lang.String r8 = r4.getString(r5, r6)
                r1.setError((java.lang.CharSequence) r8)
                goto L_0x00ef
            L_0x00e5:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31960a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.f34830l
                goto L_0x003b
            L_0x00ef:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31960a
                android.view.MenuItem r8 = r8.f31952p
                if (r8 != 0) goto L_0x00f8
                goto L_0x0110
            L_0x00f8:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x010d
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31960a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x010d
                r2 = r3
            L_0x010d:
                r8.setEnabled(r2)
            L_0x0110:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.b.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$c", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31961a;

        c(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31961a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x00df  */
        /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r8) {
            /*
                r7 = this;
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.b(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r2 = ""
                boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
                r2 = 0
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x002f
            L_0x0022:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31961a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.f34832n
                r8.setError((java.lang.CharSequence) r2)
                goto L_0x00d6
            L_0x002f:
                if (r0 == 0) goto L_0x003a
                int r1 = r0.length()
                if (r1 != 0) goto L_0x0038
                goto L_0x003a
            L_0x0038:
                r1 = r3
                goto L_0x003b
            L_0x003a:
                r1 = r4
            L_0x003b:
                if (r1 == 0) goto L_0x00cb
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r5 = r5.M1()
                java.lang.String r5 = r5.D()
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r6 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r6 = r6.M1()
                java.lang.String r6 = r6.I()
                boolean r0 = r0.T(r1, r5, r6)
                if (r0 == 0) goto L_0x0087
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                boolean r0 = r0.U(r1)
                if (r0 == 0) goto L_0x0072
                goto L_0x0087
            L_0x0072:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x007f
                goto L_0x0022
            L_0x007f:
                java.lang.String r8 = java.lang.String.valueOf(r8)
                r0.G(r8)
                goto L_0x0022
            L_0x0087:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r8 = r8.M1()
                java.lang.String r8 = r8.D()
                int r8 = vd.b.a(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r0 = r0.I()
                int r0 = vd.b.a(r0)
                r8 = r8 & r0
                int r0 = ~r0
                r0 = r0 | r8
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r1 = r7.f31961a
                s7.d r1 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r1)
                com.tplink.design.text.TPTextField r1 = r1.f34832n
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r2 = r7.f31961a
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_ip_address_notice
                r6 = 2
                java.lang.Object[] r6 = new java.lang.Object[r6]
                int r8 = r8 + r4
                java.lang.String r8 = vd.b.b(r8)
                r6[r3] = r8
                int r0 = r0 - r4
                java.lang.String r8 = vd.b.b(r0)
                r6[r4] = r8
                java.lang.String r8 = r2.getString(r5, r6)
                r1.setError((java.lang.CharSequence) r8)
                goto L_0x00d6
            L_0x00cb:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31961a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.f34832n
                r8.setError((java.lang.CharSequence) r0)
            L_0x00d6:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31961a
                android.view.MenuItem r8 = r8.f31952p
                if (r8 != 0) goto L_0x00df
                goto L_0x00f7
            L_0x00df:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x00f4
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31961a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x00f4
                r3 = r4
            L_0x00f4:
                r8.setEnabled(r3)
            L_0x00f7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.c.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31962a;

        d(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31962a = dHCPServerConfigFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f31962a.M1().o(z10);
                DHCPServerConfigFragment dHCPServerConfigFragment = this.f31962a;
                dHCPServerConfigFragment.j2(dHCPServerConfigFragment.M1().x(), this.f31962a.M1().R());
            }
            DHCPServerConfigFragment.B1(this.f31962a).f34824f.K(z10);
            MenuItem A1 = this.f31962a.f31952p;
            if (A1 != null) {
                A1.setEnabled(this.f31962a.M1().q() && this.f31962a.Z1());
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$e", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31963a;

        e(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31963a = dHCPServerConfigFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            boolean z10 = false;
            if (f0.g(String.valueOf(editable), "") || editable == null) {
                tPTextField = DHCPServerConfigFragment.B1(this.f31963a).f34836r;
                DHCPServerConfigFragment dHCPServerConfigFragment = this.f31963a;
                str = dHCPServerConfigFragment.getString(c.e.mp_wl_dhcp_blank_notice, dHCPServerConfigFragment.getString(c.e.mp_wl_dhcp_the_lease_time));
            } else {
                l lVar = new l(1, this.f31963a.M1().E());
                Integer X0 = t.X0(editable.toString());
                if (X0 != null && lVar.t(X0.intValue())) {
                    com.tplink.apps.data.lan.ip.dhcp.model.a s10 = this.f31963a.M1().s();
                    if (s10 != null) {
                        s10.I(t.X0(editable.toString()));
                    }
                    tPTextField = DHCPServerConfigFragment.B1(this.f31963a).f34836r;
                    str = null;
                } else {
                    tPTextField = DHCPServerConfigFragment.B1(this.f31963a).f34836r;
                    if (this.f31963a.M1().P()) {
                        DHCPServerConfigFragment dHCPServerConfigFragment2 = this.f31963a;
                        str = dHCPServerConfigFragment2.getString(c.e.mp_wl_dhcp_lease_time_error_notice, TerminalMeta.ANDROID, String.valueOf(dHCPServerConfigFragment2.M1().E()));
                    } else {
                        str = this.f31963a.getString(c.e.mp_wl_common_invalid_params_with_range, 1, Integer.valueOf(this.f31963a.M1().E()));
                    }
                }
            }
            tPTextField.setError((CharSequence) str);
            MenuItem A1 = this.f31963a.f31952p;
            if (A1 != null) {
                if (this.f31963a.M1().q() && this.f31963a.Z1()) {
                    z10 = true;
                }
                A1.setEnabled(z10);
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$f", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31964a;

        f(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31964a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r5) {
            /*
                r4 = this;
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31964a
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r5)
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.a(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r5)
                java.lang.String r2 = ""
                boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
                r2 = 0
                r3 = 1
                if (r1 != 0) goto L_0x0039
                if (r0 == 0) goto L_0x002c
                int r1 = r0.length()
                if (r1 != 0) goto L_0x002a
                goto L_0x002c
            L_0x002a:
                r1 = r2
                goto L_0x002d
            L_0x002c:
                r1 = r3
            L_0x002d:
                if (r1 == 0) goto L_0x0030
                goto L_0x0039
            L_0x0030:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31964a
                s7.d r5 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r5)
                com.tplink.design.text.TPTextField r5 = r5.f34839u
                goto L_0x0056
            L_0x0039:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31964a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x0046
                goto L_0x004d
            L_0x0046:
                java.lang.String r5 = java.lang.String.valueOf(r5)
                r0.B(r5)
            L_0x004d:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31964a
                s7.d r5 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r5)
                com.tplink.design.text.TPTextField r5 = r5.f34839u
                r0 = 0
            L_0x0056:
                r5.setError((java.lang.CharSequence) r0)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31964a
                android.view.MenuItem r5 = r5.f31952p
                if (r5 != 0) goto L_0x0062
                goto L_0x007a
            L_0x0062:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31964a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x0077
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31964a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x0077
                r2 = r3
            L_0x0077:
                r5.setEnabled(r2)
            L_0x007a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.f.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$g", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31965a;

        g(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31965a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0082  */
        /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r7) {
            /*
                r6 = this;
                java.lang.String r0 = java.lang.String.valueOf(r7)
                java.lang.String r1 = ""
                boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L_0x002c
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r7 = r6.f31965a
                s7.d r7 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r7)
                com.tplink.design.text.TPTextField r7 = r7.f34841w
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                int r3 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_blank_notice
                java.lang.Object[] r4 = new java.lang.Object[r2]
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_remote_server_address
                java.lang.String r5 = r0.getString(r5)
                r4[r1] = r5
                java.lang.String r0 = r0.getString(r3, r4)
            L_0x0028:
                r7.setError((java.lang.CharSequence) r0)
                goto L_0x0079
            L_0x002c:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r3 = java.lang.String.valueOf(r7)
                r4 = 2
                r5 = 0
                boolean r0 = com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel.W(r0, r3, r5, r4, r5)
                if (r0 == 0) goto L_0x005e
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x004b
                goto L_0x0052
            L_0x004b:
                java.lang.String r7 = java.lang.String.valueOf(r7)
                r0.J(r7)
            L_0x0052:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r7 = r6.f31965a
                s7.d r7 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r7)
                com.tplink.design.text.TPTextField r7 = r7.f34841w
                r7.setError((java.lang.CharSequence) r5)
                goto L_0x0079
            L_0x005e:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r7 = r6.f31965a
                s7.d r7 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r7)
                com.tplink.design.text.TPTextField r7 = r7.f34841w
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                int r3 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_invaild_notice
                java.lang.Object[] r4 = new java.lang.Object[r2]
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_remote_server_address
                java.lang.String r5 = r0.getString(r5)
                r4[r1] = r5
                java.lang.String r0 = r0.getString(r3, r4)
                goto L_0x0028
            L_0x0079:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r7 = r6.f31965a
                android.view.MenuItem r7 = r7.f31952p
                if (r7 != 0) goto L_0x0082
                goto L_0x009a
            L_0x0082:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x0097
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r6.f31965a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x0097
                r1 = r2
            L_0x0097:
                r7.setEnabled(r1)
            L_0x009a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.g.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$h", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31966a;

        h(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31966a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r5) {
            /*
                r4 = this;
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31966a
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r5)
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.a(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r5)
                java.lang.String r2 = ""
                boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
                r2 = 0
                r3 = 1
                if (r1 != 0) goto L_0x0039
                if (r0 == 0) goto L_0x002c
                int r1 = r0.length()
                if (r1 != 0) goto L_0x002a
                goto L_0x002c
            L_0x002a:
                r1 = r2
                goto L_0x002d
            L_0x002c:
                r1 = r3
            L_0x002d:
                if (r1 == 0) goto L_0x0030
                goto L_0x0039
            L_0x0030:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31966a
                s7.d r5 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r5)
                com.tplink.design.text.TPTextField r5 = r5.f34843y
                goto L_0x0056
            L_0x0039:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31966a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x0046
                goto L_0x004d
            L_0x0046:
                java.lang.String r5 = java.lang.String.valueOf(r5)
                r0.C(r5)
            L_0x004d:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31966a
                s7.d r5 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r5)
                com.tplink.design.text.TPTextField r5 = r5.f34843y
                r0 = 0
            L_0x0056:
                r5.setError((java.lang.CharSequence) r0)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r4.f31966a
                android.view.MenuItem r5 = r5.f31952p
                if (r5 != 0) goto L_0x0062
                goto L_0x007a
            L_0x0062:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31966a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x0077
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r4.f31966a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x0077
                r2 = r3
            L_0x0077:
                r5.setEnabled(r2)
            L_0x007a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.h.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment$i", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DHCPServerConfigFragment f31967a;

        i(DHCPServerConfigFragment dHCPServerConfigFragment) {
            this.f31967a = dHCPServerConfigFragment;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x00f8  */
        /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r8) {
            /*
                r7 = this;
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                android.content.Context r0 = r0.requireContext()
                java.lang.String r1 = "requireContext()"
                kotlin.jvm.internal.f0.o(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r0 = com.tplink.apps.extensions.talkback.d.c(r0, r1)
                java.lang.String r1 = java.lang.String.valueOf(r8)
                java.lang.String r2 = ""
                boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L_0x0040
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31967a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.A
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                int r1 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_blank_notice
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_start_ip
                java.lang.String r5 = r0.getString(r5)
                r4[r2] = r5
                java.lang.String r0 = r0.getString(r1, r4)
            L_0x003b:
                r8.setError((java.lang.CharSequence) r0)
                goto L_0x00ef
            L_0x0040:
                if (r0 == 0) goto L_0x004b
                int r1 = r0.length()
                if (r1 != 0) goto L_0x0049
                goto L_0x004b
            L_0x0049:
                r1 = r2
                goto L_0x004c
            L_0x004b:
                r1 = r3
            L_0x004c:
                if (r1 == 0) goto L_0x00e5
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r4 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r4 = r4.M1()
                java.lang.String r4 = r4.D()
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r5 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r5 = r5.M1()
                java.lang.String r5 = r5.I()
                boolean r0 = r0.T(r1, r4, r5)
                if (r0 == 0) goto L_0x00a1
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r1 = java.lang.String.valueOf(r8)
                boolean r0 = r0.U(r1)
                if (r0 == 0) goto L_0x0083
                goto L_0x00a1
            L_0x0083:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.s()
                if (r0 != 0) goto L_0x0090
                goto L_0x0097
            L_0x0090:
                java.lang.String r8 = java.lang.String.valueOf(r8)
                r0.K(r8)
            L_0x0097:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31967a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.A
                r0 = 0
                goto L_0x003b
            L_0x00a1:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r8 = r8.M1()
                java.lang.String r8 = r8.D()
                int r8 = vd.b.a(r8)
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                java.lang.String r0 = r0.I()
                int r0 = vd.b.a(r0)
                r8 = r8 & r0
                int r0 = ~r0
                r0 = r0 | r8
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r1 = r7.f31967a
                s7.d r1 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r1)
                com.tplink.design.text.TPTextField r1 = r1.A
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r4 = r7.f31967a
                int r5 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_ip_address_notice
                r6 = 2
                java.lang.Object[] r6 = new java.lang.Object[r6]
                int r8 = r8 + r3
                java.lang.String r8 = vd.b.b(r8)
                r6[r2] = r8
                int r0 = r0 - r3
                java.lang.String r8 = vd.b.b(r0)
                r6[r3] = r8
                java.lang.String r8 = r4.getString(r5, r6)
                r1.setError((java.lang.CharSequence) r8)
                goto L_0x00ef
            L_0x00e5:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31967a
                s7.d r8 = com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.B1(r8)
                com.tplink.design.text.TPTextField r8 = r8.A
                goto L_0x003b
            L_0x00ef:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r8 = r7.f31967a
                android.view.MenuItem r8 = r8.f31952p
                if (r8 != 0) goto L_0x00f8
                goto L_0x0110
            L_0x00f8:
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r0.M1()
                boolean r0 = r0.q()
                if (r0 == 0) goto L_0x010d
                com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment r0 = r7.f31967a
                boolean r0 = r0.Z1()
                if (r0 == 0) goto L_0x010d
                r2 = r3
            L_0x010d:
                r8.setEnabled(r2)
            L_0x0110:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.i.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ s7.d B1(DHCPServerConfigFragment dHCPServerConfigFragment) {
        return (s7.d) dHCPServerConfigFragment.N0();
    }

    private final void L1(boolean z10) {
        if (z10) {
            ((s7.d) N0()).A.addTextChangedListener(this.f31955s);
            ((s7.d) N0()).f34830l.addTextChangedListener(this.f31957u);
            ((s7.d) N0()).f34832n.addTextChangedListener(this.f31956t);
            ((s7.d) N0()).f34839u.addTextChangedListener(this.f31958v);
            ((s7.d) N0()).f34843y.addTextChangedListener(this.f31959w);
            ((s7.d) N0()).f34836r.addTextChangedListener(this.f31953q);
            ((s7.d) N0()).f34841w.removeTextChangedListener(this.f31954r);
            return;
        }
        ((s7.d) N0()).A.removeTextChangedListener(this.f31955s);
        ((s7.d) N0()).f34830l.removeTextChangedListener(this.f31957u);
        ((s7.d) N0()).f34832n.removeTextChangedListener(this.f31956t);
        ((s7.d) N0()).f34839u.removeTextChangedListener(this.f31958v);
        ((s7.d) N0()).f34843y.removeTextChangedListener(this.f31959w);
        ((s7.d) N0()).f34836r.removeTextChangedListener(this.f31953q);
        ((s7.d) N0()).f34841w.addTextChangedListener(this.f31954r);
    }

    /* access modifiers changed from: private */
    public final DHCPServerViewModel M1() {
        return (DHCPServerViewModel) this.f31951o.getValue();
    }

    /* access modifiers changed from: private */
    public final void N1() {
        boolean Q = M1().Q();
        boolean O = M1().O();
        boolean N = M1().N();
        boolean z10 = true;
        boolean z11 = !M1().L();
        int i10 = 0;
        boolean z12 = (M1().x() && M1().R()) || !M1().P();
        TPConstraintCardView tPConstraintCardView = ((s7.d) N0()).f34834p;
        f0.o(tPConstraintCardView, "viewBinding.ipConfigReadOnlyCv");
        tPConstraintCardView.setVisibility(z11 && z12 ? 0 : 8);
        TPConstraintCardView tPConstraintCardView2 = ((s7.d) N0()).f34833o;
        f0.o(tPConstraintCardView2, "viewBinding.ipConfigCv");
        tPConstraintCardView2.setVisibility(!z11 && z12 ? 0 : 8);
        s7.d dVar = (s7.d) N0();
        dVar.f34824f.setEnabled(!Q);
        dVar.f34827i.setEnabled(!Q);
        dVar.A.setEnabled(!Q);
        dVar.f34830l.setEnabled(!Q);
        if (!O) {
            TPTwoLineItemView tPTwoLineItemView = ((s7.d) N0()).f34838t;
            f0.o(tPTwoLineItemView, "viewBinding.primaryDnsItem");
            tPTwoLineItemView.setVisibility(8);
            TPTextField tPTextField = ((s7.d) N0()).f34839u;
            f0.o(tPTextField, "viewBinding.primaryDnsTf");
            tPTextField.setVisibility(8);
            TPTwoLineItemView tPTwoLineItemView2 = ((s7.d) N0()).f34842x;
            f0.o(tPTwoLineItemView2, "viewBinding.secondaryDnsItem");
            tPTwoLineItemView2.setVisibility(8);
            TPTextField tPTextField2 = ((s7.d) N0()).f34843y;
            f0.o(tPTextField2, "viewBinding.secondaryDnsTf");
            tPTextField2.setVisibility(8);
        }
        dVar.f34832n.setEnabled(!Q && M1().S());
        dVar.f34839u.setEnabled(!Q && N);
        TPTextField tPTextField3 = dVar.f34843y;
        if (Q || !N) {
            z10 = false;
        }
        tPTextField3.setEnabled(z10);
        dVar.f34836r.setEnabled(!Q);
        dVar.f34841w.setEnabled(!Q);
        if (M1().Y()) {
            TextView textView = ((s7.d) N0()).f34828j;
            f0.o(textView, "viewBinding.dhcpSettingDisableHint");
            if (!Q) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            TextView textView2 = ((s7.d) N0()).f34837s;
            f0.o(textView2, "viewBinding.managerTipTv");
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = ((s7.d) N0()).f34828j;
        f0.o(textView3, "viewBinding.dhcpSettingDisableHint");
        textView3.setVisibility(8);
        TextView textView4 = ((s7.d) N0()).f34837s;
        f0.o(textView4, "viewBinding.managerTipTv");
        if (!Q) {
            i10 = 8;
        }
        textView4.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = r0.v();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O1() {
        /*
            r5 = this;
            com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r5.M1()
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r0.H()
            r1 = 0
            if (r0 == 0) goto L_0x0016
            java.lang.Integer r0 = r0.v()
            if (r0 == 0) goto L_0x0016
            int r0 = r0.intValue()
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 <= 0) goto L_0x0050
            t1.c r2 = r5.N0()
            s7.d r2 = (s7.d) r2
            android.widget.TextView r2 = r2.f34826h
            r2.setVisibility(r1)
            r2 = 1
            t1.c r3 = r5.N0()
            s7.d r3 = (s7.d) r3
            android.widget.TextView r3 = r3.f34826h
            if (r0 <= r2) goto L_0x003e
            int r4 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_server_ips_assigned
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2[r1] = r0
            java.lang.String r0 = r5.getString(r4, r2)
            goto L_0x004c
        L_0x003e:
            int r4 = com.tplink.apps.feature.ip.c.e.mp_wl_dhcp_server_ip_assigned
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2[r1] = r0
            java.lang.String r0 = r5.getString(r4, r2)
        L_0x004c:
            r3.setText(r0)
            goto L_0x005d
        L_0x0050:
            t1.c r0 = r5.N0()
            s7.d r0 = (s7.d) r0
            android.widget.TextView r0 = r0.f34826h
            r1 = 8
            r0.setVisibility(r1)
        L_0x005d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.O1():void");
    }

    /* access modifiers changed from: private */
    public final void P1(com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        String str;
        ((s7.d) N0()).f34824f.getActionSwitch().setChecked(aVar.r());
        boolean z10 = true;
        if (aVar.r()) {
            if (!M1().M()) {
                ((s7.d) N0()).f34827i.setVisibility(0);
                ((s7.d) N0()).f34824f.K(true);
            } else {
                ((s7.d) N0()).f34827i.setVisibility(8);
                ((s7.d) N0()).f34824f.K(false);
            }
            ((s7.d) N0()).f34827i.setContentText(f0.g(aVar.o(), DHCPModeFragment.f31941s) ? c.e.mp_wl_dhcp_dhcp_server : c.e.mp_wl_dhcp_dhcp_relay);
        } else {
            ((s7.d) N0()).f34827i.setVisibility(8);
        }
        if (!aVar.r() || !f0.g(aVar.o(), DHCPModeFragment.f31941s)) {
            ((s7.d) N0()).f34833o.setVisibility(8);
            ((s7.d) N0()).f34820b.setVisibility(8);
        } else {
            ((s7.d) N0()).f34833o.setVisibility(0);
            a2();
        }
        if (!aVar.r() || f0.g(aVar.o(), DHCPModeFragment.f31941s)) {
            ((s7.d) N0()).f34840v.setVisibility(8);
            ((s7.d) N0()).C.setVisibility(8);
        } else {
            ((s7.d) N0()).f34840v.setVisibility(0);
            ((s7.d) N0()).C.setVisibility(0);
        }
        ((s7.d) N0()).A.setText(aVar.y());
        ((s7.d) N0()).f34830l.setText(aVar.t());
        ((s7.d) N0()).f34832n.setText(aVar.u());
        ((s7.d) N0()).f34839u.setText(aVar.p());
        ((s7.d) N0()).f34843y.setText(aVar.q());
        String str2 = "";
        ((s7.d) N0()).f34836r.setText(aVar.w() == null ? str2 : String.valueOf(aVar.w()));
        ((s7.d) N0()).f34844z.setContentText(aVar.y());
        ((s7.d) N0()).f34829k.setContentText(aVar.t());
        String u10 = aVar.u();
        if (u10 == null || u10.length() == 0) {
            ((s7.d) N0()).f34831m.setVisibility(8);
        } else {
            ((s7.d) N0()).f34831m.setContentText(aVar.u());
        }
        String p10 = aVar.p();
        if (p10 == null || p10.length() == 0) {
            ((s7.d) N0()).f34838t.setVisibility(8);
            if (!M1().N()) {
                ((s7.d) N0()).f34839u.setVisibility(8);
            }
        } else {
            ((s7.d) N0()).f34838t.setContentText(aVar.p());
        }
        String q10 = aVar.q();
        if (!(q10 == null || q10.length() == 0)) {
            z10 = false;
        }
        TPTwoLineItemView tPTwoLineItemView = ((s7.d) N0()).f34842x;
        if (z10) {
            tPTwoLineItemView.setVisibility(8);
            if (!M1().N()) {
                ((s7.d) N0()).f34843y.setVisibility(8);
            }
        } else {
            tPTwoLineItemView.setContentText(aVar.q());
        }
        TPTwoLineItemView tPTwoLineItemView2 = ((s7.d) N0()).f34835q;
        if (aVar.w() != null) {
            str2 = String.valueOf(aVar.w());
        }
        tPTwoLineItemView2.setContentText(str2);
        ((s7.d) N0()).f34841w.setText(aVar.x());
        O1();
        N1();
        if (M1().K()) {
            com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
            if (s10 == null || (str = s10.s()) == null) {
                str = "off";
            }
            k2(str);
        }
    }

    /* access modifiers changed from: private */
    public final void Q1(com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        int i10 = 0;
        ((s7.d) N0()).f34833o.setVisibility(0);
        ((s7.d) N0()).A.setText(aVar.y());
        ((s7.d) N0()).f34830l.setText(aVar.t());
        ((s7.d) N0()).f34832n.setText(aVar.u());
        ((s7.d) N0()).f34839u.setText(aVar.p());
        ((s7.d) N0()).f34843y.setText(aVar.q());
        String str = "";
        ((s7.d) N0()).f34836r.setText(aVar.w() == null ? str : String.valueOf(aVar.w()));
        ((s7.d) N0()).f34844z.setContentText(aVar.y());
        ((s7.d) N0()).f34829k.setContentText(aVar.t());
        String u10 = aVar.u();
        boolean z10 = true;
        if (u10 == null || u10.length() == 0) {
            ((s7.d) N0()).f34831m.setVisibility(8);
        } else {
            ((s7.d) N0()).f34831m.setContentText(aVar.u());
        }
        String p10 = aVar.p();
        if (p10 == null || p10.length() == 0) {
            ((s7.d) N0()).f34838t.setVisibility(8);
            if (!M1().N()) {
                ((s7.d) N0()).f34839u.setVisibility(8);
            }
        } else {
            ((s7.d) N0()).f34838t.setContentText(aVar.p());
        }
        String q10 = aVar.q();
        if (!(q10 == null || q10.length() == 0)) {
            z10 = false;
        }
        TPTwoLineItemView tPTwoLineItemView = ((s7.d) N0()).f34842x;
        if (z10) {
            tPTwoLineItemView.setVisibility(8);
            if (!M1().N()) {
                ((s7.d) N0()).f34843y.setVisibility(8);
            }
        } else {
            tPTwoLineItemView.setContentText(aVar.q());
        }
        TPTwoLineItemView tPTwoLineItemView2 = ((s7.d) N0()).f34835q;
        if (aVar.w() != null) {
            str = String.valueOf(aVar.w());
        }
        tPTwoLineItemView2.setContentText(str);
        TPTextField tPTextField = ((s7.d) N0()).f34836r;
        f0.o(tPTextField, "viewBinding.leaseTimeTf");
        if (!M1().X()) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
        a2();
        O1();
        N1();
    }

    private final void R1() {
        M1().B();
        if (!M1().A()) {
            return;
        }
        if (!M1().L()) {
            M1().Z();
            return;
        }
        TPTwoLineItemView tPTwoLineItemView = ((s7.d) N0()).f34820b;
        f0.o(tPTwoLineItemView, "viewBinding.addressReservationItem");
        tPTwoLineItemView.setVisibility(M1().R() ? 0 : 8);
    }

    private final void S1() {
        String str;
        boolean z10 = true;
        setHasOptionsMenu(true);
        ((s7.d) N0()).B.f22378b.setTitle(getString(c.e.mp_wl_dhcp_dhcp_server));
        j1(((s7.d) N0()).B.f22378b);
        j2(M1().x(), M1().R());
        if (M1().K()) {
            ((s7.d) N0()).f34825g.setVisibility(0);
            ((s7.d) N0()).f34824f.setVisibility(8);
            ((s7.d) N0()).f34825g.setOnClickListener(new j(this));
            com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
            if (s10 == null || (str = s10.s()) == null) {
                str = "off";
            }
            k2(str);
        } else {
            ((s7.d) N0()).f34825g.setVisibility(8);
            ((s7.d) N0()).f34824f.setVisibility(0);
            ((s7.d) N0()).f34824f.getActionSwitch().setOnUserCheckedChangeListener(new d(this));
            ((s7.d) N0()).f34827i.setOnClickListener(new k(this));
        }
        ((s7.d) N0()).f34820b.setOnClickListener(new l(this));
        ((s7.d) N0()).f34836r.setPlaceholderText(getString(c.e.mp_wl_dhcp_bandwidth_range, 1, Integer.valueOf(M1().E())));
        MenuItem menuItem = this.f31952p;
        if (menuItem != null) {
            if (!M1().q() || !Z1()) {
                z10 = false;
            }
            menuItem.setEnabled(z10);
        }
        if (!M1().P()) {
            W1();
        }
        TPTwoLineItemView tPTwoLineItemView = ((s7.d) N0()).f34820b;
        f0.o(tPTwoLineItemView, "viewBinding.addressReservationItem");
        com.tplink.design.util.accessibility.g.g(tPTwoLineItemView).g();
    }

    /* access modifiers changed from: private */
    public static final void T1(DHCPServerConfigFragment dHCPServerConfigFragment, View view) {
        if (B == null) {
            B = new sb.c();
        }
        if (!B.b(sb.d.b("com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(dHCPServerConfigFragment, "this$0");
            f0.o(view, "it");
            dHCPServerConfigFragment.c2(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(DHCPServerConfigFragment dHCPServerConfigFragment, View view) {
        if (B == null) {
            B = new sb.c();
        }
        if (!B.b(sb.d.b("com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(dHCPServerConfigFragment, "this$0");
            Bundle bundle = new Bundle();
            com.tplink.apps.data.lan.ip.dhcp.model.a s10 = dHCPServerConfigFragment.M1().s();
            bundle.putString(DHCPModeFragment.f31943u, s10 != null ? s10.o() : null);
            DHCPModeFragment a10 = DHCPModeFragment.f31940r.a(bundle);
            a10.w1(dHCPServerConfigFragment);
            dHCPServerConfigFragment.getParentFragmentManager().u().C(c.b.fragment_page, a10).o((String) null).q();
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(DHCPServerConfigFragment dHCPServerConfigFragment, View view) {
        if (B == null) {
            B = new sb.c();
        }
        if (!B.b(sb.d.b("com/tplink/apps/feature/lan/ip/dhcp/view/DHCPServerConfigFragment", "initView$lambda$8", new Object[]{view}))) {
            f0.p(dHCPServerConfigFragment, "this$0");
            BaseMvvmFragment.W0(dHCPServerConfigFragment, "tplink://modular.platform/feature/lan/nat/address_reservation", (Bundle) null, (Integer) null, 6, (Object) null);
        }
    }

    private final void W1() {
        TPConstraintCardView tPConstraintCardView = ((s7.d) N0()).f34823e;
        f0.o(tPConstraintCardView, "viewBinding.dhcpConfigCv");
        tPConstraintCardView.setVisibility(8);
        TPConstraintCardView tPConstraintCardView2 = ((s7.d) N0()).f34840v;
        f0.o(tPConstraintCardView2, "viewBinding.remoteServerAddressCv");
        tPConstraintCardView2.setVisibility(8);
        ((s7.d) N0()).C.setVisibility(8);
        ((s7.d) N0()).f34840v.setVisibility(8);
    }

    private final boolean X1() {
        if (M1().K()) {
            com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
            if (!f0.g(s10 != null ? s10.s() : null, "on")) {
                return true;
            }
        }
        return false;
    }

    private final boolean Y1() {
        if (M1().K()) {
            return false;
        }
        com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
        return s10 != null && !s10.r();
    }

    /* access modifiers changed from: private */
    public final boolean Z1() {
        String str = null;
        if (!M1().P() && ((s7.d) N0()).A.getError() == null && ((s7.d) N0()).f34830l.getError() == null && ((s7.d) N0()).f34832n.getError() == null && ((s7.d) N0()).f34839u.getError() == null && ((s7.d) N0()).f34843y.getError() == null) {
            com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
            if ((s10 != null ? s10.t() : null) != null) {
                if (!M1().X()) {
                    return true;
                }
                com.tplink.apps.data.lan.ip.dhcp.model.a s11 = M1().s();
                if ((s11 != null ? s11.w() : null) != null && ((s7.d) N0()).f34836r.getError() == null) {
                    return true;
                }
            }
        }
        if ((Y1() || X1()) && M1().P()) {
            return true;
        }
        com.tplink.apps.data.lan.ip.dhcp.model.a s12 = M1().s();
        if (f0.g(s12 != null ? s12.o() : null, DHCPModeFragment.f31941s) && ((s7.d) N0()).A.getError() == null && ((s7.d) N0()).f34830l.getError() == null && ((s7.d) N0()).f34832n.getError() == null && ((s7.d) N0()).f34839u.getError() == null && ((s7.d) N0()).f34843y.getError() == null && ((s7.d) N0()).f34836r.getError() == null) {
            com.tplink.apps.data.lan.ip.dhcp.model.a s13 = M1().s();
            if ((s13 != null ? s13.t() : null) != null) {
                com.tplink.apps.data.lan.ip.dhcp.model.a s14 = M1().s();
                if ((s14 != null ? s14.w() : null) != null) {
                    return true;
                }
            }
        }
        com.tplink.apps.data.lan.ip.dhcp.model.a s15 = M1().s();
        if (s15 != null) {
            str = s15.o();
        }
        return f0.g(str, DHCPModeFragment.f31942t) && ((s7.d) N0()).f34841w.getError() == null && !f0.g(((s7.d) N0()).f34841w.getText(), "");
    }

    private final void a2() {
        TPTwoLineItemView tPTwoLineItemView;
        int i10 = 8;
        if (!M1().A() || !M1().R()) {
            tPTwoLineItemView = ((s7.d) N0()).f34820b;
        } else if (!M1().L()) {
            tPTwoLineItemView = ((s7.d) N0()).f34820b;
            f0.o(tPTwoLineItemView, "viewBinding.addressReservationItem");
            if (!f0.g(M1().z().f(), Boolean.TRUE)) {
                i10 = 0;
            }
        } else {
            ((s7.d) N0()).f34820b.setVisibility(0);
            return;
        }
        tPTwoLineItemView.setVisibility(i10);
    }

    private final void b2() {
        ((s7.d) N0()).A.removeTextChangedListener(this.f31955s);
        ((s7.d) N0()).f34830l.removeTextChangedListener(this.f31957u);
        ((s7.d) N0()).f34832n.removeTextChangedListener(this.f31956t);
        ((s7.d) N0()).f34839u.removeTextChangedListener(this.f31958v);
        ((s7.d) N0()).f34843y.removeTextChangedListener(this.f31959w);
        ((s7.d) N0()).f34836r.removeTextChangedListener(this.f31953q);
        ((s7.d) N0()).f34841w.removeTextChangedListener(this.f31954r);
    }

    private final void c2(View view) {
        List<String> z10;
        ArrayList arrayList = new ArrayList();
        com.tplink.apps.data.lan.ip.dhcp.model.a s10 = M1().s();
        if (!(s10 == null || (z10 = s10.z()) == null)) {
            for (String str : z10) {
                com.tplink.apps.data.lan.ip.dhcp.model.a s11 = M1().s();
                arrayList.add(new com.tplink.apps.feature.lan.ip.dhcp.adapter.c(str, f0.g(s11 != null ? s11.s() : null, str)));
            }
        }
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        tPListPopupWindow.k(new PopMenuHookAdapter(context2, arrayList)).o(new i(this, arrayList)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void d2(DHCPServerConfigFragment dHCPServerConfigFragment, ArrayList arrayList, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(dHCPServerConfigFragment, "this$0");
        f0.p(arrayList, "$list");
        com.tplink.apps.data.lan.ip.dhcp.model.a s10 = dHCPServerConfigFragment.M1().s();
        if (s10 != null) {
            s10.E(((com.tplink.apps.feature.lan.ip.dhcp.adapter.c) arrayList.get(i10)).f());
        }
        String f10 = ((com.tplink.apps.feature.lan.ip.dhcp.adapter.c) arrayList.get(i10)).f();
        if (f10 == null) {
            f10 = "off";
        }
        dHCPServerConfigFragment.k2(f10);
    }

    private final void e2() {
        M1().m0();
        if (!M1().P() || M1().M()) {
            MenuItem menuItem = this.f31952p;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
            l2(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void f2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void j2(boolean z10, boolean z11) {
        if (M1().L()) {
            ((s7.d) N0()).f34824f.getActionSwitch().setChecked(z10);
        } else {
            ((s7.d) N0()).f34824f.getActionSwitch().setVisibility(8);
            ((s7.d) N0()).f34824f.setContentText(z10 ? c.k.common_on : c.k.common_off);
            ((s7.d) N0()).f34827i.getEndIcon().setVisibility(8);
            ((s7.d) N0()).f34827i.setClickable(false);
        }
        if (z10) {
            if (!M1().M()) {
                ((s7.d) N0()).f34827i.setVisibility(0);
                ((s7.d) N0()).f34824f.K(true);
            } else {
                ((s7.d) N0()).f34827i.setVisibility(8);
                ((s7.d) N0()).f34824f.K(false);
            }
            ((s7.d) N0()).f34827i.setContentText(z11 ? c.e.mp_wl_dhcp_dhcp_server : c.e.mp_wl_dhcp_dhcp_relay);
        } else {
            ((s7.d) N0()).f34827i.setVisibility(8);
            ((s7.d) N0()).f34824f.K(false);
        }
        if (!z10 || !z11) {
            ((s7.d) N0()).f34833o.setVisibility(8);
            ((s7.d) N0()).f34820b.setVisibility(8);
        } else {
            ((s7.d) N0()).f34833o.setVisibility(0);
            a2();
        }
        if (!z10 || z11) {
            ((s7.d) N0()).f34840v.setVisibility(8);
            ((s7.d) N0()).C.setVisibility(8);
        } else {
            ((s7.d) N0()).f34840v.setVisibility(0);
            ((s7.d) N0()).C.setVisibility(0);
        }
        O1();
        N1();
    }

    private final void k2(String str) {
        ((s7.d) N0()).f34825g.setContentText(str);
        boolean z10 = false;
        ((s7.d) N0()).f34833o.setVisibility(0);
        if (f0.g(str, "off")) {
            ((s7.d) N0()).f34833o.setVisibility(8);
            ((s7.d) N0()).f34820b.setVisibility(8);
        } else if (f0.g(str, "auto")) {
            ((s7.d) N0()).A.setVisibility(0);
            ((s7.d) N0()).f34830l.setVisibility(0);
            ((s7.d) N0()).f34832n.setVisibility(0);
            ((s7.d) N0()).f34839u.setVisibility(0);
            ((s7.d) N0()).f34843y.setVisibility(0);
            ((s7.d) N0()).f34836r.setVisibility(0);
            ((s7.d) N0()).f34833o.setAlpha(0.5f);
            ((s7.d) N0()).A.setEnabled(false);
            ((s7.d) N0()).f34830l.setEnabled(false);
            ((s7.d) N0()).f34832n.setEnabled(false);
            ((s7.d) N0()).f34839u.setEnabled(false);
            ((s7.d) N0()).f34843y.setEnabled(false);
            ((s7.d) N0()).f34836r.setEnabled(false);
            ((s7.d) N0()).f34820b.setVisibility(0);
        } else {
            ((s7.d) N0()).f34833o.setVisibility(0);
            ((s7.d) N0()).f34833o.setEnabled(true);
            ((s7.d) N0()).f34833o.setAlpha(1.0f);
            ((s7.d) N0()).f34820b.setVisibility(0);
            ((s7.d) N0()).A.setEnabled(true);
            ((s7.d) N0()).f34830l.setEnabled(true);
            ((s7.d) N0()).f34832n.setEnabled(true);
            ((s7.d) N0()).f34839u.setEnabled(true);
            ((s7.d) N0()).f34843y.setEnabled(true);
            ((s7.d) N0()).f34836r.setEnabled(true);
        }
        MenuItem menuItem = this.f31952p;
        if (menuItem != null) {
            if (M1().q() && Z1()) {
                z10 = true;
            }
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public final void l2(boolean z10) {
        s7.d dVar = (s7.d) N0();
        dVar.A.setClickable(z10);
        dVar.f34830l.setClickable(z10);
        dVar.f34832n.setClickable(z10 && M1().S());
        dVar.f34839u.setClickable(z10);
        dVar.f34843y.setClickable(z10);
        dVar.f34836r.setClickable(z10);
    }

    private final void m2() {
        L1(M1().P() ? M1().R() : true);
    }

    public void J(@NotNull String str) {
        f0.p(str, "mode");
        M1().c0(str);
        M1().F().n(Boolean.TRUE);
        MenuItem menuItem = this.f31952p;
        if (menuItem != null) {
            menuItem.setEnabled(M1().q() && Z1());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K1 */
    public s7.d q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s7.d d10 = s7.d.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return M1().q();
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        b2();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        m2();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        S1();
        R1();
        M1().F().j(getViewLifecycleOwner(), new e(new DHCPServerConfigFragment$subscribeViewModel$1(this)));
        M1().J().j(getViewLifecycleOwner(), new f(new DHCPServerConfigFragment$subscribeViewModel$2(this)));
        M1().G().j(getViewLifecycleOwner(), new g(new DHCPServerConfigFragment$subscribeViewModel$3(this)));
        M1().z().j(getViewLifecycleOwner(), new h(new DHCPServerConfigFragment$subscribeViewModel$4(this)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0027, code lost:
        if (r2 == null) goto L_0x0045;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreateOptionsMenu(@org.jetbrains.annotations.NotNull android.view.Menu r2, @org.jetbrains.annotations.NotNull android.view.MenuInflater r3) {
        /*
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.f0.p(r3, r0)
            super.onCreateOptionsMenu(r2, r3)
            int r0 = com.tplink.apps.design.c.i.mp_menu_save
            r3.inflate(r0, r2)
            int r3 = com.tplink.apps.design.c.g.common_save
            android.view.MenuItem r2 = r2.findItem(r3)
            r1.f31952p = r2
            com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r2 = r1.M1()
            com.tplink.apps.data.lan.ip.dhcp.model.a r2 = r2.s()
            r3 = 0
            if (r2 != 0) goto L_0x002e
            android.view.MenuItem r2 = r1.f31952p
            if (r2 != 0) goto L_0x002a
            goto L_0x0045
        L_0x002a:
            r2.setEnabled(r3)
            goto L_0x0045
        L_0x002e:
            android.view.MenuItem r2 = r1.f31952p
            if (r2 != 0) goto L_0x0033
            goto L_0x0045
        L_0x0033:
            com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r0 = r1.M1()
            boolean r0 = r0.q()
            if (r0 == 0) goto L_0x002a
            boolean r0 = r1.Z1()
            if (r0 == 0) goto L_0x002a
            r3 = 1
            goto L_0x002a
        L_0x0045:
            android.view.MenuItem r2 = r1.f31952p
            if (r2 != 0) goto L_0x004a
            goto L_0x0055
        L_0x004a:
            com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel r3 = r1.M1()
            boolean r3 = r3.L()
            r2.setVisible(r3)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.view.DHCPServerConfigFragment.onCreateOptionsMenu(android.view.Menu, android.view.MenuInflater):void");
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            if (M1().r()) {
                e2();
                return true;
            }
            ((s7.d) N0()).f34830l.setError((CharSequence) getString(c.e.mp_wl_dhcp_start_greater_than_end_error));
            return true;
        } else if (menuItem.getItemId() != 16908332) {
            return true;
        } else {
            m();
            return true;
        }
    }
}
