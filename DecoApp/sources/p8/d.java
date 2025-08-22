package p8;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.apps.feature.security.norton.bean.NortonTabEntryType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lp8/d;", "", "", "a", "b", "Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;", "c", "", "d", "name", "icon", "type", "firstAccess", "e", "", "toString", "hashCode", "other", "equals", "I", "i", "()I", "h", "Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;", "j", "()Lcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;", "Z", "g", "()Z", "k", "(Z)V", "<init>", "(IILcom/tplink/apps/feature/security/norton/bean/NortonTabEntryType;Z)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f51321a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51322b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final NortonTabEntryType f51323c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f51324d;

    public d(@StringRes int i10, @DrawableRes int i11, @NotNull NortonTabEntryType nortonTabEntryType, boolean z10) {
        f0.p(nortonTabEntryType, "type");
        this.f51321a = i10;
        this.f51322b = i11;
        this.f51323c = nortonTabEntryType;
        this.f51324d = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, int i11, NortonTabEntryType nortonTabEntryType, boolean z10, int i12, u uVar) {
        this(i10, i11, nortonTabEntryType, (i12 & 8) != 0 ? false : z10);
    }

    public static /* synthetic */ d f(d dVar, int i10, int i11, NortonTabEntryType nortonTabEntryType, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = dVar.f51321a;
        }
        if ((i12 & 2) != 0) {
            i11 = dVar.f51322b;
        }
        if ((i12 & 4) != 0) {
            nortonTabEntryType = dVar.f51323c;
        }
        if ((i12 & 8) != 0) {
            z10 = dVar.f51324d;
        }
        return dVar.e(i10, i11, nortonTabEntryType, z10);
    }

    public final int a() {
        return this.f51321a;
    }

    public final int b() {
        return this.f51322b;
    }

    @NotNull
    public final NortonTabEntryType c() {
        return this.f51323c;
    }

    public final boolean d() {
        return this.f51324d;
    }

    @NotNull
    public final d e(@StringRes int i10, @DrawableRes int i11, @NotNull NortonTabEntryType nortonTabEntryType, boolean z10) {
        f0.p(nortonTabEntryType, "type");
        return new d(i10, i11, nortonTabEntryType, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f51321a == dVar.f51321a && this.f51322b == dVar.f51322b && this.f51323c == dVar.f51323c && this.f51324d == dVar.f51324d;
    }

    public final boolean g() {
        return this.f51324d;
    }

    public final int h() {
        return this.f51322b;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.f51321a) * 31) + Integer.hashCode(this.f51322b)) * 31) + this.f51323c.hashCode()) * 31;
        boolean z10 = this.f51324d;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final int i() {
        return this.f51321a;
    }

    @NotNull
    public final NortonTabEntryType j() {
        return this.f51323c;
    }

    public final void k(boolean z10) {
        this.f51324d = z10;
    }

    @NotNull
    public String toString() {
        return "NortonTabEntry(name=" + this.f51321a + ", icon=" + this.f51322b + ", type=" + this.f51323c + ", firstAccess=" + this.f51324d + ')';
    }
}
