package com.tplink.apps.feature.smart.onboarding.bean;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import java.io.IOException;
import mb.d;

public class OnboardingTPIoTDeviceAdapter extends TypeAdapter<TPIoTDeviceContext> {
    /* renamed from: a */
    public TPIoTDeviceContext read(a aVar) throws IOException {
        aVar.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i10 = 0;
        boolean z10 = false;
        while (aVar.q()) {
            String D = aVar.D();
            D.hashCode();
            char c10 = 65535;
            switch (D.hashCode()) {
                case -1563706931:
                    if (D.equals("deviceIdMD5")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 25192217:
                    if (D.equals("deviceMac")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 781062135:
                    if (D.equals("devicePort")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1091528097:
                    if (D.equals("isFactoryDefault")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1109191165:
                    if (D.equals("deviceIP")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1109191185:
                    if (D.equals("deviceId")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1311691529:
                    if (D.equals("deviceEncryptType")) {
                        c10 = 6;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    str = aVar.N();
                    break;
                case 1:
                    str5 = aVar.N();
                    break;
                case 2:
                    i10 = aVar.B();
                    break;
                case 3:
                    z10 = aVar.z();
                    break;
                case 4:
                    str3 = aVar.N();
                    break;
                case 5:
                    str2 = aVar.N();
                    break;
                case 6:
                    str4 = aVar.N();
                    break;
            }
        }
        TPIoTDeviceContext tPIoTDeviceContext = new TPIoTDeviceContext(str, (d) null, str2, str3, i10, str4, str5, z10);
        aVar.l();
        return tPIoTDeviceContext;
    }

    /* renamed from: b */
    public void write(c cVar, TPIoTDeviceContext tPIoTDeviceContext) throws IOException {
        if (tPIoTDeviceContext != null) {
            cVar.g();
            cVar.y("deviceIdMD5").l0(tPIoTDeviceContext.getDeviceIdMD5());
            cVar.y("deviceMac").l0(tPIoTDeviceContext.getMac());
            cVar.y("deviceId").l0(tPIoTDeviceContext.getDeviceId());
            cVar.y("deviceIP").l0(tPIoTDeviceContext.getDeviceIP());
            cVar.y("devicePort").U((long) tPIoTDeviceContext.getDevicePort());
            cVar.y("deviceEncryptType").l0(tPIoTDeviceContext.getDeviceEncryptType());
            cVar.y("isFactoryDefault").x0(tPIoTDeviceContext.isFactoryDefault());
            cVar.l();
        }
    }
}
