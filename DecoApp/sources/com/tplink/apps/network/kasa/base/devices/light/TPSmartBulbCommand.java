package com.tplink.apps.network.kasa.base.devices.light;

import com.google.gson.annotations.SerializedName;
import com.google.gson.k;
import com.tplink.apps.network.kasa.base.client.Module;
import com.tplink.apps.network.kasa.base.client.TPDeviceCommand;
import com.tplink.apps.network.kasa.base.client.d;
import java.util.List;

public class TPSmartBulbCommand extends TPDeviceCommand {
    @SerializedName("smartlife.iot.common.cloud")
    public Cloud cloud;
    @SerializedName("smartlife.iot.common.emeter")
    public Emeter emeter;
    @SerializedName("smartlife.iot.common.schedule")
    public Schedule schedule;
    @SerializedName("smartlife.iot.common.softaponboarding")
    public SoftAPOnboarding softAPOnboarding;
    @SerializedName("system")
    public SysInfo sysInfo;
    @SerializedName("smartlife.iot.common.timesetting")
    public TimeSetting timeSetting;

    public static class Cloud extends Module {
        public AccountSync account_sync;
        public Bind bind;
        public GetInfo get_info;
        public SetServerURL set_n_sefserver_url;
        public SetServerURL set_n_server_url;
        public LegacySetServerURL set_sefserver_url;
        public LegacySetServerURL set_server_url;
        public Unbind unbind;

        public static class AccountSync extends d {
            public String pwd_md5;
            public String pwd_sha1;
            public String username_md5;
            public String username_sha1;
        }

        public static class Bind extends d {
            public String password;
            public String username;
        }

        public static class GetInfo extends d {
            public Integer binded;
            public Integer cld_connection;
            public String fwDIPage;
            public Integer fwNotifyType;
            public Integer illegalType;
            public String server;
            public Integer stopConnect;
            public String tcspInfo;
            public Integer tcspStatus;
            public String username;
        }

        public static class LegacySetServerURL extends SetServerURL {
        }

        public static class SetServerURL extends d {
            public String server;
        }

        public static class Unbind extends d {
        }

        public Cloud(AccountSync accountSync) {
            this.account_sync = accountSync;
        }

        public Cloud(Bind bind2) {
            this.bind = bind2;
        }

        public Cloud(GetInfo getInfo) {
            this.get_info = getInfo;
        }

        public Cloud(LegacySetServerURL legacySetServerURL) {
            this.set_server_url = legacySetServerURL;
        }

        public Cloud(SetServerURL setServerURL) {
            this.set_n_server_url = setServerURL;
        }

        public Cloud(Unbind unbind2) {
            this.unbind = unbind2;
        }
    }

    public static class Emeter extends Module {
        public EraseEmeterStat erase_emeter_stat;

        public static class EraseEmeterStat extends d {
        }

        public Emeter(EraseEmeterStat eraseEmeterStat) {
            this.erase_emeter_stat = eraseEmeterStat;
        }
    }

    public static class LightState {
        public Integer brightness;
        public Integer color_temp;
        public LightState dft_on_state;
        public LightingEffectData effect;
        public Integer hue;
        public String mode;
        public Integer on_off;
        public Integer saturation;
        public Integer transition_period;
    }

    public static class LightingEffectData extends d {
        public Integer bAdjusted;
        public Integer[][] backgrounds;
        public Integer brightness;
        public Integer[] brightness_range;
        public Integer custom;
        public Integer direction;
        public Integer duration;
        public Integer enable;
        public Integer expansion_strategy;
        public Integer fadeoff;
        public Integer[] hue_range;

        /* renamed from: id  reason: collision with root package name */
        public String f44176id;
        public Integer[][] init_states;
        public String name;
        public Integer random_seed;
        public Integer repeat_times;
        public Integer[] saturation_range;
        public Integer segment_length;
        public Integer[] segments;
        public Integer[][] sequence;
        public Integer spread;
        public Integer transition;
        public Integer[] transition_range;
        public String type;
    }

    public static class LightingEffectState extends d {
        public Integer brightness;
        public Integer custom;
        public Integer enable;

        /* renamed from: id  reason: collision with root package name */
        public String f44177id;
        public String name;
    }

    public static class PreferredState extends LightState {
        public Integer index;
    }

    public static class Schedule extends Module {
        public DeleteAllRules delete_all_rules;
        public EraseRuntimeStat erase_runtime_stat;

        public static class DeleteAllRules extends d {
        }

        public static class EraseRuntimeStat extends d {
        }

        public Schedule(DeleteAllRules deleteAllRules) {
            this.delete_all_rules = deleteAllRules;
        }

        public Schedule(EraseRuntimeStat eraseRuntimeStat) {
            this.erase_runtime_stat = eraseRuntimeStat;
        }
    }

    public static class SoftAPOnboarding extends Module {
        public GetScanInfo get_scaninfo;
        public SetStaInfo set_stainfo;

        public static class GetScanInfo extends d {
            public List<k> ap_list;
            public Integer refresh;
            public String wpa3_supported;
        }

        public static class SetStaInfo extends d {
            public Integer cipher_type;
            public Integer key_index;
            public Integer key_type;
            public String password;
            public String ssid;
            public Integer wep_mode;
        }

        public SoftAPOnboarding(GetScanInfo getScanInfo) {
            this.get_scaninfo = getScanInfo;
        }

        public SoftAPOnboarding(SetStaInfo setStaInfo) {
            this.set_stainfo = setStaInfo;
        }
    }

    public static class SysInfo extends Module {
        public GetSysInfo get_sysinfo;

        public static class GetSysInfo extends d {
            public Integer LEF;
            public String active_mode;
            public String alias;
            public String description;
            public String dev_state;
            public String deviceId;
            public Integer fade_on_off;
            public String hwId;
            public String hw_ver;
            public Integer is_color;
            public Integer is_dimmable;
            public Integer is_variable_color_temp;
            public LightState light_state;
            public LightingEffectState lighting_effect_state;
            public Integer lnk_on;
            public String mic_mac;
            public String mic_type;
            public String model;
            public String oemId;
            public List<PreferredState> preferred_state;
            public Integer re_power;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String tid;
        }

        public SysInfo(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }
    }

    public static class TimeSetting extends Module {
        public GetTime get_time;
        public GetTimeZone get_timezone;
        public SetTimeZone set_timezone;

        public static class GetTime extends d {
            public Integer hour;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public static class GetTimeZone extends d {
            public String dst_offset;
            public Integer index;
            public String tz_str;
            public String zone_str;
        }

        public static class SetTimeZone extends d {
            public Integer hour;
            public Integer index;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public TimeSetting(GetTime getTime) {
            this.get_time = getTime;
        }

        public TimeSetting(GetTimeZone getTimeZone) {
            this.get_timezone = getTimeZone;
        }

        public TimeSetting(SetTimeZone setTimeZone) {
            this.set_timezone = setTimeZone;
        }
    }

    public TPSmartBulbCommand(Module module) {
        super(module);
        if (module instanceof Cloud) {
            this.cloud = (Cloud) module;
        } else if (module instanceof SoftAPOnboarding) {
            this.softAPOnboarding = (SoftAPOnboarding) module;
        } else if (module instanceof Emeter) {
            this.emeter = (Emeter) module;
        } else if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
        } else if (module instanceof TimeSetting) {
            this.timeSetting = (TimeSetting) module;
        } else if (module instanceof SysInfo) {
            this.sysInfo = (SysInfo) module;
        }
    }

    public TPSmartBulbCommand(Cloud cloud2) {
        this.cloud = cloud2;
    }

    public TPSmartBulbCommand(Emeter emeter2) {
        this.emeter = emeter2;
    }

    public TPSmartBulbCommand(Schedule schedule2) {
        this.schedule = schedule2;
    }

    public TPSmartBulbCommand(SoftAPOnboarding softAPOnboarding2) {
        this.softAPOnboarding = softAPOnboarding2;
    }

    public TPSmartBulbCommand(TimeSetting timeSetting2) {
        this.timeSetting = timeSetting2;
    }
}
