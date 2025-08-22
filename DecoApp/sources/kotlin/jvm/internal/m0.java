package kotlin.jvm.internal;

import com.tplink.tpresourceupdate.b;
import kotlin.Metadata;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0013\u0010\u0004\u001a\u00020\u0003*\u00028\u0000H$¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0004J\u001f\u0010\r\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\"\u0010\u0015\u001a\u00020\u00038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00168\u0002X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lkotlin/jvm/internal/m0;", "", "T", "", "c", "(Ljava/lang/Object;)I", "spreadArgument", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V", "f", "values", "result", "g", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "I", "size", "b", "()I", "e", "(I)V", "position", "", "[Ljava/lang/Object;", "getSpreads$annotations", "()V", "spreads", "<init>", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public abstract class m0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f92532a;

    /* renamed from: b  reason: collision with root package name */
    private int f92533b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final T[] f92534c;

    public m0(int i10) {
        this.f92532a = i10;
        this.f92534c = new Object[i10];
    }

    private static /* synthetic */ void d() {
    }

    public final void a(@NotNull T t10) {
        f0.p(t10, "spreadArgument");
        T[] tArr = this.f92534c;
        int i10 = this.f92533b;
        this.f92533b = i10 + 1;
        tArr[i10] = t10;
    }

    /* access modifiers changed from: protected */
    public final int b() {
        return this.f92533b;
    }

    /* access modifiers changed from: protected */
    public abstract int c(@NotNull T t10);

    /* access modifiers changed from: protected */
    public final void e(int i10) {
        this.f92533b = i10;
    }

    /* access modifiers changed from: protected */
    public final int f() {
        int i10 = 0;
        kotlin.collections.m0 p10 = new l(0, this.f92532a - 1).iterator();
        while (p10.hasNext()) {
            T t10 = this.f92534c[p10.b()];
            i10 += t10 != null ? c(t10) : 1;
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final T g(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, b.f79973j);
        f0.p(t11, "result");
        kotlin.collections.m0 p10 = new l(0, this.f92532a - 1).iterator();
        int i10 = 0;
        int i11 = 0;
        while (p10.hasNext()) {
            int b10 = p10.b();
            T t12 = this.f92534c[b10];
            if (t12 != null) {
                if (i10 < b10) {
                    int i12 = b10 - i10;
                    System.arraycopy(t10, i10, t11, i11, i12);
                    i11 += i12;
                }
                int c10 = c(t12);
                System.arraycopy(t12, 0, t11, i11, c10);
                i11 += c10;
                i10 = b10 + 1;
            }
        }
        int i13 = this.f92532a;
        if (i10 < i13) {
            System.arraycopy(t10, i10, t11, i11, i13 - i10);
        }
        return t11;
    }
}
