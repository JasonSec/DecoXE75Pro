package com.tplink.apps.network.kasa.base.devices;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import ob.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u00012\u00020\u0002:\u0001\u000fB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\u000eJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/kasa/base/devices/BleDimmableSmartSwitch;", "Lcom/tplink/apps/network/kasa/base/devices/Device;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", "flags", "Lkotlin/d1;", "writeToParcel", "describeContents", "", "model", "<init>", "(Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "kasa_release"}, k = 1, mv = {1, 7, 1})
public final class BleDimmableSmartSwitch extends Device implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((u) null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/network/kasa/base/devices/BleDimmableSmartSwitch$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/apps/network/kasa/base/devices/BleDimmableSmartSwitch;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tplink/apps/network/kasa/base/devices/BleDimmableSmartSwitch;", "kasa_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CREATOR implements Parcelable.Creator<BleDimmableSmartSwitch> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(u uVar) {
            this();
        }

        @NotNull
        public BleDimmableSmartSwitch createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new BleDimmableSmartSwitch(parcel);
        }

        @NotNull
        public BleDimmableSmartSwitch[] newArray(int i10) {
            return new BleDimmableSmartSwitch[i10];
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public BleDimmableSmartSwitch(@NotNull Parcel parcel) {
        this(a.e.f49635i);
        f0.p(parcel, "parcel");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BleDimmableSmartSwitch(@org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.f0.p(r11, r0)
            java.lang.String r2 = "Smart Wi-Fi Dimmer"
            java.lang.String r4 = "IOT.SMARTPLUGSWITCH"
            java.lang.Class<com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitch> r0 = com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitch.class
            java.lang.String r5 = r0.getName()
            java.lang.String r0 = "TPDimmableSmartSwitch::class.java.name"
            kotlin.jvm.internal.f0.o(r5, r0)
            r6 = 0
            r7 = 0
            r8 = 48
            r9 = 0
            r1 = r10
            r3 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.devices.BleDimmableSmartSwitch.<init>(java.lang.String):void");
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "parcel");
    }
}
