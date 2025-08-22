package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.apps.network.cloud.basic.model.account.MFAInfoBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "mfaInfoStr", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$isFirstUpdateMfa$1 extends Lambda implements l<String, Boolean> {
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$isFirstUpdateMfa$1(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
    }

    /* renamed from: a */
    public final Boolean invoke(@Nullable String str) {
        this.this$0.f43650f = (MFAInfoBean) b.a().n(str, MFAInfoBean.class);
        if (this.this$0.f43650f == null) {
            this.this$0.f43650f = new MFAInfoBean(true, true, 0);
        }
        MFAInfoBean U2 = this.this$0.f43650f;
        f0.m(U2);
        return Boolean.valueOf(U2.isFirstUpdateMfa());
    }
}
