package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.bean.webservice.result.WebServiceInfoResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.c0;
import okhttp3.x;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00000\u0000 \u0002*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00000\u0000\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/webservice/result/WebServiceInfoResult;", "kotlin.jvm.PlatformType", "result", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/webservice/result/AccountAvatarResult;", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$uploadAccountAvatar$1 extends Lambda implements l<CloudResult<WebServiceInfoResult>, e0<? extends CloudResult<AccountAvatarResult>>> {
    final /* synthetic */ byte[] $avatarBuf;
    final /* synthetic */ String $bufType;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$uploadAccountAvatar$1(String str, byte[] bArr, TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.$bufType = str;
        this.$avatarBuf = bArr;
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* renamed from: a */
    public final e0<? extends CloudResult<AccountAvatarResult>> invoke(@NotNull CloudResult<WebServiceInfoResult> cloudResult) {
        f0.p(cloudResult, "result");
        String str = cloudResult.getResult().getServiceUrls().get("account.avatar");
        if (str == null) {
            return z.error((Throwable) new CloudException(-1, (String) null));
        }
        return this.this$0.f43632d.a(str + "/res/uploadAccountAvatar", y.b.e("attachment", "avatar.png", c0.f(x.c(this.$bufType), this.$avatarBuf)));
    }
}
