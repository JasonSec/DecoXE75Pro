package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;

class zzcy extends zzcx {
    protected final byte[] zza;

    zzcy(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdb) || zzd() != ((zzdb) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzcy)) {
            return obj.equals(this);
        }
        zzcy zzcy = (zzcy) obj;
        int zzp = zzp();
        int zzp2 = zzcy.zzp();
        if (zzp == 0 || zzp2 == 0 || zzp == zzp2) {
            return zzg(zzcy, 0, zzd());
        }
        return false;
    }

    public byte zza(int i10) {
        return this.zza[i10];
    }

    /* access modifiers changed from: package-private */
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    /* access modifiers changed from: protected */
    public int zzc() {
        return 0;
    }

    public int zzd() {
        return this.zza.length;
    }

    /* access modifiers changed from: protected */
    public void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, i10, bArr, i11, i12);
    }

    /* access modifiers changed from: package-private */
    public final boolean zzg(zzdb zzdb, int i10, int i11) {
        if (i11 <= zzdb.zzd()) {
            int i12 = i10 + i11;
            if (i12 > zzdb.zzd()) {
                int zzd = zzdb.zzd();
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + zzd);
            } else if (!(zzdb instanceof zzcy)) {
                return zzdb.zzk(i10, i12).equals(zzk(0, i11));
            } else {
                zzcy zzcy = (zzcy) zzdb;
                byte[] bArr = this.zza;
                byte[] bArr2 = zzcy.zza;
                int zzc = zzc() + i11;
                int zzc2 = zzc();
                int zzc3 = zzcy.zzc() + i10;
                while (zzc2 < zzc) {
                    if (bArr[zzc2] != bArr2[zzc3]) {
                        return false;
                    }
                    zzc2++;
                    zzc3++;
                }
                return true;
            }
        } else {
            int zzd2 = zzd();
            throw new IllegalArgumentException("Length too large: " + i11 + zzd2);
        }
    }

    /* access modifiers changed from: protected */
    public final int zzi(int i10, int i11, int i12) {
        return zzem.zzb(i10, this.zza, zzc() + i11, i12);
    }

    /* access modifiers changed from: protected */
    public final int zzj(int i10, int i11, int i12) {
        int zzc = zzc() + i11;
        return zzhn.zzf(i10, this.zza, zzc, i12 + zzc);
    }

    public final zzdb zzk(int i10, int i11) {
        int zzo = zzdb.zzo(i10, i11, zzd());
        return zzo == 0 ? zzdb.zzb : new zzcv(this.zza, zzc() + i10, zzo);
    }

    /* access modifiers changed from: protected */
    public final String zzl(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    /* access modifiers changed from: package-private */
    public final void zzm(zzcr zzcr) throws IOException {
        ((zzdg) zzcr).zzc(this.zza, zzc(), zzd());
    }

    public final boolean zzn() {
        int zzc = zzc();
        return zzhn.zzh(this.zza, zzc, zzd() + zzc);
    }
}
