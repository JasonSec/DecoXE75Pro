package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.service.b;
import com.tplink.apps.network.kasa.base.service.d;
import com.tplink.apps.network.kasa.base.threadpools.a;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.util.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class DeviceCommandQueue implements b {
    private static volatile DeviceCommandQueue INSTANCE;
    private static final Object LOCK = new Object();
    private Map<String, ExecutorService> executors = new ConcurrentHashMap();

    private DeviceCommandQueue() {
        d.i(this);
    }

    private ExecutorService getExecutor(String str) {
        ExecutorService executorService = this.executors.get(str);
        if (executorService != null) {
            return executorService;
        }
        ExecutorService i10 = a.i(str);
        this.executors.put(str, i10);
        return i10;
    }

    public static DeviceCommandQueue getInstance() {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new DeviceCommandQueue();
            }
        }
        return INSTANCE;
    }

    private void notifyError(IOTRequest iOTRequest, Exception exc) {
        if (iOTRequest.getResponseHandler() != null) {
            iOTRequest.getResponseHandler().handle(iOTRequest.clone(exc));
        }
    }

    public DeviceCommand getDeviceCommand(SmartDevice smartDevice, IOTRequest iOTRequest) {
        InvalidRequestException invalidRequestException;
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        if (iotContext == null) {
            invalidRequestException = new InvalidRequestException("iotContext is required");
        } else {
            DeviceContext deviceContext = iotContext.getDeviceContext();
            if (deviceContext == null) {
                invalidRequestException = new InvalidRequestException("deviceContext is required");
            } else if (!g.Z(deviceContext.getDeviceId())) {
                return new DeviceCommand(smartDevice, iOTRequest);
            } else {
                invalidRequestException = new InvalidRequestException("deviceId is required");
            }
        }
        notifyError(iOTRequest, invalidRequestException);
        return null;
    }

    public void insert(SmartDevice smartDevice, IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        if (iotContext == null) {
            notifyError(iOTRequest, new InvalidRequestException("iotContext is required"));
            return;
        }
        DeviceContext deviceContext = iotContext.getDeviceContext();
        if (deviceContext == null) {
            notifyError(iOTRequest, new InvalidRequestException("deviceContext is required"));
            return;
        }
        String deviceId = deviceContext.getDeviceId();
        if (g.Z(deviceId)) {
            notifyError(iOTRequest, new InvalidRequestException("deviceId is required"));
            return;
        }
        getExecutor("iot.device-command-queue." + deviceId).submit(new DeviceCommand(smartDevice, iOTRequest));
    }

    public void shutdown() {
        for (ExecutorService shutdown : this.executors.values()) {
            shutdown.shutdown();
        }
        this.executors.clear();
    }
}
