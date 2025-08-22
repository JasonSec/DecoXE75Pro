package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import i.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import jcifs.internal.smb1.trans.a;

@RequiresApi(21)
final class n {

    /* renamed from: e  reason: collision with root package name */
    private static final String f4481e = "ExifAttribute";

    /* renamed from: f  reason: collision with root package name */
    public static final long f4482f = -1;

    /* renamed from: g  reason: collision with root package name */
    static final Charset f4483g = StandardCharsets.US_ASCII;

    /* renamed from: h  reason: collision with root package name */
    static final int f4484h = 1;

    /* renamed from: i  reason: collision with root package name */
    static final int f4485i = 2;

    /* renamed from: j  reason: collision with root package name */
    static final int f4486j = 3;

    /* renamed from: k  reason: collision with root package name */
    static final int f4487k = 4;

    /* renamed from: l  reason: collision with root package name */
    static final int f4488l = 5;

    /* renamed from: m  reason: collision with root package name */
    static final int f4489m = 6;

    /* renamed from: n  reason: collision with root package name */
    static final int f4490n = 7;

    /* renamed from: o  reason: collision with root package name */
    static final int f4491o = 8;

    /* renamed from: p  reason: collision with root package name */
    static final int f4492p = 9;

    /* renamed from: q  reason: collision with root package name */
    static final int f4493q = 10;

    /* renamed from: r  reason: collision with root package name */
    static final int f4494r = 11;

    /* renamed from: s  reason: collision with root package name */
    static final int f4495s = 12;

    /* renamed from: t  reason: collision with root package name */
    static final String[] f4496t = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: u  reason: collision with root package name */
    static final int[] f4497u = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: v  reason: collision with root package name */
    static final byte[] f4498v = {65, a.f91201k2, 67, 73, 73, 0, 0, 0};

    /* renamed from: a  reason: collision with root package name */
    public final int f4499a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4500b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4501c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f4502d;

    n(int i10, int i11, long j10, byte[] bArr) {
        this.f4499a = i10;
        this.f4500b = i11;
        this.f4501c = j10;
        this.f4502d = bArr;
    }

    n(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1, bArr);
    }

    @NonNull
    public static n a(@NonNull String str) {
        if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
            byte[] bytes = str.getBytes(f4483g);
            return new n(1, bytes.length, bytes);
        }
        return new n(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
    }

    @NonNull
    public static n b(double d10, @NonNull ByteOrder byteOrder) {
        return c(new double[]{d10}, byteOrder);
    }

    @NonNull
    public static n c(@NonNull double[] dArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[12] * dArr.length)]);
        wrap.order(byteOrder);
        for (double putDouble : dArr) {
            wrap.putDouble(putDouble);
        }
        return new n(12, dArr.length, wrap.array());
    }

    @NonNull
    public static n d(int i10, @NonNull ByteOrder byteOrder) {
        return e(new int[]{i10}, byteOrder);
    }

    @NonNull
    public static n e(@NonNull int[] iArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[9] * iArr.length)]);
        wrap.order(byteOrder);
        for (int putInt : iArr) {
            wrap.putInt(putInt);
        }
        return new n(9, iArr.length, wrap.array());
    }

    @NonNull
    public static n f(@NonNull q qVar, @NonNull ByteOrder byteOrder) {
        return g(new q[]{qVar}, byteOrder);
    }

    @NonNull
    public static n g(@NonNull q[] qVarArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[10] * qVarArr.length)]);
        wrap.order(byteOrder);
        for (q qVar : qVarArr) {
            wrap.putInt((int) qVar.b());
            wrap.putInt((int) qVar.a());
        }
        return new n(10, qVarArr.length, wrap.array());
    }

    @NonNull
    public static n h(@NonNull String str) {
        byte[] bytes = (str + 0).getBytes(f4483g);
        return new n(2, bytes.length, bytes);
    }

    @NonNull
    public static n i(long j10, @NonNull ByteOrder byteOrder) {
        return j(new long[]{j10}, byteOrder);
    }

    @NonNull
    public static n j(@NonNull long[] jArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[4] * jArr.length)]);
        wrap.order(byteOrder);
        for (long j10 : jArr) {
            wrap.putInt((int) j10);
        }
        return new n(4, jArr.length, wrap.array());
    }

    @NonNull
    public static n k(@NonNull q qVar, @NonNull ByteOrder byteOrder) {
        return l(new q[]{qVar}, byteOrder);
    }

    @NonNull
    public static n l(@NonNull q[] qVarArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[5] * qVarArr.length)]);
        wrap.order(byteOrder);
        for (q qVar : qVarArr) {
            wrap.putInt((int) qVar.b());
            wrap.putInt((int) qVar.a());
        }
        return new n(5, qVarArr.length, wrap.array());
    }

    @NonNull
    public static n m(int i10, @NonNull ByteOrder byteOrder) {
        return n(new int[]{i10}, byteOrder);
    }

    @NonNull
    public static n n(@NonNull int[] iArr, @NonNull ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(f4497u[3] * iArr.length)]);
        wrap.order(byteOrder);
        for (int i10 : iArr) {
            wrap.putShort((short) i10);
        }
        return new n(3, iArr.length, wrap.array());
    }

    public double o(@NonNull ByteOrder byteOrder) {
        Object r10 = r(byteOrder);
        if (r10 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        } else if (r10 instanceof String) {
            return Double.parseDouble((String) r10);
        } else {
            if (r10 instanceof long[]) {
                long[] jArr = (long[]) r10;
                if (jArr.length == 1) {
                    return (double) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (r10 instanceof int[]) {
                int[] iArr = (int[]) r10;
                if (iArr.length == 1) {
                    return (double) iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (r10 instanceof double[]) {
                double[] dArr = (double[]) r10;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (r10 instanceof q[]) {
                q[] qVarArr = (q[]) r10;
                if (qVarArr.length == 1) {
                    return qVarArr[0].c();
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a double value");
            }
        }
    }

    public int p(@NonNull ByteOrder byteOrder) {
        Object r10 = r(byteOrder);
        if (r10 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        } else if (r10 instanceof String) {
            return Integer.parseInt((String) r10);
        } else {
            if (r10 instanceof long[]) {
                long[] jArr = (long[]) r10;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (r10 instanceof int[]) {
                int[] iArr = (int[]) r10;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a integer value");
            }
        }
    }

    @Nullable
    public String q(@NonNull ByteOrder byteOrder) {
        Object r10 = r(byteOrder);
        if (r10 == null) {
            return null;
        }
        if (r10 instanceof String) {
            return (String) r10;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (r10 instanceof long[]) {
            long[] jArr = (long[]) r10;
            while (i10 < jArr.length) {
                sb2.append(jArr[i10]);
                i10++;
                if (i10 != jArr.length) {
                    sb2.append(AppInfo.f17638o);
                }
            }
            return sb2.toString();
        } else if (r10 instanceof int[]) {
            int[] iArr = (int[]) r10;
            while (i10 < iArr.length) {
                sb2.append(iArr[i10]);
                i10++;
                if (i10 != iArr.length) {
                    sb2.append(AppInfo.f17638o);
                }
            }
            return sb2.toString();
        } else if (r10 instanceof double[]) {
            double[] dArr = (double[]) r10;
            while (i10 < dArr.length) {
                sb2.append(dArr[i10]);
                i10++;
                if (i10 != dArr.length) {
                    sb2.append(AppInfo.f17638o);
                }
            }
            return sb2.toString();
        } else if (!(r10 instanceof q[])) {
            return null;
        } else {
            q[] qVarArr = (q[]) r10;
            while (i10 < qVarArr.length) {
                sb2.append(qVarArr[i10].b());
                sb2.append(c.f16177b);
                sb2.append(qVarArr[i10].a());
                i10++;
                if (i10 != qVarArr.length) {
                    sb2.append(AppInfo.f17638o);
                }
            }
            return sb2.toString();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x019b A[SYNTHETIC, Splitter:B:163:0x019b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object r(java.nio.ByteOrder r11) {
        /*
            r10 = this;
            java.lang.String r0 = "IOException occurred while closing InputStream"
            java.lang.String r1 = "ExifAttribute"
            r2 = 0
            androidx.camera.core.impl.utils.b r3 = new androidx.camera.core.impl.utils.b     // Catch:{ IOException -> 0x0185, all -> 0x0183 }
            byte[] r4 = r10.f4502d     // Catch:{ IOException -> 0x0185, all -> 0x0183 }
            r3.<init>((byte[]) r4)     // Catch:{ IOException -> 0x0185, all -> 0x0183 }
            r3.g(r11)     // Catch:{ IOException -> 0x0181 }
            int r11 = r10.f4499a     // Catch:{ IOException -> 0x0181 }
            r4 = 0
            r5 = 1
            switch(r11) {
                case 1: goto L_0x0148;
                case 2: goto L_0x00fd;
                case 3: goto L_0x00e3;
                case 4: goto L_0x00c9;
                case 5: goto L_0x00a6;
                case 6: goto L_0x0148;
                case 7: goto L_0x00fd;
                case 8: goto L_0x008c;
                case 9: goto L_0x0072;
                case 10: goto L_0x004d;
                case 11: goto L_0x0032;
                case 12: goto L_0x0018;
                default: goto L_0x0016;
            }     // Catch:{ IOException -> 0x0181 }
        L_0x0016:
            goto L_0x0178
        L_0x0018:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            double[] r11 = new double[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x001c:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x0029
            double r5 = r3.readDouble()     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x001c
        L_0x0029:
            r3.close()     // Catch:{ IOException -> 0x002d }
            goto L_0x0031
        L_0x002d:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x0031:
            return r11
        L_0x0032:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            double[] r11 = new double[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x0036:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x0044
            float r5 = r3.readFloat()     // Catch:{ IOException -> 0x0181 }
            double r5 = (double) r5     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x0036
        L_0x0044:
            r3.close()     // Catch:{ IOException -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x004c:
            return r11
        L_0x004d:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            androidx.camera.core.impl.utils.q[] r11 = new androidx.camera.core.impl.utils.q[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x0051:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x0069
            int r5 = r3.readInt()     // Catch:{ IOException -> 0x0181 }
            long r5 = (long) r5     // Catch:{ IOException -> 0x0181 }
            int r7 = r3.readInt()     // Catch:{ IOException -> 0x0181 }
            long r7 = (long) r7     // Catch:{ IOException -> 0x0181 }
            androidx.camera.core.impl.utils.q r9 = new androidx.camera.core.impl.utils.q     // Catch:{ IOException -> 0x0181 }
            r9.<init>(r5, r7)     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r9     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x0051
        L_0x0069:
            r3.close()     // Catch:{ IOException -> 0x006d }
            goto L_0x0071
        L_0x006d:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x0071:
            return r11
        L_0x0072:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            int[] r11 = new int[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x0076:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x0083
            int r5 = r3.readInt()     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x0076
        L_0x0083:
            r3.close()     // Catch:{ IOException -> 0x0087 }
            goto L_0x008b
        L_0x0087:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x008b:
            return r11
        L_0x008c:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            int[] r11 = new int[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x0090:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x009d
            short r5 = r3.readShort()     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x0090
        L_0x009d:
            r3.close()     // Catch:{ IOException -> 0x00a1 }
            goto L_0x00a5
        L_0x00a1:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x00a5:
            return r11
        L_0x00a6:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            androidx.camera.core.impl.utils.q[] r11 = new androidx.camera.core.impl.utils.q[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x00aa:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x00c0
            long r5 = r3.e()     // Catch:{ IOException -> 0x0181 }
            long r7 = r3.e()     // Catch:{ IOException -> 0x0181 }
            androidx.camera.core.impl.utils.q r9 = new androidx.camera.core.impl.utils.q     // Catch:{ IOException -> 0x0181 }
            r9.<init>(r5, r7)     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r9     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x00aa
        L_0x00c0:
            r3.close()     // Catch:{ IOException -> 0x00c4 }
            goto L_0x00c8
        L_0x00c4:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x00c8:
            return r11
        L_0x00c9:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            long[] r11 = new long[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x00cd:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x00da
            long r5 = r3.e()     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x00cd
        L_0x00da:
            r3.close()     // Catch:{ IOException -> 0x00de }
            goto L_0x00e2
        L_0x00de:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x00e2:
            return r11
        L_0x00e3:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            int[] r11 = new int[r11]     // Catch:{ IOException -> 0x0181 }
        L_0x00e7:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x00f4
            int r5 = r3.readUnsignedShort()     // Catch:{ IOException -> 0x0181 }
            r11[r4] = r5     // Catch:{ IOException -> 0x0181 }
            int r4 = r4 + 1
            goto L_0x00e7
        L_0x00f4:
            r3.close()     // Catch:{ IOException -> 0x00f8 }
            goto L_0x00fc
        L_0x00f8:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x00fc:
            return r11
        L_0x00fd:
            int r11 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            byte[] r6 = f4498v     // Catch:{ IOException -> 0x0181 }
            int r6 = r6.length     // Catch:{ IOException -> 0x0181 }
            if (r11 < r6) goto L_0x011a
            r11 = r4
        L_0x0105:
            byte[] r6 = f4498v     // Catch:{ IOException -> 0x0181 }
            int r7 = r6.length     // Catch:{ IOException -> 0x0181 }
            if (r11 >= r7) goto L_0x0117
            byte[] r7 = r10.f4502d     // Catch:{ IOException -> 0x0181 }
            byte r7 = r7[r11]     // Catch:{ IOException -> 0x0181 }
            byte r8 = r6[r11]     // Catch:{ IOException -> 0x0181 }
            if (r7 == r8) goto L_0x0114
            r5 = r4
            goto L_0x0117
        L_0x0114:
            int r11 = r11 + 1
            goto L_0x0105
        L_0x0117:
            if (r5 == 0) goto L_0x011a
            int r4 = r6.length     // Catch:{ IOException -> 0x0181 }
        L_0x011a:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0181 }
            r11.<init>()     // Catch:{ IOException -> 0x0181 }
        L_0x011f:
            int r5 = r10.f4500b     // Catch:{ IOException -> 0x0181 }
            if (r4 >= r5) goto L_0x013b
            byte[] r5 = r10.f4502d     // Catch:{ IOException -> 0x0181 }
            byte r5 = r5[r4]     // Catch:{ IOException -> 0x0181 }
            if (r5 != 0) goto L_0x012a
            goto L_0x013b
        L_0x012a:
            r6 = 32
            if (r5 < r6) goto L_0x0133
            char r5 = (char) r5     // Catch:{ IOException -> 0x0181 }
            r11.append(r5)     // Catch:{ IOException -> 0x0181 }
            goto L_0x0138
        L_0x0133:
            r5 = 63
            r11.append(r5)     // Catch:{ IOException -> 0x0181 }
        L_0x0138:
            int r4 = r4 + 1
            goto L_0x011f
        L_0x013b:
            java.lang.String r11 = r11.toString()     // Catch:{ IOException -> 0x0181 }
            r3.close()     // Catch:{ IOException -> 0x0143 }
            goto L_0x0147
        L_0x0143:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x0147:
            return r11
        L_0x0148:
            byte[] r11 = r10.f4502d     // Catch:{ IOException -> 0x0181 }
            int r6 = r11.length     // Catch:{ IOException -> 0x0181 }
            if (r6 != r5) goto L_0x0168
            byte r6 = r11[r4]     // Catch:{ IOException -> 0x0181 }
            if (r6 < 0) goto L_0x0168
            if (r6 > r5) goto L_0x0168
            java.lang.String r11 = new java.lang.String     // Catch:{ IOException -> 0x0181 }
            char[] r5 = new char[r5]     // Catch:{ IOException -> 0x0181 }
            int r6 = r6 + 48
            char r6 = (char) r6     // Catch:{ IOException -> 0x0181 }
            r5[r4] = r6     // Catch:{ IOException -> 0x0181 }
            r11.<init>(r5)     // Catch:{ IOException -> 0x0181 }
            r3.close()     // Catch:{ IOException -> 0x0163 }
            goto L_0x0167
        L_0x0163:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x0167:
            return r11
        L_0x0168:
            java.lang.String r4 = new java.lang.String     // Catch:{ IOException -> 0x0181 }
            java.nio.charset.Charset r5 = f4483g     // Catch:{ IOException -> 0x0181 }
            r4.<init>(r11, r5)     // Catch:{ IOException -> 0x0181 }
            r3.close()     // Catch:{ IOException -> 0x0173 }
            goto L_0x0177
        L_0x0173:
            r11 = move-exception
            androidx.camera.core.y1.d(r1, r0, r11)
        L_0x0177:
            return r4
        L_0x0178:
            r3.close()     // Catch:{ IOException -> 0x017c }
            goto L_0x0180
        L_0x017c:
            r11 = move-exception
            androidx.camera.core.y1.d(r1, r0, r11)
        L_0x0180:
            return r2
        L_0x0181:
            r11 = move-exception
            goto L_0x0187
        L_0x0183:
            r11 = move-exception
            goto L_0x0199
        L_0x0185:
            r11 = move-exception
            r3 = r2
        L_0x0187:
            java.lang.String r4 = "IOException occurred during reading a value"
            androidx.camera.core.y1.q(r1, r4, r11)     // Catch:{ all -> 0x0197 }
            if (r3 == 0) goto L_0x0196
            r3.close()     // Catch:{ IOException -> 0x0192 }
            goto L_0x0196
        L_0x0192:
            r11 = move-exception
            androidx.camera.core.y1.d(r1, r0, r11)
        L_0x0196:
            return r2
        L_0x0197:
            r11 = move-exception
            r2 = r3
        L_0x0199:
            if (r2 == 0) goto L_0x01a3
            r2.close()     // Catch:{ IOException -> 0x019f }
            goto L_0x01a3
        L_0x019f:
            r2 = move-exception
            androidx.camera.core.y1.d(r1, r0, r2)
        L_0x01a3:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.n.r(java.nio.ByteOrder):java.lang.Object");
    }

    public int s() {
        return f4497u[this.f4499a] * this.f4500b;
    }

    public String toString() {
        return "(" + f4496t[this.f4499a] + ", data length:" + this.f4502d.length + ")";
    }
}
