package com.tplink.apps.data.advanced.more.mountingguide.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/data/advanced/more/mountingguide/model/a;", "", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "a", "", "b", "c", "deviceType", "title", "background", "d", "", "toString", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "g", "()Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "j", "(Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;)V", "I", "h", "()I", "k", "(I)V", "f", "i", "<init>", "(Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;II)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private DeviceMountPlace f28171a;

    /* renamed from: b  reason: collision with root package name */
    private int f28172b;

    /* renamed from: c  reason: collision with root package name */
    private int f28173c;

    public a(@NotNull DeviceMountPlace deviceMountPlace, @StringRes int i10, @DrawableRes int i11) {
        f0.p(deviceMountPlace, "deviceType");
        this.f28171a = deviceMountPlace;
        this.f28172b = i10;
        this.f28173c = i11;
    }

    public static /* synthetic */ a e(a aVar, DeviceMountPlace deviceMountPlace, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            deviceMountPlace = aVar.f28171a;
        }
        if ((i12 & 2) != 0) {
            i10 = aVar.f28172b;
        }
        if ((i12 & 4) != 0) {
            i11 = aVar.f28173c;
        }
        return aVar.d(deviceMountPlace, i10, i11);
    }

    @NotNull
    public final DeviceMountPlace a() {
        return this.f28171a;
    }

    public final int b() {
        return this.f28172b;
    }

    public final int c() {
        return this.f28173c;
    }

    @NotNull
    public final a d(@NotNull DeviceMountPlace deviceMountPlace, @StringRes int i10, @DrawableRes int i11) {
        f0.p(deviceMountPlace, "deviceType");
        return new a(deviceMountPlace, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28171a == aVar.f28171a && this.f28172b == aVar.f28172b && this.f28173c == aVar.f28173c;
    }

    public final int f() {
        return this.f28173c;
    }

    @NotNull
    public final DeviceMountPlace g() {
        return this.f28171a;
    }

    public final int h() {
        return this.f28172b;
    }

    public int hashCode() {
        return (((this.f28171a.hashCode() * 31) + Integer.hashCode(this.f28172b)) * 31) + Integer.hashCode(this.f28173c);
    }

    public final void i(int i10) {
        this.f28173c = i10;
    }

    public final void j(@NotNull DeviceMountPlace deviceMountPlace) {
        f0.p(deviceMountPlace, "<set-?>");
        this.f28171a = deviceMountPlace;
    }

    public final void k(int i10) {
        this.f28172b = i10;
    }

    @NotNull
    public String toString() {
        return "MountPlaceBean(deviceType=" + this.f28171a + ", title=" + this.f28172b + ", background=" + this.f28173c + ')';
    }
}
