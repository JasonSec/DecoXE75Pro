package com.tplink.apps.network.cloud.nbu.repo.matter;

import ae.j;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.nbu.bean.matter.MatterICACParams;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdParams;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterResult;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0006\u0010\u000e\u001a\u00020\rR\u001b\u0010\u0013\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/matter/NbuMatterIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/matter/a;", "", "token", "L2", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/matter/MatterResult;", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "k", "publicKey", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "E", "Lae/j;", "N2", "e", "Lkotlin/p;", "M2", "()Lae/j;", "mMatterApi", "f", "Ljava/lang/String;", "mIoTSecurityCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "g", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuMatterIntegratedRepository extends AbstractNbuCloudStoreRepository implements a {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f44022g = new a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f44023h = "nbu_matter_cloud_url";

    /* renamed from: i  reason: collision with root package name */
    private static final int f44024i = 10;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f44025j = "ut|%s";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f44026e = r.a(new NbuMatterIntegratedRepository$mMatterApi$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f44027f;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/matter/NbuMatterIntegratedRepository$a;", "", "", "NBU_MATTER_CLOUD_URL", "Ljava/lang/String;", "", "NODE_ID_BATCH_SIZE", "I", "USER_TOKEN_FORMAT", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuMatterIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        String str = this.mAccountContext.i().i().get(f44023h);
        this.f44027f = (String) (str == null ? "" : str);
    }

    private final String L2(String str) {
        if (str == null) {
            return "";
        }
        s0 s0Var = s0.f92571a;
        String format = String.format(f44025j, Arrays.copyOf(new Object[]{str}, 1));
        f0.o(format, "format(format, *args)");
        return format;
    }

    private final j M2() {
        Object value = this.f44026e.getValue();
        f0.o(value, "<get-mMatterApi>(...)");
        return (j) value;
    }

    @NotNull
    public z<MatterResult<MatterICACResult>> E(@NotNull String str) {
        f0.p(str, "publicKey");
        z<MatterResult<MatterICACResult>> subscribeOn = M2().b(this.f44027f, new MatterICACParams(L2(this.mAccountContext.d().getToken()), this.mAccountContext.i().d(), this.mAccountContext.i().v(), str)).subscribeOn(b.d());
        f0.o(subscribeOn, "mMatterApi.getController…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public final j N2() {
        return M2();
    }

    @NotNull
    public z<MatterResult<MatterNodeIdResult>> k() {
        z<MatterResult<MatterNodeIdResult>> subscribeOn = M2().a(this.f44027f, new MatterNodeIdParams(L2(this.mAccountContext.d().getToken()), this.mAccountContext.i().d(), this.mAccountContext.i().v(), 10)).subscribeOn(b.d());
        f0.o(subscribeOn, "mMatterApi.getControllee…scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
