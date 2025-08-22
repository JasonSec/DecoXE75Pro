package com.tplink.apps.data.iot.onboarding.repository;

import ae.j;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000 \u0004* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "parsePaaList", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$requestPAAList$2 extends Lambda implements l<List<? extends byte[]>, e0<? extends List<? extends byte[]>>> {
    final /* synthetic */ j $matterApi;
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$requestPAAList$2(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository, j jVar) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
        this.$matterApi = jVar;
    }

    /* renamed from: a */
    public final e0<? extends List<byte[]>> invoke(@NotNull List<byte[]> list) {
        f0.p(list, "parsePaaList");
        if (!list.isEmpty()) {
            a.l(AbstractIoTMatterConnectRepository.f28467n, "requestPAAList : cache is not null");
            this.this$0.f28479h = list;
            return z.just(list);
        }
        a.l(AbstractIoTMatterConnectRepository.f28467n, "requestPAAList : cache is null");
        return this.this$0.u0(this.$matterApi);
    }
}
