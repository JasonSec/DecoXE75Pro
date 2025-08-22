package com.tplink.base.entity.wireless.acceptance;

import com.tplink.base.constant.PingUrl;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.io.Serializable;
import zl.c;

public class AcceptanceConfig implements Serializable {
    public String apConnectivityCount = c.f98594b;
    public String apConnectivityDelayLimit = "5000";
    public boolean apConnectivityStatue = false;
    public String internetSpeedCount = TerminalMeta.ANDROID;
    public boolean internetSpeedStatue = true;
    public String lanSpeedCount = TerminalMeta.ANDROID;
    public String lanSpeedServerAddress = "";
    public boolean lanSpeedStatue = false;
    public String minNeighborInterferenceRssi = "-50";
    public String minSameInterferenceRssi = "-50";
    public String neighborInterferenceLimit = TerminalMeta.IPAD;
    public boolean neighborInterferenceStatue = false;
    public String pingAddress = PingUrl.PING_URL.PING_BING;
    public String pingCount = c.f98594b;
    public boolean pingStatue = true;
    public String rssiCount = c.f98594b;
    public boolean rssiStatue = true;
    public String sameInterferenceLimit = TerminalMeta.ANDROID;
    public boolean sameInterferenceStatue = false;
    public String webConnectivityAddress = PingUrl.PING_URL.PING_BING;
    public String webConnectivityCount = c.f98594b;
    public String webConnectivityDelayLimit = "6000";
    public boolean webConnectivityStatue = true;
}
