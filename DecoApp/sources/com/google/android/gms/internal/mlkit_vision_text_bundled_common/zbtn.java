package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;

public final class zbtn extends IOException {
    zbtn() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zbtn(String str, Throwable th2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th2);
    }

    zbtn(Throwable th2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
    }
}
