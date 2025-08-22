package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;
import java.util.RandomAccess;

public final class zzbx {
    public static List zza(List list, zzu zzu) {
        return list instanceof RandomAccess ? new zzbu(list, zzu) : new zzbw(list, zzu);
    }
}
