package kotlin.jvm.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0014J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0002R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lkotlin/jvm/internal/m;", "Lkotlin/jvm/internal/m0;", "", "", "i", "", "value", "Lkotlin/d1;", "h", "j", "d", "[Z", "values", "size", "<init>", "(I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class m extends m0<boolean[]> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final boolean[] f92531d;

    public m(int i10) {
        super(i10);
        this.f92531d = new boolean[i10];
    }

    public final void h(boolean z10) {
        boolean[] zArr = this.f92531d;
        int b10 = b();
        e(b10 + 1);
        zArr[b10] = z10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public int c(@NotNull boolean[] zArr) {
        f0.p(zArr, "<this>");
        return zArr.length;
    }

    @NotNull
    public final boolean[] j() {
        return (boolean[]) g(this.f92531d, new boolean[f()]);
    }
}
