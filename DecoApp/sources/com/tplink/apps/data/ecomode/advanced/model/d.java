package com.tplink.apps.data.ecomode.advanced.model;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/d;", "", "", "a", "b", "c", "startTime", "endTime", "level", "d", "", "toString", "hashCode", "other", "", "equals", "I", "h", "()I", "k", "(I)V", "f", "i", "g", "j", "<init>", "(III)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private int f28234a;

    /* renamed from: b  reason: collision with root package name */
    private int f28235b;

    /* renamed from: c  reason: collision with root package name */
    private int f28236c;

    public d() {
        this(0, 0, 0, 7, (u) null);
    }

    public d(int i10, int i11, int i12) {
        this.f28234a = i10;
        this.f28235b = i11;
        this.f28236c = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, int i11, int i12, int i13, u uVar) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12);
    }

    public static /* synthetic */ d e(d dVar, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = dVar.f28234a;
        }
        if ((i13 & 2) != 0) {
            i11 = dVar.f28235b;
        }
        if ((i13 & 4) != 0) {
            i12 = dVar.f28236c;
        }
        return dVar.d(i10, i11, i12);
    }

    public final int a() {
        return this.f28234a;
    }

    public final int b() {
        return this.f28235b;
    }

    public final int c() {
        return this.f28236c;
    }

    @NotNull
    public final d d(int i10, int i11, int i12) {
        return new d(i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f28234a == dVar.f28234a && this.f28235b == dVar.f28235b && this.f28236c == dVar.f28236c;
    }

    public final int f() {
        return this.f28235b;
    }

    public final int g() {
        return this.f28236c;
    }

    public final int h() {
        return this.f28234a;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f28234a) * 31) + Integer.hashCode(this.f28235b)) * 31) + Integer.hashCode(this.f28236c);
    }

    public final void i(int i10) {
        this.f28235b = i10;
    }

    public final void j(int i10) {
        this.f28236c = i10;
    }

    public final void k(int i10) {
        this.f28234a = i10;
    }

    @NotNull
    public String toString() {
        return "ScheduleBean(startTime=" + this.f28234a + ", endTime=" + this.f28235b + ", level=" + this.f28236c + ')';
    }
}
