package com.tplink.libtpnetwork.matter.repository;

import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterPaaListResult;
import io.reactivex.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\r¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/matter/repository/MatterActionRepository;", "Lcom/tplink/libtpnetwork/cloud/basic/repository/AbstractStoreCloudRepository;", "", "cacheKey", "Lio/reactivex/q;", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "t2", "result", "Lkotlin/d1;", "w2", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "s2", "v2", "Lcom/tplink/nbu/bean/matter/MatterPaaListResult;", "u2", "x2", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;)V", "e", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterActionRepository extends AbstractStoreCloudRepository {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f56136e = new a((u) null);
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private static final String f56137f = n0.d(MatterActionRepository.class).t();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f56138g = "matter_account";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f56139h = "matter_paa_info";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f56140i = "matter_paa_list";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f56141j = "module_tag_icac_info";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f56142k = "extra_tag_icac_info";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f56143l = "module_tag_node_id_list";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String f56144m = "extra_tag_node_id_list";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/matter/repository/MatterActionRepository$a;", "", "", "EXTRA_TAG_ICAC", "Ljava/lang/String;", "EXTRA_TAG_NODE_ID_LIST", "KEY_MATTER_ACCOUNT", "KEY_MATTER_PAA_INFO", "KEY_MATTER_PAA_LIST", "MODULE_TAG_ICAC", "MODULE_TAG_NODE_ID_LIST", "TAG", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MatterActionRepository(@NotNull d dVar) {
        super(dVar);
        f0.p(dVar, "accountContext");
    }

    @NotNull
    public final q<MatterNodeIdResult> s2(@NotNull String str) {
        f0.p(str, "cacheKey");
        TCAccountBean d10 = this.mAccountContext.d();
        q<MatterNodeIdResult> p22 = p2(d10.getAccountId() + '_' + d10.getCloudUserName(), f56143l, f56144m, MatterNodeIdResult.class);
        f0.o(p22, "loadFromDatabase(\n      …ult::class.java\n        )");
        return p22;
    }

    @NotNull
    public final q<MatterICACResult> t2(@NotNull String str) {
        f0.p(str, "cacheKey");
        TCAccountBean d10 = this.mAccountContext.d();
        String accountId = d10.getAccountId();
        String cloudUserName = d10.getCloudUserName();
        q<MatterICACResult> p22 = p2(accountId + '_' + cloudUserName, f56141j, f56142k, MatterICACResult.class);
        f0.o(p22, "loadFromDatabase(\n      …ult::class.java\n        )");
        return p22;
    }

    @NotNull
    public final q<MatterPaaListResult> u2(@NotNull String str) {
        f0.p(str, "cacheKey");
        q<MatterPaaListResult> p22 = p2(f56138g, f56139h, f56140i, MatterPaaListResult.class);
        f0.o(p22, "loadFromDatabase(\n      …ult::class.java\n        )");
        return p22;
    }

    public final void v2(@NotNull String str, @NotNull MatterNodeIdResult matterNodeIdResult) {
        f0.p(str, "cacheKey");
        f0.p(matterNodeIdResult, "result");
        TCAccountBean d10 = this.mAccountContext.d();
        r2(d10.getAccountId() + '_' + d10.getCloudUserName(), f56143l, f56144m, matterNodeIdResult);
    }

    public final void w2(@NotNull String str, @NotNull MatterICACResult matterICACResult) {
        f0.p(str, "cacheKey");
        f0.p(matterICACResult, "result");
        TCAccountBean d10 = this.mAccountContext.d();
        String accountId = d10.getAccountId();
        String cloudUserName = d10.getCloudUserName();
        r2(accountId + '_' + cloudUserName, f56141j, f56142k, matterICACResult);
    }

    public final void x2(@NotNull String str, @NotNull MatterPaaListResult matterPaaListResult) {
        f0.p(str, "cacheKey");
        f0.p(matterPaaListResult, "result");
        r2(f56138g, f56139h, f56140i, matterPaaListResult);
    }
}
