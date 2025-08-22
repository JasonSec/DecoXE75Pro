package com.tplink.apps.data.security.norton.repository;

import com.tplink.apps.data.security.norton.model.c;
import com.tplink.apps.data.security.norton.model.d;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/security/norton/model/d;", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/apps/data/security/norton/model/d;"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupCloudRepository$lookupMacVendorCloud$1 extends Lambda implements l<CloudResult<LookupMacVendorResult>, d> {

    /* renamed from: a  reason: collision with root package name */
    public static final MacAddressLookupCloudRepository$lookupMacVendorCloud$1 f29219a = new MacAddressLookupCloudRepository$lookupMacVendorCloud$1();

    MacAddressLookupCloudRepository$lookupMacVendorCloud$1() {
        super(1);
    }

    /* renamed from: a */
    public final d invoke(@NotNull CloudResult<LookupMacVendorResult> cloudResult) {
        f0.p(cloudResult, "it");
        if (cloudResult.getErrorCode() == 0) {
            List<MacVendorBean> vendors = cloudResult.getResult().getVendors();
            f0.o(vendors, "it.result.vendors");
            Iterable<MacVendorBean> iterable = vendors;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (MacVendorBean macVendorBean : iterable) {
                String oui = macVendorBean.getOui();
                f0.o(oui, "bean.oui");
                arrayList.add(new c(oui, macVendorBean.getVendor(), macVendorBean.getVendorAddress()));
            }
            return new d(arrayList);
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }
}
