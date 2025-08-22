package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch;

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
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public interface DimmableSmartSwitch {
    IOTResponse<CalibrateBrightnessResponse> calibrateBrightness(IOTRequest<CalibrateBrightnessRequest> iOTRequest);

    IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest);

    IOTResponse<GetDimmerParameterResponse> getDimmerParameter(IOTRequest<GetDimmerParameterRequest> iOTRequest);

    IOTResponse<ResetDimmerSettingsResponse> resetDimmerSettings(IOTRequest<ResetDimmerSettingsRequest> iOTRequest);

    IOTResponse<TestDimmerCalibrationResponse> testDimmerCalibration(IOTRequest<TestDimmerCalibrationRequest> iOTRequest);
}
