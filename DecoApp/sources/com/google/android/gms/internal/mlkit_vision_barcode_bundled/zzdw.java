package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

final class zzdw implements zzfm {
    private static final zzdw zza = new zzdw();

    private zzdw() {
    }

    public static zzdw zza() {
        return zza;
    }

    public final zzfl zzb(Class cls) {
        Class<zzed> cls2 = zzed.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zzfl) zzed.zzI(cls.asSubclass(cls2)).zzg(3, (Object) null, (Object) null);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zzc(Class cls) {
        return zzed.class.isAssignableFrom(cls);
    }
}
