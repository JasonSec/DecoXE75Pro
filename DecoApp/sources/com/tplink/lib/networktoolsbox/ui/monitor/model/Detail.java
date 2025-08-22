package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\n\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bF\u0010GJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0003Je\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\t\u0010\u001e\u001a\u00020\u0012HÖ\u0001J\t\u0010 \u001a\u00020\u001fHÖ\u0001J\u0013\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010%\u001a\u00020\u001fHÖ\u0001J\u0019\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001fHÖ\u0001R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0017\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0019\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u001a\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001a\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u001b\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;", "Landroid/os/Parcelable;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "component1", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "component2", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;", "component3", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;", "component4", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "component5", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;", "component6", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ApData;", "component7", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;", "component8", "", "component9", "safetyData", "signalData", "speedData", "pingData", "interfereData", "webpageData", "apData", "networkInfo", "operator", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "getSafetyData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "getSignalData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;", "getSpeedData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;", "getPingData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "getInterfereData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;", "getWebpageData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ApData;", "getApData", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ApData;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;", "getNetworkInfo", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;", "Ljava/lang/String;", "getOperator", "()Ljava/lang/String;", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSafeData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SignalData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ApData;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class Detail implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<Detail> CREATOR = new Creator();
    @NotNull
    private final ApData apData;
    @NotNull
    private final InterfereData interfereData;
    @NotNull
    private final NetworkInfo networkInfo;
    @Nullable
    private final String operator;
    @NotNull
    private final PingData pingData;
    @NotNull
    private final AllSafeData safetyData;
    @NotNull
    private final SignalData signalData;
    @NotNull
    private final AllSpeedData speedData;
    @NotNull
    private final WebpageData webpageData;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Detail> {
        @NotNull
        public final Detail createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new Detail(AllSafeData.CREATOR.createFromParcel(parcel), SignalData.CREATOR.createFromParcel(parcel), AllSpeedData.CREATOR.createFromParcel(parcel), PingData.CREATOR.createFromParcel(parcel), InterfereData.CREATOR.createFromParcel(parcel), WebpageData.CREATOR.createFromParcel(parcel), ApData.CREATOR.createFromParcel(parcel), NetworkInfo.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @NotNull
        public final Detail[] newArray(int i10) {
            return new Detail[i10];
        }
    }

    public Detail() {
        this((AllSafeData) null, (SignalData) null, (AllSpeedData) null, (PingData) null, (InterfereData) null, (WebpageData) null, (ApData) null, (NetworkInfo) null, (String) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    public Detail(@NotNull AllSafeData allSafeData, @NotNull SignalData signalData2, @NotNull AllSpeedData allSpeedData, @NotNull PingData pingData2, @NotNull InterfereData interfereData2, @NotNull WebpageData webpageData2, @NotNull ApData apData2, @NotNull NetworkInfo networkInfo2, @Nullable String str) {
        f0.p(allSafeData, "safetyData");
        f0.p(signalData2, "signalData");
        f0.p(allSpeedData, "speedData");
        f0.p(pingData2, "pingData");
        f0.p(interfereData2, "interfereData");
        f0.p(webpageData2, "webpageData");
        f0.p(apData2, "apData");
        f0.p(networkInfo2, "networkInfo");
        this.safetyData = allSafeData;
        this.signalData = signalData2;
        this.speedData = allSpeedData;
        this.pingData = pingData2;
        this.interfereData = interfereData2;
        this.webpageData = webpageData2;
        this.apData = apData2;
        this.networkInfo = networkInfo2;
        this.operator = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Detail(com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData r21, com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData r22, com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData r23, com.tplink.lib.networktoolsbox.ui.monitor.model.PingData r24, com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r25, com.tplink.lib.networktoolsbox.ui.monitor.model.WebpageData r26, com.tplink.lib.networktoolsbox.ui.monitor.model.ApData r27, com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo r28, java.lang.String r29, int r30, kotlin.jvm.internal.u r31) {
        /*
            r20 = this;
            r0 = r30
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0015
            com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData r1 = new com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 31
            r9 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0017
        L_0x0015:
            r1 = r21
        L_0x0017:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0024
            com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData r2 = new com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData
            r4 = 0
            r5 = 3
            r2.<init>(r3, r4, r5, r3)
            goto L_0x0026
        L_0x0024:
            r2 = r22
        L_0x0026:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0038
            com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData r4 = new com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 15
            r11 = 0
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11)
            goto L_0x003a
        L_0x0038:
            r4 = r23
        L_0x003a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x004c
            com.tplink.lib.networktoolsbox.ui.monitor.model.PingData r5 = new com.tplink.lib.networktoolsbox.ui.monitor.model.PingData
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 15
            r12 = 0
            r6 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12)
            goto L_0x004e
        L_0x004c:
            r5 = r24
        L_0x004e:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0067
            com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData r6 = new com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 511(0x1ff, float:7.16E-43)
            r18 = 0
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L_0x0069
        L_0x0067:
            r6 = r25
        L_0x0069:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x007b
            com.tplink.lib.networktoolsbox.ui.monitor.model.WebpageData r7 = new com.tplink.lib.networktoolsbox.ui.monitor.model.WebpageData
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 15
            r14 = 0
            r8 = r7
            r8.<init>(r9, r10, r11, r12, r13, r14)
            goto L_0x007d
        L_0x007b:
            r7 = r26
        L_0x007d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0098
            com.tplink.lib.networktoolsbox.ui.monitor.model.ApData r8 = new com.tplink.lib.networktoolsbox.ui.monitor.model.ApData
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 7
            r13 = 0
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r13
            r21.<init>(r22, r23, r24, r25, r26)
            goto L_0x009a
        L_0x0098:
            r8 = r27
        L_0x009a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x00b2
            com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo r9 = new com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 127(0x7f, float:1.78E-43)
            r19 = 0
            r10 = r9
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L_0x00b4
        L_0x00b2:
            r9 = r28
        L_0x00b4:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x00b9
            goto L_0x00bb
        L_0x00b9:
            r3 = r29
        L_0x00bb:
            r21 = r20
            r22 = r1
            r23 = r2
            r24 = r4
            r25 = r5
            r26 = r6
            r27 = r7
            r28 = r8
            r29 = r9
            r30 = r3
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.model.Detail.<init>(com.tplink.lib.networktoolsbox.ui.monitor.model.AllSafeData, com.tplink.lib.networktoolsbox.ui.monitor.model.SignalData, com.tplink.lib.networktoolsbox.ui.monitor.model.AllSpeedData, com.tplink.lib.networktoolsbox.ui.monitor.model.PingData, com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData, com.tplink.lib.networktoolsbox.ui.monitor.model.WebpageData, com.tplink.lib.networktoolsbox.ui.monitor.model.ApData, com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ Detail copy$default(Detail detail, AllSafeData allSafeData, SignalData signalData2, AllSpeedData allSpeedData, PingData pingData2, InterfereData interfereData2, WebpageData webpageData2, ApData apData2, NetworkInfo networkInfo2, String str, int i10, Object obj) {
        Detail detail2 = detail;
        int i11 = i10;
        return detail.copy((i11 & 1) != 0 ? detail2.safetyData : allSafeData, (i11 & 2) != 0 ? detail2.signalData : signalData2, (i11 & 4) != 0 ? detail2.speedData : allSpeedData, (i11 & 8) != 0 ? detail2.pingData : pingData2, (i11 & 16) != 0 ? detail2.interfereData : interfereData2, (i11 & 32) != 0 ? detail2.webpageData : webpageData2, (i11 & 64) != 0 ? detail2.apData : apData2, (i11 & 128) != 0 ? detail2.networkInfo : networkInfo2, (i11 & 256) != 0 ? detail2.operator : str);
    }

    @NotNull
    public final AllSafeData component1() {
        return this.safetyData;
    }

    @NotNull
    public final SignalData component2() {
        return this.signalData;
    }

    @NotNull
    public final AllSpeedData component3() {
        return this.speedData;
    }

    @NotNull
    public final PingData component4() {
        return this.pingData;
    }

    @NotNull
    public final InterfereData component5() {
        return this.interfereData;
    }

    @NotNull
    public final WebpageData component6() {
        return this.webpageData;
    }

    @NotNull
    public final ApData component7() {
        return this.apData;
    }

    @NotNull
    public final NetworkInfo component8() {
        return this.networkInfo;
    }

    @Nullable
    public final String component9() {
        return this.operator;
    }

    @NotNull
    public final Detail copy(@NotNull AllSafeData allSafeData, @NotNull SignalData signalData2, @NotNull AllSpeedData allSpeedData, @NotNull PingData pingData2, @NotNull InterfereData interfereData2, @NotNull WebpageData webpageData2, @NotNull ApData apData2, @NotNull NetworkInfo networkInfo2, @Nullable String str) {
        f0.p(allSafeData, "safetyData");
        f0.p(signalData2, "signalData");
        f0.p(allSpeedData, "speedData");
        f0.p(pingData2, "pingData");
        InterfereData interfereData3 = interfereData2;
        f0.p(interfereData3, "interfereData");
        WebpageData webpageData3 = webpageData2;
        f0.p(webpageData3, "webpageData");
        ApData apData3 = apData2;
        f0.p(apData3, "apData");
        NetworkInfo networkInfo3 = networkInfo2;
        f0.p(networkInfo3, "networkInfo");
        return new Detail(allSafeData, signalData2, allSpeedData, pingData2, interfereData3, webpageData3, apData3, networkInfo3, str);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Detail)) {
            return false;
        }
        Detail detail = (Detail) obj;
        return f0.g(this.safetyData, detail.safetyData) && f0.g(this.signalData, detail.signalData) && f0.g(this.speedData, detail.speedData) && f0.g(this.pingData, detail.pingData) && f0.g(this.interfereData, detail.interfereData) && f0.g(this.webpageData, detail.webpageData) && f0.g(this.apData, detail.apData) && f0.g(this.networkInfo, detail.networkInfo) && f0.g(this.operator, detail.operator);
    }

    @NotNull
    public final ApData getApData() {
        return this.apData;
    }

    @NotNull
    public final InterfereData getInterfereData() {
        return this.interfereData;
    }

    @NotNull
    public final NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    @Nullable
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final PingData getPingData() {
        return this.pingData;
    }

    @NotNull
    public final AllSafeData getSafetyData() {
        return this.safetyData;
    }

    @NotNull
    public final SignalData getSignalData() {
        return this.signalData;
    }

    @NotNull
    public final AllSpeedData getSpeedData() {
        return this.speedData;
    }

    @NotNull
    public final WebpageData getWebpageData() {
        return this.webpageData;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.safetyData.hashCode() * 31) + this.signalData.hashCode()) * 31) + this.speedData.hashCode()) * 31) + this.pingData.hashCode()) * 31) + this.interfereData.hashCode()) * 31) + this.webpageData.hashCode()) * 31) + this.apData.hashCode()) * 31) + this.networkInfo.hashCode()) * 31;
        String str = this.operator;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "Detail(safetyData=" + this.safetyData + ", signalData=" + this.signalData + ", speedData=" + this.speedData + ", pingData=" + this.pingData + ", interfereData=" + this.interfereData + ", webpageData=" + this.webpageData + ", apData=" + this.apData + ", networkInfo=" + this.networkInfo + ", operator=" + this.operator + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        this.safetyData.writeToParcel(parcel, i10);
        this.signalData.writeToParcel(parcel, i10);
        this.speedData.writeToParcel(parcel, i10);
        this.pingData.writeToParcel(parcel, i10);
        this.interfereData.writeToParcel(parcel, i10);
        this.webpageData.writeToParcel(parcel, i10);
        this.apData.writeToParcel(parcel, i10);
        this.networkInfo.writeToParcel(parcel, i10);
        parcel.writeString(this.operator);
    }
}
