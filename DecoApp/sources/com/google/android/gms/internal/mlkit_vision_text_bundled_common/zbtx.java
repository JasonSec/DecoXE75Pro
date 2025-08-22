package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbtx {
    private static final zbtv zba = new zbtw();
    private static final zbtv zbb;

    static {
        zbtv zbtv;
        try {
            zbtv = (zbtv) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zbtv = null;
        }
        zbb = zbtv;
    }

    static zbtv zba() {
        zbtv zbtv = zbb;
        if (zbtv != null) {
            return zbtv;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zbtv zbb() {
        return zba;
    }
}
