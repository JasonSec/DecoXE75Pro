package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public enum zbux {
    VOID(Void.class, Void.class, (Class) null),
    INT(r1, Integer.class, 0),
    LONG(Long.TYPE, Long.class, 0L),
    FLOAT(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.TYPE, Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.TYPE, Boolean.class, Boolean.FALSE),
    STRING(String.class, String.class, ""),
    BYTE_STRING(zbth.class, zbth.class, zbth.zbb),
    ENUM(r1, Integer.class, (Class) null),
    MESSAGE(Object.class, Object.class, (Class) null);
    
    private final Class zbl;
    private final Class zbm;
    private final Object zbn;

    private zbux(Class cls, Class cls2, Object obj) {
        this.zbl = cls;
        this.zbm = cls2;
        this.zbn = obj;
    }

    public final Class zba() {
        return this.zbm;
    }
}
