package bm;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.contracts.ExperimentalContracts;
import kotlin.contracts.InvocationKind;
import kotlin.internal.ContractsDsl;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ExperimentalContracts
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H'J\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H'J\b\u0010\u0007\u001a\u00020\u0006H'J&\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH'¨\u0006\u000f"}, d2 = {"Lbm/c;", "", "Lbm/f;", "a", "value", "b", "Lbm/g;", "c", "R", "Lkotlin/k;", "lambda", "Lkotlin/contracts/InvocationKind;", "kind", "Lbm/a;", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ContractsDsl
public interface c {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ a a(c cVar, k kVar, InvocationKind invocationKind, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 2) != 0) {
                    invocationKind = InvocationKind.UNKNOWN;
                }
                return cVar.d(kVar, invocationKind);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
        }
    }

    @NotNull
    @ContractsDsl
    f a();

    @NotNull
    @ContractsDsl
    f b(@Nullable Object obj);

    @NotNull
    @ContractsDsl
    g c();

    @NotNull
    @ContractsDsl
    <R> a d(@NotNull k<? extends R> kVar, @NotNull InvocationKind invocationKind);
}
