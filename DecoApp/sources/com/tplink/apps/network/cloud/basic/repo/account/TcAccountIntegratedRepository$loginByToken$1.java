package com.tplink.apps.network.cloud.basic.repo.account;

import android.util.Pair;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.EnumAccountStatus;
import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "it", "", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$loginByToken$1 extends Lambda implements l<CloudResult<Void>, Boolean> {
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$loginByToken$1(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull CloudResult<Void> cloudResult) {
        boolean z10;
        f0.p(cloudResult, "it");
        this.this$0.z4(EnumAccountStatus.ACCOUNT_STATUS_NORMAL);
        Iterator<Pair<String, Long>> it2 = this.this$0.mAccountContext.d().getAppServerMap().values().iterator();
        while (true) {
            if (it2.hasNext()) {
                Pair next = it2.next();
                if (next != null) {
                    CharSequence charSequence = (CharSequence) next.first;
                    if (charSequence == null || charSequence.length() == 0) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        this.this$0.i4();
        return Boolean.TRUE;
    }
}
