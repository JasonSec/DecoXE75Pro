package com.google.android.gms.internal.play_billing;

final class zzcx implements zzdq {
    private static final zzdd zza = new zzcv();
    private final zzdd zzb;

    public zzcx() {
        zzdd zzdd;
        zzdd[] zzddArr = new zzdd[2];
        zzddArr[0] = zzbw.zza();
        try {
            zzdd = (zzdd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            zzdd = zza;
        }
        zzddArr[1] = zzdd;
        zzcw zzcw = new zzcw(zzddArr);
        byte[] bArr = zzcg.zzd;
        this.zzb = zzcw;
    }

    private static boolean zzb(zzdc zzdc) {
        return zzdc.zzc() + -1 != 1;
    }

    public final zzdp zza(Class cls) {
        zzda zzda;
        zzbo zzbo;
        zzeg zzeg;
        zzct zzct;
        zzdk zzdk;
        zzeg zzy;
        zzbo zza2;
        zzdr.zzC(cls);
        zzdc zzb2 = this.zzb.zzb(cls);
        Class<zzcb> cls2 = zzcb.class;
        if (zzb2.zzb()) {
            if (cls2.isAssignableFrom(cls)) {
                zzy = zzdr.zzz();
                zza2 = zzbq.zzb();
            } else {
                zzy = zzdr.zzy();
                zza2 = zzbq.zza();
            }
            return zzdj.zzc(zzy, zza2, zzb2.zza());
        }
        if (cls2.isAssignableFrom(cls)) {
            boolean zzb3 = zzb(zzb2);
            zzdk = zzdl.zzb();
            zzct = zzct.zzd();
            zzeg = zzdr.zzz();
            zzbo = zzb3 ? zzbq.zzb() : null;
            zzda = zzdb.zzb();
        } else {
            boolean zzb4 = zzb(zzb2);
            zzdk = zzdl.zza();
            zzct = zzct.zzc();
            zzeg = zzdr.zzy();
            zzbo = zzb4 ? zzbq.zza() : null;
            zzda = zzdb.zza();
        }
        return zzdi.zzl(cls, zzb2, zzdk, zzct, zzeg, zzbo, zzda);
    }
}
