package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbwe {
    private static final zbwd zba;
    private static final zbwd zbb = new zbwd();

    static {
        zbwd zbwd;
        try {
            zbwd = (zbwd) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zbwd = null;
        }
        zba = zbwd;
    }

    static zbwd zba() {
        return zba;
    }

    static zbwd zbb() {
        return zbb;
    }
}
