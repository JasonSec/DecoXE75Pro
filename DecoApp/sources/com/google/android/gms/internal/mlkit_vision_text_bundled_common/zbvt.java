package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbvt {
    private static final zbvs zba;
    private static final zbvs zbb = new zbvs();

    static {
        zbvs zbvs;
        try {
            zbvs = (zbvs) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zbvs = null;
        }
        zba = zbvs;
    }

    static zbvs zba() {
        return zba;
    }

    static zbvs zbb() {
        return zbb;
    }
}
