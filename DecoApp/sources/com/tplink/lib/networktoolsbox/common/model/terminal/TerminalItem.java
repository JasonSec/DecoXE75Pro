package com.tplink.lib.networktoolsbox.common.model.terminal;

import android.graphics.drawable.Drawable;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003JI\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/terminal/TerminalItem;", "", "ip", "", "mac", "name", "brand", "typeDrawable", "Landroid/graphics/drawable/Drawable;", "type", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)V", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "getIp", "setIp", "getMac", "setMac", "getName", "setName", "getType", "()I", "setType", "(I)V", "getTypeDrawable", "()Landroid/graphics/drawable/Drawable;", "setTypeDrawable", "(Landroid/graphics/drawable/Drawable;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TerminalItem {
    @Nullable
    private String brand;
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private String f54040ip;
    @NotNull
    private String mac;
    @Nullable
    private String name;
    private int type;
    @NotNull
    private Drawable typeDrawable;

    public TerminalItem(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Drawable drawable, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(drawable, "typeDrawable");
        this.f54040ip = str;
        this.mac = str2;
        this.name = str3;
        this.brand = str4;
        this.typeDrawable = drawable;
        this.type = i10;
    }

    public static /* synthetic */ TerminalItem copy$default(TerminalItem terminalItem, String str, String str2, String str3, String str4, Drawable drawable, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = terminalItem.f54040ip;
        }
        if ((i11 & 2) != 0) {
            str2 = terminalItem.mac;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = terminalItem.name;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = terminalItem.brand;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            drawable = terminalItem.typeDrawable;
        }
        Drawable drawable2 = drawable;
        if ((i11 & 32) != 0) {
            i10 = terminalItem.type;
        }
        return terminalItem.copy(str, str5, str6, str7, drawable2, i10);
    }

    @NotNull
    public final String component1() {
        return this.f54040ip;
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
        return this.typeDrawable;
    }

    public final int component6() {
        return this.type;
    }

    @NotNull
    public final TerminalItem copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Drawable drawable, int i10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(drawable, "typeDrawable");
        return new TerminalItem(str, str2, str3, str4, drawable, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TerminalItem)) {
            return false;
        }
        TerminalItem terminalItem = (TerminalItem) obj;
        return f0.g(this.f54040ip, terminalItem.f54040ip) && f0.g(this.mac, terminalItem.mac) && f0.g(this.name, terminalItem.name) && f0.g(this.brand, terminalItem.brand) && f0.g(this.typeDrawable, terminalItem.typeDrawable) && this.type == terminalItem.type;
    }

    @Nullable
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getIp() {
        return this.f54040ip;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final Drawable getTypeDrawable() {
        return this.typeDrawable;
    }

    public int hashCode() {
        int hashCode = ((this.f54040ip.hashCode() * 31) + this.mac.hashCode()) * 31;
        String str = this.name;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.brand;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((((hashCode2 + i10) * 31) + this.typeDrawable.hashCode()) * 31) + Integer.hashCode(this.type);
    }

    public final void setBrand(@Nullable String str) {
        this.brand = str;
    }

    public final void setIp(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f54040ip = str;
    }

    public final void setMac(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.mac = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setType(int i10) {
        this.type = i10;
    }

    public final void setTypeDrawable(@NotNull Drawable drawable) {
        f0.p(drawable, "<set-?>");
        this.typeDrawable = drawable;
    }

    @NotNull
    public String toString() {
        return "TerminalItem(ip=" + this.f54040ip + ", mac=" + this.mac + ", name=" + this.name + ", brand=" + this.brand + ", typeDrawable=" + this.typeDrawable + ", type=" + this.type + ')';
    }
}
