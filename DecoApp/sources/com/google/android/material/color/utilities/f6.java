package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f6 {
    private f6() {
    }

    public static Map<Integer, Integer> a(int[] iArr, int i10) {
        Set<Integer> keySet = new QuantizerWu().a(iArr, i10).f23503a.keySet();
        int[] iArr2 = new int[keySet.size()];
        int i11 = 0;
        for (Integer intValue : keySet) {
            iArr2[i11] = intValue.intValue();
            i11++;
        }
        return i6.a(iArr, iArr2, i10);
    }
}
