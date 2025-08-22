package com.tplink.libtpnetwork.mesh.global;

import android.net.Network;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.k;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.network.manager.GenericNetworkManager;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tmp.AppClient;
import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.apps.network.tmp.bean.AppResponse;
import com.tplink.apps.network.tmp.bean.TMPResult;
import com.tplink.apps.network.tmp.exception.TMPClientException;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.ata.g;
import com.tplink.tmp.transport.ssh2.h;
import gm.l;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.z;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u00106\u001a\u00020\u0002\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0016J.\u0010\u0019\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0014J\b\u0010\u001d\u001a\u00020\rH\u0014J\b\u0010\u001e\u001a\u00020\rH\u0014J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0014J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u000bH\u0014J\b\u0010%\u001a\u00020$H\u0014R#\u0010,\u001a\n '*\u0004\u0018\u00010&0&8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R#\u00101\u001a\n '*\u0004\u0018\u00010-0-8BX\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u0006;"}, d2 = {"Lcom/tplink/libtpnetwork/mesh/global/TopoNetworkActivityRepository;", "Lcom/tplink/apps/network/manager/repo/AbstractNetworkActivityRepository;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "", "clientId", "ip", "p0", "Landroid/net/Network;", "s0", "Lcom/tplink/apps/network/manager/context/NetworkManageMode;", "manageMode", "", "throwable", "Lkotlin/d1;", "l0", "exceptionResult", "m0", "Lio/reactivex/z;", "", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "b", "Lcom/tplink/apps/network/tmp/bean/AppRequest;", "request", "Lcom/tplink/apps/network/tmp/bean/AppResponse;", "response", "a", "e", "d", "P", "Y", "X", "", "local", "W", "exception", "Z", "Lio/reactivex/a;", "M", "Lcom/tplink/libtpnetwork/mesh/repository/s1;", "kotlin.jvm.PlatformType", "j", "Lkotlin/p;", "o0", "()Lcom/tplink/libtpnetwork/mesh/repository/s1;", "meshNetworkRepository", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "k", "n0", "()Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "appDataStoreDAO", "", "l", "J", "mConnectionEstablishTime", "networkContext", "Lcom/tplink/apps/network/manager/GenericNetworkManager;", "realManager", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;Lcom/tplink/apps/network/manager/GenericNetworkManager;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoNetworkActivityRepository extends AbstractNetworkActivityRepository<c> {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f56190j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f56191k = r.a(TopoNetworkActivityRepository$appDataStoreDAO$2.f56193a);

    /* renamed from: l  reason: collision with root package name */
    private long f56192l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TopoNetworkActivityRepository(@NotNull c cVar, @NotNull GenericNetworkManager genericNetworkManager) {
        super(cVar, genericNetworkManager, (AppClient) null, 4, (u) null);
        f0.p(cVar, "networkContext");
        f0.p(genericNetworkManager, "realManager");
        this.f56190j = r.a(new TopoNetworkActivityRepository$meshNetworkRepository$2(cVar));
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void l0(com.tplink.apps.network.manager.context.NetworkManageMode r7, java.lang.Throwable r8) {
        /*
            r6 = this;
            com.tplink.apps.network.manager.context.NetworkManageMode r0 = com.tplink.apps.network.manager.context.NetworkManageMode.NONE
            if (r7 != r0) goto L_0x000c
            long r7 = java.lang.System.currentTimeMillis()
            r6.f56192l = r7
            goto L_0x008b
        L_0x000c:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.f56192l
            long r0 = r0 - r2
            r6.f56192l = r0
            boolean r0 = r8 instanceof com.tplink.apps.network.manager.exception.NetworkConnectException
            if (r0 == 0) goto L_0x0025
            r0 = r8
            com.tplink.apps.network.manager.exception.NetworkConnectException r0 = (com.tplink.apps.network.manager.exception.NetworkConnectException) r0
            int r0 = r0.getErrCode()
        L_0x0020:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x002a
        L_0x0025:
            if (r8 == 0) goto L_0x0029
            r0 = -1
            goto L_0x0020
        L_0x0029:
            r0 = 0
        L_0x002a:
            com.google.gson.Gson r1 = rd.b.a()
            com.google.gson.k r2 = new com.google.gson.k
            r2.<init>()
            com.tplink.apps.network.manager.context.NetworkManageMode r3 = com.tplink.apps.network.manager.context.NetworkManageMode.CLOUD
            if (r7 != r3) goto L_0x003a
            java.lang.String r7 = "passthrough"
            goto L_0x003c
        L_0x003a:
            java.lang.String r7 = "ssh2"
        L_0x003c:
            T r3 = r6.f44427a
            com.tplink.libtpnetwork.mesh.context.c r3 = (com.tplink.libtpnetwork.mesh.context.c) r3
            boolean r3 = r3.P()
            r3 = r3 ^ 1
            java.lang.String r4 = "connectResult"
            java.lang.String r5 = ta.a.e(r8)
            r2.W(r4, r5)
            java.lang.String r4 = "connectType"
            r2.W(r4, r7)
            long r4 = r6.f56192l
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "connectTime"
            r2.V(r4, r7)
            T r7 = r6.f44427a
            com.tplink.libtpnetwork.mesh.context.c r7 = (com.tplink.libtpnetwork.mesh.context.c) r7
            java.lang.String r7 = r7.z()
            java.lang.String r4 = "networkId"
            r2.W(r4, r7)
            java.lang.String r7 = "role"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.V(r7, r3)
            if (r8 == 0) goto L_0x007c
            java.lang.String r7 = "error_code"
            r2.V(r7, r0)
        L_0x007c:
            java.lang.String r7 = r1.y(r2)
            sk.c r8 = sk.c.k()
            java.lang.String r0 = "CategoryMeshNetwork"
            java.lang.String r1 = "ActionConnectNetwork"
            r8.v(r0, r1, r7)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.global.TopoNetworkActivityRepository.l0(com.tplink.apps.network.manager.context.NetworkManageMode, java.lang.Throwable):void");
    }

    private final void m0(Throwable th2) {
        Gson a10 = b.a();
        k kVar = new k();
        kVar.W("userId", ((c) this.f44427a).D());
        kVar.W("deviceModel", ((c) this.f44427a).r());
        kVar.W("firmwareVer", ((c) this.f44427a).l());
        if (th2 instanceof TMPClientException) {
            TMPClientException tMPClientException = (TMPClientException) th2;
            String transportType = tMPClientException.getTransportType();
            kVar.W("connect_type", f0.g(transportType, h.f58044m) ? "ssh2" : f0.g(transportType, g.f57986n) ? a.d.M : null);
            kVar.W("closeConnectionReason", tMPClientException.isCloudAgentForcedOffline() ? "kicked_out" : "other_reason");
            kVar.V("disconnect_error_code", Integer.valueOf(tMPClientException.getErrCode()));
        }
        sk.c.k().v("CategoryException", "ActionDeviceNetworkDidDisconnect", a10.y(kVar));
    }

    private final AppDataStoreDAO n0() {
        return (AppDataStoreDAO) this.f56191k.getValue();
    }

    private final s1 o0() {
        return (s1) this.f56190j.getValue();
    }

    private final String p0(String str, String str2) {
        if (!PlatformUtils.t(n0().p().get())) {
            return "";
        }
        R blockingFirst = TDPNetworkService.f44820a.Q(n0().p().get(), u.l("HOMEWIFISYSTEM"), str, str2).filter(new t(new TopoNetworkActivityRepository$getTDPUnicastMac$1(str2))).map(new u(TopoNetworkActivityRepository$getTDPUnicastMac$2.f56194a)).onErrorReturnItem("").defaultIfEmpty("").blockingFirst();
        f0.o(blockingFirst, "ip: String): String {\n  …Empty(\"\").blockingFirst()");
        return (String) blockingFirst;
    }

    /* access modifiers changed from: private */
    public static final boolean q0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final String r0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    private final Network s0(String str, String str2) {
        if (str2 != null) {
            TDPNetworkService.f44820a.Q(n0().p().get(), u.l("HOMEWIFISYSTEM"), str, str2).takeLast(1).onErrorResumeNext(z.empty()).blockingSubscribe();
        }
        Network V = TDPNetworkService.f44820a.V();
        if (V != null) {
            return V;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void t0(TopoNetworkActivityRepository topoNetworkActivityRepository) {
        f0.p(topoNetworkActivityRepository, "this$0");
        topoNetworkActivityRepository.X();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public io.reactivex.a M() {
        io.reactivex.a Y = o0().Y();
        f0.o(Y, "meshNetworkRepository.fetchMeshNetworkInfo()");
        return Y;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String P() {
        if (!((c) this.f44427a).Z7() || ((c) this.f44427a).Y()) {
            return super.P();
        }
        String t10 = xd.a.t(((c) this.f44427a).g().d().getCloudUserName());
        f0.o(t10, "{\n            CodecUtils….cloudUserName)\n        }");
        return t10;
    }

    /* access modifiers changed from: protected */
    public void W(@NotNull Throwable th2, boolean z10) {
        f0.p(th2, "throwable");
        super.W(th2, z10);
        l0(this.f44429c.R() ? NetworkManageMode.LOCAL_PREFER : NetworkManageMode.CLOUD, th2);
    }

    /* access modifiers changed from: protected */
    public void X() {
        super.X();
        l0(this.f44429c.R() ? NetworkManageMode.LOCAL_PREFER : NetworkManageMode.CLOUD, (Throwable) null);
    }

    /* access modifiers changed from: protected */
    public void Y() {
        super.Y();
        l0(NetworkManageMode.NONE, (Throwable) null);
    }

    /* access modifiers changed from: protected */
    public void Z(@NotNull Throwable th2) {
        f0.p(th2, "exception");
        super.Z(th2);
        m0(th2);
    }

    public void a(@Nullable AppRequest<?> appRequest, @Nullable AppResponse<?> appResponse, @Nullable Throwable th2) {
        int i10;
        String str;
        Throwable th3;
        String str2 = null;
        if (th2 != null) {
            if (!r.f56310ha.containsKey(appRequest != null ? Short.valueOf(appRequest.getOpCode()) : null)) {
                if (th2 instanceof CompositeException) {
                    CompositeException compositeException = (CompositeException) th2;
                    th3 = compositeException.getCause().getCause();
                    if (th3 == null) {
                        th3 = compositeException.getCause();
                        f0.o(th3, "it.cause");
                    }
                } else {
                    th3 = th2;
                }
                if (TPGeneralNetworkException.isConnectionException(th3)) {
                    ((c) this.f44427a).H9(ResourceStatus.LOADING);
                }
            }
        }
        if (appRequest != null && appResponse != null && NetworkConnectionResult.CONNECTED == ((c) this.f44427a).v().f()) {
            short opCode = appRequest.getOpCode();
            if (appResponse.getTmpResult() == null) {
                i10 = appResponse.getErrCode();
            } else {
                TMPResult<?> tmpResult = appResponse.getTmpResult();
                f0.m(tmpResult);
                i10 = tmpResult.getErrorCode();
            }
            if (appResponse.getTmpResult() == null) {
                str = null;
            } else {
                TMPResult<?> tmpResult2 = appResponse.getTmpResult();
                f0.m(tmpResult2);
                str = tmpResult2.getMsg();
            }
            long responseTimeMils = appResponse.getResponseTimeMils() - appRequest.getRequestTimeMills();
            long responseTimeMils2 = appResponse.getResponseTimeMils() - appRequest.getCmdTimeMils();
            boolean z10 = th2 instanceof TimeoutException;
            String str3 = i10 == 0 ? "success" : z10 ? RtspHeaders.Values.TIMEOUT : "failure";
            String str4 = ((c) this.f44427a).G() ? a.d.M : "ssh2";
            if (((c) this.f44427a).F0() != null) {
                str2 = ((c) this.f44427a).F0().getName();
            }
            Gson a10 = b.a();
            k kVar = new k();
            kVar.W("request_result", str3);
            kVar.W("operation_code", Integer.toHexString(opCode));
            kVar.V("time", Long.valueOf(responseTimeMils));
            kVar.V("cmd_time", Long.valueOf(responseTimeMils2));
            kVar.W("operation_mode", str2);
            kVar.W("device_mode", ((c) this.f44427a).r());
            kVar.W("connectType", str4);
            kVar.W(NotificationCompat.f8188s0, str);
            if (!z10) {
                kVar.V("error_code", Integer.valueOf(i10));
            }
            GenericDevice j10 = ((c) this.f44427a).j();
            if (j10 != null) {
                kVar.W("device_id", j10.getDeviceId());
                kVar.W("oem_id", j10.getOemId());
                kVar.W("hw_id", j10.getHwId());
                kVar.W("fw_ver", j10.getFirmwareVersion());
            }
            sk.c.k().v("CategoryTMPOperation", "ActionRequest", a10.y(kVar));
        }
    }

    @NotNull
    public z<List<TmpGenericDevice>> b() {
        z<List<TmpGenericDevice>> doOnComplete = o0().X0().doOnComplete(new v(this));
        f0.o(doOnComplete, "meshNetworkRepository.re… { onNetworkConnected() }");
        return doOnComplete;
    }

    @Nullable
    public Network d(@NotNull String str, @Nullable String str2) {
        f0.p(str, e.f17503d);
        return s0(str, str2);
    }

    @NotNull
    public String e(@NotNull String str, @NotNull String str2) {
        f0.p(str, e.f17503d);
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return p0(str, str2);
    }
}
