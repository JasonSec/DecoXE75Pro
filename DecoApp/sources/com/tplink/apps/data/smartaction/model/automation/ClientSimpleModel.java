package com.tplink.apps.data.smartaction.model.automation;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/data/smartaction/model/automation/ClientSimpleModel;", "Ljava/io/Serializable;", "mac", "", "iconMarkRes", "", "linkIconRes", "linkTextRes", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getIconMarkRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLinkIconRes", "getLinkTextRes", "getMac", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "smartaction_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ClientSimpleModel implements Serializable {
    @Nullable
    private final Integer iconMarkRes;
    @Nullable
    private final Integer linkIconRes;
    @Nullable
    private final Integer linkTextRes;
    @Nullable
    private final String mac;

    @JvmOverloads
    public ClientSimpleModel() {
        this((String) null, (Integer) null, (Integer) null, (Integer) null, 15, (u) null);
    }

    @JvmOverloads
    public ClientSimpleModel(@Nullable String str) {
        this(str, (Integer) null, (Integer) null, (Integer) null, 14, (u) null);
    }

    @JvmOverloads
    public ClientSimpleModel(@Nullable String str, @Nullable Integer num) {
        this(str, num, (Integer) null, (Integer) null, 12, (u) null);
    }

    @JvmOverloads
    public ClientSimpleModel(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this(str, num, num2, (Integer) null, 8, (u) null);
    }

    @JvmOverloads
    public ClientSimpleModel(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.mac = str;
        this.iconMarkRes = num;
        this.linkIconRes = num2;
        this.linkTextRes = num3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientSimpleModel(String str, Integer num, Integer num2, Integer num3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : num3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(ClientSimpleModel.class, obj.getClass())) {
            return false;
        }
        return f0.g(this.mac, ((ClientSimpleModel) obj).mac);
    }

    @Nullable
    public final Integer getIconMarkRes() {
        return this.iconMarkRes;
    }

    @Nullable
    public final Integer getLinkIconRes() {
        return this.linkIconRes;
    }

    @Nullable
    public final Integer getLinkTextRes() {
        return this.linkTextRes;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        String str = this.mac;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
