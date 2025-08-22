package com.tplink.apps.network.kasa.base.devices.light;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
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
import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public abstract class AbstractLight extends AbstractSmartDevice implements Light {
    public static final String CONNECT = "connect";
    public static final String DELETE_ALL_AWAY_MODE_SCHEDULED_EVENTS = "deleteAllAwayModeScheduledEvents";
    public static final String DELETE_ALL_SCHEDULED_EVENTS = "deleteAllScheduledEvents";
    public static final String DELETE_ALL_TIMERS = "deleteAllTimers";
    public static final String DISCONNECT = "disconnect";
    public static final String ERASE_POWER_CONSUMPTION_STATS = "erasePowerConsumptionStats";
    public static final String ERASE_RUNTIME_STATS = "eraseRuntimeStats";
    public static final String MODULE = "light";
    public static final String SET_BRIGHTNESS = "setBrightness";
    public static final String SET_COLOR = "setColor";
    public static final String SET_RELAY_STATE = "setRelayState";
    public static final String TRANSITION_LIGHT_STATE = "transitionLightState";

    public IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public String getModule() {
        return "light";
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
            case 362203778:
                if (method.equals(SET_RELAY_STATE)) {
                    c10 = 1;
                    break;
                }
                break;
            case 369071460:
                if (method.equals("deleteAllTimers")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1592871277:
                if (method.equals("eraseRuntimeStats")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1679429091:
                if (method.equals("erasePowerConsumptionStats")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1891981663:
                if (method.equals("deleteAllAwayModeScheduledEvents")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return deleteAllScheduledEvents(iOTRequest);
            case 1:
                return setRelayState(iOTRequest);
            case 2:
                return deleteAllTimers(iOTRequest);
            case 3:
                return eraseRuntimeStats(iOTRequest);
            case 4:
                return erasePowerConsumptionStats(iOTRequest);
            case 5:
                return deleteAllAwayModeScheduledEvents(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
