package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zbud implements zbvv {
    private static final zbud zba = new zbud();

    private zbud() {
    }

    public static zbud zba() {
        return zba;
    }

    public final zbvu zbb(Class cls) {
        Class<zbuk> cls2 = zbuk.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zbvu) zbuk.zbs(cls.asSubclass(cls2)).zbb(3, (Object) null, (Object) null);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zbc(Class cls) {
        return zbuk.class.isAssignableFrom(cls);
    }
}
