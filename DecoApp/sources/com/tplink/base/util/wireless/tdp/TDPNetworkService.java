package com.tplink.base.util.wireless.tdp;

import android.content.Context;
import android.net.Network;
import com.tplink.base.util.wireless.tdp.bean.TDPGenericDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPTLVDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPTaskMetadata;
import com.tplink.base.util.wireless.tdp.bean.TdpPacketMetadata;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.tdp.android.b;
import gm.l;
import io.reactivex.disposables.a;
import io.reactivex.z;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.f;
import pe.g;
import pe.k;
import qe.n;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%JT\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bH\u0002J\"\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J<\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bH\u0002J\u0006\u0010\u0016\u001a\u00020\u0015JL\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\f0\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0007JL\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001a0\f0\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/TDPNetworkService;", "", "Landroid/content/Context;", "context", "", "count", "interval", "endWaitTimeout", "", "Lpe/g;", "packetConfigs", "Lio/reactivex/z;", "", "", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "i", "Lcom/tplink/base/util/wireless/tdp/bean/TDPTaskMetadata;", "config", "g", "Lpe/k;", "f", "Lkotlin/d1;", "z", "ip", "Lcom/tplink/base/util/wireless/tdp/bean/TDPTLVDevice;", "p", "Lcom/tplink/base/util/wireless/tdp/bean/TDPJsonDevice;", "w", "Lpe/f;", "b", "Lpe/f;", "tdpClient", "Lio/reactivex/disposables/a;", "c", "Lio/reactivex/disposables/a;", "broadcastDisposable", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class TDPNetworkService {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final TDPNetworkService f45842a = new TDPNetworkService();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f45843b = new f();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f45844c = new a();

    private TDPNetworkService() {
    }

    private final k f(int i10, int i11, int i12, Context context, List<? extends g<?>> list) {
        return new k(new b(context, (Network) null), new n(i10, i11, i12, true, list));
    }

    private final z<Map<String, TDPGenericDevice>> g(TDPTaskMetadata tDPTaskMetadata) {
        z<R> onErrorReturnItem = f45843b.d(tDPTaskMetadata.getTdpParams()).map(new a(new TDPNetworkService$buildTdpTask$1(tDPTaskMetadata))).defaultIfEmpty(new HashMap()).onErrorReturnItem(new HashMap());
        f0.o(onErrorReturnItem, "config: TDPTaskMetadata)…rrorReturnItem(HashMap())");
        return onErrorReturnItem;
    }

    /* access modifiers changed from: private */
    public static final Map h(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final z<Map<String, TDPGenericDevice>> i(Context context, int i10, int i11, int i12, List<? extends g<?>> list) {
        z<Map<String, TDPGenericDevice>> doOnSubscribe = g(new TDPTaskMetadata(f(i10, i11, i12, context, list))).doOnSubscribe(new d(TDPNetworkService$startBroadcast$1.f45845a));
        f0.o(doOnSubscribe, "buildTdpTask(\n          …posable.add(disposable) }");
        return doOnSubscribe;
    }

    static /* synthetic */ z j(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        return tDPNetworkService.i(context, i10, (i13 & 4) != 0 ? 500 : i11, (i13 & 8) != 0 ? 500 : i12, list);
    }

    /* access modifiers changed from: private */
    public static final void k(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ z q(TDPNetworkService tDPNetworkService, Context context, int i10, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 5;
        }
        int i14 = i10;
        if ((i13 & 4) != 0) {
            i11 = 1000;
        }
        int i15 = i11;
        if ((i13 & 8) != 0) {
            i12 = 900;
        }
        int i16 = i12;
        if ((i13 & 16) != 0) {
            str = "255.255.255.255";
        }
        return tDPNetworkService.p(context, i14, i15, i16, str);
    }

    /* access modifiers changed from: private */
    public static final Map r(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    public static /* synthetic */ z x(TDPNetworkService tDPNetworkService, Context context, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            str = "255.255.255.255";
        }
        String str2 = str;
        if ((i13 & 4) != 0) {
            i10 = 5;
        }
        return tDPNetworkService.w(context, str2, i10, (i13 & 8) != 0 ? 500 : i11, (i13 & 16) != 0 ? 500 : i12);
    }

    /* access modifiers changed from: private */
    public static final Map y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPTLVDevice>> l(@Nullable Context context) {
        return q(this, context, 0, 0, 0, (String) null, 30, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPTLVDevice>> m(@Nullable Context context, int i10) {
        return q(this, context, i10, 0, 0, (String) null, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPTLVDevice>> n(@Nullable Context context, int i10, int i11) {
        return q(this, context, i10, i11, 0, (String) null, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPTLVDevice>> o(@Nullable Context context, int i10, int i11, int i12) {
        return q(this, context, i10, i11, i12, (String) null, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPTLVDevice>> p(@Nullable Context context, int i10, int i11, int i12, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> map = i(context, i10, i11, i12, u.l(TdpPacketMetadata.TLV_CONFIG.buildConfig(str, true))).map(new b(TDPNetworkService$startTDPV1Broadcast$1.f45846a));
        f0.o(map, "startBroadcast(\n        …ap tvlDeviceMap\n        }");
        return map;
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPJsonDevice>> s(@Nullable Context context) {
        return x(this, context, (String) null, 0, 0, 0, 30, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPJsonDevice>> t(@Nullable Context context, @NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x(this, context, str, 0, 0, 0, 28, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPJsonDevice>> u(@Nullable Context context, @NotNull String str, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x(this, context, str, i10, 0, 0, 24, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPJsonDevice>> v(@Nullable Context context, @NotNull String str, int i10, int i11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return x(this, context, str, i10, i11, 0, 16, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final z<Map<String, TDPJsonDevice>> w(@Nullable Context context, @NotNull String str, int i10, int i11, int i12) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        Context context2 = context;
        int i13 = i10;
        int i14 = i11;
        int i15 = i12;
        z<R> map = i(context2, i13, i14, i15, CollectionsKt__CollectionsKt.M(TdpPacketMetadata.JSON_CONFIG.buildConfig(str, true), TdpPacketMetadata.CAMERA_CONFIG.buildConfig(str, true))).map(new c(TDPNetworkService$startTDPV2Broadcast$1.f45847a));
        f0.o(map, "startBroadcast(\n        …dpJsonDeviceMap\n        }");
        return map;
    }

    public final void z() {
        f45844c.e();
    }
}
