package com.tplink.apps.data.iot.onboarding.repository;

import android.text.TextUtils;
import com.tplink.nbu.bean.matter.MatterICACResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "fetchInfoFromMesh", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchICACInfo$1 extends Lambda implements l<Boolean, e0<? extends MatterICACResult>> {
    final /* synthetic */ String $publicKey;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchICACInfo$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository, String str) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
        this.$publicKey = str;
    }

    /* access modifiers changed from: private */
    public static final e0 c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends MatterICACResult> invoke(@NotNull Boolean bool) {
        f0.p(bool, "fetchInfoFromMesh");
        if (bool.booleanValue()) {
            return this.this$0.i0(this.$publicKey);
        }
        z<MatterICACResult> defaultIfEmpty = this.this$0.G0("extra_tag_icac_info").N1().defaultIfEmpty(new MatterICACResult());
        final AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        final String str = this.$publicKey;
        return defaultIfEmpty.flatMap(new b0(new l<MatterICACResult, e0<? extends MatterICACResult>>() {
            /* renamed from: a */
            public final e0<? extends MatterICACResult> invoke(@NotNull MatterICACResult matterICACResult) {
                f0.p(matterICACResult, "cacheData");
                if (TextUtils.isEmpty(matterICACResult.getRcac())) {
                    a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchICACInfo from cache,data empty");
                    return abstractIoTMatterConnectRepository.g0(str);
                }
                a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchICACInfo from cache");
                return z.just(matterICACResult);
            }
        }));
    }
}
