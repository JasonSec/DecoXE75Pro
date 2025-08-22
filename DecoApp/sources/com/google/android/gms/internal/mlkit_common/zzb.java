package com.google.android.gms.internal.mlkit_common;

public final /* synthetic */ class zzb {
    public static /* synthetic */ void zza(Throwable th2, Throwable th3) {
        Class<Throwable> cls = Throwable.class;
        try {
            cls.getDeclaredMethod("addSuppressed", new Class[]{cls}).invoke(th2, new Object[]{th3});
        } catch (Exception unused) {
        }
    }
}
