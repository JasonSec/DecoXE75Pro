package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentManager;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.adapter.server.c;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult;
import com.tplink.tpm5.component.more.vpn.view.server.detail.WireGuardAccountConfigFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gk.du;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0004H\u0002J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0016\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u0006H\u0014J\b\u0010\u001f\u001a\u00020\u0006H\u0014J\b\u0010 \u001a\u00020\u0006H\u0014J\b\u0010!\u001a\u00020\u0002H\u0014J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0002H\u0014J\b\u0010$\u001a\u00020\u0006H\u0014¨\u0006)"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNServerFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment;", "", "B6", "", "errorCode", "Lkotlin/d1;", "r6", "(Ljava/lang/Integer;)V", "y6", "x6", "resId", "C6", "u6", "v6", "q6", "A6", "D6", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "configResult", "w6", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "wireGuardKeyResult", "t6", "z6", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "serverList", "s6", "B3", "R3", "S3", "P3", "K3", "readOnly", "U3", "f4", "<init>", "()V", "ad", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class WireGuardVPNServerFragment extends WireGuardVPNBaseFragment {
    @NotNull

    /* renamed from: ad  reason: collision with root package name */
    public static final a f69875ad = new a((u) null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNServerFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "settings", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNServerFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WireGuardVPNServerFragment a(@NotNull VPNServerBean vPNServerBean) {
            f0.p(vPNServerBean, a.c.f59419o4);
            WireGuardVPNServerFragment wireGuardVPNServerFragment = new WireGuardVPNServerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("vpn_server", vPNServerBean);
            wireGuardVPNServerFragment.setArguments(bundle);
            return wireGuardVPNServerFragment;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            String id2 = ((AccountBean) t10).getId();
            Integer num = null;
            Integer valueOf = id2 != null ? Integer.valueOf(Integer.parseInt(id2)) : null;
            String id3 = ((AccountBean) t11).getId();
            if (id3 != null) {
                num = Integer.valueOf(Integer.parseInt(id3));
            }
            return b.g(valueOf, num);
        }
    }

    private final boolean A6() {
        return !f0.g(((du) Y2()).f81461y.getText(), D3().getTunnelIp()) || !f0.g(((du) Y2()).f81456t.getText(), String.valueOf(D3().getListenPort())) || !f0.g(Boolean.valueOf(((du) Y2()).f81442f.I()), D3().getDnsAllowed()) || !f0.g(((du) Y2()).f81444h.getText(), String.valueOf(D3().getKeepAlive()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f6 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean B6() {
        /*
            r10 = this;
            t1.c r0 = r10.Y2()
            gk.du r0 = (gk.du) r0
            com.tplink.design.text.TPTextField r0 = r0.f81453q
            java.lang.String r0 = r0.getText()
            t1.c r1 = r10.Y2()
            gk.du r1 = (gk.du) r1
            com.tplink.design.text.TPTextField r1 = r1.f81461y
            java.lang.String r1 = r1.getText()
            t1.c r2 = r10.Y2()
            gk.du r2 = (gk.du) r2
            com.tplink.design.text.TPTextField r2 = r2.f81456t
            java.lang.String r2 = r2.getText()
            t1.c r3 = r10.Y2()
            gk.du r3 = (gk.du) r3
            com.tplink.design.text.TPTextField r3 = r3.f81444h
            java.lang.String r3 = r3.getText()
            t1.c r4 = r10.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81459w
            android.widget.TextView r4 = r4.getContent()
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            t1.c r5 = r10.Y2()
            gk.du r5 = (gk.du) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81460x
            android.widget.TextView r5 = r5.getContent()
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            int r6 = r0.length()
            r7 = 1
            r8 = 0
            if (r6 <= 0) goto L_0x0062
            r6 = r7
            goto L_0x0063
        L_0x0062:
            r6 = r8
        L_0x0063:
            if (r6 == 0) goto L_0x006c
            boolean r0 = r10.L3(r0)
            if (r0 != 0) goto L_0x006c
            return r8
        L_0x006c:
            int r0 = r1.length()
            if (r0 <= 0) goto L_0x0074
            r0 = r7
            goto L_0x0075
        L_0x0074:
            r0 = r8
        L_0x0075:
            if (r0 == 0) goto L_0x0083
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r10.C3()
            boolean r0 = r0.A1(r1)
            if (r0 == 0) goto L_0x0083
            r0 = r7
            goto L_0x0084
        L_0x0083:
            r0 = r8
        L_0x0084:
            int r1 = r2.length()
            if (r1 <= 0) goto L_0x008c
            r1 = r7
            goto L_0x008d
        L_0x008c:
            r1 = r8
        L_0x008d:
            if (r1 == 0) goto L_0x00bb
            int r1 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.e5()
            int r6 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.d5()
            int r9 = r2.length()
            if (r1 > r9) goto L_0x00a1
            if (r9 > r6) goto L_0x00a1
            r1 = r7
            goto L_0x00a2
        L_0x00a1:
            r1 = r8
        L_0x00a2:
            if (r1 == 0) goto L_0x00bb
            int r1 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.c5()
            int r6 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.a5()
            int r2 = java.lang.Integer.parseInt(r2)
            if (r1 > r2) goto L_0x00b6
            if (r2 > r6) goto L_0x00b6
            r1 = r7
            goto L_0x00b7
        L_0x00b6:
            r1 = r8
        L_0x00b7:
            if (r1 == 0) goto L_0x00bb
            r1 = r7
            goto L_0x00bc
        L_0x00bb:
            r1 = r8
        L_0x00bc:
            int r2 = r3.length()
            if (r2 <= 0) goto L_0x00c4
            r2 = r7
            goto L_0x00c5
        L_0x00c4:
            r2 = r8
        L_0x00c5:
            if (r2 == 0) goto L_0x00f3
            int r2 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.W4()
            int r6 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.V4()
            int r9 = r3.length()
            if (r2 > r9) goto L_0x00d9
            if (r9 > r6) goto L_0x00d9
            r2 = r7
            goto L_0x00da
        L_0x00d9:
            r2 = r8
        L_0x00da:
            if (r2 == 0) goto L_0x00f3
            int r2 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.b5()
            int r6 = com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.Z4()
            int r3 = java.lang.Integer.parseInt(r3)
            if (r2 > r3) goto L_0x00ee
            if (r3 > r6) goto L_0x00ee
            r2 = r7
            goto L_0x00ef
        L_0x00ee:
            r2 = r8
        L_0x00ef:
            if (r2 == 0) goto L_0x00f3
            r2 = r7
            goto L_0x00f4
        L_0x00f3:
            r2 = r8
        L_0x00f4:
            if (r0 == 0) goto L_0x0113
            if (r1 == 0) goto L_0x0113
            if (r2 == 0) goto L_0x0113
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x0102
            r0 = r7
            goto L_0x0103
        L_0x0102:
            r0 = r8
        L_0x0103:
            if (r0 == 0) goto L_0x0111
            int r0 = r5.length()
            if (r0 <= 0) goto L_0x010d
            r0 = r7
            goto L_0x010e
        L_0x010d:
            r0 = r8
        L_0x010e:
            if (r0 == 0) goto L_0x0111
            goto L_0x0112
        L_0x0111:
            r7 = r8
        L_0x0112:
            return r7
        L_0x0113:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNServerFragment.B6():boolean");
    }

    private final void C6(@StringRes int i10) {
        Dialog dialog = getDialog();
        String string = getString(i10);
        TPTopBar W0 = W0();
        nk.b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
    }

    private final void D6() {
        x2.b bVar = new x2.b(requireContext());
        bVar.J(R.string.vpn_server_wire_guard_peer_share_title);
        bVar.m(R.string.vpn_server_wire_guard_peer_share_message);
        bVar.B(R.string.common_ok, new a2());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void E6(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void F6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void q6() {
        if (X4().size() == 1) {
            VPNServerViewModel C3 = C3();
            String id2 = X4().get(0).getId();
            if (id2 == null) {
                id2 = "";
            }
            C3.a1(id2, true, false);
            return;
        }
        com.tplink.design.dialog.b.f46261a.d();
        if (f0.g(a1(), Boolean.TRUE)) {
            C3().t2();
            dismiss();
            return;
        }
        D6();
    }

    /* access modifiers changed from: private */
    public final void r6(Integer num) {
        if (num == null) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
        } else if (num.intValue() != 0) {
            if (num.intValue() == -5401) {
                C6(R.string.voip_common_already_exists);
            } else if (num.intValue() == -5402) {
                C6(R.string.vpn_server_subnet_conflict);
            } else if (num.intValue() == -5403) {
                C6(R.string.vpn_server_port_conflict);
            } else {
                y6(num.intValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void s6(List<VPNServerBean> list) {
        Iterator<VPNServerBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            VPNServerBean next = it2.next();
            if (f0.g(next.getType(), "wireguardvpn")) {
                List accountList = next.getAccountList();
                if (accountList == null) {
                    accountList = new ArrayList();
                }
                r5(accountList);
                List<AccountBean> X4 = X4();
                if (X4.size() > 1) {
                    y.n0(X4, new b());
                }
                Y4().j(X4());
                c6();
            }
        }
        P3();
    }

    /* access modifiers changed from: private */
    public final void t6(WireGuardKeyResult wireGuardKeyResult) {
        int i10 = 0;
        U3(wireGuardKeyResult == null);
        if (wireGuardKeyResult == null) {
            ((du) Y2()).f81447k.setEnabled(false);
            ((du) Y2()).f81447k.setText(R.string.vpn_server_wire_guard_renewing);
        } else {
            ((du) Y2()).f81447k.setEnabled(true);
            ((du) Y2()).f81447k.setText(R.string.vpn_server_wire_guard_renew_key);
            if (!f0.g(wireGuardKeyResult.getPrivateKey(), "") || !f0.g(wireGuardKeyResult.getPublicKey(), "")) {
                z6(wireGuardKeyResult);
            } else {
                Dialog dialog = getDialog();
                String string = getString(R.string.vpn_server_wire_guard_unable_renew);
                TPTopBar W0 = W0();
                if (W0 != null) {
                    i10 = W0.getMeasuredHeight();
                }
                nk.b.B(dialog, string, i10);
            }
        }
        P3();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0081, code lost:
        if (r0 != null) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ef, code lost:
        if (r0 != null) goto L_0x0083;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u6(java.lang.Integer r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x000d
            int r0 = r9.intValue()
            if (r0 == 0) goto L_0x000d
            com.tplink.design.dialog.b$a r0 = com.tplink.design.dialog.b.f46261a
            r0.d()
        L_0x000d:
            if (r9 != 0) goto L_0x0011
            goto L_0x0102
        L_0x0011:
            int r0 = r9.intValue()
            if (r0 != 0) goto L_0x0102
            java.lang.String r0 = r8.q5()
            int r0 = r0.length()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L_0x0025
            r0 = r1
            goto L_0x0026
        L_0x0025:
            r0 = r2
        L_0x0026:
            if (r0 == 0) goto L_0x00fa
            java.util.List r0 = r8.X4()
            int r0 = r0.size()
            java.lang.String r3 = "wireguardvpn"
            java.lang.String r4 = ""
            r5 = 0
            if (r0 != r1) goto L_0x0086
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.C3()
            androidx.lifecycle.LiveData r0 = r0.Y0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r0
            if (r0 == 0) goto L_0x00f2
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x00f2
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0053:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x006b
            java.lang.Object r6 = r0.next()
            r7 = r6
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r7 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r7
            java.lang.String r7 = r7.getType()
            boolean r7 = kotlin.jvm.internal.f0.g(r3, r7)
            if (r7 == 0) goto L_0x0053
            r5 = r6
        L_0x006b:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r5 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r5
            if (r5 == 0) goto L_0x00f2
            java.util.List r0 = r5.getAccountList()
            if (r0 == 0) goto L_0x00f2
            java.lang.Object r0 = r0.get(r2)
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r0
            if (r0 == 0) goto L_0x00f2
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L_0x00f2
        L_0x0083:
            r4 = r0
            goto L_0x00f2
        L_0x0086:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.C3()
            androidx.lifecycle.LiveData r0 = r0.Y0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r0
            if (r0 == 0) goto L_0x00f2
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x00f2
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x00a2:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x00ba
            java.lang.Object r6 = r0.next()
            r7 = r6
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r7 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r7
            java.lang.String r7 = r7.getType()
            boolean r7 = kotlin.jvm.internal.f0.g(r3, r7)
            if (r7 == 0) goto L_0x00a2
            goto L_0x00bb
        L_0x00ba:
            r6 = r5
        L_0x00bb:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r6 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r6
            if (r6 == 0) goto L_0x00f2
            java.util.List r0 = r6.getAccountList()
            if (r0 == 0) goto L_0x00f2
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x00cb:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00e7
            java.lang.Object r3 = r0.next()
            r6 = r3
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r6 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r6
            java.lang.String r7 = r8.q5()
            java.lang.String r6 = r6.getUsername()
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r6)
            if (r6 == 0) goto L_0x00cb
            r5 = r3
        L_0x00e7:
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r5 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r5
            if (r5 == 0) goto L_0x00f2
            java.lang.String r0 = r5.getId()
            if (r0 == 0) goto L_0x00f2
            goto L_0x0083
        L_0x00f2:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.C3()
            r0.a1(r4, r1, r2)
            goto L_0x0102
        L_0x00fa:
            com.tplink.design.dialog.b$a r0 = com.tplink.design.dialog.b.f46261a
            r0.d()
            r8.dismiss()
        L_0x0102:
            r8.r6(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNServerFragment.u6(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public final void v6(Integer num) {
        if (num == null || num.intValue() != 0) {
            com.tplink.design.dialog.b.f46261a.d();
            r6(num);
        } else if (A6()) {
            q6();
        } else {
            com.tplink.design.dialog.b.f46261a.d();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final void w6(WireGuardAccountConfigResult wireGuardAccountConfigResult) {
        if (wireGuardAccountConfigResult == null) {
            com.tplink.design.dialog.b.f46261a.d();
            if (I3() || f0.g(a1(), Boolean.TRUE)) {
                dismiss();
                return;
            }
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            TPTopBar W0 = W0();
            nk.b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
        } else if (f0.g(wireGuardAccountConfigResult.getConfig(), ok.a.f87262g)) {
        } else {
            if (f0.g(wireGuardAccountConfigResult.getConfig(), ok.a.f87261f)) {
                b.a aVar = com.tplink.design.dialog.b.f46261a;
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
                return;
            }
            com.tplink.design.dialog.b.f46261a.d();
            if (I3() || f0.g(a1(), Boolean.TRUE)) {
                dismiss();
            }
            WireGuardAccountConfigFragment a10 = WireGuardAccountConfigFragment.f69998v2.a(wireGuardAccountConfigResult.getConfig());
            FragmentManager parentFragmentManager = getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            a10.show(parentFragmentManager, WireGuardAccountConfigFragment.class.getName());
        }
    }

    private final void x6(int i10) {
        int i11;
        switch (i10) {
            case s.a.F1:
                i11 = R.string.vpn_server_wire_guard_conflict_lan_ip;
                break;
            case s.a.E1:
                i11 = R.string.vpn_server_wire_guard_conflict_wan_ip;
                break;
            case s.a.D1:
                i11 = R.string.vpn_server_wire_guard_conflict_server_ip;
                break;
            case s.a.C1:
                i11 = R.string.vpn_server_wire_guard_conflict_client_ip;
                break;
            case s.a.B1:
                i11 = R.string.vpn_server_wire_guard_conflict_l2tp_vpn;
                break;
            case s.a.A1:
                i11 = R.string.vpn_server_wire_guard_conflict_pptp_vpn;
                break;
            case s.a.f56610z1:
                i11 = R.string.vpn_server_wire_guard_conflict_open_vpn;
                break;
            default:
                i11 = R.string.common_save_failed;
                break;
        }
        C6(i11);
    }

    private final void y6(int i10) {
        int i11;
        if (i10 != -5418) {
            switch (i10) {
                case s.a.f56607y1:
                    i11 = R.string.vpn_server_wire_guard_conflict_wire_guard;
                    break;
                case s.a.f56604x1:
                    i11 = R.string.vpn_server_client_ip_conflict_l2tp;
                    break;
                case s.a.f56601w1:
                    i11 = R.string.vpn_server_client_ip_conflict_pptp;
                    break;
                case s.a.f56597v1:
                    i11 = R.string.vpn_server_client_ip_conflict_open;
                    break;
                case s.a.f56593u1:
                    i11 = R.string.vpn_server_client_ip_conflict_wan;
                    break;
                default:
                    x6(i10);
                    return;
            }
        } else {
            i11 = R.string.vpn_server_wire_guard_tunnel_ip_conflict_dns;
        }
        C6(i11);
    }

    private final void z6(WireGuardKeyResult wireGuardKeyResult) {
        ((du) Y2()).f81459w.setContentText(wireGuardKeyResult.getPrivateKey());
        ((du) Y2()).f81460x.setContentText(wireGuardKeyResult.getPublicKey());
        if (f0.g(a1(), Boolean.TRUE)) {
            R3();
        } else if (X4().size() == 1) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            VPNServerViewModel C3 = C3();
            String id2 = X4().get(0).getId();
            if (id2 == null) {
                id2 = "";
            }
            C3.a1(id2, true, false);
        } else {
            D6();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public VPNServerBean B3() {
        String text = ((du) Y2()).f81453q.getText();
        if (f0.g(text, "")) {
            text = getString(R.string.vpn_wire_guard_vpn);
            f0.o(text, "{\n            getString(…wire_guard_vpn)\n        }");
        }
        return new VPNServerBean(text, "wireguardvpn", (Boolean) null, (List) null, (String) null, f0.g(((du) Y2()).f81450n.getContent().getText().toString(), getString(R.string.vpn_server_home_network_only)) ? "home" : "internet", (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, X4(), ((du) Y2()).f81461y.getText(), Integer.valueOf(Integer.parseInt(((du) Y2()).f81456t.getText())), Boolean.valueOf(((du) Y2()).f81442f.I()), Integer.valueOf(Integer.parseInt(((du) Y2()).f81444h.getText())), ((du) Y2()).f81459w.getContent().getText().toString(), ((du) Y2()).f81460x.getContent().getText().toString(), 8156, (u) null);
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return !f0.g(((du) Y2()).f81453q.getText(), D3().getName()) || !f0.g(Boolean.valueOf(((du) Y2()).f81454r.I()), D3().getEnable()) || !f0.g(((du) Y2()).f81461y.getText(), D3().getTunnelIp()) || !f0.g(((du) Y2()).f81456t.getText(), String.valueOf(D3().getListenPort())) || !f0.g(f0.g(((du) Y2()).f81450n.getContent().getText().toString(), getString(R.string.vpn_server_home_network_only)) ? "home" : "internet", D3().getClientAccessType()) || !f0.g(Boolean.valueOf(((du) Y2()).f81442f.I()), D3().getDnsAllowed()) || !f0.g(((du) Y2()).f81444h.getText(), String.valueOf(D3().getKeepAlive()));
    }

    /* access modifiers changed from: protected */
    public void P3() {
        boolean B6 = B6();
        boolean z10 = false;
        h2(Boolean.valueOf(!I3() ? !(!B6 || !(X4().isEmpty() ^ true) || !K3()) : !(!B6 || !(X4().isEmpty() ^ true))));
        boolean z11 = f0.g(a1(), Boolean.TRUE) || (!I3() && !K3());
        c Y4 = Y4();
        if (z11 && ((du) Y2()).f81453q.isEnabled()) {
            z10 = true;
        }
        Y4.i(z10);
    }

    /* access modifiers changed from: protected */
    public void R3() {
        VPNServerBean B3 = B3();
        B3.setPublicKey((String) null);
        B3.setPrivateKey((String) null);
        B3.setAccountList((List<AccountBean>) null);
        B3.setEnable(Boolean.valueOf(((du) Y2()).f81454r.I()));
        if (q5().length() == 0) {
            C3().L1(B3);
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
            return;
        }
        C3().S1(B3, q5());
    }

    /* access modifiers changed from: protected */
    public void S3() {
        C3().d2("wireguardvpn");
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(boolean z10) {
        ((du) Y2()).f81453q.setEnabled(!z10);
        ((du) Y2()).f81461y.setEnabled(!z10);
        ((du) Y2()).f81456t.setEnabled(!z10);
        ((du) Y2()).f81450n.setEnabled(!z10);
        ((du) Y2()).f81450n.getTitle().setEnabled(!z10);
        ((du) Y2()).f81450n.getContent().setEnabled(!z10);
        ((du) Y2()).f81440d.setEnabled(!z10);
        ((du) Y2()).f81440d.getTitle().setEnabled(!z10);
        ((du) Y2()).f81458v.setEnabled(!z10);
        ((du) Y2()).f81458v.getTitle().setEnabled(!z10);
        ((du) Y2()).f81458v.getContent().setEnabled(!z10);
        Y4().i(!z10);
        ((du) Y2()).f81438b.setEnabled(!z10);
        ((du) Y2()).f81442f.getActionSwitch().setEnabled(!z10);
        ((du) Y2()).f81444h.setEnabled(!z10);
        ((du) Y2()).f81447k.setEnabled(!z10);
        ((du) Y2()).f81459w.getEndIcon().setEnabled(!z10);
        ((du) Y2()).f81460x.getEndIcon().setEnabled(!z10);
    }

    /* access modifiers changed from: protected */
    public void f4() {
        C3().R0().j(getViewLifecycleOwner(), new u1(new WireGuardVPNServerFragment$subscribeToViewModel$1(this)));
        C3().w1().j(getViewLifecycleOwner(), new v1(new WireGuardVPNServerFragment$subscribeToViewModel$2(this)));
        C3().t1().j(getViewLifecycleOwner(), new w1(new WireGuardVPNServerFragment$subscribeToViewModel$3(this)));
        C3().Y0().j(getViewLifecycleOwner(), new x1(new WireGuardVPNServerFragment$subscribeToViewModel$4(this)));
        C3().r1().j(getViewLifecycleOwner(), new y1(new WireGuardVPNServerFragment$subscribeToViewModel$5(this)));
        C3().u1().j(getViewLifecycleOwner(), new z1(new WireGuardVPNServerFragment$subscribeToViewModel$6(this)));
    }
}
