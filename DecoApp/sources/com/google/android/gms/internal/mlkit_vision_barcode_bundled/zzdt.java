package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

final class zzdt {
    private static final zzdt zzb = new zzdt(true);
    final zzgu zza = new zzgk(16);
    private boolean zzc;
    private boolean zzd;

    private zzdt() {
    }

    private zzdt(boolean z10) {
        zzg();
        zzg();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0065, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0091, code lost:
        r5 = ((com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r5).zzd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00be, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c9, code lost:
        r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d9, code lost:
        r1 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00db, code lost:
        return r4 + r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zza(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds r4, java.lang.Object r5) {
        /*
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r0 = r4.zzd()
            int r1 = r4.zza()
            r4.zzg()
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzb
            int r4 = r1 << 3
            int r4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r4)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho.GROUP
            if (r0 != r1) goto L_0x0026
            r1 = r5
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r1 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r1
            byte[] r2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzd
            boolean r2 = r1 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcl
            if (r2 != 0) goto L_0x0022
            int r4 = r4 + r4
            goto L_0x0026
        L_0x0022:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcl r1 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcl) r1
            r4 = 0
            throw r4
        L_0x0026:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp.INT
            int r0 = r0.ordinal()
            r1 = 4
            r2 = 8
            switch(r0) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00ce;
                case 2: goto L_0x00c3;
                case 3: goto L_0x00c3;
                case 4: goto L_0x00b8;
                case 5: goto L_0x00b2;
                case 6: goto L_0x00ac;
                case 7: goto L_0x00a5;
                case 8: goto L_0x008d;
                case 9: goto L_0x0086;
                case 10: goto L_0x0074;
                case 11: goto L_0x006b;
                case 12: goto L_0x005f;
                case 13: goto L_0x0054;
                case 14: goto L_0x00ac;
                case 15: goto L_0x00b2;
                case 16: goto L_0x0048;
                case 17: goto L_0x003a;
                default: goto L_0x0032;
            }
        L_0x0032:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "There is no way to get here, but the compiler thinks otherwise."
            r4.<init>(r5)
            throw r4
        L_0x003a:
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
            long r2 = r0 + r0
            r5 = 63
            long r0 = r0 >> r5
            long r0 = r0 ^ r2
            goto L_0x00c9
        L_0x0048:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r0 = r5 + r5
            int r5 = r5 >> 31
            r5 = r5 ^ r0
            goto L_0x0065
        L_0x0054:
            boolean r0 = r5 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzef
            if (r0 == 0) goto L_0x00b8
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzef r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzef) r5
            int r5 = r5.zza()
            goto L_0x00be
        L_0x005f:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
        L_0x0065:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            goto L_0x00da
        L_0x006b:
            boolean r0 = r5 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r0 == 0) goto L_0x0070
            goto L_0x0091
        L_0x0070:
            byte[] r5 = (byte[]) r5
            int r5 = r5.length
            goto L_0x0097
        L_0x0074:
            boolean r0 = r5 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet
            if (r0 == 0) goto L_0x007f
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet) r5
            int r5 = r5.zza()
            goto L_0x0097
        L_0x007f:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r5
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzv(r5)
            goto L_0x00da
        L_0x0086:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo) r5
            int r1 = r5.zzE()
            goto L_0x00da
        L_0x008d:
            boolean r0 = r5 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r0 == 0) goto L_0x009e
        L_0x0091:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb) r5
            int r5 = r5.zzd()
        L_0x0097:
            int r0 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzy(r5)
            int r1 = r0 + r5
            goto L_0x00da
        L_0x009e:
            java.lang.String r5 = (java.lang.String) r5
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzx(r5)
            goto L_0x00da
        L_0x00a5:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            r1 = 1
            goto L_0x00da
        L_0x00ac:
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            goto L_0x00da
        L_0x00b2:
            java.lang.Long r5 = (java.lang.Long) r5
            r5.longValue()
            goto L_0x00d9
        L_0x00b8:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
        L_0x00be:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzu(r5)
            goto L_0x00da
        L_0x00c3:
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
        L_0x00c9:
            int r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdj.zzz(r0)
            goto L_0x00da
        L_0x00ce:
            java.lang.Float r5 = (java.lang.Float) r5
            r5.floatValue()
            goto L_0x00da
        L_0x00d4:
            java.lang.Double r5 = (java.lang.Double) r5
            r5.doubleValue()
        L_0x00d9:
            r1 = r2
        L_0x00da:
            int r4 = r4 + r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt.zza(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds, java.lang.Object):int");
    }

    public static zzdt zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzft) {
            return ((zzft) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzm(Map.Entry entry) {
        Object obj;
        zzgu zzgu;
        Object zze;
        zzds zzds = (zzds) entry.getKey();
        Object value = entry.getValue();
        if (!(value instanceof zzet)) {
            zzds.zzg();
            if (zzds.zze() != zzhp.MESSAGE || (zze = zze(zzds)) == null) {
                zzgu = this.zza;
                obj = zzl(value);
            } else {
                if (zze instanceof zzft) {
                    obj = zzds.zzc((zzft) zze, (zzft) value);
                } else {
                    zzfn zzZ = ((zzfo) zze).zzZ();
                    zzds.zzb(zzZ, (zzfo) value);
                    obj = zzZ.zzj();
                }
                zzgu = this.zza;
            }
            zzgu.put(zzds, obj);
            return;
        }
        zzet zzet = (zzet) value;
        throw null;
    }

    private static boolean zzn(Map.Entry entry) {
        zzds zzds = (zzds) entry.getKey();
        if (zzds.zze() != zzhp.MESSAGE) {
            return true;
        }
        zzds.zzg();
        Object value = entry.getValue();
        if (value instanceof zzfp) {
            return ((zzfp) value).zzac();
        }
        if (value instanceof zzet) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzo(Map.Entry entry) {
        zzds zzds = (zzds) entry.getKey();
        Object value = entry.getValue();
        if (zzds.zze() != zzhp.MESSAGE) {
            return zza(zzds, value);
        }
        zzds.zzg();
        zzds.zzf();
        boolean z10 = value instanceof zzet;
        int zza2 = ((zzds) entry.getKey()).zza();
        if (z10) {
            int zzy = zzdj.zzy(zza2);
            int zza3 = ((zzet) value).zza();
            int zzy2 = zzdj.zzy(zza3) + zza3;
            int zzy3 = zzdj.zzy(24);
            int zzy4 = zzdj.zzy(16);
            int zzy5 = zzdj.zzy(8);
            return zzy5 + zzy5 + zzy4 + zzy + zzy3 + zzy2;
        }
        int zzy6 = zzdj.zzy(zza2);
        int zzy7 = zzdj.zzy(24) + zzdj.zzv((zzfo) value);
        int zzy8 = zzdj.zzy(16);
        int zzy9 = zzdj.zzy(8);
        return zzy9 + zzy9 + zzy8 + zzy6 + zzy7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdt)) {
            return false;
        }
        return this.zza.equals(((zzdt) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zza.zzb(); i11++) {
            i10 += zzo(this.zza.zzg(i11));
        }
        for (Map.Entry zzo : this.zza.zzc()) {
            i10 += zzo(zzo);
        }
        return i10;
    }

    /* renamed from: zzc */
    public final zzdt clone() {
        zzdt zzdt = new zzdt();
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            Map.Entry zzg = this.zza.zzg(i10);
            zzdt.zzi((zzds) zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzdt.zzi((zzds) entry.getKey(), entry.getValue());
        }
        zzdt.zzd = this.zzd;
        return zzdt;
    }

    public final Object zze(zzds zzds) {
        Object obj = this.zza.get(zzds);
        if (!(obj instanceof zzet)) {
            return obj;
        }
        zzet zzet = (zzet) obj;
        throw null;
    }

    public final Iterator zzf() {
        return this.zzd ? new zzes(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (!this.zzc) {
            for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
                Map.Entry zzg = this.zza.zzg(i10);
                if (zzg.getValue() instanceof zzed) {
                    ((zzed) zzg.getValue()).zzS();
                }
            }
            this.zza.zza();
            this.zzc = true;
        }
    }

    public final void zzh(zzdt zzdt) {
        for (int i10 = 0; i10 < zzdt.zza.zzb(); i10++) {
            zzm(zzdt.zza.zzg(i10));
        }
        for (Map.Entry zzm : zzdt.zza.zzc()) {
            zzm(zzm);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if ((r7 instanceof byte[]) == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (r0 != false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet) == false) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004f, code lost:
        r5.zzd = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
        r5.zza.zze(r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0056, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0085, code lost:
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new java.lang.Object[]{java.lang.Integer.valueOf(r6.zza()), r6.zzd().zza(), r7.getClass().getName()}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0023, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet) == false) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002c, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzef) == false) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds r6, java.lang.Object r7) {
        /*
            r5 = this;
            r6.zzg()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r0 = r6.zzd()
            byte[] r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzem.zzd
            r7.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho.DOUBLE
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp.INT
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp r0 = r0.zza()
            int r0 = r0.ordinal()
            r1 = 1
            switch(r0) {
                case 0: goto L_0x0047;
                case 1: goto L_0x0044;
                case 2: goto L_0x0041;
                case 3: goto L_0x003e;
                case 4: goto L_0x003b;
                case 5: goto L_0x0038;
                case 6: goto L_0x002f;
                case 7: goto L_0x0026;
                case 8: goto L_0x001d;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0057
        L_0x001d:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfo
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x0026:
            boolean r0 = r7 instanceof java.lang.Integer
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzef
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x002f:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdb
            if (r0 != 0) goto L_0x004b
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L_0x0057
            goto L_0x004b
        L_0x0038:
            boolean r0 = r7 instanceof java.lang.String
            goto L_0x0049
        L_0x003b:
            boolean r0 = r7 instanceof java.lang.Boolean
            goto L_0x0049
        L_0x003e:
            boolean r0 = r7 instanceof java.lang.Double
            goto L_0x0049
        L_0x0041:
            boolean r0 = r7 instanceof java.lang.Float
            goto L_0x0049
        L_0x0044:
            boolean r0 = r7 instanceof java.lang.Long
            goto L_0x0049
        L_0x0047:
            boolean r0 = r7 instanceof java.lang.Integer
        L_0x0049:
            if (r0 == 0) goto L_0x0057
        L_0x004b:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzet
            if (r0 == 0) goto L_0x0051
            r5.zzd = r1
        L_0x0051:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgu r0 = r5.zza
            r0.put(r6, r7)
            return
        L_0x0057:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r3 = r6.zza()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r2[r4] = r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzho r6 = r6.zzd()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhp r6 = r6.zza()
            r2[r1] = r6
            java.lang.Class r6 = r7.getClass()
            java.lang.String r6 = r6.getName()
            r7 = 2
            r2[r7] = r6
            java.lang.String r6 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r6 = java.lang.String.format(r6, r2)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdt.zzi(com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzds, java.lang.Object):void");
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            if (!zzn(this.zza.zzg(i10))) {
                return false;
            }
        }
        for (Map.Entry zzn : this.zza.zzc()) {
            if (!zzn(zzn)) {
                return false;
            }
        }
        return true;
    }
}
