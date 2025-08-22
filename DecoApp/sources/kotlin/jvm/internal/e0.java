package kotlin.jvm.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\u0002R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lkotlin/jvm/internal/e0;", "Lkotlin/jvm/internal/m0;", "", "", "i", "value", "Lkotlin/d1;", "h", "j", "d", "[I", "values", "size", "<init>", "(I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class e0 extends m0<int[]> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final int[] f92513d;

    public e0(int i10) {
        super(i10);
        this.f92513d = new int[i10];
    }

    public final void h(int i10) {
        int[] iArr = this.f92513d;
        int b10 = b();
        e(b10 + 1);
        iArr[b10] = i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: i */
    public int c(@NotNull int[] iArr) {
        f0.p(iArr, "<this>");
        return iArr.length;
    }

    @NotNull
    public final int[] j() {
        return (int[]) g(this.f92513d, new int[f()]);
    }
}
