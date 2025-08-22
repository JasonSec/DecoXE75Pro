package com.tplink.apps.network.kasa.base.devices.light;

import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllAwayModeScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllScheduledEventsResponse;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllTimersRequest;
import com.tplink.apps.network.kasa.base.devices.common.DeleteAllTimersResponse;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.ErasePowerConsumptionStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsRequest;
import com.tplink.apps.network.kasa.base.devices.common.EraseRuntimeStatsResponse;
import com.tplink.apps.network.kasa.base.devices.common.SetRelayStateRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetRelayStateResponse;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public interface Light extends SmartDevice {
    IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest);

    IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest);

    IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest);

    IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest);

    IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest);

    IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest);
}
