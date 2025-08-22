package op;

import kotlin.Metadata;
import org.koin.core.logger.Level;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
public final /* synthetic */ class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f98795a;

    static {
        int[] iArr = new int[Level.values().length];
        f98795a = iArr;
        iArr[Level.DEBUG.ordinal()] = 1;
        iArr[Level.INFO.ordinal()] = 2;
        iArr[Level.ERROR.ordinal()] = 3;
    }
}
