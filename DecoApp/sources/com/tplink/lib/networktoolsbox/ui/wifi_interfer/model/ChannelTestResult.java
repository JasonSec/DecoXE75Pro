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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\u0006\u0010\u0018\u001a\u00020\n\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b=\u0010>J\u0019\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\f\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\nHÆ\u0003J\t\u0010\u000e\u001a\u00020\nHÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0001\u0010\u001d\u001a\u00020\u00002\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001J\u0013\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\u0019\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\nHÖ\u0001R'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u00104\u001a\u0004\b7\u00106R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u00104\u001a\u0004\b8\u00106R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u001a\u00109\u001a\u0004\b:\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\u001b\u0010.\u001a\u0004\b;\u00100R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u001c\u00109\u001a\u0004\b<\u0010\u0011¨\u0006?"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelTestResult;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Lkotlin/collections/ArrayList;", "component1", "", "component2", "", "", "component3", "component4", "component5", "component6", "", "component7", "()Ljava/lang/Long;", "component8", "component9", "option", "location", "channelDirtyLevel", "band24GNum", "band5GB1B2Num", "band5GB4Num", "id", "testType", "time", "copy", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/Map;IIILjava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelTestResult;", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/util/ArrayList;", "getOption", "()Ljava/util/ArrayList;", "Ljava/lang/String;", "getLocation", "()Ljava/lang/String;", "Ljava/util/Map;", "getChannelDirtyLevel", "()Ljava/util/Map;", "I", "getBand24GNum", "()I", "getBand5GB1B2Num", "getBand5GB4Num", "Ljava/lang/Long;", "getId", "getTestType", "getTime", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/Map;IIILjava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ChannelTestResult extends InterferResult implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ChannelTestResult> CREATOR = new Creator();
    private final int band24GNum;
    private final int band5GB1B2Num;
    private final int band5GB4Num;
    @NotNull
    private final Map<Integer, Integer> channelDirtyLevel;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private final Long f54831id;
    @Nullable
    private final String location;
    @NotNull
    private final ArrayList<ChannelInterferResult> option;
    @NotNull
    private final String testType;
    @Nullable
    private final Long time;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ChannelTestResult> {
        @NotNull
        public final ChannelTestResult createFromParcel(@NotNull Parcel parcel) {
            int readInt;
            f0.p(parcel, "parcel");
            int readInt2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt2);
            int i10 = 0;
            for (int i11 = 0; i11 != readInt2; i11++) {
                arrayList.add(ChannelInterferResult.CREATOR.createFromParcel(parcel));
            }
            String readString = parcel.readString();
            int readInt3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt3);
            while (true) {
                readInt = parcel.readInt();
                if (i10 == readInt3) {
                    break;
                }
                linkedHashMap.put(Integer.valueOf(readInt), Integer.valueOf(parcel.readInt()));
                i10++;
            }
            return new ChannelTestResult(arrayList, readString, linkedHashMap, readInt, parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @NotNull
        public final ChannelTestResult[] newArray(int i10) {
            return new ChannelTestResult[i10];
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelTestResult(@NotNull ArrayList<ChannelInterferResult> arrayList, @Nullable String str, @NotNull Map<Integer, Integer> map, int i10, int i11, int i12, @Nullable Long l10, @NotNull String str2, @Nullable Long l11) {
        super(l10, str2, l11, str);
        f0.p(arrayList, "option");
        f0.p(map, "channelDirtyLevel");
        f0.p(str2, "testType");
        this.option = arrayList;
        this.location = str;
        this.channelDirtyLevel = map;
        this.band24GNum = i10;
        this.band5GB1B2Num = i11;
        this.band5GB4Num = i12;
        this.f54831id = l10;
        this.testType = str2;
        this.time = l11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ChannelTestResult(java.util.ArrayList r14, java.lang.String r15, java.util.Map r16, int r17, int r18, int r19, java.lang.Long r20, java.lang.String r21, java.lang.Long r22, int r23, kotlin.jvm.internal.u r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r5 = r2
            goto L_0x000a
        L_0x0009:
            r5 = r15
        L_0x000a:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0010
            r10 = r2
            goto L_0x0012
        L_0x0010:
            r10 = r20
        L_0x0012:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = "channelTest"
            r11 = r0
            goto L_0x001c
        L_0x001a:
            r11 = r21
        L_0x001c:
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r12 = r22
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelTestResult.<init>(java.util.ArrayList, java.lang.String, java.util.Map, int, int, int, java.lang.Long, java.lang.String, java.lang.Long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ChannelTestResult copy$default(ChannelTestResult channelTestResult, ArrayList arrayList, String str, Map map, int i10, int i11, int i12, Long l10, String str2, Long l11, int i13, Object obj) {
        ChannelTestResult channelTestResult2 = channelTestResult;
        int i14 = i13;
        return channelTestResult.copy((i14 & 1) != 0 ? channelTestResult2.option : arrayList, (i14 & 2) != 0 ? channelTestResult.getLocation() : str, (i14 & 4) != 0 ? channelTestResult2.channelDirtyLevel : map, (i14 & 8) != 0 ? channelTestResult2.band24GNum : i10, (i14 & 16) != 0 ? channelTestResult2.band5GB1B2Num : i11, (i14 & 32) != 0 ? channelTestResult2.band5GB4Num : i12, (i14 & 64) != 0 ? channelTestResult.getId() : l10, (i14 & 128) != 0 ? channelTestResult.getTestType() : str2, (i14 & 256) != 0 ? channelTestResult.getTime() : l11);
    }

    @NotNull
    public final ArrayList<ChannelInterferResult> component1() {
        return this.option;
    }

    @Nullable
    public final String component2() {
        return getLocation();
    }

    @NotNull
    public final Map<Integer, Integer> component3() {
        return this.channelDirtyLevel;
    }

    public final int component4() {
        return this.band24GNum;
    }

    public final int component5() {
        return this.band5GB1B2Num;
    }

    public final int component6() {
        return this.band5GB4Num;
    }

    @Nullable
    public final Long component7() {
        return getId();
    }

    @NotNull
    public final String component8() {
        return getTestType();
    }

    @Nullable
    public final Long component9() {
        return getTime();
    }

    @NotNull
    public final ChannelTestResult copy(@NotNull ArrayList<ChannelInterferResult> arrayList, @Nullable String str, @NotNull Map<Integer, Integer> map, int i10, int i11, int i12, @Nullable Long l10, @NotNull String str2, @Nullable Long l11) {
        f0.p(arrayList, "option");
        f0.p(map, "channelDirtyLevel");
        String str3 = str2;
        f0.p(str3, "testType");
        return new ChannelTestResult(arrayList, str, map, i10, i11, i12, l10, str3, l11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelTestResult)) {
            return false;
        }
        ChannelTestResult channelTestResult = (ChannelTestResult) obj;
        return f0.g(this.option, channelTestResult.option) && f0.g(getLocation(), channelTestResult.getLocation()) && f0.g(this.channelDirtyLevel, channelTestResult.channelDirtyLevel) && this.band24GNum == channelTestResult.band24GNum && this.band5GB1B2Num == channelTestResult.band5GB1B2Num && this.band5GB4Num == channelTestResult.band5GB4Num && f0.g(getId(), channelTestResult.getId()) && f0.g(getTestType(), channelTestResult.getTestType()) && f0.g(getTime(), channelTestResult.getTime());
    }

    public final int getBand24GNum() {
        return this.band24GNum;
    }

    public final int getBand5GB1B2Num() {
        return this.band5GB1B2Num;
    }

    public final int getBand5GB4Num() {
        return this.band5GB4Num;
    }

    @NotNull
    public final Map<Integer, Integer> getChannelDirtyLevel() {
        return this.channelDirtyLevel;
    }

    @Nullable
    public Long getId() {
        return this.f54831id;
    }

    @Nullable
    public String getLocation() {
        return this.location;
    }

    @NotNull
    public final ArrayList<ChannelInterferResult> getOption() {
        return this.option;
    }

    @NotNull
    public String getTestType() {
        return this.testType;
    }

    @Nullable
    public Long getTime() {
        return this.time;
    }

    public int hashCode() {
        int i10 = 0;
        int hashCode = ((((((((((((((this.option.hashCode() * 31) + (getLocation() == null ? 0 : getLocation().hashCode())) * 31) + this.channelDirtyLevel.hashCode()) * 31) + Integer.hashCode(this.band24GNum)) * 31) + Integer.hashCode(this.band5GB1B2Num)) * 31) + Integer.hashCode(this.band5GB4Num)) * 31) + (getId() == null ? 0 : getId().hashCode())) * 31) + getTestType().hashCode()) * 31;
        if (getTime() != null) {
            i10 = getTime().hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ChannelTestResult(option=" + this.option + ", location=" + getLocation() + ", channelDirtyLevel=" + this.channelDirtyLevel + ", band24GNum=" + this.band24GNum + ", band5GB1B2Num=" + this.band5GB1B2Num + ", band5GB4Num=" + this.band5GB4Num + ", id=" + getId() + ", testType=" + getTestType() + ", time=" + getTime() + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        ArrayList<ChannelInterferResult> arrayList = this.option;
        parcel.writeInt(arrayList.size());
        Iterator<ChannelInterferResult> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(parcel, i10);
        }
        parcel.writeString(this.location);
        Map<Integer, Integer> map = this.channelDirtyLevel;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeInt(((Number) next.getKey()).intValue());
            parcel.writeInt(((Number) next.getValue()).intValue());
        }
        parcel.writeInt(this.band24GNum);
        parcel.writeInt(this.band5GB1B2Num);
        parcel.writeInt(this.band5GB4Num);
        Long l10 = this.f54831id;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        parcel.writeString(this.testType);
        Long l11 = this.time;
        if (l11 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeLong(l11.longValue());
    }
}
