package com.tplink.apps.data.client.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\b\u001a\u00020\u0004J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bHÆ\u0003J3\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;", "Landroid/os/Parcelable;", "Lcom/tplink/apps/data/client/model/EnumClientConnectionType;", "type", "", "m", "", "o", "k", "", "b", "", "c", "connectionType", "singleLevel", "d", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Ljava/util/List;", "i", "()Ljava/util/List;", "Ljava/util/Map;", "n", "()Ljava/util/Map;", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "client_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class LinkedDeviceSampleModel implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkedDeviceSampleModel> CREATOR = new a();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final List<EnumClientConnectionType> f28193a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Map<EnumClientConnectionType, Integer> f28194b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LinkedDeviceSampleModel> {
        @NotNull
        /* renamed from: a */
        public final LinkedDeviceSampleModel createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            f0.p(parcel, "parcel");
            LinkedHashMap linkedHashMap = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(EnumClientConnectionType.valueOf(parcel.readString()));
                }
            }
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    linkedHashMap.put(EnumClientConnectionType.valueOf(parcel.readString()), Integer.valueOf(parcel.readInt()));
                }
            }
            return new LinkedDeviceSampleModel(arrayList, linkedHashMap);
        }

        @NotNull
        /* renamed from: b */
        public final LinkedDeviceSampleModel[] newArray(int i10) {
            return new LinkedDeviceSampleModel[i10];
        }
    }

    @JvmOverloads
    public LinkedDeviceSampleModel() {
        this((List) null, (Map) null, 3, (u) null);
    }

    @JvmOverloads
    public LinkedDeviceSampleModel(@Nullable List<? extends EnumClientConnectionType> list) {
        this(list, (Map) null, 2, (u) null);
    }

    @JvmOverloads
    public LinkedDeviceSampleModel(@Nullable List<? extends EnumClientConnectionType> list, @Nullable Map<EnumClientConnectionType, Integer> map) {
        this.f28193a = list;
        this.f28194b = map;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkedDeviceSampleModel(List list, Map map, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : map);
    }

    public static /* synthetic */ LinkedDeviceSampleModel f(LinkedDeviceSampleModel linkedDeviceSampleModel, List<EnumClientConnectionType> list, Map<EnumClientConnectionType, Integer> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = linkedDeviceSampleModel.f28193a;
        }
        if ((i10 & 2) != 0) {
            map = linkedDeviceSampleModel.f28194b;
        }
        return linkedDeviceSampleModel.d(list, map);
    }

    private final int m(EnumClientConnectionType enumClientConnectionType) {
        Integer num;
        Map<EnumClientConnectionType, Integer> map = this.f28194b;
        if (map == null || (num = map.get(enumClientConnectionType)) == null) {
            return -1;
        }
        return num.intValue();
    }

    private final boolean o() {
        List list = this.f28193a;
        if (list == null) {
            list = new ArrayList();
        }
        return list.contains(EnumClientConnectionType.BAND2_4) || list.contains(EnumClientConnectionType.BAND5) || list.contains(EnumClientConnectionType.BAND5_1) || list.contains(EnumClientConnectionType.BAND5_2) || list.contains(EnumClientConnectionType.BAND6) || list.contains(EnumClientConnectionType.BAND2_BAND5) || list.contains(EnumClientConnectionType.BAND2_BAND6) || list.contains(EnumClientConnectionType.BAND5_BAND6) || list.contains(EnumClientConnectionType.BAND2_BAND5_BAND6);
    }

    @Nullable
    public final List<EnumClientConnectionType> b() {
        return this.f28193a;
    }

    @Nullable
    public final Map<EnumClientConnectionType, Integer> c() {
        return this.f28194b;
    }

    @NotNull
    public final LinkedDeviceSampleModel d(@Nullable List<? extends EnumClientConnectionType> list, @Nullable Map<EnumClientConnectionType, Integer> map) {
        return new LinkedDeviceSampleModel(list, map);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkedDeviceSampleModel)) {
            return false;
        }
        LinkedDeviceSampleModel linkedDeviceSampleModel = (LinkedDeviceSampleModel) obj;
        return f0.g(this.f28193a, linkedDeviceSampleModel.f28193a) && f0.g(this.f28194b, linkedDeviceSampleModel.f28194b);
    }

    public int hashCode() {
        List<EnumClientConnectionType> list = this.f28193a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<EnumClientConnectionType, Integer> map = this.f28194b;
        if (map != null) {
            i10 = map.hashCode();
        }
        return hashCode + i10;
    }

    @Nullable
    public final List<EnumClientConnectionType> i() {
        return this.f28193a;
    }

    public final int k() {
        int u10;
        if (!o() || this.f28194b == null || (u10 = u.u(u.u(u.u(u.u(u.u(u.u(u.u(u.u(m(EnumClientConnectionType.BAND2_4), m(EnumClientConnectionType.BAND5)), m(EnumClientConnectionType.BAND5_1)), m(EnumClientConnectionType.BAND5_2)), m(EnumClientConnectionType.BAND6)), m(EnumClientConnectionType.BAND2_BAND5)), m(EnumClientConnectionType.BAND2_BAND6)), m(EnumClientConnectionType.BAND5_BAND6)), m(EnumClientConnectionType.BAND2_BAND5_BAND6))) < 0) {
            return -1;
        }
        return u10;
    }

    @Nullable
    public final Map<EnumClientConnectionType, Integer> n() {
        return this.f28194b;
    }

    @NotNull
    public String toString() {
        return "LinkedDeviceSampleModel(connectionType=" + this.f28193a + ", singleLevel=" + this.f28194b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        List<EnumClientConnectionType> list = this.f28193a;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (EnumClientConnectionType name : list) {
                parcel.writeString(name.name());
            }
        }
        Map<EnumClientConnectionType, Integer> map = this.f28194b;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString(((EnumClientConnectionType) next.getKey()).name());
            parcel.writeInt(((Number) next.getValue()).intValue());
        }
    }
}
