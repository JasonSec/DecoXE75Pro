package com.tplink.apps.network.kasa.base.client;

import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;

public class f {
    private f() {
    }

    public static IOTResponse a(IOTRequest iOTRequest, d dVar) {
        if (dVar == null) {
            IOTResponse clone = iOTRequest.clone(IOTResponseStatus.FAILED, null);
            clone.setMsg("failed to resolve command");
            return clone;
        } else if (dVar.err_code.intValue() != 0) {
            return iOTRequest.clone(dVar.err_code.intValue(), dVar.err_msg);
        } else {
            return null;
        }
    }

    public static IOTResponse b(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse) {
        Exception exception;
        IOTResponse cloudResponse = tPDeviceResponse.getCloudResponse();
        if (tPDeviceResponse.getException() != null) {
            exception = tPDeviceResponse.getException();
        } else if (cloudResponse != null && cloudResponse.getException() != null) {
            exception = cloudResponse.getException();
        } else if (cloudResponse == null || cloudResponse.getStatus() == IOTResponseStatus.SUCCESS) {
            return null;
        } else {
            return iOTRequest.clone(cloudResponse.getErrorCode().intValue(), cloudResponse.getMsg());
        }
        return iOTRequest.clone(exception);
    }

    public static IOTResponse c(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, d dVar) {
        IOTResponse b10 = b(iOTRequest, tPDeviceResponse);
        return b10 == null ? a(iOTRequest, dVar) : b10;
    }

    public static IOTResponse d(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPDimmableSmartSwitchCommand.Method method) {
        IOTResponse b10 = b(iOTRequest, tPDeviceResponse);
        return b10 == null ? f(iOTRequest, method) : b10;
    }

    public static IOTResponse e(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPSmartPlugCommand.Method method) {
        IOTResponse b10 = b(iOTRequest, tPDeviceResponse);
        return b10 == null ? g(iOTRequest, method) : b10;
    }

    public static IOTResponse f(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand.Method method) {
        if (method == null) {
            IOTResponse clone = iOTRequest.clone(IOTResponseStatus.FAILED, null);
            clone.setMsg("failed to resolve command");
            return clone;
        } else if (method.err_code.intValue() != 0) {
            return iOTRequest.clone(method.err_code.intValue(), method.err_msg);
        } else {
            return null;
        }
    }

    public static IOTResponse g(IOTRequest iOTRequest, TPSmartPlugCommand.Method method) {
        if (method == null) {
            IOTResponse clone = iOTRequest.clone(IOTResponseStatus.FAILED, null);
            clone.setMsg("failed to resolve command");
            return clone;
        } else if (method.err_code.intValue() != 0) {
            return iOTRequest.clone(method.err_code.intValue(), method.err_msg);
        } else {
            return null;
        }
    }

    public static byte[] h(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            byte b10 = -85;
            int i10 = 0;
            while (i10 < bArr.length) {
                byte b11 = bArr[i10];
                bArr[i10] = (byte) (b10 ^ b11);
                i10++;
                b10 = b11;
            }
        }
        return bArr;
    }

    public static byte[] i(byte[] bArr) {
        byte b10 = -85;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 ^ bArr[i10]);
            bArr[i10] = b10;
        }
        return bArr;
    }
}
