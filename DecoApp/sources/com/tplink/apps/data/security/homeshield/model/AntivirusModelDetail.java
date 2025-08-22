package com.tplink.apps.data.security.homeshield.model;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusModelDetail;", "", "enabled", "", "total", "", "countInRecent7days", "securityEvents", "", "(ZIILjava/util/List;)V", "getCountInRecent7days", "()I", "getEnabled", "()Z", "setEnabled", "(Z)V", "getSecurityEvents", "()Ljava/util/List;", "getTotal", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class AntivirusModelDetail {
    private final int countInRecent7days;
    private boolean enabled;
    @NotNull
    private final List<Integer> securityEvents;
    private final int total;

    @JvmOverloads
    public AntivirusModelDetail() {
        this(false, 0, 0, (List) null, 15, (u) null);
    }

    @JvmOverloads
    public AntivirusModelDetail(boolean z10) {
        this(z10, 0, 0, (List) null, 14, (u) null);
    }

    @JvmOverloads
    public AntivirusModelDetail(boolean z10, int i10) {
        this(z10, i10, 0, (List) null, 12, (u) null);
    }

    @JvmOverloads
    public AntivirusModelDetail(boolean z10, int i10, int i11) {
        this(z10, i10, i11, (List) null, 8, (u) null);
    }

    @JvmOverloads
    public AntivirusModelDetail(boolean z10, int i10, int i11, @NotNull List<Integer> list) {
        f0.p(list, "securityEvents");
        this.enabled = z10;
        this.total = i10;
        this.countInRecent7days = i11;
        this.securityEvents = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AntivirusModelDetail(boolean z10, int i10, int i11, List list, int i12, u uVar) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? new ArrayList() : list);
    }

    public final int getCountInRecent7days() {
        return this.countInRecent7days;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final List<Integer> getSecurityEvents() {
        return this.securityEvents;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setEnabled(boolean z10) {
        this.enabled = z10;
    }
}
