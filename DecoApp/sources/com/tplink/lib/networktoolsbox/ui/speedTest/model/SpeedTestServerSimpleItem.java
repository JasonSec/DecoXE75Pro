package com.tplink.lib.networktoolsbox.ui.speedTest.model;

import gb.i;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestServerSimpleItem;", "", "Lgb/i;", "component1", "", "component2", "server", "selected", "copy", "", "toString", "", "hashCode", "other", "equals", "Lgb/i;", "getServer", "()Lgb/i;", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "<init>", "(Lgb/i;Z)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestServerSimpleItem {
    private boolean selected;
    @NotNull
    private final i server;

    public SpeedTestServerSimpleItem(@NotNull i iVar, boolean z10) {
        f0.p(iVar, "server");
        this.server = iVar;
        this.selected = z10;
    }

    public static /* synthetic */ SpeedTestServerSimpleItem copy$default(SpeedTestServerSimpleItem speedTestServerSimpleItem, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = speedTestServerSimpleItem.server;
        }
        if ((i10 & 2) != 0) {
            z10 = speedTestServerSimpleItem.selected;
        }
        return speedTestServerSimpleItem.copy(iVar, z10);
    }

    @NotNull
    public final i component1() {
        return this.server;
    }

    public final boolean component2() {
        return this.selected;
    }

    @NotNull
    public final SpeedTestServerSimpleItem copy(@NotNull i iVar, boolean z10) {
        f0.p(iVar, "server");
        return new SpeedTestServerSimpleItem(iVar, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpeedTestServerSimpleItem)) {
            return false;
        }
        SpeedTestServerSimpleItem speedTestServerSimpleItem = (SpeedTestServerSimpleItem) obj;
        return f0.g(this.server, speedTestServerSimpleItem.server) && this.selected == speedTestServerSimpleItem.selected;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final i getServer() {
        return this.server;
    }

    public int hashCode() {
        int hashCode = this.server.hashCode() * 31;
        boolean z10 = this.selected;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final void setSelected(boolean z10) {
        this.selected = z10;
    }

    @NotNull
    public String toString() {
        return "SpeedTestServerSimpleItem(server=" + this.server + ", selected=" + this.selected + ')';
    }
}
