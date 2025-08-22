package w3;

import com.lzf.easyfloat.enums.ShowPattern;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final /* synthetic */ class b {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f35175a;

    static {
        int[] iArr = new int[ShowPattern.values().length];
        f35175a = iArr;
        iArr[ShowPattern.CURRENT_ACTIVITY.ordinal()] = 1;
        iArr[ShowPattern.FOREGROUND.ordinal()] = 2;
        iArr[ShowPattern.BACKGROUND.ordinal()] = 3;
        iArr[ShowPattern.ALL_TIME.ordinal()] = 4;
    }
}
