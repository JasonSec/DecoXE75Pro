package p8;

import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lp8/b;", "", "Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderType;", "a", "Lp8/c;", "b", "type", "item", "c", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderType;", "f", "()Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderType;", "Lp8/c;", "e", "()Lp8/c;", "<init>", "(Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderType;Lp8/c;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final NortonSecurityViewHolderType f51315a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f51316b;

    public b(@NotNull NortonSecurityViewHolderType nortonSecurityViewHolderType, @NotNull c cVar) {
        f0.p(nortonSecurityViewHolderType, "type");
        f0.p(cVar, "item");
        this.f51315a = nortonSecurityViewHolderType;
        this.f51316b = cVar;
    }

    public static /* synthetic */ b d(b bVar, NortonSecurityViewHolderType nortonSecurityViewHolderType, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityViewHolderType = bVar.f51315a;
        }
        if ((i10 & 2) != 0) {
            cVar = bVar.f51316b;
        }
        return bVar.c(nortonSecurityViewHolderType, cVar);
    }

    @NotNull
    public final NortonSecurityViewHolderType a() {
        return this.f51315a;
    }

    @NotNull
    public final c b() {
        return this.f51316b;
    }

    @NotNull
    public final b c(@NotNull NortonSecurityViewHolderType nortonSecurityViewHolderType, @NotNull c cVar) {
        f0.p(nortonSecurityViewHolderType, "type");
        f0.p(cVar, "item");
        return new b(nortonSecurityViewHolderType, cVar);
    }

    @NotNull
    public final c e() {
        return this.f51316b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f51315a == bVar.f51315a && f0.g(this.f51316b, bVar.f51316b);
    }

    @NotNull
    public final NortonSecurityViewHolderType f() {
        return this.f51315a;
    }

    public int hashCode() {
        return (this.f51315a.hashCode() * 31) + this.f51316b.hashCode();
    }

    @NotNull
    public String toString() {
        return "NortonSecurityBean(type=" + this.f51315a + ", item=" + this.f51316b + ')';
    }
}
