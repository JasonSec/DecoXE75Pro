package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\b\u0018\u00002\u00020\u00012\u00020\u0002Bñ\u0001\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0007j\b\u0012\u0004\u0012\u00020\u0003`\b\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010)\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010,\u001a\u00020\u0011\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0015\u0012\u0006\u00100\u001a\u00020\u0015\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000b\u0012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0019\u0012\u0006\u00103\u001a\u00020\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u00105\u001a\u00020\u000b\u0012\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020 0\u0007j\b\u0012\u0004\u0012\u00020 `\b\u0012\b\u00107\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\bh\u0010iJ\t\u0010\u0004\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0007j\b\u0012\u0004\u0012\u00020\u0003`\bHÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0015HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0015HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0019HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u0019\u0010!\u001a\u0012\u0012\u0004\u0012\u00020 0\u0007j\b\u0012\u0004\u0012\u00020 `\bHÆ\u0003J\u0012\u0010\"\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0002\u00108\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\u0018\b\u0002\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0007j\b\u0012\u0004\u0012\u00020\u0003`\b2\b\b\u0002\u0010'\u001a\u00020\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010,\u001a\u00020\u00112\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00152\b\b\u0002\u00100\u001a\u00020\u00152\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00192\b\b\u0002\u00103\u001a\u00020\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u00105\u001a\u00020\u000b2\u0018\b\u0002\u00106\u001a\u0012\u0012\u0004\u0012\u00020 0\u0007j\b\u0012\u0004\u0012\u00020 `\b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\b8\u00109J\t\u0010:\u001a\u00020\u000bHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u0013\u0010>\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\u0019\u0010D\u001a\u00020C2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u0003HÖ\u0001R\u0017\u0010#\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010$\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010E\u001a\u0004\bH\u0010GR\u0017\u0010%\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010E\u001a\u0004\bI\u0010GR'\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0007j\b\u0012\u0004\u0012\u00020\u0003`\b8\u0006¢\u0006\f\n\u0004\b&\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010'\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010E\u001a\u0004\bM\u0010GR\u0019\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010N\u001a\u0004\bO\u0010PR\u0019\u0010)\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010N\u001a\u0004\bQ\u0010PR\u0019\u0010*\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b*\u0010R\u001a\u0004\bS\u0010\u000fR\u0019\u0010+\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010N\u001a\u0004\bT\u0010PR\u0017\u0010,\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b,\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010-\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010E\u001a\u0004\bX\u0010GR\u0017\u0010.\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b.\u0010E\u001a\u0004\bY\u0010GR\u0017\u0010/\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b/\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u00100\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b0\u0010Z\u001a\u0004\b]\u0010\\R\u001c\u00101\u001a\u0004\u0018\u00010\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b1\u0010N\u001a\u0004\b^\u0010PR#\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00198\u0006¢\u0006\f\n\u0004\b2\u0010_\u001a\u0004\b`\u0010aR\u0017\u00103\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u0010E\u001a\u0004\bb\u0010GR\u001c\u00104\u001a\u0004\u0018\u00010\u001c8\u0016X\u0004¢\u0006\f\n\u0004\b4\u0010c\u001a\u0004\bd\u0010\u001eR\u001a\u00105\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b5\u0010N\u001a\u0004\be\u0010PR'\u00106\u001a\u0012\u0012\u0004\u0012\u00020 0\u0007j\b\u0012\u0004\u0012\u00020 `\b8\u0006¢\u0006\f\n\u0004\b6\u0010J\u001a\u0004\bf\u0010LR\u001c\u00107\u001a\u0004\u0018\u00010\u001c8\u0016X\u0004¢\u0006\f\n\u0004\b7\u0010c\u001a\u0004\bg\u0010\u001e¨\u0006j"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "component4", "component5", "", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "", "component10", "component11", "component12", "", "component13", "component14", "component15", "", "component16", "component17", "", "component18", "()Ljava/lang/Long;", "component19", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "component20", "component21", "level", "currentChannel", "currentChannelLevel", "bestChannel", "worstChannel", "ssid", "bssid", "rssi", "testTime", "averageSignalRssi", "identicalFrequenciesNum", "adjacentFrequenciesNum", "identicalTrigger", "adjacentTrigger", "location", "channelDirtyLevel", "currentBand", "id", "testType", "chartData", "time", "copy", "(IIILjava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;FIIZZLjava/lang/String;Ljava/util/Map;ILjava/lang/Long;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Long;)Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getLevel", "()I", "getCurrentChannel", "getCurrentChannelLevel", "Ljava/util/ArrayList;", "getBestChannel", "()Ljava/util/ArrayList;", "getWorstChannel", "Ljava/lang/String;", "getSsid", "()Ljava/lang/String;", "getBssid", "Ljava/lang/Integer;", "getRssi", "getTestTime", "F", "getAverageSignalRssi", "()F", "getIdenticalFrequenciesNum", "getAdjacentFrequenciesNum", "Z", "getIdenticalTrigger", "()Z", "getAdjacentTrigger", "getLocation", "Ljava/util/Map;", "getChannelDirtyLevel", "()Ljava/util/Map;", "getCurrentBand", "Ljava/lang/Long;", "getId", "getTestType", "getChartData", "getTime", "<init>", "(IIILjava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;FIIZZLjava/lang/String;Ljava/util/Map;ILjava/lang/Long;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Long;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ApTestResult extends InterferResult implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ApTestResult> CREATOR = new Creator();
    private final int adjacentFrequenciesNum;
    private final boolean adjacentTrigger;
    private final float averageSignalRssi;
    @NotNull
    private final ArrayList<Integer> bestChannel;
    @Nullable
    private final String bssid;
    @NotNull
    private final Map<Integer, Integer> channelDirtyLevel;
    @NotNull
    private final ArrayList<ChannelInterferResult> chartData;
    private final int currentBand;
    private final int currentChannel;
    private final int currentChannelLevel;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private final Long f54830id;
    private final int identicalFrequenciesNum;
    private final boolean identicalTrigger;
    private final int level;
    @Nullable
    private final String location;
    @Nullable
    private final Integer rssi;
    @Nullable
    private final String ssid;
    @Nullable
    private final String testTime;
    @NotNull
    private final String testType;
    @Nullable
    private final Long time;
    private final int worstChannel;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ApTestResult> {
        @NotNull
        public final ApTestResult createFromParcel(@NotNull Parcel parcel) {
            Parcel parcel2 = parcel;
            f0.p(parcel2, "parcel");
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt4);
            for (int i10 = 0; i10 != readInt4; i10++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            int readInt5 = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString3 = parcel.readString();
            float readFloat = parcel.readFloat();
            int readInt6 = parcel.readInt();
            int readInt7 = parcel.readInt();
            boolean z10 = true;
            boolean z11 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            String readString4 = parcel.readString();
            int readInt8 = parcel.readInt();
            boolean z12 = z11;
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt8);
            int i11 = 0;
            while (i11 != readInt8) {
                linkedHashMap.put(Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
                i11++;
                readInt8 = readInt8;
                readInt7 = readInt7;
            }
            int i12 = readInt7;
            int readInt9 = parcel.readInt();
            Long valueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String readString5 = parcel.readString();
            int readInt10 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt10);
            int i13 = 0;
            while (i13 != readInt10) {
                arrayList2.add(ChannelInterferResult.CREATOR.createFromParcel(parcel2));
                i13++;
                readInt10 = readInt10;
            }
            return new ApTestResult(readInt, readInt2, readInt3, arrayList, readInt5, readString, readString2, valueOf, readString3, readFloat, readInt6, i12, z12, z10, readString4, linkedHashMap, readInt9, valueOf2, readString5, arrayList2, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @NotNull
        public final ApTestResult[] newArray(int i10) {
            return new ApTestResult[i10];
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ApTestResult(int r10, int r11, int r12, @org.jetbrains.annotations.NotNull java.util.ArrayList<java.lang.Integer> r13, int r14, @org.jetbrains.annotations.Nullable java.lang.String r15, @org.jetbrains.annotations.Nullable java.lang.String r16, @org.jetbrains.annotations.Nullable java.lang.Integer r17, @org.jetbrains.annotations.Nullable java.lang.String r18, float r19, int r20, int r21, boolean r22, boolean r23, @org.jetbrains.annotations.Nullable java.lang.String r24, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.Integer, java.lang.Integer> r25, int r26, @org.jetbrains.annotations.Nullable java.lang.Long r27, @org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelInterferResult> r29, @org.jetbrains.annotations.Nullable java.lang.Long r30) {
        /*
            r9 = this;
            r0 = r9
            r1 = r13
            r2 = r24
            r3 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            java.lang.String r8 = "bestChannel"
            kotlin.jvm.internal.f0.p(r13, r8)
            java.lang.String r8 = "channelDirtyLevel"
            kotlin.jvm.internal.f0.p(r3, r8)
            java.lang.String r8 = "testType"
            kotlin.jvm.internal.f0.p(r5, r8)
            java.lang.String r8 = "chartData"
            kotlin.jvm.internal.f0.p(r6, r8)
            r9.<init>(r4, r5, r7, r2)
            r8 = r10
            r0.level = r8
            r8 = r11
            r0.currentChannel = r8
            r8 = r12
            r0.currentChannelLevel = r8
            r0.bestChannel = r1
            r1 = r14
            r0.worstChannel = r1
            r1 = r15
            r0.ssid = r1
            r1 = r16
            r0.bssid = r1
            r1 = r17
            r0.rssi = r1
            r1 = r18
            r0.testTime = r1
            r1 = r19
            r0.averageSignalRssi = r1
            r1 = r20
            r0.identicalFrequenciesNum = r1
            r1 = r21
            r0.adjacentFrequenciesNum = r1
            r1 = r22
            r0.identicalTrigger = r1
            r1 = r23
            r0.adjacentTrigger = r1
            r0.location = r2
            r0.channelDirtyLevel = r3
            r1 = r26
            r0.currentBand = r1
            r0.f54830id = r4
            r0.testType = r5
            r0.chartData = r6
            r0.time = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult.<init>(int, int, int, java.util.ArrayList, int, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, float, int, int, boolean, boolean, java.lang.String, java.util.Map, int, java.lang.Long, java.lang.String, java.util.ArrayList, java.lang.Long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ApTestResult(int r25, int r26, int r27, java.util.ArrayList r28, int r29, java.lang.String r30, java.lang.String r31, java.lang.Integer r32, java.lang.String r33, float r34, int r35, int r36, boolean r37, boolean r38, java.lang.String r39, java.util.Map r40, int r41, java.lang.Long r42, java.lang.String r43, java.util.ArrayList r44, java.lang.Long r45, int r46, kotlin.jvm.internal.u r47) {
        /*
            r24 = this;
            r0 = r46
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0009
            r1 = 1
            r15 = r1
            goto L_0x000b
        L_0x0009:
            r15 = r37
        L_0x000b:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            r2 = 0
            if (r1 == 0) goto L_0x0013
            r17 = r2
            goto L_0x0015
        L_0x0013:
            r17 = r39
        L_0x0015:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x001d
            r20 = r2
            goto L_0x001f
        L_0x001d:
            r20 = r42
        L_0x001f:
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0029
            java.lang.String r0 = "apTest"
            r21 = r0
            goto L_0x002b
        L_0x0029:
            r21 = r43
        L_0x002b:
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r16 = r38
            r18 = r40
            r19 = r41
            r22 = r44
            r23 = r45
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult.<init>(int, int, int, java.util.ArrayList, int, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, float, int, int, boolean, boolean, java.lang.String, java.util.Map, int, java.lang.Long, java.lang.String, java.util.ArrayList, java.lang.Long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ApTestResult copy$default(ApTestResult apTestResult, int i10, int i11, int i12, ArrayList arrayList, int i13, String str, String str2, Integer num, String str3, float f10, int i14, int i15, boolean z10, boolean z11, String str4, Map map, int i16, Long l10, String str5, ArrayList arrayList2, Long l11, int i17, Object obj) {
        ApTestResult apTestResult2 = apTestResult;
        int i18 = i17;
        return apTestResult.copy((i18 & 1) != 0 ? apTestResult2.level : i10, (i18 & 2) != 0 ? apTestResult2.currentChannel : i11, (i18 & 4) != 0 ? apTestResult2.currentChannelLevel : i12, (i18 & 8) != 0 ? apTestResult2.bestChannel : arrayList, (i18 & 16) != 0 ? apTestResult2.worstChannel : i13, (i18 & 32) != 0 ? apTestResult2.ssid : str, (i18 & 64) != 0 ? apTestResult2.bssid : str2, (i18 & 128) != 0 ? apTestResult2.rssi : num, (i18 & 256) != 0 ? apTestResult2.testTime : str3, (i18 & 512) != 0 ? apTestResult2.averageSignalRssi : f10, (i18 & 1024) != 0 ? apTestResult2.identicalFrequenciesNum : i14, (i18 & 2048) != 0 ? apTestResult2.adjacentFrequenciesNum : i15, (i18 & 4096) != 0 ? apTestResult2.identicalTrigger : z10, (i18 & 8192) != 0 ? apTestResult2.adjacentTrigger : z11, (i18 & 16384) != 0 ? apTestResult.getLocation() : str4, (i18 & 32768) != 0 ? apTestResult2.channelDirtyLevel : map, (i18 & 65536) != 0 ? apTestResult2.currentBand : i16, (i18 & 131072) != 0 ? apTestResult.getId() : l10, (i18 & 262144) != 0 ? apTestResult.getTestType() : str5, (i18 & 524288) != 0 ? apTestResult2.chartData : arrayList2, (i18 & 1048576) != 0 ? apTestResult.getTime() : l11);
    }

    public final int component1() {
        return this.level;
    }

    public final float component10() {
        return this.averageSignalRssi;
    }

    public final int component11() {
        return this.identicalFrequenciesNum;
    }

    public final int component12() {
        return this.adjacentFrequenciesNum;
    }

    public final boolean component13() {
        return this.identicalTrigger;
    }

    public final boolean component14() {
        return this.adjacentTrigger;
    }

    @Nullable
    public final String component15() {
        return getLocation();
    }

    @NotNull
    public final Map<Integer, Integer> component16() {
        return this.channelDirtyLevel;
    }

    public final int component17() {
        return this.currentBand;
    }

    @Nullable
    public final Long component18() {
        return getId();
    }

    @NotNull
    public final String component19() {
        return getTestType();
    }

    public final int component2() {
        return this.currentChannel;
    }

    @NotNull
    public final ArrayList<ChannelInterferResult> component20() {
        return this.chartData;
    }

    @Nullable
    public final Long component21() {
        return getTime();
    }

    public final int component3() {
        return this.currentChannelLevel;
    }

    @NotNull
    public final ArrayList<Integer> component4() {
        return this.bestChannel;
    }

    public final int component5() {
        return this.worstChannel;
    }

    @Nullable
    public final String component6() {
        return this.ssid;
    }

    @Nullable
    public final String component7() {
        return this.bssid;
    }

    @Nullable
    public final Integer component8() {
        return this.rssi;
    }

    @Nullable
    public final String component9() {
        return this.testTime;
    }

    @NotNull
    public final ApTestResult copy(int i10, int i11, int i12, @NotNull ArrayList<Integer> arrayList, int i13, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, float f10, int i14, int i15, boolean z10, boolean z11, @Nullable String str4, @NotNull Map<Integer, Integer> map, int i16, @Nullable Long l10, @NotNull String str5, @NotNull ArrayList<ChannelInterferResult> arrayList2, @Nullable Long l11) {
        int i17 = i10;
        f0.p(arrayList, "bestChannel");
        f0.p(map, "channelDirtyLevel");
        f0.p(str5, "testType");
        f0.p(arrayList2, "chartData");
        return new ApTestResult(i10, i11, i12, arrayList, i13, str, str2, num, str3, f10, i14, i15, z10, z11, str4, map, i16, l10, str5, arrayList2, l11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApTestResult)) {
            return false;
        }
        ApTestResult apTestResult = (ApTestResult) obj;
        return this.level == apTestResult.level && this.currentChannel == apTestResult.currentChannel && this.currentChannelLevel == apTestResult.currentChannelLevel && f0.g(this.bestChannel, apTestResult.bestChannel) && this.worstChannel == apTestResult.worstChannel && f0.g(this.ssid, apTestResult.ssid) && f0.g(this.bssid, apTestResult.bssid) && f0.g(this.rssi, apTestResult.rssi) && f0.g(this.testTime, apTestResult.testTime) && Float.compare(this.averageSignalRssi, apTestResult.averageSignalRssi) == 0 && this.identicalFrequenciesNum == apTestResult.identicalFrequenciesNum && this.adjacentFrequenciesNum == apTestResult.adjacentFrequenciesNum && this.identicalTrigger == apTestResult.identicalTrigger && this.adjacentTrigger == apTestResult.adjacentTrigger && f0.g(getLocation(), apTestResult.getLocation()) && f0.g(this.channelDirtyLevel, apTestResult.channelDirtyLevel) && this.currentBand == apTestResult.currentBand && f0.g(getId(), apTestResult.getId()) && f0.g(getTestType(), apTestResult.getTestType()) && f0.g(this.chartData, apTestResult.chartData) && f0.g(getTime(), apTestResult.getTime());
    }

    public final int getAdjacentFrequenciesNum() {
        return this.adjacentFrequenciesNum;
    }

    public final boolean getAdjacentTrigger() {
        return this.adjacentTrigger;
    }

    public final float getAverageSignalRssi() {
        return this.averageSignalRssi;
    }

    @NotNull
    public final ArrayList<Integer> getBestChannel() {
        return this.bestChannel;
    }

    @Nullable
    public final String getBssid() {
        return this.bssid;
    }

    @NotNull
    public final Map<Integer, Integer> getChannelDirtyLevel() {
        return this.channelDirtyLevel;
    }

    @NotNull
    public final ArrayList<ChannelInterferResult> getChartData() {
        return this.chartData;
    }

    public final int getCurrentBand() {
        return this.currentBand;
    }

    public final int getCurrentChannel() {
        return this.currentChannel;
    }

    public final int getCurrentChannelLevel() {
        return this.currentChannelLevel;
    }

    @Nullable
    public Long getId() {
        return this.f54830id;
    }

    public final int getIdenticalFrequenciesNum() {
        return this.identicalFrequenciesNum;
    }

    public final boolean getIdenticalTrigger() {
        return this.identicalTrigger;
    }

    public final int getLevel() {
        return this.level;
    }

    @Nullable
    public String getLocation() {
        return this.location;
    }

    @Nullable
    public final Integer getRssi() {
        return this.rssi;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    @Nullable
    public final String getTestTime() {
        return this.testTime;
    }

    @NotNull
    public String getTestType() {
        return this.testType;
    }

    @Nullable
    public Long getTime() {
        return this.time;
    }

    public final int getWorstChannel() {
        return this.worstChannel;
    }

    public int hashCode() {
        int hashCode = ((((((((Integer.hashCode(this.level) * 31) + Integer.hashCode(this.currentChannel)) * 31) + Integer.hashCode(this.currentChannelLevel)) * 31) + this.bestChannel.hashCode()) * 31) + Integer.hashCode(this.worstChannel)) * 31;
        String str = this.ssid;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bssid;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.rssi;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.testTime;
        int hashCode5 = (((((((hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.hashCode(this.averageSignalRssi)) * 31) + Integer.hashCode(this.identicalFrequenciesNum)) * 31) + Integer.hashCode(this.adjacentFrequenciesNum)) * 31;
        boolean z10 = this.identicalTrigger;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode5 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.adjacentTrigger;
        if (!z12) {
            z11 = z12;
        }
        int hashCode6 = (((((((((((((i11 + (z11 ? 1 : 0)) * 31) + (getLocation() == null ? 0 : getLocation().hashCode())) * 31) + this.channelDirtyLevel.hashCode()) * 31) + Integer.hashCode(this.currentBand)) * 31) + (getId() == null ? 0 : getId().hashCode())) * 31) + getTestType().hashCode()) * 31) + this.chartData.hashCode()) * 31;
        if (getTime() != null) {
            i10 = getTime().hashCode();
        }
        return hashCode6 + i10;
    }

    @NotNull
    public String toString() {
        return "ApTestResult(level=" + this.level + ", currentChannel=" + this.currentChannel + ", currentChannelLevel=" + this.currentChannelLevel + ", bestChannel=" + this.bestChannel + ", worstChannel=" + this.worstChannel + ", ssid=" + this.ssid + ", bssid=" + this.bssid + ", rssi=" + this.rssi + ", testTime=" + this.testTime + ", averageSignalRssi=" + this.averageSignalRssi + ", identicalFrequenciesNum=" + this.identicalFrequenciesNum + ", adjacentFrequenciesNum=" + this.adjacentFrequenciesNum + ", identicalTrigger=" + this.identicalTrigger + ", adjacentTrigger=" + this.adjacentTrigger + ", location=" + getLocation() + ", channelDirtyLevel=" + this.channelDirtyLevel + ", currentBand=" + this.currentBand + ", id=" + getId() + ", testType=" + getTestType() + ", chartData=" + this.chartData + ", time=" + getTime() + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.level);
        parcel.writeInt(this.currentChannel);
        parcel.writeInt(this.currentChannelLevel);
        ArrayList<Integer> arrayList = this.bestChannel;
        parcel.writeInt(arrayList.size());
        Iterator<Integer> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(it2.next().intValue());
        }
        parcel.writeInt(this.worstChannel);
        parcel.writeString(this.ssid);
        parcel.writeString(this.bssid);
        Integer num = this.rssi;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.testTime);
        parcel.writeFloat(this.averageSignalRssi);
        parcel.writeInt(this.identicalFrequenciesNum);
        parcel.writeInt(this.adjacentFrequenciesNum);
        parcel.writeInt(this.identicalTrigger ? 1 : 0);
        parcel.writeInt(this.adjacentTrigger ? 1 : 0);
        parcel.writeString(this.location);
        Map<Integer, Integer> map = this.channelDirtyLevel;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeInt(((Number) next.getKey()).intValue());
            parcel.writeInt(((Number) next.getValue()).intValue());
        }
        parcel.writeInt(this.currentBand);
        Long l10 = this.f54830id;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        parcel.writeString(this.testType);
        ArrayList<ChannelInterferResult> arrayList2 = this.chartData;
        parcel.writeInt(arrayList2.size());
        Iterator<ChannelInterferResult> it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(parcel, i10);
        }
        Long l11 = this.time;
        if (l11 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeLong(l11.longValue());
    }
}
