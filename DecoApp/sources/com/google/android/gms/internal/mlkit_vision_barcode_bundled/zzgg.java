package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.constraintlayout.core.motion.utils.v;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import jcifs.smb.e1;

final class zzgg extends zzdb {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, e1.Z2, 377, v.e.f6222z, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    /* access modifiers changed from: private */
    public final zzdb zzd;
    /* access modifiers changed from: private */
    public final zzdb zze;
    private final int zzf;
    private final int zzg;

    private zzgg(zzdb zzdb, zzdb zzdb2) {
        this.zzd = zzdb;
        this.zze = zzdb2;
        int zzd2 = zzdb.zzd();
        this.zzf = zzd2;
        this.zzc = zzd2 + zzdb2.zzd();
        this.zzg = Math.max(zzdb.zzf(), zzdb2.zzf()) + 1;
    }

    private static zzdb zzA(zzdb zzdb, zzdb zzdb2) {
        int zzd2 = zzdb.zzd();
        int zzd3 = zzdb2.zzd();
        byte[] bArr = new byte[(zzd2 + zzd3)];
        zzdb.zzw(bArr, 0, 0, zzd2);
        zzdb2.zzw(bArr, 0, zzd2, zzd3);
        return new zzcy(bArr);
    }

    static int zzc(int i10) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    static zzdb zzz(zzdb zzdb, zzdb zzdb2) {
        if (zzdb2.zzd() == 0) {
            return zzdb;
        }
        if (zzdb.zzd() == 0) {
            return zzdb2;
        }
        int zzd2 = zzdb.zzd() + zzdb2.zzd();
        if (zzd2 < 128) {
            return zzA(zzdb, zzdb2);
        }
        if (zzdb instanceof zzgg) {
            zzgg zzgg = (zzgg) zzdb;
            if (zzgg.zze.zzd() + zzdb2.zzd() < 128) {
                return new zzgg(zzgg.zzd, zzA(zzgg.zze, zzdb2));
            } else if (zzgg.zzd.zzf() > zzgg.zze.zzf() && zzgg.zzg > zzdb2.zzf()) {
                return new zzgg(zzgg.zzd, new zzgg(zzgg.zze, zzdb2));
            }
        }
        return zzd2 >= zzc(Math.max(zzdb.zzf(), zzdb2.zzf()) + 1) ? new zzgg(zzdb, zzdb2) : zzgc.zza(new zzgc((zzgb) null), zzdb, zzdb2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdb)) {
            return false;
        }
        zzdb zzdb = (zzdb) obj;
        if (this.zzc != zzdb.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int zzp = zzp();
        int zzp2 = zzdb.zzp();
        if (zzp != 0 && zzp2 != 0 && zzp != zzp2) {
            return false;
        }
        zzge zzge = new zzge(this, (zzgd) null);
        zzcx zza2 = zzge.next();
        zzge zzge2 = new zzge(zzdb, (zzgd) null);
        zzcx zza3 = zzge2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int zzd2 = zza2.zzd() - i10;
            int zzd3 = zza3.zzd() - i11;
            int min = Math.min(zzd2, zzd3);
            if (!(i10 == 0 ? zza2.zzg(zza3, i11, min) : zza3.zzg(zza2, i10, min))) {
                return false;
            }
            i12 += min;
            int i13 = this.zzc;
            if (i12 < i13) {
                if (min == zzd2) {
                    zza2 = zzge.next();
                    i10 = 0;
                } else {
                    i10 += min;
                }
                if (min == zzd3) {
                    zza3 = zzge2.next();
                    i11 = 0;
                } else {
                    i11 += min;
                }
            } else if (i12 == i13) {
                return true;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public final /* synthetic */ Iterator iterator() {
        return new zzga(this);
    }

    public final byte zza(int i10) {
        zzdb.zzv(i10, this.zzc);
        return zzb(i10);
    }

    /* access modifiers changed from: package-private */
    public final byte zzb(int i10) {
        int i11 = this.zzf;
        return i10 < i11 ? this.zzd.zzb(i10) : this.zze.zzb(i10 - i11);
    }

    public final int zzd() {
        return this.zzc;
    }

    /* access modifiers changed from: protected */
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            this.zzd.zze(bArr, i10, i11, i12);
        } else if (i10 >= i14) {
            this.zze.zze(bArr, i10 - i14, i11, i12);
        } else {
            int i15 = i14 - i10;
            this.zzd.zze(bArr, i10, i11, i15);
            this.zze.zze(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    /* access modifiers changed from: protected */
    public final int zzf() {
        return this.zzg;
    }

    /* access modifiers changed from: protected */
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    /* access modifiers changed from: protected */
    public final int zzi(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzi(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzi(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzi(this.zzd.zzi(i10, i11, i15), 0, i12 - i15);
    }

    /* access modifiers changed from: protected */
    public final int zzj(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzj(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzj(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzj(this.zzd.zzj(i10, i11, i15), 0, i12 - i15);
    }

    public final zzdb zzk(int i10, int i11) {
        int zzo = zzdb.zzo(i10, i11, this.zzc);
        if (zzo == 0) {
            return zzdb.zzb;
        }
        if (zzo == this.zzc) {
            return this;
        }
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzk(i10, i11);
        }
        if (i10 >= i12) {
            return this.zze.zzk(i10 - i12, i11 - i12);
        }
        zzdb zzdb = this.zzd;
        return new zzgg(zzdb.zzk(i10, zzdb.zzd()), this.zze.zzk(0, i11 - this.zzf));
    }

    /* access modifiers changed from: protected */
    public final String zzl(Charset charset) {
        return new String(zzx(), charset);
    }

    /* access modifiers changed from: package-private */
    public final void zzm(zzcr zzcr) throws IOException {
        this.zzd.zzm(zzcr);
        this.zze.zzm(zzcr);
    }

    public final boolean zzn() {
        int zzj = this.zzd.zzj(0, 0, this.zzf);
        zzdb zzdb = this.zze;
        return zzdb.zzj(zzj, 0, zzdb.zzd()) == 0;
    }

    public final zzcw zzq() {
        return new zzga(this);
    }
}
