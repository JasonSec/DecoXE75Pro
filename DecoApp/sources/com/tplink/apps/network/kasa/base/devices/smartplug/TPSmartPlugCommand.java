package com.tplink.apps.network.kasa.base.devices.smartplug;

import com.google.gson.k;
import java.util.List;

public class TPSmartPlugCommand {
    public AntiTheft anti_theft;
    public CnCloud cnCloud;
    public Context context;
    public CountDown count_down;
    public EMeter emeter;
    public NetIf netif;
    public Schedule schedule;
    public System system;
    public Time time;

    public static class AntiTheft extends Module {
        public DeleteAllRules delete_all_rules;

        public static class DeleteAllRules extends Method {
        }

        public AntiTheft(DeleteAllRules deleteAllRules) {
            super();
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class Child {
        public String alias;

        /* renamed from: id  reason: collision with root package name */
        public String f44178id;
        public Schedule.GetNextAction next_action;
        public Integer on_time;
        public Integer state;
    }

    public static class CnCloud extends Module {
        public AccountSync account_sync;
        public Bind bind;
        public GetInfo get_info;
        public SetSefServerUrl set_n_sefserver_url;
        public SetServerUrl set_n_server_url;
        public LegacySetSefServerUrl set_sefserver_url;
        public LegacySetServerUrl set_server_url;
        public Unbind unbind;

        public static class AccountSync extends Method {
            public String pwd_md5;
            public String pwd_sha1;
            public String username_md5;
            public String username_sha1;
        }

        public static class Bind extends Method {
            public String password;
            public String username;
        }

        public static class GetInfo extends Method {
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

        public static class LegacySetSefServerUrl extends SetSefServerUrl {
        }

        public static class LegacySetServerUrl extends SetServerUrl {
        }

        public static class SetSefServerUrl extends Method {
            public String server;
        }

        public static class SetServerUrl extends Method {
            public String server;
        }

        public static class Unbind extends Method {
        }

        public CnCloud(AccountSync accountSync) {
            super();
            this.account_sync = accountSync;
        }

        public CnCloud(Bind bind2) {
            super();
            this.bind = bind2;
        }

        public CnCloud(GetInfo getInfo) {
            super();
            this.get_info = getInfo;
        }

        public CnCloud(LegacySetSefServerUrl legacySetSefServerUrl) {
            super();
            this.set_sefserver_url = legacySetSefServerUrl;
        }

        public CnCloud(LegacySetServerUrl legacySetServerUrl) {
            super();
            this.set_server_url = legacySetServerUrl;
        }

        public CnCloud(SetSefServerUrl setSefServerUrl) {
            super();
            this.set_n_sefserver_url = setSefServerUrl;
        }

        public CnCloud(SetServerUrl setServerUrl) {
            super();
            this.set_n_server_url = setServerUrl;
        }

        public CnCloud(Unbind unbind2) {
            super();
            this.unbind = unbind2;
        }
    }

    public static class Context extends Module {
        public List<String> child_ids;
        public String source;
        public String tid;

        public Context() {
            super();
        }
    }

    public static class CountDown extends Module {
        public DeleteAllRules delete_all_rules;

        public static class DeleteAllRules extends Method {
        }

        public CountDown(DeleteAllRules deleteAllRules) {
            super();
            this.delete_all_rules = deleteAllRules;
        }
    }

    public static class EMeter extends Module {
        public EraseEMeterStat erase_emeter_stat;
        public GetDayStat get_daystat;
        public GetMonthStat get_monthstat;
        public GetRealTime get_realtime;
        public GetSaveInfo get_saveinfo;
        public SetSaveInfo set_saveinfo;

        public static class EraseEMeterStat extends Method {
        }

        public static class GetDayStat extends Method {
            public List<k> day_list;
            public Integer month;
            public Integer year;
        }

        public static class GetMonthStat extends Method {
            public List<k> month_list;
            public Integer year;
        }

        public static class GetRealTime extends Method {
            public Double current;
            public Integer current_ma;
            public Double power;
            public Integer power_mw;
            public Double total;
            public Integer total_wh;
            public Double voltage;
            public Integer voltage_mv;
        }

        public static class GetSaveInfo extends Method {
            public Integer enable;
            public Integer power;
            public Integer time;
        }

        public static class SetSaveInfo extends Method {
            public Integer enable;
            public Integer power;
            public Integer time;
        }

        public EMeter(EraseEMeterStat eraseEMeterStat) {
            super();
            this.erase_emeter_stat = eraseEMeterStat;
        }

        public EMeter(GetDayStat getDayStat) {
            super();
            this.get_daystat = getDayStat;
        }

        public EMeter(GetMonthStat getMonthStat) {
            super();
            this.get_monthstat = getMonthStat;
        }

        public EMeter(GetRealTime getRealTime) {
            super();
            this.get_realtime = getRealTime;
        }

        public EMeter(GetSaveInfo getSaveInfo) {
            super();
            this.get_saveinfo = getSaveInfo;
        }

        public EMeter(SetSaveInfo setSaveInfo) {
            super();
            this.set_saveinfo = setSaveInfo;
        }
    }

    public static abstract class Method {
        public Integer err_code;
        public String err_msg;
    }

    public static abstract class Module {
        public static final String ANTI_THEFT = "anti_theft";
        public static final String CNCLOUD = "cnCloud";
        public static final String CONTEXT = "context";
        public static final String COUNT_DOWN = "count_down";
        public static final String EMETER = "emeter";
        public static final String NETIF = "netif";
        public static final String SCHEDULE = "schedule";
        public static final String SYSTEM = "system";
        public static final String TIME = "time";

        private Module() {
        }
    }

    public static class NetIf extends Module {
        public GetScanInfo get_scaninfo;
        public SetStaInfo set_stainfo;

        public static class GetScanInfo extends Method {
            public List<k> ap_list;
            public Integer refresh;
            public String wpa3_supported;
        }

        public static class SetStaInfo extends Method {
            public Integer key_type;
            public String password;
            public String ssid;
        }

        public NetIf(GetScanInfo getScanInfo) {
            super();
            this.get_scaninfo = getScanInfo;
        }

        public NetIf(SetStaInfo setStaInfo) {
            super();
            this.set_stainfo = setStaInfo;
        }
    }

    public static class Schedule extends Module {
        public DeleteAllRules delete_all_rules;
        public EraseRuntimeStat erase_runtime_stat;

        public static class DeleteAllRules extends Method {
        }

        public static class EraseRuntimeStat extends Method {
        }

        public static class GetNextAction extends Method {
            public Integer action;

            /* renamed from: id  reason: collision with root package name */
            public String f44179id;
            public Integer schd_time;
            public Integer type;
        }

        public Schedule(DeleteAllRules deleteAllRules) {
            super();
            this.delete_all_rules = deleteAllRules;
        }

        public Schedule(EraseRuntimeStat eraseRuntimeStat) {
            super();
            this.erase_runtime_stat = eraseRuntimeStat;
        }
    }

    public static class System extends Module {
        public GetSysInfo get_sysinfo;
        public Reset reset;
        public SetDeviceAlias set_dev_alias;

        public static class GetSysInfo extends Method {
            public String active_mode;
            public String alias;
            public Integer child_num;
            public List<Child> children;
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
            public Integer ntc_state;
            public String oemId;
            public Integer on_time;
            public Integer relay_state;
            public Integer rssi;
            public String sw_ver;
            public String tid;
            public String type;
            public Integer updating;
        }

        public static class Reset extends Method {
            public Integer delay;
            public Integer no_reboot;
        }

        public static class SetDeviceAlias extends Method {
            public String alias;
        }

        public System(GetSysInfo getSysInfo) {
            super();
            this.get_sysinfo = getSysInfo;
        }

        public System(Reset reset2) {
            super();
            this.reset = reset2;
        }

        public System(SetDeviceAlias setDeviceAlias) {
            super();
            this.set_dev_alias = setDeviceAlias;
        }
    }

    public static class Time extends Module {
        public GetTime get_time;
        public GetTimeZone get_timezone;
        public SetTimeZone set_timezone;

        public static class GetTime extends Method {
            public Integer hour;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public static class GetTimeZone extends Method {
            public String dst_offset;
            public Integer index;
            public String tz_str;
            public String zone_str;
        }

        public static class SetTimeZone extends Method {
            public Integer hour;
            public Integer index;
            public Integer mday;
            public Integer min;
            public Integer month;
            public Integer sec;
            public Integer year;
        }

        public Time(GetTime getTime) {
            super();
            this.get_time = getTime;
        }

        public Time(GetTimeZone getTimeZone) {
            super();
            this.get_timezone = getTimeZone;
        }

        public Time(SetTimeZone setTimeZone) {
            super();
            this.set_timezone = setTimeZone;
        }
    }

    public TPSmartPlugCommand(AntiTheft antiTheft) {
        this.anti_theft = antiTheft;
    }

    public TPSmartPlugCommand(CnCloud cnCloud2) {
        this.cnCloud = cnCloud2;
    }

    public TPSmartPlugCommand(CountDown countDown) {
        this.count_down = countDown;
    }

    public TPSmartPlugCommand(EMeter eMeter) {
        this.emeter = eMeter;
    }

    public TPSmartPlugCommand(Module module) {
        if (module instanceof System) {
            this.system = (System) module;
        } else if (module instanceof Time) {
            this.time = (Time) module;
        } else if (module instanceof EMeter) {
            this.emeter = (EMeter) module;
        } else if (module instanceof CnCloud) {
            this.cnCloud = (CnCloud) module;
        } else if (module instanceof NetIf) {
            this.netif = (NetIf) module;
        } else if (module instanceof Schedule) {
            this.schedule = (Schedule) module;
        } else if (module instanceof AntiTheft) {
            this.anti_theft = (AntiTheft) module;
        } else if (module instanceof CountDown) {
            this.count_down = (CountDown) module;
        }
    }

    public TPSmartPlugCommand(NetIf netIf) {
        this.netif = netIf;
    }

    public TPSmartPlugCommand(Schedule schedule2) {
        this.schedule = schedule2;
    }

    public TPSmartPlugCommand(System system2) {
        this.system = system2;
    }

    public TPSmartPlugCommand(Time time2) {
        this.time = time2;
    }

    public void setContext(String str) {
        if (this.context == null) {
            this.context = new Context();
        }
        this.context.source = str;
    }

    public void setContext(String str, String str2) {
        Context context2 = new Context();
        context2.source = str;
        context2.tid = str2;
        this.context = context2;
    }

    public void setContext(String str, List<String> list) {
        Context context2 = new Context();
        context2.source = str;
        context2.child_ids = list;
        this.context = context2;
    }
}
