package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

final class zzfg implements zzgi {
    private static final zzfm zza = new zzfe();
    private final zzfm zzb;

    public zzfg() {
        zzfm zzfm;
        zzfm[] zzfmArr = new zzfm[2];
        zzfmArr[0] = zzdw.zza();
        try {
            zzfm = (zzfm) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            zzfm = zza;
        }
        zzfmArr[1] = zzfm;
        zzff zzff = new zzff(zzfmArr);
        byte[] bArr = zzem.zzd;
        this.zzb = zzff;
    }

    private static boolean zzb(zzfl zzfl) {
        return zzfl.zzc() == 1;
    }

    public final zzgh zza(Class cls) {
        zzfj zzfj;
        zzdp zzdp;
        zzgy zzgy;
        zzfc zzfc;
        zzfu zzfu;
        zzdp zzdp2;
        zzgy zzy;
        zzdp zza2;
        zzgj.zzE(cls);
        zzfl zzb2 = this.zzb.zzb(cls);
        Class<zzed> cls2 = zzed.class;
        if (zzb2.zzb()) {
            if (cls2.isAssignableFrom(cls)) {
                zzy = zzgj.zzA();
                zza2 = zzdr.zzb();
            } else {
                zzy = zzgj.zzy();
                zza2 = zzdr.zza();
            }
            return zzfs.zzc(zzy, zza2, zzb2.zza());
        }
        if (cls2.isAssignableFrom(cls)) {
            boolean zzb3 = zzb(zzb2);
            zzfu = zzfv.zzb();
            zzfc = zzfc.zzd();
            zzgy = zzgj.zzA();
            zzdp = zzb3 ? zzdr.zzb() : null;
            zzfj = zzfk.zzb();
        } else {
            boolean zzb4 = zzb(zzb2);
            zzfu = zzfv.zza();
            zzfc = zzfc.zzc();
            if (zzb4) {
                zzgy = zzgj.zzy();
                zzdp2 = zzdr.zza();
            } else {
                zzgy = zzgj.zzz();
                zzdp2 = null;
            }
            zzfj = zzfk.zza();
        }
        return zzfr.zzl(cls, zzb2, zzfu, zzfc, zzgy, zzdp, zzfj);
    }
}
