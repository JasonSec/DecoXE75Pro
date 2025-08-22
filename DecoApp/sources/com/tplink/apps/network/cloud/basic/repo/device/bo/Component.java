package com.tplink.apps.network.cloud.basic.repo.device.bo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\n\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/Component;", "", "type", "", "version", "lock", "(SSLjava/lang/Short;)V", "getLock", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getType", "()S", "getVersion", "component1", "component2", "component3", "copy", "(SSLjava/lang/Short;)Lcom/tplink/apps/network/cloud/basic/repo/device/bo/Component;", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Component {
    @SerializedName("lock")
    @Nullable
    private final Short lock;
    @SerializedName("id")
    private final short type;
    @SerializedName("ver_code")
    private final short version;

    @JvmOverloads
    public Component() {
        this(0, 0, (Short) null, 7, (u) null);
    }

    @JvmOverloads
    public Component(short s10) {
        this(s10, 0, (Short) null, 6, (u) null);
    }

    @JvmOverloads
    public Component(short s10, short s11) {
        this(s10, s11, (Short) null, 4, (u) null);
    }

    @JvmOverloads
    public Component(short s10, short s11, @Nullable Short sh2) {
        this.type = s10;
        this.version = s11;
        this.lock = sh2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Component(short s10, short s11, Short sh2, int i10, u uVar) {
        this((i10 & 1) != 0 ? 0 : s10, (i10 & 2) != 0 ? 0 : s11, (i10 & 4) != 0 ? null : sh2);
    }

    public static /* synthetic */ Component copy$default(Component component, short s10, short s11, Short sh2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            s10 = component.type;
        }
        if ((i10 & 2) != 0) {
            s11 = component.version;
        }
        if ((i10 & 4) != 0) {
            sh2 = component.lock;
        }
        return component.copy(s10, s11, sh2);
    }

    public final short component1() {
        return this.type;
    }

    public final short component2() {
        return this.version;
    }

    @Nullable
    public final Short component3() {
        return this.lock;
    }

    @NotNull
    public final Component copy(short s10, short s11, @Nullable Short sh2) {
        return new Component(s10, s11, sh2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Component)) {
            return false;
        }
        Component component = (Component) obj;
        return this.type == component.type && this.version == component.version && f0.g(this.lock, component.lock);
    }

    @Nullable
    public final Short getLock() {
        return this.lock;
    }

    public final short getType() {
        return this.type;
    }

    public final short getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = ((Short.hashCode(this.type) * 31) + Short.hashCode(this.version)) * 31;
        Short sh2 = this.lock;
        return hashCode + (sh2 == null ? 0 : sh2.hashCode());
    }

    @NotNull
    public String toString() {
        return "Component(type=" + this.type + ", version=" + this.version + ", lock=" + this.lock + ')';
    }
}
