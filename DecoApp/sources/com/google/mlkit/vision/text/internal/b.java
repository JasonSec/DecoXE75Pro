package com.google.mlkit.vision.text.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;

@KeepForSdk
public final class b {
    private b() {
    }

    static Feature[] a(TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        if (textRecognizerOptionsInterface.d()) {
            return n.f26460a;
        }
        switch (textRecognizerOptionsInterface.h()) {
            case 2:
                return new Feature[]{n.L};
            case 3:
                return new Feature[]{n.N};
            case 4:
                return new Feature[]{n.O};
            case 5:
                return new Feature[]{n.P};
            case 6:
            case 7:
                return new Feature[]{n.M};
            default:
                return new Feature[]{n.K};
        }
    }
}
