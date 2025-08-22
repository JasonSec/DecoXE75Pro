package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

public class zzdy extends zzdx implements zzfp {
    protected zzdy(zzdz zzdz) {
        super(zzdz);
    }

    /* renamed from: zza */
    public final zzdz zzk() {
        zzed zzi;
        if (!((zzdz) this.zza).zzX()) {
            zzi = this.zza;
        } else {
            ((zzdz) this.zza).zza.zzg();
            zzi = super.zzk();
        }
        return (zzdz) zzi;
    }

    /* access modifiers changed from: protected */
    public final void zzn() {
        super.zzn();
        if (((zzdz) this.zza).zza != zzdt.zzd()) {
            zzdz zzdz = (zzdz) this.zza;
            zzdz.zza = zzdz.zza.clone();
        }
    }
}
