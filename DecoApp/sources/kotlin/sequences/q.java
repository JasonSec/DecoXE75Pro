package kotlin.sequences;

import gm.p;
import java.util.Iterator;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\u001aO\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002/\b\u0001\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002/\b\u0001\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0010\"\u0018\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0010\"\u0018\u0010\u0014\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010\"\u0018\u0010\u0016\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010\"\u0018\u0010\u0018\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010\"\u0018\u0010\u001a\u001a\u00060\u000ej\u0002`\u000f8\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010*\f\b\u0002\u0010\u001b\"\u00020\u000e2\u00020\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"T", "Lkotlin/Function2;", "Lkotlin/sequences/o;", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlin/sequences/m;", "b", "(Lgm/p;)Lkotlin/sequences/m;", "", "a", "(Lgm/p;)Ljava/util/Iterator;", "", "Lkotlin/sequences/State;", "I", "State_NotReady", "State_ManyNotReady", "c", "State_ManyReady", "d", "State_Ready", "e", "State_Done", "f", "State_Failed", "State", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/sequences/SequencesKt")
class q {

    /* renamed from: a  reason: collision with root package name */
    private static final int f92805a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final int f92806b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f92807c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final int f92808d = 3;

    /* renamed from: e  reason: collision with root package name */
    private static final int f92809e = 4;

    /* renamed from: f  reason: collision with root package name */
    private static final int f92810f = 5;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements m<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f92811a;

        public a(p pVar) {
            this.f92811a = pVar;
        }

        @NotNull
        public Iterator<T> iterator() {
            return q.a(this.f92811a);
        }
    }

    @NotNull
    @SinceKotlin(version = "1.3")
    public static <T> Iterator<T> a(@NotNull @BuilderInference p<? super o<? super T>, ? super c<? super d1>, ? extends Object> pVar) {
        f0.p(pVar, "block");
        n nVar = new n();
        nVar.h(IntrinsicsKt__IntrinsicsJvmKt.c(pVar, nVar, nVar));
        return nVar;
    }

    @NotNull
    @SinceKotlin(version = "1.3")
    public static <T> m<T> b(@NotNull @BuilderInference p<? super o<? super T>, ? super c<? super d1>, ? extends Object> pVar) {
        f0.p(pVar, "block");
        return new a(pVar);
    }
}
