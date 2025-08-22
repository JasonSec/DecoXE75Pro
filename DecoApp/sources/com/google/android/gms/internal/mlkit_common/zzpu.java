package com.google.android.gms.internal.mlkit_common;

import com.amazon.identity.auth.device.authorization.n;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.io.UnsupportedEncodingException;

public final class zzpu implements zzpi {
    private final zzlg zza;
    private zzod zzb = new zzod();

    private zzpu(zzlg zzlg, int i10) {
        this.zza = zzlg;
        zzqf.zza();
    }

    public static zzpi zzf(zzlg zzlg) {
        return new zzpu(zzlg, 0);
    }

    public static zzpi zzg() {
        return new zzpu(new zzlg(), 0);
    }

    public final zzpi zza(zzlf zzlf) {
        this.zza.zzf(zzlf);
        return this;
    }

    public final zzpi zzb(zzlm zzlm) {
        this.zza.zzi(zzlm);
        return this;
    }

    public final zzpi zzc(zzod zzod) {
        this.zzb = zzod;
        return this;
    }

    public final String zzd() {
        zzof zzf = this.zza.zzk().zzf();
        return (zzf == null || zzag.zzc(zzf.zzk())) ? n.f17574b : (String) Preconditions.checkNotNull(zzf.zzk());
    }

    public final byte[] zze(int i10, boolean z10) {
        this.zzb.zzf(Boolean.valueOf(1 == (i10 ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzj(this.zzb.zzm());
        try {
            zzqf.zza();
            if (i10 == 0) {
                return new JsonDataEncoderBuilder().configureWith(zzjj.zza).ignoreNullValues(true).build().encode(this.zza.zzk()).getBytes("utf-8");
            }
            zzli zzk = this.zza.zzk();
            zzbs zzbs = new zzbs();
            zzjj.zza.configure(zzbs);
            return zzbs.zza().zza(zzk);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
