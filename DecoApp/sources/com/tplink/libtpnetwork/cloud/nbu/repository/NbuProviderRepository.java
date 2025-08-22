package com.tplink.libtpnetwork.cloud.nbu.repository;

import com.tplink.apps.network.cloud.nbu.repo.isp.NbuProviderIntegratedRepository;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import gm.l;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001b\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuProviderRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/isp/NbuProviderIntegratedRepository;", "", "", "Lcom/tplink/nbu/bean/provider/DeviceBindBean;", "bindDeviceMap", "allDeviceMap", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/provider/DeviceBindResult;", "k0", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "s", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NbuProviderRepository extends NbuProviderIntegratedRepository {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f56102s = new a((u) null);

    /* renamed from: t  reason: collision with root package name */
    private static final int f56103t = 401;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuProviderRepository$a;", "", "", "HTTP_STATUS_CODE_UNAUTHORIZED", "I", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuProviderRepository(@NotNull d dVar) {
        this(dVar, (com.tplink.apps.network.cloud.basic.repo.a) null, 2, (u) null);
        f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NbuProviderRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NbuProviderRepository(d dVar, com.tplink.apps.network.cloud.basic.repo.a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* access modifiers changed from: private */
    public static final void P3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public z<DeviceBindResult> k0(@NotNull Map<String, ? extends DeviceBindBean> map, @NotNull Map<String, ? extends DeviceBindBean> map2) {
        f0.p(map, "bindDeviceMap");
        f0.p(map2, "allDeviceMap");
        z<DeviceBindResult> doOnError = super.k0(map, map2).doOnError(new o(NbuProviderRepository$bindDevices$1.f56104a));
        f0.o(doOnError, "super.bindDevices(bindDe…          }\n            }");
        return doOnError;
    }
}
