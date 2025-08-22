package com.tplink.apps.data.security.norton.repository;

import com.tplink.apps.data.security.norton.model.a;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/security/norton/model/a;", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/apps/data/security/norton/model/a;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookupCloudRepository$getCurrentConnectionIpInfo$1 extends Lambda implements l<CloudResult<ConnectionIpInfoResult>, a> {

    /* renamed from: a  reason: collision with root package name */
    public static final PublicIpLookupCloudRepository$getCurrentConnectionIpInfo$1 f29221a = new PublicIpLookupCloudRepository$getCurrentConnectionIpInfo$1();

    PublicIpLookupCloudRepository$getCurrentConnectionIpInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final a invoke(@NotNull CloudResult<ConnectionIpInfoResult> cloudResult) {
        f0.p(cloudResult, "it");
        if (cloudResult.getErrorCode() == 0) {
            return new a(cloudResult.getResult().getIp(), cloudResult.getResult().getRegion(), cloudResult.getResult().getCity(), cloudResult.getResult().getTelecomCarrier());
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }
}
