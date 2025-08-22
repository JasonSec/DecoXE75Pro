package com.tplink.tpm5.component.network.device.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import e.a;

public class x4 {
    public static Drawable a(Context context, DeviceInfoItem deviceInfoItem) {
        return deviceInfoItem.isAgentDevice() ? TPResUpdateUtils.f(context, b.e(deviceInfoItem)) : a.b(context, e(deviceInfoItem.getDeviceModel(), deviceInfoItem.getDeviceColor()));
    }

    public static int b(String str, String str2, boolean z10) {
        return z10 ? R.mipmap.ic_device_router : e(str, str2);
    }

    public static int c(String str) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceMultiPortImageResource();
    }

    public static int d(String str) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceMultiPortTextResource();
    }

    public static int e(String str, String str2) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceLargeImageResource(str2);
    }

    public static int f(String str, String str2) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceWellSmallImageResource(str2);
    }

    public static int g(String str, String str2) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceWrongSmallImageResource(str2);
    }

    public static int h(String str, EnumOperationMode enumOperationMode) {
        return OnboardingDeviceModel.fromCloudModelOrDefault(str).getDeviceWorkingModeImageResource(enumOperationMode);
    }
}
