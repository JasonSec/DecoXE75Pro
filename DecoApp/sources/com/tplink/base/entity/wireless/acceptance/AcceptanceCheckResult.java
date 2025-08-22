package com.tplink.base.entity.wireless.acceptance;

import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.util.c0;
import java.util.ArrayList;
import java.util.List;

public class AcceptanceCheckResult {
    private String apMac;
    private String avgNeighborFrequencyInterferenceRssi;
    private String avgSameFrequencyInterferenceRssi;
    private String bssid;
    private int channel;
    private AcceptanceConfig config;
    private List<Long> connectApTimeArray;
    private List<Float> internetUploadSpeeds;
    private List<Float> internetdownloadSpeeds;
    private List<Float> lanDownloadSpeeds;
    private List<Float> lanUploadSpeeds;
    private int neighborFrequencyInterferenceNum;
    private String pingAddress;
    private List<PingResult> pingResArray;
    private List<Integer> rssiArray;
    private int sameFrequencyInterferenceNum;
    private String serverAddress;
    private String ssid;
    private Long ts;
    private String webAddress;
    private List<Long> webLoadingTimeArray;

    public AcceptanceCheckResult() {
        this.pingResArray = new ArrayList();
        this.rssiArray = new ArrayList();
        this.webLoadingTimeArray = new ArrayList();
        this.connectApTimeArray = new ArrayList();
        this.internetUploadSpeeds = new ArrayList();
        this.internetdownloadSpeeds = new ArrayList();
        this.lanUploadSpeeds = new ArrayList();
        this.lanDownloadSpeeds = new ArrayList();
    }

    public AcceptanceCheckResult(String str, String str2, int i10, Long l10, String str3, List<PingResult> list, List<Integer> list2, int i11, String str4, int i12, String str5, String str6, List<Long> list3, String str7, List<Long> list4, List<Float> list5, List<Float> list6, String str8, List<Float> list7, List<Float> list8, AcceptanceConfig acceptanceConfig) {
        this.pingResArray = new ArrayList();
        this.rssiArray = new ArrayList();
        this.webLoadingTimeArray = new ArrayList();
        this.connectApTimeArray = new ArrayList();
        this.internetUploadSpeeds = new ArrayList();
        this.internetdownloadSpeeds = new ArrayList();
        this.lanUploadSpeeds = new ArrayList();
        new ArrayList();
        this.ssid = str;
        this.bssid = str2;
        this.channel = i10;
        this.ts = l10;
        this.pingAddress = str3;
        this.pingResArray = list;
        this.rssiArray = list2;
        this.sameFrequencyInterferenceNum = i11;
        this.avgSameFrequencyInterferenceRssi = str4;
        this.neighborFrequencyInterferenceNum = i12;
        this.avgNeighborFrequencyInterferenceRssi = str5;
        this.webAddress = str6;
        this.webLoadingTimeArray = list3;
        this.apMac = str7;
        this.connectApTimeArray = list4;
        this.internetUploadSpeeds = list5;
        this.internetdownloadSpeeds = list6;
        this.serverAddress = str8;
        this.lanUploadSpeeds = list7;
        this.lanDownloadSpeeds = list8;
        this.config = acceptanceConfig;
    }

    public String getApMac() {
        return this.apMac;
    }

    public String getAvgNeighborFrequencyInterferenceRssi() {
        return this.avgNeighborFrequencyInterferenceRssi;
    }

    public String getAvgSameFrequencyInterferenceRssi() {
        return this.avgSameFrequencyInterferenceRssi;
    }

    public String getBssid() {
        return this.bssid;
    }

    public int getChannel() {
        return this.channel;
    }

    public AcceptanceConfig getConfig() {
        return this.config;
    }

    public List<Long> getConnectApTimeArray() {
        return this.connectApTimeArray;
    }

    public List<Float> getInternetUploadSpeeds() {
        return this.internetUploadSpeeds;
    }

    public List<Float> getInternetdownloadSpeeds() {
        return this.internetdownloadSpeeds;
    }

    public List<Float> getLanDownloadSpeeds() {
        return this.lanDownloadSpeeds;
    }

    public List<Float> getLanUploadSpeeds() {
        return this.lanUploadSpeeds;
    }

    public int getNeighborFrequencyInterferenceNum() {
        return this.neighborFrequencyInterferenceNum;
    }

    public String getPingAddress() {
        return this.pingAddress;
    }

    public List<PingResult> getPingResArray() {
        return this.pingResArray;
    }

    public List<Integer> getRssiArray() {
        return this.rssiArray;
    }

    public int getSameFrequencyInterferenceNum() {
        return this.sameFrequencyInterferenceNum;
    }

    public String getServerAddress() {
        return this.serverAddress;
    }

    public String getSsid() {
        return this.ssid;
    }

    public Long getTs() {
        return this.ts;
    }

    public String getWebAddress() {
        return this.webAddress;
    }

    public List<Long> getWebLoadingTimeArray() {
        return this.webLoadingTimeArray;
    }

    public boolean isApConnCheckPass() {
        Long n10;
        if (this.connectApTimeArray.isEmpty() || (n10 = c0.n(this.config.apConnectivityDelayLimit)) == null) {
            return false;
        }
        float f10 = 0.0f;
        for (Long next : this.connectApTimeArray) {
            if (next.longValue() > 0 && next.longValue() <= n10.longValue()) {
                f10 += 1.0f;
            }
        }
        return ((double) (f10 / ((float) this.connectApTimeArray.size()))) > 0.75d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0069 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006b A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isCheckPass() {
        /*
            r5 = this;
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r0 = r5.config
            boolean r0 = r0.pingStatue
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            if (r0 == 0) goto L_0x0014
            boolean r0 = r5.isPingCheckPass()
            if (r0 == 0) goto L_0x0011
            r0 = r1
            goto L_0x0015
        L_0x0011:
            r0 = r1
            r3 = r2
            goto L_0x0016
        L_0x0014:
            r0 = r2
        L_0x0015:
            r3 = r0
        L_0x0016:
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r4 = r5.config
            boolean r4 = r4.rssiStatue
            if (r4 == 0) goto L_0x0024
            float r0 = r0 + r1
            boolean r4 = r5.isRssiCheckPass()
            if (r4 == 0) goto L_0x0024
            float r3 = r3 + r1
        L_0x0024:
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r4 = r5.config
            boolean r4 = r4.sameInterferenceStatue
            if (r4 == 0) goto L_0x0032
            float r0 = r0 + r1
            boolean r4 = r5.isSameFrequencyInterferenceCheckPass()
            if (r4 == 0) goto L_0x0032
            float r3 = r3 + r1
        L_0x0032:
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r4 = r5.config
            boolean r4 = r4.neighborInterferenceStatue
            if (r4 == 0) goto L_0x0040
            float r0 = r0 + r1
            boolean r4 = r5.isNeighborFrequencyInterferenceCheckPass()
            if (r4 == 0) goto L_0x0040
            float r3 = r3 + r1
        L_0x0040:
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r4 = r5.config
            boolean r4 = r4.webConnectivityStatue
            if (r4 == 0) goto L_0x004e
            float r0 = r0 + r1
            boolean r4 = r5.isWebConnCheckPass()
            if (r4 == 0) goto L_0x004e
            float r3 = r3 + r1
        L_0x004e:
            com.tplink.base.entity.wireless.acceptance.AcceptanceConfig r4 = r5.config
            boolean r4 = r4.apConnectivityStatue
            if (r4 == 0) goto L_0x005c
            float r0 = r0 + r1
            boolean r4 = r5.isApConnCheckPass()
            if (r4 == 0) goto L_0x005c
            float r3 = r3 + r1
        L_0x005c:
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x006b
            float r3 = r3 / r0
            double r0 = (double) r3
            r2 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r0 = 0
            goto L_0x006c
        L_0x006b:
            r0 = 1
        L_0x006c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.entity.wireless.acceptance.AcceptanceCheckResult.isCheckPass():boolean");
    }

    public boolean isInternetSpeedCheckPass() {
        return true;
    }

    public boolean isLanSpeedCheckPass() {
        return true;
    }

    public boolean isNeighborFrequencyInterferenceCheckPass() {
        Integer m10 = c0.m(this.config.neighborInterferenceLimit);
        return m10 != null && this.neighborFrequencyInterferenceNum <= m10.intValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0038, code lost:
        r4 = r4 - 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isPingCheckPass() {
        /*
            r9 = this;
            java.util.List<com.tplink.base.entity.ping.PingResult> r0 = r9.pingResArray
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x000a
            return r1
        L_0x000a:
            java.util.List<com.tplink.base.entity.ping.PingResult> r0 = r9.pingResArray
            int r0 = r0.size()
            r2 = 4
            int r0 = r0 / r2
            r4 = r0
            r3 = r1
        L_0x0014:
            if (r3 >= r0) goto L_0x005d
            r5 = r1
            r6 = r5
        L_0x0018:
            if (r5 >= r2) goto L_0x005a
            int r7 = r3 * 4
            int r7 = r7 + r5
            java.util.List<com.tplink.base.entity.ping.PingResult> r8 = r9.pingResArray
            int r8 = r8.size()
            if (r7 <= r8) goto L_0x0026
            goto L_0x005a
        L_0x0026:
            java.util.List<com.tplink.base.entity.ping.PingResult> r8 = r9.pingResArray
            java.lang.Object r8 = r8.get(r7)
            com.tplink.base.entity.ping.PingResult r8 = (com.tplink.base.entity.ping.PingResult) r8
            java.lang.Boolean r8 = r8.getSuccess()
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x003b
        L_0x0038:
            int r4 = r4 + -1
            goto L_0x005a
        L_0x003b:
            java.util.List<com.tplink.base.entity.ping.PingResult> r8 = r9.pingResArray
            java.lang.Object r7 = r8.get(r7)
            com.tplink.base.entity.ping.PingResult r7 = (com.tplink.base.entity.ping.PingResult) r7
            java.lang.Float r7 = r7.getRtt()
            float r7 = r7.floatValue()
            r8 = 1117782016(0x42a00000, float:80.0)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L_0x0057
            int r6 = r6 + 1
            r7 = 3
            if (r6 < r7) goto L_0x0057
            goto L_0x0038
        L_0x0057:
            int r5 = r5 + 1
            goto L_0x0018
        L_0x005a:
            int r3 = r3 + 1
            goto L_0x0014
        L_0x005d:
            float r2 = (float) r4
            float r0 = (float) r0
            float r2 = r2 / r0
            double r2 = (double) r2
            r4 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0068
            r1 = 1
        L_0x0068:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.entity.wireless.acceptance.AcceptanceCheckResult.isPingCheckPass():boolean");
    }

    public boolean isRssiCheckPass() {
        if (this.rssiArray.isEmpty()) {
            return false;
        }
        float f10 = 0.0f;
        for (Integer intValue : this.rssiArray) {
            if (intValue.intValue() >= -80) {
                f10 += 1.0f;
            }
        }
        return ((double) (f10 / ((float) this.rssiArray.size()))) > 0.75d;
    }

    public boolean isSameFrequencyInterferenceCheckPass() {
        Integer m10 = c0.m(this.config.sameInterferenceLimit);
        return m10 != null && this.sameFrequencyInterferenceNum <= m10.intValue();
    }

    public boolean isWebConnCheckPass() {
        Long n10;
        if (this.webLoadingTimeArray.isEmpty() || (n10 = c0.n(this.config.webConnectivityDelayLimit)) == null) {
            return false;
        }
        float f10 = 0.0f;
        for (Long next : this.webLoadingTimeArray) {
            if (next.longValue() > 0 && next.longValue() <= n10.longValue()) {
                f10 += 1.0f;
            }
        }
        return ((double) (f10 / ((float) this.webLoadingTimeArray.size()))) > 0.75d;
    }

    public void setApMac(String str) {
        this.apMac = str;
    }

    public void setAvgNeighborFrequencyInterferenceRssi(String str) {
        this.avgNeighborFrequencyInterferenceRssi = str;
    }

    public void setAvgSameFrequencyInterferenceRssi(String str) {
        this.avgSameFrequencyInterferenceRssi = str;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setConfig(AcceptanceConfig acceptanceConfig) {
        this.config = acceptanceConfig;
    }

    public void setConnectApTimeArray(List<Long> list) {
        this.connectApTimeArray = list;
    }

    public void setInternetUploadSpeeds(List<Float> list) {
        this.internetUploadSpeeds = list;
    }

    public void setInternetdownloadSpeeds(List<Float> list) {
        this.internetdownloadSpeeds = list;
    }

    public void setLanDownloadSpeeds(List<Float> list) {
        this.lanDownloadSpeeds = list;
    }

    public void setLanUploadSpeeds(List<Float> list) {
        this.lanUploadSpeeds = list;
    }

    public void setNeighborFrequencyInterferenceNum(int i10) {
        this.neighborFrequencyInterferenceNum = i10;
    }

    public void setPingAddress(String str) {
        this.pingAddress = str;
    }

    public void setPingResArray(List<PingResult> list) {
        this.pingResArray = list;
    }

    public void setRssiArray(List<Integer> list) {
        this.rssiArray = list;
    }

    public void setSameFrequencyInterferenceNum(int i10) {
        this.sameFrequencyInterferenceNum = i10;
    }

    public void setServerAddress(String str) {
        this.serverAddress = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setTs(Long l10) {
        this.ts = l10;
    }

    public void setWebAddress(String str) {
        this.webAddress = str;
    }

    public void setWebLoadingTimeArray(List<Long> list) {
        this.webLoadingTimeArray = list;
    }
}
