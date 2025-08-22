package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.network.kasa.util.g;
import java.util.List;

public class TPDimmableSmartSwitchCommand {
    public Context context = null;
    @SerializedName("smartlife.iot.dimmer")
    public Dimmer dimmer;
    @SerializedName("schedule")
    public Schedule schedule;
    public System system;

    public static class Context extends Module {
        public String source;

        public Context() {
            super();
        }
    }

    public static class Dimmer extends Module {
        public CalibrateBrightness calibrate_brightness;
        public GetDimmerParameters get_dimmer_parameters;
        public ResetDimmerSettings reset_dimmer_settings;
        public TestDimmerCalibration test_dimmer_calibration;

        public static class CalibrateBrightness extends Method {
            public Integer minThreshold;
        }

        public static class GetDimmerParameters extends Method {
            public Integer bulb_type;
            public Integer fadeOffTime;
            public Integer fadeOnTime;
            public Integer gentleOffTime;
            public Integer gentleOnTime;
            public Integer minThreshold;
            public Integer rampRate;
        }

        public static class ResetDimmerSettings extends Method {
        }

        public static class TestDimmerCalibration extends Method {
            public Integer delay;
            public Integer duration;
        }

        public Dimmer(CalibrateBrightness calibrateBrightness) {
            super();
            this.calibrate_brightness = calibrateBrightness;
        }

        public Dimmer(GetDimmerParameters getDimmerParameters) {
            super();
            this.get_dimmer_parameters = getDimmerParameters;
        }

        public Dimmer(ResetDimmerSettings resetDimmerSettings) {
            super();
            this.reset_dimmer_settings = resetDimmerSettings;
        }

        public Dimmer(TestDimmerCalibration testDimmerCalibration) {
            super();
            this.test_dimmer_calibration = testDimmerCalibration;
        }
    }

    public static class DimmerState {
        public Integer brightness;
        public Integer on_off;
        public Integer transition_period;
    }

    public static class LightState {
        public Integer brightness;
        public String mode;
    }

    public static abstract class Method {
        public Integer err_code;
        public String err_msg;
    }

    public static abstract class Module {
        public static final String CONTEXT = "context";
        public static final String DIMMER = "smartlife.iot.dimmer";
        public static final String SYSTEM = "system";

        private Module() {
        }
    }

    public static class PreferredState extends LightState {
        public Integer index;
    }

    public static class Schedule extends Module {
        public DeleteAllRules delete_all_rules;

        public static class DeleteAllRules extends Method {
        }

        public Schedule(DeleteAllRules deleteAllRules) {
            super();
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class System extends Module {
        public GetSysInfo get_sysinfo;
        public Reset reset;

        public static class GetSysInfo extends Method {
            public String active_mode;
            public String alias;
            public Integer brightness;
            public Integer dc_state;
            public String dev_name;
            public String deviceId;
            public String feature;
            public String fwId;
            public String hwId;
            public String hw_ver;
            public String icon_hash;
            public Double latitude;
            public Integer latitude_i;
            public Integer led_off;
            public Integer lnk_on;
            public Double longitude;
            public Integer longitude_i;
            public String mac;
            public String mic_type;
            public String model;
            public NextAction next_action;
            public String oemId;
            public Integer on_time;
            public List<PreferredState> preferred_state;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String type;
            public Integer updating;
        }

        public static class NextAction {
            public Integer action;
            public DimmerState dimmer;

            /* renamed from: id  reason: collision with root package name */
            public String f44175id;
            public Integer schd_time;
            public Integer type;
        }

        public static class Reset extends Method {
            public Integer delay;
            public Integer no_reboot;
        }

        public System(GetSysInfo getSysInfo) {
            super();
            this.get_sysinfo = getSysInfo;
        }

        public System(Reset reset2) {
            super();
            this.reset = reset2;
        }
    }

    public TPDimmableSmartSwitchCommand(Dimmer dimmer2) {
        this.dimmer = dimmer2;
    }

    public TPDimmableSmartSwitchCommand(Module module) {
        if (module instanceof Dimmer) {
            this.dimmer = (Dimmer) module;
        } else if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
        } else if (module instanceof System) {
            this.system = (System) module;
        }
    }

    public TPDimmableSmartSwitchCommand(Schedule schedule2) {
        this.schedule = schedule2;
    }

    public TPDimmableSmartSwitchCommand(System system2) {
        this.system = system2;
    }

    public void setContext(String str) {
        if (this.context == null) {
            this.context = new Context();
        }
        this.context.source = str;
    }

    public String toString() {
        return g.s0(this);
    }
}
