package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import kotlin.jvm.internal.n;

final class zzcp {
    static int zza(byte[] bArr, int i10, zzco zzco) throws zzeo {
        int zzj = zzj(bArr, i10, zzco);
        int i11 = zzco.zza;
        if (i11 < 0) {
            throw zzeo.zzd();
        } else if (i11 > bArr.length - zzj) {
            throw zzeo.zzg();
        } else if (i11 == 0) {
            zzco.zzc = zzdb.zzb;
            return zzj;
        } else {
            zzco.zzc = zzdb.zzr(bArr, zzj, i11);
            return zzj + i11;
        }
    }

    static int zzb(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 1] & 255) << 8;
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | i11 | (bArr[i10] & 255) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int zzc(zzgh zzgh, byte[] bArr, int i10, int i11, int i12, zzco zzco) throws IOException {
        Object zze = zzgh.zze();
        int zzn = zzn(zze, zzgh, bArr, i10, i11, i12, zzco);
        zzgh.zzf(zze);
        zzco.zzc = zze;
        return zzn;
    }

    static int zzd(zzgh zzgh, byte[] bArr, int i10, int i11, zzco zzco) throws IOException {
        Object zze = zzgh.zze();
        int zzo = zzo(zze, zzgh, bArr, i10, i11, zzco);
        zzgh.zzf(zze);
        zzco.zzc = zze;
        return zzo;
    }

    static int zze(zzgh zzgh, int i10, byte[] bArr, int i11, int i12, zzel zzel, zzco zzco) throws IOException {
        int zzd = zzd(zzgh, bArr, i11, i12, zzco);
        while (true) {
            zzel.add(zzco.zzc);
            if (zzd >= i12) {
                break;
            }
            int zzj = zzj(bArr, zzd, zzco);
            if (i10 != zzco.zza) {
                break;
            }
            zzd = zzd(zzgh, bArr, zzj, i12, zzco);
        }
        return zzd;
    }

    static int zzf(byte[] bArr, int i10, zzel zzel, zzco zzco) throws IOException {
        zzee zzee = (zzee) zzel;
        int zzj = zzj(bArr, i10, zzco);
        int i11 = zzco.zza + zzj;
        while (zzj < i11) {
            zzj = zzj(bArr, zzj, zzco);
            zzee.zzg(zzco.zza);
        }
        if (zzj == i11) {
            return zzj;
        }
        throw zzeo.zzg();
    }

    static int zzg(byte[] bArr, int i10, zzco zzco) throws zzeo {
        int zzj = zzj(bArr, i10, zzco);
        int i11 = zzco.zza;
        if (i11 < 0) {
            throw zzeo.zzd();
        } else if (i11 == 0) {
            zzco.zzc = "";
            return zzj;
        } else {
            zzco.zzc = new String(bArr, zzj, i11, zzem.zzb);
            return zzj + i11;
        }
    }

    static int zzh(byte[] bArr, int i10, zzco zzco) throws zzeo {
        int i11;
        int i12;
        int zzj = zzj(bArr, i10, zzco);
        int i13 = zzco.zza;
        if (i13 < 0) {
            throw zzeo.zzd();
        } else if (i13 == 0) {
            zzco.zzc = "";
            return zzj;
        } else {
            int length = bArr.length;
            int i14 = zzhn.zza;
            if ((zzj | i13 | ((length - zzj) - i13)) >= 0) {
                int i15 = zzj + i13;
                char[] cArr = new char[i13];
                int i16 = 0;
                while (i11 < i15) {
                    byte b10 = bArr[i11];
                    if (!zzhj.zzd(b10)) {
                        break;
                    }
                    zzj = i11 + 1;
                    cArr[i12] = (char) b10;
                    i16 = i12 + 1;
                }
                while (i11 < i15) {
                    int i17 = i11 + 1;
                    byte b11 = bArr[i11];
                    if (zzhj.zzd(b11)) {
                        int i18 = i12 + 1;
                        cArr[i12] = (char) b11;
                        i11 = i17;
                        while (true) {
                            i12 = i18;
                            if (i11 >= i15) {
                                break;
                            }
                            byte b12 = bArr[i11];
                            if (!zzhj.zzd(b12)) {
                                break;
                            }
                            i11++;
                            i18 = i12 + 1;
                            cArr[i12] = (char) b12;
                        }
                    } else if (b11 < -32) {
                        if (i17 < i15) {
                            zzhj.zzc(b11, bArr[i17], cArr, i12);
                            i11 = i17 + 1;
                            i12++;
                        } else {
                            throw zzeo.zzc();
                        }
                    } else if (b11 < -16) {
                        if (i17 < i15 - 1) {
                            int i19 = i17 + 1;
                            zzhj.zzb(b11, bArr[i17], bArr[i19], cArr, i12);
                            i11 = i19 + 1;
                            i12++;
                        } else {
                            throw zzeo.zzc();
                        }
                    } else if (i17 < i15 - 2) {
                        int i20 = i17 + 1;
                        byte b13 = bArr[i17];
                        int i21 = i20 + 1;
                        zzhj.zza(b11, b13, bArr[i20], bArr[i21], cArr, i12);
                        i12 += 2;
                        i11 = i21 + 1;
                    } else {
                        throw zzeo.zzc();
                    }
                }
                zzco.zzc = new String(cArr, 0, i12);
                return i15;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(zzj), Integer.valueOf(i13)}));
        }
    }

    static int zzi(int i10, byte[] bArr, int i11, int i12, zzgz zzgz, zzco zzco) throws zzeo {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                int zzm = zzm(bArr, i11, zzco);
                zzgz.zzj(i10, Long.valueOf(zzco.zzb));
                return zzm;
            } else if (i13 == 1) {
                zzgz.zzj(i10, Long.valueOf(zzq(bArr, i11)));
                return i11 + 8;
            } else if (i13 == 2) {
                int zzj = zzj(bArr, i11, zzco);
                int i14 = zzco.zza;
                if (i14 < 0) {
                    throw zzeo.zzd();
                } else if (i14 <= bArr.length - zzj) {
                    zzgz.zzj(i10, i14 == 0 ? zzdb.zzb : zzdb.zzr(bArr, zzj, i14));
                    return zzj + i14;
                } else {
                    throw zzeo.zzg();
                }
            } else if (i13 == 3) {
                int i15 = (i10 & -8) | 4;
                zzgz zzf = zzgz.zzf();
                int i16 = 0;
                while (true) {
                    if (i11 >= i12) {
                        break;
                    }
                    int zzj2 = zzj(bArr, i11, zzco);
                    int i17 = zzco.zza;
                    i16 = i17;
                    if (i17 == i15) {
                        i11 = zzj2;
                        break;
                    }
                    int zzi = zzi(i16, bArr, zzj2, i12, zzf, zzco);
                    i16 = i17;
                    i11 = zzi;
                }
                if (i11 > i12 || i16 != i15) {
                    throw zzeo.zze();
                }
                zzgz.zzj(i10, zzf);
                return i11;
            } else if (i13 == 5) {
                zzgz.zzj(i10, Integer.valueOf(zzb(bArr, i11)));
                return i11 + 4;
            } else {
                throw zzeo.zzb();
            }
        } else {
            throw zzeo.zzb();
        }
    }

    static int zzj(byte[] bArr, int i10, zzco zzco) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzk(b10, bArr, i11, zzco);
        }
        zzco.zza = b10;
        return i11;
    }

    static int zzk(int i10, byte[] bArr, int i11, zzco zzco) {
        int i12;
        int i13;
        byte b10 = bArr[i11];
        int i14 = i11 + 1;
        int i15 = i10 & 127;
        if (b10 >= 0) {
            i13 = b10 << 7;
        } else {
            int i16 = i15 | ((b10 & n.f92537c) << 7);
            int i17 = i14 + 1;
            byte b11 = bArr[i14];
            if (b11 >= 0) {
                i12 = b11 << BinaryMemcacheOpcodes.APPEND;
            } else {
                i15 = i16 | ((b11 & n.f92537c) << BinaryMemcacheOpcodes.APPEND);
                i14 = i17 + 1;
                byte b12 = bArr[i17];
                if (b12 >= 0) {
                    i13 = b12 << BinaryMemcacheOpcodes.INCREMENTQ;
                } else {
                    i16 = i15 | ((b12 & n.f92537c) << BinaryMemcacheOpcodes.INCREMENTQ);
                    i17 = i14 + 1;
                    byte b13 = bArr[i14];
                    if (b13 >= 0) {
                        i12 = b13 << BinaryMemcacheOpcodes.TOUCH;
                    } else {
                        int i18 = i16 | ((b13 & n.f92537c) << BinaryMemcacheOpcodes.TOUCH);
                        while (true) {
                            int i19 = i17 + 1;
                            if (bArr[i17] < 0) {
                                i17 = i19;
                            } else {
                                zzco.zza = i18;
                                return i19;
                            }
                        }
                    }
                }
            }
            zzco.zza = i16 | i12;
            return i17;
        }
        zzco.zza = i15 | i13;
        return i14;
    }

    static int zzl(int i10, byte[] bArr, int i11, int i12, zzel zzel, zzco zzco) {
        zzee zzee = (zzee) zzel;
        int zzj = zzj(bArr, i11, zzco);
        while (true) {
            zzee.zzg(zzco.zza);
            if (zzj >= i12) {
                break;
            }
            int zzj2 = zzj(bArr, zzj, zzco);
            if (i10 != zzco.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzco);
        }
        return zzj;
    }

    static int zzm(byte[] bArr, int i10, zzco zzco) {
        long j10 = (long) bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zzco.zzb = j10;
            return i11;
        }
        int i12 = i11 + 1;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & n.f92537c)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & n.f92537c)) << i13;
            byte b12 = b11;
            i12 = i14;
            b10 = b12;
        }
        zzco.zzb = j11;
        return i12;
    }

    static int zzn(Object obj, zzgh zzgh, byte[] bArr, int i10, int i11, int i12, zzco zzco) throws IOException {
        int zzc = ((zzfr) zzgh).zzc(obj, bArr, i10, i11, i12, zzco);
        zzco.zzc = obj;
        return zzc;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int zzo(java.lang.Object r6, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco r11) throws java.io.IOException {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = zzk(r9, r8, r0, r11)
            int r9 = r11.zza
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x001e
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x001e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.zzh(r1, r2, r3, r4, r5)
            r11.zzc = r6
            return r9
        L_0x001e:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeo.zzg()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcp.zzo(java.lang.Object, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgh, byte[], int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco):int");
    }

    static int zzp(int i10, byte[] bArr, int i11, int i12, zzco zzco) throws zzeo {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                return zzm(bArr, i11, zzco);
            }
            if (i13 == 1) {
                return i11 + 8;
            }
            if (i13 == 2) {
                return zzj(bArr, i11, zzco) + zzco.zza;
            }
            if (i13 == 3) {
                int i14 = (i10 & -8) | 4;
                int i15 = 0;
                while (i11 < i12) {
                    i11 = zzj(bArr, i11, zzco);
                    i15 = zzco.zza;
                    if (i15 == i14) {
                        break;
                    }
                    i11 = zzp(i15, bArr, i11, i12, zzco);
                }
                if (i11 <= i12 && i15 == i14) {
                    return i11;
                }
                throw zzeo.zze();
            } else if (i13 == 5) {
                return i11 + 4;
            } else {
                throw zzeo.zzb();
            }
        } else {
            throw zzeo.zzb();
        }
    }

    static long zzq(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
