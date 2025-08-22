package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.params.TopicSubscriptionParams;
import com.tplink.cloud.bean.account.result.TopicSubscriptionResult;
import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "timestamp", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Long;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$getAccountTopicSubscription$1 extends Lambda implements l<Long, e0<? extends Boolean>> {
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$getAccountTopicSubscription$1(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* access modifiers changed from: private */
    public static final Boolean c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends Boolean> invoke(@NotNull final Long l10) {
        f0.p(l10, "timestamp");
        if (l10.longValue() == -1) {
            return z.empty();
        }
        z<CloudResult<TopicSubscriptionResult>> f10 = this.this$0.f43631c.f(this.this$0.mAccountContext.g(), new TopicSubscriptionParams(this.this$0.mAccountContext.d().getEmail(), TcAccountIntegratedRepository.f43623e.e()));
        final TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
        return f10.map(new k0(new l<CloudResult<TopicSubscriptionResult>, Boolean>() {
            /* renamed from: a */
            public final Boolean invoke(@NotNull CloudResult<TopicSubscriptionResult> cloudResult) {
                Long l10;
                f0.p(cloudResult, "result");
                Boolean bool = cloudResult.getResult().getTopicSubscription().get(TcAccountIntegratedRepository.f43623e.g());
                long currentTimeMillis = System.currentTimeMillis();
                Boolean bool2 = Boolean.FALSE;
                if (f0.g(bool2, bool) && ((l10 = l10) == null || l10.longValue() != 0)) {
                    Long l11 = l10;
                    f0.o(l11, "timestamp");
                    if (currentTimeMillis - l11.longValue() >= 172800000) {
                        tcAccountIntegratedRepository.u4(-1);
                        return Boolean.TRUE;
                    }
                }
                if (f0.g(bool2, bool)) {
                    tcAccountIntegratedRepository.u4(currentTimeMillis);
                }
                return bool2;
            }
        }));
    }
}
