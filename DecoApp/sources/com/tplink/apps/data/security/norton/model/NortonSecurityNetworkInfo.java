package com.tplink.apps.data.security.norton.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u0019\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\tHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tHÖ\u0001R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/NortonSecurityNetworkInfo;", "Landroid/os/Parcelable;", "", "Lcom/tplink/apps/data/security/norton/model/NetworkEncryption;", "i", "", "other", "", "equals", "", "hashCode", "b", "networkEncryptionList", "c", "", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NortonSecurityNetworkInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NortonSecurityNetworkInfo> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<NetworkEncryption> f29171a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<NortonSecurityNetworkInfo> {
        @NotNull
        /* renamed from: a */
        public final NortonSecurityNetworkInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                arrayList.add(NetworkEncryption.CREATOR.createFromParcel(parcel));
            }
            return new NortonSecurityNetworkInfo(arrayList);
        }

        @NotNull
        /* renamed from: b */
        public final NortonSecurityNetworkInfo[] newArray(int i10) {
            return new NortonSecurityNetworkInfo[i10];
        }
    }

    public NortonSecurityNetworkInfo(@NotNull List<NetworkEncryption> list) {
        f0.p(list, "networkEncryptionList");
        this.f29171a = list;
    }

    public static /* synthetic */ NortonSecurityNetworkInfo d(NortonSecurityNetworkInfo nortonSecurityNetworkInfo, List<NetworkEncryption> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = nortonSecurityNetworkInfo.f29171a;
        }
        return nortonSecurityNetworkInfo.c(list);
    }

    @NotNull
    public final List<NetworkEncryption> b() {
        return this.f29171a;
    }

    @NotNull
    public final NortonSecurityNetworkInfo c(@NotNull List<NetworkEncryption> list) {
        f0.p(list, "networkEncryptionList");
        return new NortonSecurityNetworkInfo(list);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), NortonSecurityNetworkInfo.class)) {
            NortonSecurityNetworkInfo nortonSecurityNetworkInfo = obj instanceof NortonSecurityNetworkInfo ? (NortonSecurityNetworkInfo) obj : null;
            if (nortonSecurityNetworkInfo != null) {
                return (this.f29171a.size() == nortonSecurityNetworkInfo.f29171a.size()) && nortonSecurityNetworkInfo.f29171a.containsAll(this.f29171a);
            }
        }
        return false;
    }

    @NotNull
    public final List<NetworkEncryption> f() {
        return this.f29171a;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f29171a});
    }

    @NotNull
    public final List<NetworkEncryption> i() {
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f29171a) {
            NetworkEncryption networkEncryption = (NetworkEncryption) next;
            if (networkEncryption.i() == EncryptionMode.NONE || networkEncryption.i() == EncryptionMode.WPA3_OWE || networkEncryption.i() == EncryptionMode.WEP) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public String toString() {
        return "NortonSecurityNetworkInfo(networkEncryptionList=" + this.f29171a + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        List<NetworkEncryption> list = this.f29171a;
        parcel.writeInt(list.size());
        for (NetworkEncryption writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }
}
