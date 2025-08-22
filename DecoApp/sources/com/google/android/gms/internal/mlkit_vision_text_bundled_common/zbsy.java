package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Comparator;

final class zbsy implements Comparator {
    zbsy() {
    }

    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zbth zbth = (zbth) obj;
        zbth zbth2 = (zbth) obj2;
        zbsx zbsx = new zbsx(zbth);
        zbsx zbsx2 = new zbsx(zbth2);
        while (zbsx.hasNext() && zbsx2.hasNext()) {
            int compareTo = Integer.valueOf(zbsx.zba() & 255).compareTo(Integer.valueOf(zbsx2.zba() & 255));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(zbth.zbd()).compareTo(Integer.valueOf(zbth2.zbd()));
    }
}
