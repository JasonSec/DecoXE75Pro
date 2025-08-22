package com.tplink.apps.network.kasa.base.common;

import android.util.Log;
import java.util.Collections;
import java.util.List;
import xd.a;

public class DeviceCipherHelper {
    private static final String TAG = "DeviceCipherHelper";

    /* renamed from: com.tplink.apps.network.kasa.base.common.DeviceCipherHelper$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$apps$network$kasa$base$common$DeviceCipherType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.network.kasa.base.common.DeviceCipherType[] r0 = com.tplink.apps.network.kasa.base.common.DeviceCipherType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$tplink$apps$network$kasa$base$common$DeviceCipherType = r0
                com.tplink.apps.network.kasa.base.common.DeviceCipherType r1 = com.tplink.apps.network.kasa.base.common.DeviceCipherType.BASE64     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$tplink$apps$network$kasa$base$common$DeviceCipherType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.network.kasa.base.common.DeviceCipherType r1 = com.tplink.apps.network.kasa.base.common.DeviceCipherType.MD5     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.common.DeviceCipherHelper.AnonymousClass1.<clinit>():void");
        }
    }

    private String encodeBase64AuthorizationHeaderCredentials(String str, String str2) {
        return a.e(str + ":" + str2);
    }

    public String getBasicAuthorizationHeaderCredentials(String str, String str2, DeviceCipher deviceCipher) {
        return getBasicAuthorizationHeaderCredentials(str, str2, deviceCipher, false);
    }

    public String getBasicAuthorizationHeaderCredentials(String str, String str2, DeviceCipher deviceCipher, boolean z10) {
        DeviceCipherType resolveCipherType = resolveCipherType(deviceCipher);
        if (resolveCipherType != DeviceCipherType.BASE64 || z10) {
            str2 = secureContent(str2, resolveCipherType);
        }
        String encodeBase64AuthorizationHeaderCredentials = encodeBase64AuthorizationHeaderCredentials(str, str2);
        String str3 = TAG;
        Log.d(str3, "AHeader: " + encodeBase64AuthorizationHeaderCredentials);
        return encodeBase64AuthorizationHeaderCredentials;
    }

    public boolean isDeviceCipherTypeDefined(DeviceCipher deviceCipher) {
        List<DeviceCipherType> supportedCipherTypes;
        if (deviceCipher == null || (supportedCipherTypes = deviceCipher.getSupportedCipherTypes()) == null) {
            return false;
        }
        return !supportedCipherTypes.isEmpty();
    }

    public DeviceCipherType resolveCipherType(DeviceCipher deviceCipher) {
        if (deviceCipher == null) {
            return DeviceCipherType.BASE64;
        }
        List<DeviceCipherType> supportedCipherTypes = deviceCipher.getSupportedCipherTypes();
        if (supportedCipherTypes == null) {
            return DeviceCipherType.BASE64;
        }
        if (supportedCipherTypes.isEmpty()) {
            return DeviceCipherType.BASE64;
        }
        Collections.sort(supportedCipherTypes, Collections.reverseOrder());
        return supportedCipherTypes.get(0);
    }

    public String secureContent(String str, DeviceCipher deviceCipher) {
        return secureContent(str, resolveCipherType(deviceCipher));
    }

    public String secureContent(String str, DeviceCipherType deviceCipherType) {
        int i10 = AnonymousClass1.$SwitchMap$com$tplink$apps$network$kasa$base$common$DeviceCipherType[deviceCipherType.ordinal()];
        return i10 != 1 ? i10 != 2 ? a.e(str) : a.r(str) : a.e(str);
    }
}
