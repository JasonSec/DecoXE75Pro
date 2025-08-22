package com.tplink.apps.network.cloud.basic.repo.message;

import com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;", "unsubscribeMsgBean", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;)V"}, k = 3, mv = {1, 7, 1})
final class TcMessagePushIntegratedRepository$loadUnsubscribedMsgInfo$1 extends Lambda implements l<UnsubscribeMsgBean, d1> {
    final /* synthetic */ TcMessagePushIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMessagePushIntegratedRepository$loadUnsubscribedMsgInfo$1(TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository) {
        super(1);
        this.this$0 = tcMessagePushIntegratedRepository;
    }

    public final void a(@NotNull UnsubscribeMsgBean unsubscribeMsgBean) {
        f0.p(unsubscribeMsgBean, "unsubscribeMsgBean");
        UnsubscribeMsgBean M2 = this.this$0.f43806e;
        TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository = this.this$0;
        synchronized (M2) {
            tcMessagePushIntegratedRepository.f43806e.setMsgTypes(unsubscribeMsgBean.getMsgTypes());
            d1 d1Var = d1.f92397a;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((UnsubscribeMsgBean) obj);
        return d1.f92397a;
    }
}
