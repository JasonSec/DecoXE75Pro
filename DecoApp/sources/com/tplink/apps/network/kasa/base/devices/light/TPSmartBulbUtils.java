package com.tplink.apps.network.kasa.base.devices.light;

import com.tplink.apps.network.kasa.base.client.Module;
import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.client.d;
import com.tplink.apps.network.kasa.base.devices.light.TPSmartBulbCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.util.g;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import java.util.logging.Logger;

class TPSmartBulbUtils {
    private static Logger logger = Logger.getLogger(TPSmartBulbUtils.class.getName());

    private TPSmartBulbUtils() {
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse) {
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

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, d dVar) {
        IOTResponse checkError = checkError(iOTRequest, tPDeviceResponse);
        return checkError == null ? checkError(iOTRequest, dVar) : checkError;
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, d dVar) {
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

    public static TPSmartBulbCommand getTPSmartBulbResponse(String str) {
        if (str != null) {
            return (TPSmartBulbCommand) g.x(str, TPSmartBulbCommand.class);
        }
        return null;
    }

    public static TPSmartBulbCommand newCloudCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Cloud.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newCommand(Class cls, Class cls2) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        return new TPSmartBulbCommand((Module) cls2.getConstructor(new Class[]{cls}).newInstance(new Object[]{(d) cls.getConstructor(new Class[0]).newInstance(new Object[0])}));
    }

    public static TPSmartBulbCommand newEmeterCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Emeter.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Schedule.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newSoftAPOnboardingCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.SoftAPOnboarding.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newSysInfoCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.SysInfo.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, System.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }

    public static TPSmartBulbCommand newTimeCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.TimeSetting.class);
        } catch (Exception e10) {
            logger.log(Level.SEVERE, e10.getMessage(), e10);
            return null;
        }
    }
}
