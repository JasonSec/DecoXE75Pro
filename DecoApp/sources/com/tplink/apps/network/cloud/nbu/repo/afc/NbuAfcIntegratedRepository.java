package com.tplink.apps.network.cloud.nbu.repo.afc;

import ae.b;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.nbu.bean.routerserver.afc.AfcCountryBean;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/afc/NbuAfcIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/afc/b;", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/routerserver/afc/AfcCountryBean;", "N2", "P2", "Lcom/tplink/cloud/bean/common/CloudResult;", "M2", "m1", "Lae/b;", "e", "Lae/b;", "mAfcApi", "", "f", "Ljava/lang/String;", "mAfcNbuCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "g", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuAfcIntegratedRepository extends AbstractNbuCloudStoreRepository implements b {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f43861g = new a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f43862h = "nbu_router_server_cloud_url";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f43863i = "afcCountryList";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f43864j = "afcNextQueryTimeStamp";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b f43865e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f43866f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/afc/NbuAfcIntegratedRepository$a;", "", "", "EXTRA_TAG_AFC_COUNTRY_LIST", "Ljava/lang/String;", "EXTRA_TAG_AFC_NEXT_QUERY_TIME_STAMP", "NBU_ROUTER_SERVER_CLOUD_URL", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuAfcIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudStore");
        Object m10 = this.f57358a.m(b.class);
        f0.o(m10, "mNbuCloudClient.create(AfcApi::class.java)");
        this.f43865e = (b) m10;
        String str = this.mAccountContext.i().i().get("nbu_router_server_cloud_url");
        this.f43866f = (String) (str == null ? "" : str);
    }

    private final z<CloudResult<AfcCountryBean>> M2() {
        z<CloudResult<AfcCountryBean>> a10 = this.f43865e.a(this.f43866f);
        f0.o(a10, "mAfcApi.getAfcCountries(mAfcNbuCloudUrl)");
        return a10;
    }

    private final z<AfcCountryBean> N2() {
        z<R> map = M2().map(new a(new NbuAfcIntegratedRepository$getAfcCountryCouldInfo$1(this)));
        f0.o(map, "private fun getAfcCountr…untryBean\n        }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final AfcCountryBean O2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AfcCountryBean) lVar.invoke(obj);
    }

    private final AfcCountryBean P2() {
        String str = (String) A2().a(f43863i, "");
        if (xd.b.i(str)) {
            return new AfcCountryBean(new ArrayList(), 0);
        }
        Object n10 = rd.b.a().n(str, AfcCountryBean.class);
        f0.o(n10, "getUnifiedGson().fromJso…ean::class.java\n        )");
        return (AfcCountryBean) n10;
    }

    @NotNull
    public z<AfcCountryBean> m1() {
        Long l10 = (Long) A2().d(f43864j, 0L);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        f0.m(l10);
        if (timeInMillis > l10.longValue() || l10.longValue() == 0) {
            return N2();
        }
        z<AfcCountryBean> just = z.just(P2());
        f0.o(just, "{\n            Observable…cCountryInfo())\n        }");
        return just;
    }
}
