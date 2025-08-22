package com.google.android.gms.internal.mlkit_vision_text_common;

import com.amazon.identity.auth.device.authorization.n;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.io.UnsupportedEncodingException;

public final class zzrg implements zzqs {
    private final zzmx zza;
    private zzps zzb = new zzps();
    private final int zzc;

    private zzrg(zzmx zzmx, int i10) {
        this.zza = zzmx;
        zzrp.zza();
        this.zzc = i10;
    }

    public static zzqs zzf(zzmx zzmx) {
        return new zzrg(zzmx, 0);
    }

    public static zzqs zzg(zzmx zzmx, int i10) {
        return new zzrg(zzmx, 1);
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzqs zzb(zzmw zzmw) {
        this.zza.zzf(zzmw);
        return this;
    }

    public final zzqs zzc(zzps zzps) {
        this.zzb = zzps;
        return this;
    }

    public final String zzd() {
        zzpu zzf = this.zza.zzj().zzf();
        return (zzf == null || zzab.zzb(zzf.zzk())) ? n.f17574b : (String) Preconditions.checkNotNull(zzf.zzk());
    }

    public final byte[] zze(int i10, boolean z10) {
        this.zzb.zzf(Boolean.valueOf(1 == (i10 ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzi(this.zzb.zzm());
        try {
            zzrp.zza();
            if (i10 == 0) {
                return new JsonDataEncoderBuilder().configureWith(zzkz.zza).ignoreNullValues(true).build().encode(this.zza.zzj()).getBytes("utf-8");
            }
            zzmz zzj = this.zza.zzj();
            zzde zzde = new zzde();
            zzkz.zza.configure(zzde);
            return zzde.zza().zza(zzj);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
