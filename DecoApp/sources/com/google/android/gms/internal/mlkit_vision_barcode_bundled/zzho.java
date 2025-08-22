package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public enum zzho {
    DOUBLE(zzhp.DOUBLE, 1),
    FLOAT(zzhp.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(zzhp.BOOLEAN, 0),
    STRING(zzhp.STRING, 2),
    GROUP(r13, 3),
    MESSAGE(r13, 2),
    BYTES(zzhp.BYTE_STRING, 2),
    UINT32(r11, 0),
    ENUM(zzhp.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    private final zzhp zzt;

    private zzho(zzhp zzhp, int i10) {
        this.zzt = zzhp;
    }

    public final zzhp zza() {
        return this.zzt;
    }
}
