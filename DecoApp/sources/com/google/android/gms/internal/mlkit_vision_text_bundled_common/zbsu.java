package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import kotlin.jvm.internal.n;

final class zbsu {
    static int zba(byte[] bArr, int i10, zbst zbst) throws zbuw {
        int zbj = zbj(bArr, i10, zbst);
        int i11 = zbst.zba;
        if (i11 < 0) {
            throw zbuw.zbd();
        } else if (i11 > bArr.length - zbj) {
            throw zbuw.zbg();
        } else if (i11 == 0) {
            zbst.zbc = zbth.zbb;
            return zbj;
        } else {
            zbst.zbc = zbth.zbl(bArr, zbj, i11);
            return zbj + i11;
        }
    }

    static int zbb(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 1] & 255) << 8;
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | i11 | (bArr[i10] & 255) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int zbc(zbwj zbwj, byte[] bArr, int i10, int i11, int i12, zbst zbst) throws IOException {
        Object zbe = zbwj.zbe();
        int zbn = zbn(zbe, zbwj, bArr, i10, i11, i12, zbst);
        zbwj.zbf(zbe);
        zbst.zbc = zbe;
        return zbn;
    }

    static int zbd(zbwj zbwj, byte[] bArr, int i10, int i11, zbst zbst) throws IOException {
        Object zbe = zbwj.zbe();
        int zbo = zbo(zbe, zbwj, bArr, i10, i11, zbst);
        zbwj.zbf(zbe);
        zbst.zbc = zbe;
        return zbo;
    }

    static int zbe(zbwj zbwj, int i10, byte[] bArr, int i11, int i12, zbut zbut, zbst zbst) throws IOException {
        int zbd = zbd(zbwj, bArr, i11, i12, zbst);
        while (true) {
            zbut.add(zbst.zbc);
            if (zbd >= i12) {
                break;
            }
            int zbj = zbj(bArr, zbd, zbst);
            if (i10 != zbst.zba) {
                break;
            }
            zbd = zbd(zbwj, bArr, zbj, i12, zbst);
        }
        return zbd;
    }

    static int zbf(byte[] bArr, int i10, zbut zbut, zbst zbst) throws IOException {
        zbul zbul = (zbul) zbut;
        int zbj = zbj(bArr, i10, zbst);
        int i11 = zbst.zba + zbj;
        while (zbj < i11) {
            zbj = zbj(bArr, zbj, zbst);
            zbul.zbg(zbst.zba);
        }
        if (zbj == i11) {
            return zbj;
        }
        throw zbuw.zbg();
    }

    static int zbg(byte[] bArr, int i10, zbst zbst) throws zbuw {
        int zbj = zbj(bArr, i10, zbst);
        int i11 = zbst.zba;
        if (i11 < 0) {
            throw zbuw.zbd();
        } else if (i11 == 0) {
            zbst.zbc = "";
            return zbj;
        } else {
            zbst.zbc = new String(bArr, zbj, i11, zbuu.zbb);
            return zbj + i11;
        }
    }

    static int zbh(byte[] bArr, int i10, zbst zbst) throws zbuw {
        int i11;
        int i12;
        int zbj = zbj(bArr, i10, zbst);
        int i13 = zbst.zba;
        if (i13 < 0) {
            throw zbuw.zbd();
        } else if (i13 == 0) {
            zbst.zbc = "";
            return zbj;
        } else {
            int i14 = zbxp.zba;
            int length = bArr.length;
            if ((((length - zbj) - i13) | zbj | i13) >= 0) {
                int i15 = zbj + i13;
                char[] cArr = new char[i13];
                int i16 = 0;
                while (i11 < i15) {
                    byte b10 = bArr[i11];
                    if (!zbxl.zbd(b10)) {
                        break;
                    }
                    zbj = i11 + 1;
                    cArr[i12] = (char) b10;
                    i16 = i12 + 1;
                }
                while (i11 < i15) {
                    int i17 = i11 + 1;
                    byte b11 = bArr[i11];
                    if (zbxl.zbd(b11)) {
                        int i18 = i12 + 1;
                        cArr[i12] = (char) b11;
                        i11 = i17;
                        while (true) {
                            i12 = i18;
                            if (i11 >= i15) {
                                break;
                            }
                            byte b12 = bArr[i11];
                            if (!zbxl.zbd(b12)) {
                                break;
                            }
                            i11++;
                            i18 = i12 + 1;
                            cArr[i12] = (char) b12;
                        }
                    } else if (b11 < -32) {
                        if (i17 < i15) {
                            zbxl.zbc(b11, bArr[i17], cArr, i12);
                            i11 = i17 + 1;
                            i12++;
                        } else {
                            throw zbuw.zbc();
                        }
                    } else if (b11 < -16) {
                        if (i17 < i15 - 1) {
                            int i19 = i17 + 1;
                            zbxl.zbb(b11, bArr[i17], bArr[i19], cArr, i12);
                            i11 = i19 + 1;
                            i12++;
                        } else {
                            throw zbuw.zbc();
                        }
                    } else if (i17 < i15 - 2) {
                        int i20 = i17 + 1;
                        byte b13 = bArr[i17];
                        int i21 = i20 + 1;
                        zbxl.zba(b11, b13, bArr[i20], bArr[i21], cArr, i12);
                        i12 += 2;
                        i11 = i21 + 1;
                    } else {
                        throw zbuw.zbc();
                    }
                }
                zbst.zbc = new String(cArr, 0, i12);
                return i15;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(zbj), Integer.valueOf(i13)}));
        }
    }

    static int zbi(int i10, byte[] bArr, int i11, int i12, zbxb zbxb, zbst zbst) throws zbuw {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                int zbm = zbm(bArr, i11, zbst);
                zbxb.zbj(i10, Long.valueOf(zbst.zbb));
                return zbm;
            } else if (i13 == 1) {
                zbxb.zbj(i10, Long.valueOf(zbq(bArr, i11)));
                return i11 + 8;
            } else if (i13 == 2) {
                int zbj = zbj(bArr, i11, zbst);
                int i14 = zbst.zba;
                if (i14 < 0) {
                    throw zbuw.zbd();
                } else if (i14 <= bArr.length - zbj) {
                    zbxb.zbj(i10, i14 == 0 ? zbth.zbb : zbth.zbl(bArr, zbj, i14));
                    return zbj + i14;
                } else {
                    throw zbuw.zbg();
                }
            } else if (i13 == 3) {
                int i15 = (i10 & -8) | 4;
                zbxb zbf = zbxb.zbf();
                int i16 = 0;
                while (true) {
                    if (i11 >= i12) {
                        break;
                    }
                    int zbj2 = zbj(bArr, i11, zbst);
                    int i17 = zbst.zba;
                    i16 = i17;
                    if (i17 == i15) {
                        i11 = zbj2;
                        break;
                    }
                    int zbi = zbi(i16, bArr, zbj2, i12, zbf, zbst);
                    i16 = i17;
                    i11 = zbi;
                }
                if (i11 > i12 || i16 != i15) {
                    throw zbuw.zbe();
                }
                zbxb.zbj(i10, zbf);
                return i11;
            } else if (i13 == 5) {
                zbxb.zbj(i10, Integer.valueOf(zbb(bArr, i11)));
                return i11 + 4;
            } else {
                throw zbuw.zbb();
            }
        } else {
            throw zbuw.zbb();
        }
    }

    static int zbj(byte[] bArr, int i10, zbst zbst) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zbk(b10, bArr, i11, zbst);
        }
        zbst.zba = b10;
        return i11;
    }

    static int zbk(int i10, byte[] bArr, int i11, zbst zbst) {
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
                                zbst.zba = i18;
                                return i19;
                            }
                        }
                    }
                }
            }
            zbst.zba = i16 | i12;
            return i17;
        }
        zbst.zba = i15 | i13;
        return i14;
    }

    static int zbl(int i10, byte[] bArr, int i11, int i12, zbut zbut, zbst zbst) {
        zbul zbul = (zbul) zbut;
        int zbj = zbj(bArr, i11, zbst);
        while (true) {
            zbul.zbg(zbst.zba);
            if (zbj >= i12) {
                break;
            }
            int zbj2 = zbj(bArr, zbj, zbst);
            if (i10 != zbst.zba) {
                break;
            }
            zbj = zbj(bArr, zbj2, zbst);
        }
        return zbj;
    }

    static int zbm(byte[] bArr, int i10, zbst zbst) {
        long j10 = (long) bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zbst.zbb = j10;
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
        zbst.zbb = j11;
        return i12;
    }

    static int zbn(Object obj, zbwj zbwj, byte[] bArr, int i10, int i11, int i12, zbst zbst) throws IOException {
        int zbc = ((zbwa) zbwj).zbc(obj, bArr, i10, i11, i12, zbst);
        zbst.zbc = obj;
        return zbc;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int zbo(java.lang.Object r6, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst r11) throws java.io.IOException {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = zbk(r9, r8, r0, r11)
            int r9 = r11.zba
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
            r0.zbh(r1, r2, r3, r4, r5)
            r11.zbc = r6
            return r9
        L_0x001e:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw r6 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuw.zbg()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsu.zbo(java.lang.Object, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwj, byte[], int, int, com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbst):int");
    }

    static int zbp(int i10, byte[] bArr, int i11, int i12, zbst zbst) throws zbuw {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                return zbm(bArr, i11, zbst);
            }
            if (i13 == 1) {
                return i11 + 8;
            }
            if (i13 == 2) {
                return zbj(bArr, i11, zbst) + zbst.zba;
            }
            if (i13 == 3) {
                int i14 = (i10 & -8) | 4;
                int i15 = 0;
                while (i11 < i12) {
                    i11 = zbj(bArr, i11, zbst);
                    i15 = zbst.zba;
                    if (i15 == i14) {
                        break;
                    }
                    i11 = zbp(i15, bArr, i11, i12, zbst);
                }
                if (i11 <= i12 && i15 == i14) {
                    return i11;
                }
                throw zbuw.zbe();
            } else if (i13 == 5) {
                return i11 + 4;
            } else {
                throw zbuw.zbb();
            }
        } else {
            throw zbuw.zbb();
        }
    }

    static long zbq(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
