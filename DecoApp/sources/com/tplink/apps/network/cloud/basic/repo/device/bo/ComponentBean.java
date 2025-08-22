package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\n\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/ComponentBean;", "", "type", "", "version", "lock", "(SSS)V", "getLock", "()S", "getType", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComponentBean {
    private final short lock;
    @SerializedName(alternate = {"id"}, value = "type")
    private final short type;
    @SerializedName(alternate = {"ver_code"}, value = "version")
    private final short version;

    @JvmOverloads
    public ComponentBean() {
        this(0, 0, 0, 7, (u) null);
    }

    @JvmOverloads
    public ComponentBean(short s10) {
        this(s10, 0, 0, 6, (u) null);
    }

    @JvmOverloads
    public ComponentBean(short s10, short s11) {
        this(s10, s11, 0, 4, (u) null);
    }

    @JvmOverloads
    public ComponentBean(short s10, short s11, short s12) {
        this.type = s10;
        this.version = s11;
        this.lock = s12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComponentBean(short s10, short s11, short s12, int i10, u uVar) {
        this((i10 & 1) != 0 ? 0 : s10, (i10 & 2) != 0 ? 0 : s11, (i10 & 4) != 0 ? 0 : s12);
    }

    public static /* synthetic */ ComponentBean copy$default(ComponentBean componentBean, short s10, short s11, short s12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            s10 = componentBean.type;
        }
        if ((i10 & 2) != 0) {
            s11 = componentBean.version;
        }
        if ((i10 & 4) != 0) {
            s12 = componentBean.lock;
        }
        return componentBean.copy(s10, s11, s12);
    }

    public final short component1() {
        return this.type;
    }

    public final short component2() {
        return this.version;
    }

    public final short component3() {
        return this.lock;
    }

    @NotNull
    public final ComponentBean copy(short s10, short s11, short s12) {
        return new ComponentBean(s10, s11, s12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentBean)) {
            return false;
        }
        ComponentBean componentBean = (ComponentBean) obj;
        return this.type == componentBean.type && this.version == componentBean.version && this.lock == componentBean.lock;
    }

    public final short getLock() {
        return this.lock;
    }

    public final short getType() {
        return this.type;
    }

    public final short getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((Short.hashCode(this.type) * 31) + Short.hashCode(this.version)) * 31) + Short.hashCode(this.lock);
    }

    @NotNull
    public String toString() {
        return "ComponentBean(type=" + this.type + ", version=" + this.version + ", lock=" + this.lock + ')';
    }
}
