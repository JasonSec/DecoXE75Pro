package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.MessageConfigBean;
import com.tplink.nbu.bean.homecare.MessageConfigResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MessageConfigResult;", "messageConfigResult", "", "Lcom/tplink/nbu/bean/homecare/MessageConfigBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/MessageConfigResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$getMessageConfig$1 extends Lambda implements l<MessageConfigResult, List<? extends MessageConfigBean>> {
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$getMessageConfig$1(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
    }

    /* renamed from: a */
    public final List<MessageConfigBean> invoke(@NotNull MessageConfigResult messageConfigResult) {
        f0.p(messageConfigResult, "messageConfigResult");
        NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository = this.this$0;
        List<MessageConfigBean> messageConfigList = messageConfigResult.getMessageConfigList();
        f0.o(messageConfigList, "messageConfigResult.messageConfigList");
        return nbuHomeCareIntegratedRepository.C3(messageConfigList);
    }
}
