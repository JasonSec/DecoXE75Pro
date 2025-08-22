package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.libtpnetwork.cloud.basic.bean.SubscribeItemBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/tplink/libtpnetwork/cloud/basic/bean/SubscribeItemBean;", "subscribeItemBeans", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TCMessagePushRepository$loadAccountSubscriptionSettings$2$1 extends Lambda implements l<List<? extends SubscribeItemBean>, d1> {
    final /* synthetic */ TCMessagePushRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCMessagePushRepository$loadAccountSubscriptionSettings$2$1(TCMessagePushRepository tCMessagePushRepository) {
        super(1);
        this.this$0 = tCMessagePushRepository;
    }

    public final void a(@NotNull List<? extends SubscribeItemBean> list) {
        f0.p(list, "subscribeItemBeans");
        List p32 = this.this$0.f56018l;
        TCMessagePushRepository tCMessagePushRepository = this.this$0;
        synchronized (p32) {
            tCMessagePushRepository.f56018l.clear();
            tCMessagePushRepository.f56018l.addAll(list);
            d1 d1Var = d1.f92397a;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
