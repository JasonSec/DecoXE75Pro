package com.tplink.apps.network.cloud.basic.repo.message;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.push.AccountSubscribeMsgBean;
import com.tplink.cloud.bean.push.params.AccountSubscribeMsgParams;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/push/params/AccountSubscribeMsgParams;", "cloudResult", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcMessagePushIntegratedRepository$getAccountSubscription$1 extends Lambda implements l<CloudResult<AccountSubscribeMsgParams>, g> {
    final /* synthetic */ TcMessagePushIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMessagePushIntegratedRepository$getAccountSubscription$1(TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository) {
        super(1);
        this.this$0 = tcMessagePushIntegratedRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull CloudResult<AccountSubscribeMsgParams> cloudResult) {
        f0.p(cloudResult, "cloudResult");
        this.this$0.f43803b.clear();
        List I2 = this.this$0.f43803b;
        List<AccountSubscribeMsgBean> subscriptions = cloudResult.getResult().getSubscriptions();
        f0.o(subscriptions, "cloudResult.result.subscriptions");
        I2.addAll(subscriptions);
        this.this$0.f43804c.n(this.this$0.f43803b);
        TcMessagePushIntegratedRepository tcMessagePushIntegratedRepository = this.this$0;
        tcMessagePushIntegratedRepository.i3(tcMessagePushIntegratedRepository.f43803b);
        this.this$0.f3();
        return a.w();
    }
}
