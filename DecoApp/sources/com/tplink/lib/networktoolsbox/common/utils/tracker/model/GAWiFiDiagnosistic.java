package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import com.tplink.tpm5.component.analysis.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\t\u0010+\u001a\u00020\u0011HÆ\u0003Jc\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001c¨\u00062"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAWiFiDiagnosistic;", "", "ssid", "", "score", "", "stars", "signal", "safety", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "speedTest", "Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GASpeedData;", "pingTest", "Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAPingData;", "interferenceTest", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "networkInfo", "Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GANetworkInfo;", "(Ljava/lang/String;IILjava/lang/String;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GASpeedData;Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAPingData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GANetworkInfo;)V", "getInterferenceTest", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "getNetworkInfo", "()Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GANetworkInfo;", "getPingTest", "()Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAPingData;", "getSafety", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "getScore", "()I", "getSignal", "()Ljava/lang/String;", "getSpeedTest", "()Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GASpeedData;", "getSsid", "getStars", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAWiFiDiagnosistic {
    @NotNull
    private final InterfereData interferenceTest;
    @NotNull
    private final GANetworkInfo networkInfo;
    @NotNull
    private final GAPingData pingTest;
    @NotNull
    private final AllSafeData safety;
    private final int score;
    @NotNull
    private final String signal;
    @NotNull
    private final GASpeedData speedTest;
    @NotNull
    private final String ssid;
    private final int stars;

    public GAWiFiDiagnosistic(@NotNull String str, int i10, int i11, @NotNull String str2, @NotNull AllSafeData allSafeData, @NotNull GASpeedData gASpeedData, @NotNull GAPingData gAPingData, @NotNull InterfereData interfereData, @NotNull GANetworkInfo gANetworkInfo) {
        f0.p(str, SmartBulb.KEY_SSID);
        f0.p(str2, a.c.I4);
        f0.p(allSafeData, "safety");
        f0.p(gASpeedData, "speedTest");
        f0.p(gAPingData, "pingTest");
        f0.p(interfereData, "interferenceTest");
        f0.p(gANetworkInfo, "networkInfo");
        this.ssid = str;
        this.score = i10;
        this.stars = i11;
        this.signal = str2;
        this.safety = allSafeData;
        this.speedTest = gASpeedData;
        this.pingTest = gAPingData;
        this.interferenceTest = interfereData;
        this.networkInfo = gANetworkInfo;
    }

    public static /* synthetic */ GAWiFiDiagnosistic copy$default(GAWiFiDiagnosistic gAWiFiDiagnosistic, String str, int i10, int i11, String str2, AllSafeData allSafeData, GASpeedData gASpeedData, GAPingData gAPingData, InterfereData interfereData, GANetworkInfo gANetworkInfo, int i12, Object obj) {
        GAWiFiDiagnosistic gAWiFiDiagnosistic2 = gAWiFiDiagnosistic;
        int i13 = i12;
        return gAWiFiDiagnosistic.copy((i13 & 1) != 0 ? gAWiFiDiagnosistic2.ssid : str, (i13 & 2) != 0 ? gAWiFiDiagnosistic2.score : i10, (i13 & 4) != 0 ? gAWiFiDiagnosistic2.stars : i11, (i13 & 8) != 0 ? gAWiFiDiagnosistic2.signal : str2, (i13 & 16) != 0 ? gAWiFiDiagnosistic2.safety : allSafeData, (i13 & 32) != 0 ? gAWiFiDiagnosistic2.speedTest : gASpeedData, (i13 & 64) != 0 ? gAWiFiDiagnosistic2.pingTest : gAPingData, (i13 & 128) != 0 ? gAWiFiDiagnosistic2.interferenceTest : interfereData, (i13 & 256) != 0 ? gAWiFiDiagnosistic2.networkInfo : gANetworkInfo);
    }

    @NotNull
    public final String component1() {
        return this.ssid;
    }

    public final int component2() {
        return this.score;
    }

    public final int component3() {
        return this.stars;
    }

    @NotNull
    public final String component4() {
        return this.signal;
    }

    @NotNull
    public final AllSafeData component5() {
        return this.safety;
    }

    @NotNull
    public final GASpeedData component6() {
        return this.speedTest;
    }

    @NotNull
    public final GAPingData component7() {
        return this.pingTest;
    }

    @NotNull
    public final InterfereData component8() {
        return this.interferenceTest;
    }

    @NotNull
    public final GANetworkInfo component9() {
        return this.networkInfo;
    }

    @NotNull
    public final GAWiFiDiagnosistic copy(@NotNull String str, int i10, int i11, @NotNull String str2, @NotNull AllSafeData allSafeData, @NotNull GASpeedData gASpeedData, @NotNull GAPingData gAPingData, @NotNull InterfereData interfereData, @NotNull GANetworkInfo gANetworkInfo) {
        f0.p(str, SmartBulb.KEY_SSID);
        f0.p(str2, a.c.I4);
        AllSafeData allSafeData2 = allSafeData;
        f0.p(allSafeData2, "safety");
        GASpeedData gASpeedData2 = gASpeedData;
        f0.p(gASpeedData2, "speedTest");
        GAPingData gAPingData2 = gAPingData;
        f0.p(gAPingData2, "pingTest");
        InterfereData interfereData2 = interfereData;
        f0.p(interfereData2, "interferenceTest");
        GANetworkInfo gANetworkInfo2 = gANetworkInfo;
        f0.p(gANetworkInfo2, "networkInfo");
        return new GAWiFiDiagnosistic(str, i10, i11, str2, allSafeData2, gASpeedData2, gAPingData2, interfereData2, gANetworkInfo2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAWiFiDiagnosistic)) {
            return false;
        }
        GAWiFiDiagnosistic gAWiFiDiagnosistic = (GAWiFiDiagnosistic) obj;
        return f0.g(this.ssid, gAWiFiDiagnosistic.ssid) && this.score == gAWiFiDiagnosistic.score && this.stars == gAWiFiDiagnosistic.stars && f0.g(this.signal, gAWiFiDiagnosistic.signal) && f0.g(this.safety, gAWiFiDiagnosistic.safety) && f0.g(this.speedTest, gAWiFiDiagnosistic.speedTest) && f0.g(this.pingTest, gAWiFiDiagnosistic.pingTest) && f0.g(this.interferenceTest, gAWiFiDiagnosistic.interferenceTest) && f0.g(this.networkInfo, gAWiFiDiagnosistic.networkInfo);
    }

    @NotNull
    public final InterfereData getInterferenceTest() {
        return this.interferenceTest;
    }

    @NotNull
    public final GANetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    @NotNull
    public final GAPingData getPingTest() {
        return this.pingTest;
    }

    @NotNull
    public final AllSafeData getSafety() {
        return this.safety;
    }

    public final int getScore() {
        return this.score;
    }

    @NotNull
    public final String getSignal() {
        return this.signal;
    }

    @NotNull
    public final GASpeedData getSpeedTest() {
        return this.speedTest;
    }

    @NotNull
    public final String getSsid() {
        return this.ssid;
    }

    public final int getStars() {
        return this.stars;
    }

    public int hashCode() {
        return (((((((((((((((this.ssid.hashCode() * 31) + Integer.hashCode(this.score)) * 31) + Integer.hashCode(this.stars)) * 31) + this.signal.hashCode()) * 31) + this.safety.hashCode()) * 31) + this.speedTest.hashCode()) * 31) + this.pingTest.hashCode()) * 31) + this.interferenceTest.hashCode()) * 31) + this.networkInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "GAWiFiDiagnosistic(ssid=" + this.ssid + ", score=" + this.score + ", stars=" + this.stars + ", signal=" + this.signal + ", safety=" + this.safety + ", speedTest=" + this.speedTest + ", pingTest=" + this.pingTest + ", interferenceTest=" + this.interferenceTest + ", networkInfo=" + this.networkInfo + ')';
    }
}
