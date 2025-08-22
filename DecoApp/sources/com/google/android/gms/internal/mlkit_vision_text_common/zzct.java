package com.google.android.gms.internal.mlkit_vision_text_common;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

public final class zzct extends zzcu {
    public static int zza(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }
}
