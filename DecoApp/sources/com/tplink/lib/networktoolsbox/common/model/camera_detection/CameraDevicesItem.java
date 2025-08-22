package com.tplink.lib.networktoolsbox.common.model.camera_detection;

import android.graphics.drawable.Drawable;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "", "ip", "", "mac", "name", "brand", "type", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "getIp", "setIp", "getMac", "setMac", "getName", "setName", "getType", "()Landroid/graphics/drawable/Drawable;", "setType", "(Landroid/graphics/drawable/Drawable;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CameraDevicesItem {
    @Nullable
    private String brand;
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private String f54039ip;
    @NotNull
    private String mac;
    @Nullable
    private String name;
    @NotNull
    private Drawable type;

    public CameraDevicesItem(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Drawable drawable) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(drawable, "type");
        this.f54039ip = str;
        this.mac = str2;
        this.name = str3;
        this.brand = str4;
        this.type = drawable;
    }

    public static /* synthetic */ CameraDevicesItem copy$default(CameraDevicesItem cameraDevicesItem, String str, String str2, String str3, String str4, Drawable drawable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cameraDevicesItem.f54039ip;
        }
        if ((i10 & 2) != 0) {
            str2 = cameraDevicesItem.mac;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = cameraDevicesItem.name;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = cameraDevicesItem.brand;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            drawable = cameraDevicesItem.type;
        }
        return cameraDevicesItem.copy(str, str5, str6, str7, drawable);
    }

    @NotNull
    public final String component1() {
        return this.f54039ip;
    }

    @NotNull
    public final String component2() {
        return this.mac;
    }

    @Nullable
    public final String component3() {
        return this.name;
    }

    @Nullable
    public final String component4() {
        return this.brand;
    }

    @NotNull
    public final Drawable component5() {
        return this.type;
    }

    @NotNull
    public final CameraDevicesItem copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Drawable drawable) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(drawable, "type");
        return new CameraDevicesItem(str, str2, str3, str4, drawable);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraDevicesItem)) {
            return false;
        }
        CameraDevicesItem cameraDevicesItem = (CameraDevicesItem) obj;
        return f0.g(this.f54039ip, cameraDevicesItem.f54039ip) && f0.g(this.mac, cameraDevicesItem.mac) && f0.g(this.name, cameraDevicesItem.name) && f0.g(this.brand, cameraDevicesItem.brand) && f0.g(this.type, cameraDevicesItem.type);
    }

    @Nullable
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getIp() {
        return this.f54039ip;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Drawable getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((this.f54039ip.hashCode() * 31) + this.mac.hashCode()) * 31;
        String str = this.name;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.brand;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.type.hashCode();
    }

    public final void setBrand(@Nullable String str) {
        this.brand = str;
    }

    public final void setIp(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f54039ip = str;
    }

    public final void setMac(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.mac = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setType(@NotNull Drawable drawable) {
        f0.p(drawable, "<set-?>");
        this.type = drawable;
    }

    @NotNull
    public String toString() {
        return "CameraDevicesItem(ip=" + this.f54039ip + ", mac=" + this.mac + ", name=" + this.name + ", brand=" + this.brand + ", type=" + this.type + ')';
    }
}
