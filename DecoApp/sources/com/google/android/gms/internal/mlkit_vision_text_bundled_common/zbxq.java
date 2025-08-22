package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public enum zbxq {
    DOUBLE(zbxr.DOUBLE, 1),
    FLOAT(zbxr.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(zbxr.BOOLEAN, 0),
    STRING(zbxr.STRING, 2),
    GROUP(r13, 3),
    MESSAGE(r13, 2),
    BYTES(zbxr.BYTE_STRING, 2),
    UINT32(r11, 0),
    ENUM(zbxr.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    private final zbxr zbt;
    private final int zbu;

    private zbxq(zbxr zbxr, int i10) {
        this.zbt = zbxr;
        this.zbu = i10;
    }

    public final int zba() {
        return this.zbu;
    }

    public final zbxr zbb() {
        return this.zbt;
    }
}
