package kotlin;

import com.tplink.tpm5.component.more.optimization.tm.bean.TMScanState;
import gm.l;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a2\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\u00052\n\u0010\b\u001a\u00020\u0005\"\u00020\u0003H\bø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u0002\u000b\n\u0005\b20\u0001\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"", "size", "Lkotlin/Function1;", "Lkotlin/z0;", "init", "Lkotlin/a1;", "a", "(ILgm/l;)[S", "elements", "b", "([S)[S", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class b1 {
    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final short[] a(int i10, l<? super Integer, z0> lVar) {
        f0.p(lVar, TMScanState.INIT);
        short[] sArr = new short[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            sArr[i11] = lVar.invoke(Integer.valueOf(i11)).k0();
        }
        return a1.f(sArr);
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final short[] b(short... sArr) {
        f0.p(sArr, "elements");
        return sArr;
    }
}
