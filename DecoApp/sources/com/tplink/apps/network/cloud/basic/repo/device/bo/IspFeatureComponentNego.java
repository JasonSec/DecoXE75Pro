package com.tplink.apps.network.cloud.basic.repo.device.bo;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0002\u0010\u0007J\u001d\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003JE\u0010\r\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/bo/IspFeatureComponentNego;", "", "owner", "Ljava/util/ArrayList;", "Lcom/tplink/apps/network/cloud/basic/repo/device/bo/Component;", "Lkotlin/collections/ArrayList;", "user", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getOwner", "()Ljava/util/ArrayList;", "getUser", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IspFeatureComponentNego {
    @Nullable
    private final ArrayList<Component> owner;
    @Nullable
    private final ArrayList<Component> user;

    @JvmOverloads
    public IspFeatureComponentNego() {
        this((ArrayList) null, (ArrayList) null, 3, (u) null);
    }

    @JvmOverloads
    public IspFeatureComponentNego(@Nullable ArrayList<Component> arrayList) {
        this(arrayList, (ArrayList) null, 2, (u) null);
    }

    @JvmOverloads
    public IspFeatureComponentNego(@Nullable ArrayList<Component> arrayList, @Nullable ArrayList<Component> arrayList2) {
        this.owner = arrayList;
        this.user = arrayList2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IspFeatureComponentNego(ArrayList arrayList, ArrayList arrayList2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : arrayList2);
    }

    public static /* synthetic */ IspFeatureComponentNego copy$default(IspFeatureComponentNego ispFeatureComponentNego, ArrayList<Component> arrayList, ArrayList<Component> arrayList2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = ispFeatureComponentNego.owner;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = ispFeatureComponentNego.user;
        }
        return ispFeatureComponentNego.copy(arrayList, arrayList2);
    }

    @Nullable
    public final ArrayList<Component> component1() {
        return this.owner;
    }

    @Nullable
    public final ArrayList<Component> component2() {
        return this.user;
    }

    @NotNull
    public final IspFeatureComponentNego copy(@Nullable ArrayList<Component> arrayList, @Nullable ArrayList<Component> arrayList2) {
        return new IspFeatureComponentNego(arrayList, arrayList2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IspFeatureComponentNego)) {
            return false;
        }
        IspFeatureComponentNego ispFeatureComponentNego = (IspFeatureComponentNego) obj;
        return f0.g(this.owner, ispFeatureComponentNego.owner) && f0.g(this.user, ispFeatureComponentNego.user);
    }

    @Nullable
    public final ArrayList<Component> getOwner() {
        return this.owner;
    }

    @Nullable
    public final ArrayList<Component> getUser() {
        return this.user;
    }

    public int hashCode() {
        ArrayList<Component> arrayList = this.owner;
        int i10 = 0;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<Component> arrayList2 = this.user;
        if (arrayList2 != null) {
            i10 = arrayList2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "IspFeatureComponentNego(owner=" + this.owner + ", user=" + this.user + ')';
    }
}
