package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.FirmwareInfoBean;
import com.tplink.nbu.bean.homecare.FirmwareProviderInfoBean;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import com.tplink.nbu.define.HomeShieldProviders;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ReportCommonResult;", "Lcom/tplink/nbu/bean/homecare/FirmwareProviderInfoBean;", "kotlin.jvm.PlatformType", "it", "", "a", "(Lcom/tplink/nbu/bean/homecare/ReportCommonResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$checkNewFirmwareFSecureSupport$1 extends Lambda implements l<ReportCommonResult<FirmwareProviderInfoBean>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final AntivirusIntegratedCloudRepository$checkNewFirmwareFSecureSupport$1 f29117a = new AntivirusIntegratedCloudRepository$checkNewFirmwareFSecureSupport$1();

    AntivirusIntegratedCloudRepository$checkNewFirmwareFSecureSupport$1() {
        super(1);
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull ReportCommonResult<FirmwareProviderInfoBean> reportCommonResult) {
        f0.p(reportCommonResult, "it");
        boolean z10 = false;
        if (!(reportCommonResult.getCode() != 0 || reportCommonResult.getData() == null || reportCommonResult.getData().getDeviceList() == null)) {
            List<FirmwareInfoBean> deviceList = reportCommonResult.getData().getDeviceList();
            f0.o(deviceList, "it.data.deviceList");
            if (!deviceList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (FirmwareInfoBean.SupportedProviderInfoBean vendorName : reportCommonResult.getData().getDeviceList().get(0).getSupportedProviders()) {
                    String vendorName2 = vendorName.getVendorName();
                    f0.o(vendorName2, "bean.vendorName");
                    arrayList.add(vendorName2);
                }
                z10 = arrayList.contains(HomeShieldProviders.F_SECURE);
            }
        }
        return Boolean.valueOf(z10);
    }
}
