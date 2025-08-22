package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudBusinessResult;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudBusinessResult;", "T", "Lcom/tplink/cloud/bean/common/CloudResult;", "result", "", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$retryServerUrl$1$1 extends Lambda implements l<CloudResult<T>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcAccountIntegratedRepository$retryServerUrl$1$1 f43639a = new TcAccountIntegratedRepository$retryServerUrl$1$1();

    TcAccountIntegratedRepository$retryServerUrl$1$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull CloudResult<T> cloudResult) {
        f0.p(cloudResult, "result");
        if (cloudResult.getErrorCode() == 0) {
            T result = cloudResult.getResult();
            f0.m(result);
            String errorCode = ((CloudBusinessResult) result).getErrorCode();
            f0.o(errorCode, "result.result!!.errorCode");
            if (Integer.parseInt(errorCode) == 0) {
                return Boolean.TRUE;
            }
            T result2 = cloudResult.getResult();
            f0.m(result2);
            String errorCode2 = ((CloudBusinessResult) result2).getErrorCode();
            f0.o(errorCode2, "result.result!!.errorCode");
            throw new CloudException(Integer.parseInt(errorCode2), b.a().z(cloudResult.getResult()));
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }
}
