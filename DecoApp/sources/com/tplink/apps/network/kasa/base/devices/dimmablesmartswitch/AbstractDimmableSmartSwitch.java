package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.ResetDimmerSettingsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ResetDimmerSettingsResponse;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.CalibrateBrightnessRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.CalibrateBrightnessResponse;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl.TestDimmerCalibrationResponse;
import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public abstract class AbstractDimmableSmartSwitch<T extends AbstractSmartDevice> extends AbstractSmartDevice implements DimmableSmartSwitch {
    public static final String CALIBRATE_BRIGHTNESS = "calibrateBrightness";
    public static final String DELETE_ALL_SCHEDULED_EVENTS = "deleteAllScheduledEvents";
    public static final String GET_DIMMER_PARAMETER = "getDimmerParameter";
    public static final String MODULE = "dimmable-switch";
    public static final String RESET_DIMMER_SETTINGS = "resetDimmerSettings";
    public static final String TEST_DIMMER_CALIBRATION = "testDimmerCalibration";
    protected T smartDevice;

    public AbstractDimmableSmartSwitch() {
        try {
            this.smartDevice = (AbstractSmartDevice) getGenericClass().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public IOTResponse<CalibrateBrightnessResponse> calibrateBrightness(IOTRequest<CalibrateBrightnessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDimmerParameterResponse> getDimmerParameter(IOTRequest<GetDimmerParameterRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public abstract Class<T> getGenericClass();

    public String getModule() {
        return MODULE;
    }

    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone((Exception) new InvalidRequestException("invalid request"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        char c10 = 65535;
        switch (method.hashCode()) {
            case -1980920496:
                if (method.equals("deleteAllScheduledEvents")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1019376008:
                if (method.equals(CALIBRATE_BRIGHTNESS)) {
                    c10 = 1;
                    break;
                }
                break;
            case -379851455:
                if (method.equals(GET_DIMMER_PARAMETER)) {
                    c10 = 2;
                    break;
                }
                break;
            case 747222982:
                if (method.equals(TEST_DIMMER_CALIBRATION)) {
                    c10 = 3;
                    break;
                }
                break;
            case 1429214660:
                if (method.equals(RESET_DIMMER_SETTINGS)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return deleteAllScheduledEvents(iOTRequest);
            case 1:
                return calibrateBrightness(iOTRequest);
            case 2:
                return getDimmerParameter(iOTRequest);
            case 3:
                return testDimmerCalibration(iOTRequest);
            case 4:
                return resetDimmerSettings(iOTRequest);
            default:
                return this.smartDevice.invoke(iOTRequest);
        }
    }

    public IOTResponse<ResetDimmerSettingsResponse> resetDimmerSettings(IOTRequest<ResetDimmerSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<TestDimmerCalibrationResponse> testDimmerCalibration(IOTRequest<TestDimmerCalibrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
