package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.params.CloudUserParams;
import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import lb.b;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "logged", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$logoutCurrentAccount$1 extends Lambda implements l<Boolean, g> {
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$logoutCurrentAccount$1(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Boolean bool) {
        f0.p(bool, "logged");
        if (!bool.booleanValue()) {
            return a.w().F(200, TimeUnit.MILLISECONDS);
        }
        b h32 = this.this$0.f43631c;
        String g10 = this.this$0.mAccountContext.g();
        TCAccountBean i12 = this.this$0.i1();
        return h32.w(g10, new CloudUserParams(i12 != null ? i12.getCloudUserName() : null)).ignoreElements();
    }
}
