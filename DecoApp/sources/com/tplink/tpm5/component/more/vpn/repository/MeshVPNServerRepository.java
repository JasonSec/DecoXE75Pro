package com.tplink.tpm5.component.more.vpn.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ConfigBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerConfigBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.VPNAccountRemoveParams;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.VPNServerClientDisconnectParams;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.WireGuardAccountParams;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNAccountRemoveResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNCertResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult;
import gm.l;
import io.reactivex.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import ol.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 H2\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u0015J\u0006\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001e\u001a\u00020\u001dJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001fJ\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0002J\u0016\u0010'\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u001c\u0010(\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u000e\u0010*\u001a\u00020#2\u0006\u0010\"\u001a\u00020)J\u001c\u0010+\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u0006\u0010,\u001a\u00020#J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u001fJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fJ\u000e\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020\u0006J\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001f2\u0006\u00100\u001a\u00020\u0006J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001fJ\u0006\u00106\u001a\u000205J\u0006\u00107\u001a\u00020\u0004R\u0016\u0010:\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006I"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNServerRepository;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "server", "Lkotlin/d1;", "J0", "", "vpnType", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNServerAddResult;", "addResult", "Q", "", "accountList", "E0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "v0", "connectedId", "K0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "g0", "", "Y", "b0", "a0", "X", "W", "k0", "j0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "l0", "Lio/reactivex/z;", "e0", "c0", "bean", "Lio/reactivex/a;", "O", "A0", "r0", "R", "M", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/params/VPNAccountRemoveParams;", "w0", "n0", "V", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNCertResult;", "Z", "G0", "id", "F0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "h0", "i0", "", "m0", "I0", "a", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "vpnServerInfo", "b", "vpnServerInfoCache", "Landroidx/lifecycle/f0;", "c", "Landroidx/lifecycle/f0;", "vpnServerInfoData", "d", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "defaultWireGuardKey", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "e", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshVPNServerRepository extends d {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f69437e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    private static final int f69438f = 10;

    /* renamed from: g  reason: collision with root package name */
    private static final int f69439g = 16;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final Comparator<VPNServerBean> f69440h = new n();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public VPNServerInfoBean f69441a = new VPNServerInfoBean((String) null, (ServerConfigBean) null, new ArrayList(), 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public VPNServerInfoBean f69442b = new VPNServerInfoBean((String) null, (ServerConfigBean) null, new ArrayList(), 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final f0<VPNServerInfoBean> f69443c = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final WireGuardKeyResult f69444d = new WireGuardKeyResult("", "");

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R$\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNServerRepository$a;", "", "", "ACCOUNT_MAX_COUNT", "I", "CLIENT_MAX_COUNT", "Ljava/util/Comparator;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "Lkotlin/Comparator;", "VPN_SERVER_COMPARATOR", "Ljava/util/Comparator;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeshVPNServerRepository(@NotNull c cVar) {
        super(cVar);
        kotlin.jvm.internal.f0.p(cVar, "meshNetworkContext");
    }

    /* access modifiers changed from: private */
    public static final void B0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C0(MeshVPNServerRepository meshVPNServerRepository) {
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNServerRepository.f69441a);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnServerInfo)");
        meshVPNServerRepository.f69442b = (VPNServerInfoBean) a10;
    }

    /* access modifiers changed from: private */
    public static final void D0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E0(java.lang.String r5, java.util.List<java.lang.String> r6) {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r4.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x0029
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r5, r3)
            if (r3 == 0) goto L_0x000f
            r1 = r2
        L_0x0027:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x0029:
            if (r1 == 0) goto L_0x0054
            java.util.List r5 = r1.getAccountList()
            if (r5 == 0) goto L_0x0054
            java.util.Iterator r5 = r5.iterator()
            if (r5 == 0) goto L_0x0054
        L_0x0037:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0054
            java.lang.Object r0 = r5.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r0
            r1 = r6
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r0 = r0.getId()
            boolean r0 = kotlin.collections.CollectionsKt___CollectionsKt.R1(r1, r0)
            if (r0 == 0) goto L_0x0037
            r5.remove()
            goto L_0x0037
        L_0x0054:
            androidx.lifecycle.f0<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean> r5 = r4.f69443c
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r6 = r4.f69441a
            r5.n(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.E0(java.lang.String, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final void H0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J0(com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r7) {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r6.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x0034
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0032
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r4 = r7.getType()
            r5 = 0
            if (r4 == 0) goto L_0x002f
            java.lang.String r3 = r3.getType()
            boolean r3 = r4.equals(r3)
            r4 = 1
            if (r3 != r4) goto L_0x002f
            r5 = r4
        L_0x002f:
            if (r5 == 0) goto L_0x000f
            r1 = r2
        L_0x0032:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x0034:
            if (r1 == 0) goto L_0x0041
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r6.f69441a
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x0041
            r0.remove(r1)
        L_0x0041:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r6.f69441a
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x004c
            r0.add(r7)
        L_0x004c:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = r6.f69441a
            java.util.List r7 = r7.getServerList()
            if (r7 == 0) goto L_0x0059
            java.util.Comparator<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean> r0 = f69440h
            kotlin.collections.y.n0(r7, r0)
        L_0x0059:
            androidx.lifecycle.f0<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean> r7 = r6.f69443c
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r6.f69441a
            r7.n(r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = r6.f69441a
            java.io.Serializable r7 = com.tplink.libtputility.serialize.a.a(r7)
            java.lang.String r0 = "clone(vpnServerInfo)"
            kotlin.jvm.internal.f0.o(r7, r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r7
            r6.f69442b = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.J0(com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K0(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r4.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x0029
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r5, r3)
            if (r3 == 0) goto L_0x000f
            r1 = r2
        L_0x0027:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x0029:
            if (r1 == 0) goto L_0x0051
            java.util.List r5 = r1.getClientList()
            if (r5 == 0) goto L_0x0051
            java.util.Iterator r5 = r5.iterator()
            if (r5 == 0) goto L_0x0051
        L_0x0037:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0051
            java.lang.Object r0 = r5.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean) r0
            java.lang.String r0 = r0.getConnectedId()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r6)
            if (r0 == 0) goto L_0x0037
            r5.remove()
            goto L_0x0037
        L_0x0051:
            androidx.lifecycle.f0<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean> r5 = r4.f69443c
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r6 = r4.f69441a
            r5.n(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.K0(java.lang.String, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean P(VPNServerBean vPNServerBean, MeshVPNServerRepository meshVPNServerRepository, VPNServerAddResult vPNServerAddResult) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "$bean");
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        kotlin.jvm.internal.f0.p(vPNServerAddResult, "result");
        if (vPNServerAddResult.getAccountList() != null) {
            vPNServerBean.setAccountList(vPNServerAddResult.getAccountList());
        }
        vPNServerBean.setEnable(Boolean.FALSE);
        meshVPNServerRepository.J0(vPNServerBean);
        return Boolean.TRUE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q(java.lang.String r5, com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult r6) {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r4.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x0029
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r5, r3)
            if (r3 == 0) goto L_0x000f
            r1 = r2
        L_0x0027:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x0029:
            if (r1 == 0) goto L_0x0050
            java.util.List r5 = r6.getAccountList()
            if (r5 != 0) goto L_0x0036
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0036:
            java.util.Iterator r5 = r5.iterator()
        L_0x003a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0050
            java.lang.Object r6 = r5.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r6 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r6
            java.util.List r0 = r1.getAccountList()
            if (r0 == 0) goto L_0x003a
            r0.add(r6)
            goto L_0x003a
        L_0x0050:
            androidx.lifecycle.f0<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean> r5 = r4.f69443c
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r6 = r4.f69441a
            r5.n(r6)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r5 = r4.f69441a
            java.io.Serializable r5 = com.tplink.libtputility.serialize.a.a(r5)
            java.lang.String r6 = "clone(vpnServerInfo)"
            kotlin.jvm.internal.f0.o(r5, r6)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r5 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r5
            r4.f69442b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.Q(java.lang.String, com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult):void");
    }

    /* access modifiers changed from: private */
    public static final void S(MeshVPNServerRepository meshVPNServerRepository) {
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNServerRepository.f69441a);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnServerInfo)");
        meshVPNServerRepository.f69442b = (VPNServerInfoBean) a10;
    }

    /* access modifiers changed from: private */
    public static final void T(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p0(MeshVPNServerRepository meshVPNServerRepository) {
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNServerRepository.f69441a);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnServerInfo)");
        meshVPNServerRepository.f69442b = (VPNServerInfoBean) a10;
    }

    /* access modifiers changed from: private */
    public static final void q0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean s0(MeshVPNServerRepository meshVPNServerRepository, VPNServerAddResult vPNServerAddResult) {
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        kotlin.jvm.internal.f0.p(vPNServerAddResult, "it");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNServerRepository.f69441a);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnServerInfo)");
        meshVPNServerRepository.f69442b = (VPNServerInfoBean) a10;
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public static final Boolean t0(MeshVPNServerRepository meshVPNServerRepository, Throwable th2) {
        kotlin.jvm.internal.f0.p(meshVPNServerRepository, "this$0");
        kotlin.jvm.internal.f0.p(th2, "it");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNServerRepository.f69442b);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnServerInfoCache)");
        VPNServerInfoBean vPNServerInfoBean = (VPNServerInfoBean) a10;
        meshVPNServerRepository.f69441a = vPNServerInfoBean;
        meshVPNServerRepository.f69443c.n(vPNServerInfoBean);
        return Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public static final void u0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v0(java.lang.String r6, java.util.List<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> r7) {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r5.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x0029
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0027
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r6, r3)
            if (r3 == 0) goto L_0x000f
            r1 = r2
        L_0x0027:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x0029:
            if (r1 == 0) goto L_0x0031
            java.util.List r6 = r1.getAccountList()
            if (r6 != 0) goto L_0x0036
        L_0x0031:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0036:
            java.util.Iterator r6 = r6.iterator()
        L_0x003a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00a1
            java.lang.Object r0 = r6.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r0
            java.util.Iterator r1 = r7.iterator()
        L_0x004a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x003a
            java.lang.Object r2 = r1.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r2 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r2
            java.lang.String r3 = r0.getId()
            java.lang.String r4 = r2.getId()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x004a
            java.lang.String r3 = r2.getUsername()
            r0.setUsername(r3)
            java.lang.String r3 = r2.getPassword()
            if (r3 == 0) goto L_0x0074
            r0.setPassword(r3)
        L_0x0074:
            java.lang.String r3 = r2.getClientAddress()
            if (r3 == 0) goto L_0x007d
            r0.setClientAddress(r3)
        L_0x007d:
            java.lang.String r3 = r2.getAllowedServerIPs()
            if (r3 == 0) goto L_0x0086
            r0.setAllowedServerIPs(r3)
        L_0x0086:
            java.lang.String r3 = r2.getAllowedClientIPs()
            if (r3 == 0) goto L_0x008f
            r0.setAllowedClientIPs(r3)
        L_0x008f:
            java.lang.Boolean r2 = r2.getPskEnabled()
            if (r2 == 0) goto L_0x004a
            boolean r2 = r2.booleanValue()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setPskEnabled(r2)
            goto L_0x004a
        L_0x00a1:
            androidx.lifecycle.f0<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean> r6 = r5.f69443c
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = r5.f69441a
            r6.n(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.v0(java.lang.String, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final void x0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final int z(VPNServerBean vPNServerBean, VPNServerBean vPNServerBean2) {
        String type = vPNServerBean.getType();
        String type2 = vPNServerBean2.getType();
        if (kotlin.jvm.internal.f0.g(type, type2)) {
            return 0;
        }
        if (!kotlin.jvm.internal.f0.g(type, "wireguardvpn")) {
            if (!kotlin.jvm.internal.f0.g(type2, "wireguardvpn")) {
                if (!kotlin.jvm.internal.f0.g(type, "openvpn")) {
                    if (!kotlin.jvm.internal.f0.g(type2, "openvpn")) {
                        if (!kotlin.jvm.internal.f0.g(type, "pptpvpn")) {
                            if (!kotlin.jvm.internal.f0.g(type2, "pptpvpn")) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public static final void z0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final io.reactivex.a A0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        VPNServerBean vPNServerBean = r1;
        VPNServerBean vPNServerBean2 = new VPNServerBean((String) null, str, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048573, (u) null);
        io.reactivex.a t02 = postRequestForSet(r.T6, vPNServerBean, Boolean.class).U(new t(new MeshVPNServerRepository$removeVPNServer$1(this, str))).Q(new u(this)).S(new v(new MeshVPNServerRepository$removeVPNServer$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun removeVPNServer(@VPN…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final io.reactivex.a F0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "id");
        io.reactivex.a t02 = postRequestForSet(r.f56247c7, new WireGuardAccountParams(str), Boolean.class).t0();
        kotlin.jvm.internal.f0.o(t02, "postRequestForSet(\n     …        ).ignoreElement()");
        return t02;
    }

    @NotNull
    public final z<WireGuardKeyResult> G0() {
        z<R> N1 = postRequestForGet(r.f56235b7, null, WireGuardKeyResult.class).V(new g0(new MeshVPNServerRepository$renewWireGuardVPNKey$1(this))).N1();
        kotlin.jvm.internal.f0.o(N1, "fun renewWireGuardVPNKey…   }.toObservable()\n    }");
        return N1;
    }

    public final void I0() {
        this.mAppDataStoreDAO.N1();
    }

    @NotNull
    public final io.reactivex.a M(@NotNull String str, @NotNull List<AccountBean> list) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(list, "accountList");
        VPNServerBean vPNServerBean = r1;
        VPNServerBean vPNServerBean2 = new VPNServerBean((String) null, str, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, list, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1040381, (u) null);
        io.reactivex.a t02 = postRequestForSet(r.W6, vPNServerBean, VPNServerAddResult.class).V(new w(new MeshVPNServerRepository$addAccount$1(this, str))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun addAccount(@VPNServe…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final io.reactivex.a O(@NotNull VPNServerBean vPNServerBean) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        io.reactivex.a t02 = postRequestForSet(r.S6, vPNServerBean, VPNServerAddResult.class, Boolean.class, new VPNServerAddResult((List) null, (String) null, (String) null, 7, (u) null), (Callable) null, new z(vPNServerBean, this), (o) null, (String) null, (f0) null).t0();
        kotlin.jvm.internal.f0.o(t02, "postRequestForSet(\n     …        ).ignoreElement()");
        return t02;
    }

    @NotNull
    public final io.reactivex.a R(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(str2, "connectedId");
        io.reactivex.a t02 = postRequestForSet(r.V6, new VPNServerClientDisconnectParams(str, str2), Boolean.class).U(new d0(new MeshVPNServerRepository$disconnectVPNServerClient$1(this, str, str2))).Q(new e0(this)).S(new f0(new MeshVPNServerRepository$disconnectVPNServerClient$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun disconnectVPNServerC…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final io.reactivex.a V() {
        io.reactivex.a t02 = postRequestForSet(r.Z6, null, Boolean.class).t0();
        kotlin.jvm.internal.f0.o(t02, "postRequestForSet(\n     …        ).ignoreElement()");
        return t02;
    }

    public final int W() {
        ConfigBean l2tpConfig;
        Integer accountMaxCount;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (l2tpConfig = serverConfig.getL2tpConfig()) == null || (accountMaxCount = l2tpConfig.getAccountMaxCount()) == null) {
            return 16;
        }
        return accountMaxCount.intValue();
    }

    public final int X() {
        ConfigBean l2tpConfig;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (l2tpConfig = serverConfig.getL2tpConfig()) == null) {
            return 10;
        }
        return l2tpConfig.getClientMaxCount();
    }

    public final int Y() {
        ConfigBean openConfig;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (openConfig = serverConfig.getOpenConfig()) == null) {
            return 10;
        }
        return openConfig.getClientMaxCount();
    }

    @NotNull
    public final z<VPNCertResult> Z() {
        z<R> N1 = postRequestForGet(r.f56223a7, null, VPNCertResult.class).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    public final int a0() {
        ConfigBean pptpConfig;
        Integer accountMaxCount;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (pptpConfig = serverConfig.getPptpConfig()) == null || (accountMaxCount = pptpConfig.getAccountMaxCount()) == null) {
            return 16;
        }
        return accountMaxCount.intValue();
    }

    public final int b0() {
        ConfigBean pptpConfig;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (pptpConfig = serverConfig.getPptpConfig()) == null) {
            return 10;
        }
        return pptpConfig.getClientMaxCount();
    }

    @NotNull
    public final z<VPNServerBean> c0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        VPNServerBean vPNServerBean = r1;
        VPNServerBean vPNServerBean2 = new VPNServerBean((String) null, str, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048573, (u) null);
        z<R> N1 = postRequestForGet(r.R6, vPNServerBean, VPNServerBean.class).V(new x(new MeshVPNServerRepository$getVPNServer$1(this))).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …teVPNInfo).toObservable()");
        return N1;
    }

    @NotNull
    public final z<VPNServerInfoBean> e0() {
        z<R> N1 = postRequestForGet(r.Q6, null, VPNServerInfoBean.class).V(new c0(new MeshVPNServerRepository$getVPNServerInfo$1(this))).N1();
        kotlin.jvm.internal.f0.o(N1, "fun getVPNServerInfo(): …   }.toObservable()\n    }");
        return N1;
    }

    @NotNull
    public final LiveData<VPNServerInfoBean> g0() {
        f0<VPNServerInfoBean> f0Var = this.f69443c;
        kotlin.jvm.internal.f0.n(f0Var, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean>");
        return f0Var;
    }

    @NotNull
    public final z<WireGuardAccountConfigResult> h0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "id");
        z<R> N1 = postRequestForGet(r.f56259d7, new WireGuardAccountParams(str), WireGuardAccountConfigResult.class).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    @NotNull
    public final z<AccountBean> i0() {
        z<R> N1 = postRequestForGet(r.f56271e7, null, AccountBean.class).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    public final int j0() {
        ConfigBean wireGuardConfig;
        Integer accountMaxCount;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (wireGuardConfig = serverConfig.getWireGuardConfig()) == null || (accountMaxCount = wireGuardConfig.getAccountMaxCount()) == null) {
            return 16;
        }
        return accountMaxCount.intValue();
    }

    public final int k0() {
        ConfigBean wireGuardConfig;
        ServerConfigBean serverConfig = this.f69441a.getServerConfig();
        if (serverConfig == null || (wireGuardConfig = serverConfig.getWireGuardConfig()) == null) {
            return 10;
        }
        return wireGuardConfig.getClientMaxCount();
    }

    @NotNull
    public final WireGuardKeyResult l0() {
        return this.f69444d;
    }

    public final boolean m0() {
        return this.mAppDataStoreDAO.i0();
    }

    @NotNull
    public final io.reactivex.a n0(@NotNull String str, @NotNull List<AccountBean> list) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(list, "accountList");
        VPNServerBean vPNServerBean = r1;
        VPNServerBean vPNServerBean2 = new VPNServerBean((String) null, str, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, list, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1040381, (u) null);
        io.reactivex.a t02 = postRequestForSet(r.Y6, vPNServerBean, Boolean.class).U(new h0(new MeshVPNServerRepository$modifyAccount$1(this, str, list))).Q(new o(this)).S(new p(new MeshVPNServerRepository$modifyAccount$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun modifyAccount(@VPNSe…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final io.reactivex.a r0(@NotNull VPNServerBean vPNServerBean) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        io.reactivex.a t02 = postRequestForSet(r.U6, vPNServerBean, VPNServerAddResult.class, Boolean.class, new VPNServerAddResult((List) null, (String) null, (String) null, 7, (u) null), (Callable) null, new y(this), new a0(this), (String) null, (f0) null).U(new b0(new MeshVPNServerRepository$modifyVPNServer$3(this, vPNServerBean))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun modifyVPNServer(bean…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final io.reactivex.a w0(@NotNull VPNAccountRemoveParams vPNAccountRemoveParams) {
        kotlin.jvm.internal.f0.p(vPNAccountRemoveParams, "bean");
        io.reactivex.a t02 = postRequestForSet(r.X6, vPNAccountRemoveParams, VPNAccountRemoveResult.class).U(new q(new MeshVPNServerRepository$removeAccount$1(this, vPNAccountRemoveParams))).V(new r(new MeshVPNServerRepository$removeAccount$2(this))).S(new s(new MeshVPNServerRepository$removeAccount$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun removeAccount(bean: …  }.ignoreElement()\n    }");
        return t02;
    }
}
