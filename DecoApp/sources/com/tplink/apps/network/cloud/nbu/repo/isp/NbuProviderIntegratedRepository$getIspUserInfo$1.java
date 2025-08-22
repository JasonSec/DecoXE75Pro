package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.DcmpCommonResult;
import com.tplink.nbu.bean.provider.LoginResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/provider/DcmpCommonResult;", "Lcom/tplink/nbu/bean/provider/LoginResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/nbu/bean/provider/DcmpCommonResult;)Lcom/tplink/nbu/bean/provider/LoginResult;"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$getIspUserInfo$1 extends Lambda implements l<DcmpCommonResult<LoginResult>, LoginResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuProviderIntegratedRepository$getIspUserInfo$1 f44006a = new NbuProviderIntegratedRepository$getIspUserInfo$1();

    NbuProviderIntegratedRepository$getIspUserInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final LoginResult invoke(@NotNull DcmpCommonResult<LoginResult> dcmpCommonResult) {
        f0.p(dcmpCommonResult, "result");
        if (dcmpCommonResult.getData() != null) {
            return dcmpCommonResult.getData();
        }
        throw new NbuCloudException(dcmpCommonResult.getErrorCode(), dcmpCommonResult.getMessage());
    }
}
