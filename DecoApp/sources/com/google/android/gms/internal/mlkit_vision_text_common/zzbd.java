package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

final class zzbd extends AbstractMap implements Serializable {
    /* access modifiers changed from: private */
    public static final Object zzd = new Object();
    @CheckForNull
    transient int[] zza;
    @CheckForNull
    transient Object[] zzb;
    @CheckForNull
    transient Object[] zzc;
    @CheckForNull
    private transient Object zze;
    /* access modifiers changed from: private */
    public transient int zzf;
    /* access modifiers changed from: private */
    public transient int zzg;
    @CheckForNull
    private transient Set zzh;
    @CheckForNull
    private transient Set zzi;
    @CheckForNull
    private transient Collection zzj;

    zzbd() {
        zzm(3);
    }

    zzbd(int i10) {
        zzm(12);
    }

    static /* synthetic */ Object zzh(zzbd zzbd) {
        Object obj = zzbd.zze;
        obj.getClass();
        return obj;
    }

    /* access modifiers changed from: private */
    public final int zzp() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* access modifiers changed from: private */
    public final int zzq(@CheckForNull Object obj) {
        if (zzo()) {
            return -1;
        }
        int zza2 = zzbf.zza(obj);
        int zzp = zzp();
        Object obj2 = this.zze;
        obj2.getClass();
        int zzc2 = zzbe.zzc(obj2, zza2 & zzp);
        if (zzc2 != 0) {
            int i10 = ~zzp;
            int i11 = zza2 & i10;
            do {
                int i12 = zzc2 - 1;
                int[] iArr = this.zza;
                iArr.getClass();
                int i13 = iArr[i12];
                if ((i13 & i10) == i11) {
                    Object[] objArr = this.zzb;
                    objArr.getClass();
                    if (zzw.zza(obj, objArr[i12])) {
                        return i12;
                    }
                }
                zzc2 = i13 & zzp;
            } while (zzc2 != 0);
        }
        return -1;
    }

    private final int zzr(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object zzd2 = zzbe.zzd(i11);
        if (i13 != 0) {
            zzbe.zze(zzd2, i12 & i14, i13 + 1);
        }
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        for (int i15 = 0; i15 <= i10; i15++) {
            int zzc2 = zzbe.zzc(obj, i15);
            while (zzc2 != 0) {
                int i16 = zzc2 - 1;
                int i17 = iArr[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int zzc3 = zzbe.zzc(zzd2, i19);
                zzbe.zze(zzd2, i19, zzc2);
                iArr[i16] = ((~i14) & i18) | (zzc3 & i14);
                zzc2 = i17 & i10;
            }
        }
        this.zze = zzd2;
        zzt(i14);
        return i14;
    }

    /* access modifiers changed from: private */
    public final Object zzs(@CheckForNull Object obj) {
        if (zzo()) {
            return zzd;
        }
        int zzp = zzp();
        Object obj2 = this.zze;
        obj2.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        int zzb2 = zzbe.zzb(obj, (Object) null, zzp, obj2, iArr, objArr, (Object[]) null);
        if (zzb2 == -1) {
            return zzd;
        }
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        Object obj3 = objArr2[zzb2];
        zzn(zzb2, zzp);
        this.zzg--;
        zzl();
        return obj3;
    }

    private final void zzt(int i10) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.zzf & -32);
    }

    public final void clear() {
        if (!zzo()) {
            zzl();
            Map zzj2 = zzj();
            if (zzj2 == null) {
                Object[] objArr = this.zzb;
                objArr.getClass();
                Arrays.fill(objArr, 0, this.zzg, (Object) null);
                Object[] objArr2 = this.zzc;
                objArr2.getClass();
                Arrays.fill(objArr2, 0, this.zzg, (Object) null);
                Object obj = this.zze;
                obj.getClass();
                if (obj instanceof byte[]) {
                    Arrays.fill((byte[]) obj, (byte) 0);
                } else if (obj instanceof short[]) {
                    Arrays.fill((short[]) obj, 0);
                } else {
                    Arrays.fill((int[]) obj, 0);
                }
                int[] iArr = this.zza;
                iArr.getClass();
                Arrays.fill(iArr, 0, this.zzg, 0);
            } else {
                this.zzf = zzct.zza(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
                zzj2.clear();
                this.zze = null;
            }
            this.zzg = 0;
        }
    }

    public final boolean containsKey(@CheckForNull Object obj) {
        Map zzj2 = zzj();
        return zzj2 != null ? zzj2.containsKey(obj) : zzq(obj) != -1;
    }

    public final boolean containsValue(@CheckForNull Object obj) {
        Map zzj2 = zzj();
        if (zzj2 != null) {
            return zzj2.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.zzg; i10++) {
            Object[] objArr = this.zzc;
            objArr.getClass();
            if (zzw.zza(obj, objArr[i10])) {
                return true;
            }
        }
        return false;
    }

    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzax zzax = new zzax(this);
        this.zzi = zzax;
        return zzax;
    }

    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Map zzj2 = zzj();
        if (zzj2 != null) {
            return zzj2.get(obj);
        }
        int zzq = zzq(obj);
        if (zzq == -1) {
            return null;
        }
        Object[] objArr = this.zzc;
        objArr.getClass();
        return objArr[zzq];
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzba zzba = new zzba(this);
        this.zzh = zzba;
        return zzba;
    }

    @CheckForNull
    public final Object put(Object obj, Object obj2) {
        int min;
        Object obj3 = obj;
        Object obj4 = obj2;
        if (zzo()) {
            zzaa.zzd(zzo(), "Arrays already allocated");
            int i10 = this.zzf;
            int max = Math.max(i10 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > ((int) ((double) highestOneBit)) && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.zze = zzbe.zzd(max2);
            zzt(max2 - 1);
            this.zza = new int[i10];
            this.zzb = new Object[i10];
            this.zzc = new Object[i10];
        }
        Map zzj2 = zzj();
        if (zzj2 != null) {
            return zzj2.put(obj3, obj4);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int i11 = this.zzg;
        int i12 = i11 + 1;
        int zza2 = zzbf.zza(obj);
        int zzp = zzp();
        int i13 = zza2 & zzp;
        Object obj5 = this.zze;
        obj5.getClass();
        int zzc2 = zzbe.zzc(obj5, i13);
        if (zzc2 != 0) {
            int i14 = ~zzp;
            int i15 = zza2 & i14;
            int i16 = 0;
            while (true) {
                int i17 = zzc2 - 1;
                int i18 = iArr[i17];
                int i19 = i18 & i14;
                if (i19 != i15 || !zzw.zza(obj3, objArr[i17])) {
                    int i20 = i18 & zzp;
                    i16++;
                    if (i20 != 0) {
                        zzc2 = i20;
                    } else if (i16 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzp() + 1, 1.0f);
                        for (int zze2 = zze(); zze2 >= 0; zze2 = zzf(zze2)) {
                            Object[] objArr3 = this.zzb;
                            objArr3.getClass();
                            Object obj6 = objArr3[zze2];
                            Object[] objArr4 = this.zzc;
                            objArr4.getClass();
                            linkedHashMap.put(obj6, objArr4[zze2]);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzl();
                        return linkedHashMap.put(obj3, obj4);
                    } else if (i12 <= zzp) {
                        iArr[i17] = (i12 & zzp) | i19;
                    }
                } else {
                    Object obj7 = objArr2[i17];
                    objArr2[i17] = obj4;
                    return obj7;
                }
            }
            int[] iArr2 = this.zza;
            iArr2.getClass();
            int length = iArr2.length;
            int[] iArr3 = this.zza;
            iArr3.getClass();
            this.zza = Arrays.copyOf(iArr3, min);
            Object[] objArr5 = this.zzb;
            objArr5.getClass();
            this.zzb = Arrays.copyOf(objArr5, min);
            Object[] objArr6 = this.zzc;
            objArr6.getClass();
            this.zzc = Arrays.copyOf(objArr6, min);
            int[] iArr4 = this.zza;
            iArr4.getClass();
            iArr4[i11] = (~zzp) & zza2;
            Object[] objArr7 = this.zzb;
            objArr7.getClass();
            objArr7[i11] = obj3;
            Object[] objArr8 = this.zzc;
            objArr8.getClass();
            objArr8[i11] = obj4;
            this.zzg = i12;
            zzl();
            return null;
        } else if (i12 <= zzp) {
            Object obj8 = this.zze;
            obj8.getClass();
            zzbe.zze(obj8, i13, i12);
            int[] iArr22 = this.zza;
            iArr22.getClass();
            int length2 = iArr22.length;
            if (i12 > length2 && (min = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length2 >>> 1) + length2) | 1)) != length2) {
                int[] iArr32 = this.zza;
                iArr32.getClass();
                this.zza = Arrays.copyOf(iArr32, min);
                Object[] objArr52 = this.zzb;
                objArr52.getClass();
                this.zzb = Arrays.copyOf(objArr52, min);
                Object[] objArr62 = this.zzc;
                objArr62.getClass();
                this.zzc = Arrays.copyOf(objArr62, min);
            }
            int[] iArr42 = this.zza;
            iArr42.getClass();
            iArr42[i11] = (~zzp) & zza2;
            Object[] objArr72 = this.zzb;
            objArr72.getClass();
            objArr72[i11] = obj3;
            Object[] objArr82 = this.zzc;
            objArr82.getClass();
            objArr82[i11] = obj4;
            this.zzg = i12;
            zzl();
            return null;
        }
        zzp = zzr(zzp, zzbe.zza(zzp), zza2, i11);
        int[] iArr222 = this.zza;
        iArr222.getClass();
        int length22 = iArr222.length;
        int[] iArr322 = this.zza;
        iArr322.getClass();
        this.zza = Arrays.copyOf(iArr322, min);
        Object[] objArr522 = this.zzb;
        objArr522.getClass();
        this.zzb = Arrays.copyOf(objArr522, min);
        Object[] objArr622 = this.zzc;
        objArr622.getClass();
        this.zzc = Arrays.copyOf(objArr622, min);
        int[] iArr422 = this.zza;
        iArr422.getClass();
        iArr422[i11] = (~zzp) & zza2;
        Object[] objArr722 = this.zzb;
        objArr722.getClass();
        objArr722[i11] = obj3;
        Object[] objArr822 = this.zzc;
        objArr822.getClass();
        objArr822[i11] = obj4;
        this.zzg = i12;
        zzl();
        return null;
    }

    @CheckForNull
    public final Object remove(@CheckForNull Object obj) {
        Map zzj2 = zzj();
        if (zzj2 != null) {
            return zzj2.remove(obj);
        }
        Object zzs = zzs(obj);
        if (zzs == zzd) {
            return null;
        }
        return zzs;
    }

    public final int size() {
        Map zzj2 = zzj();
        return zzj2 != null ? zzj2.size() : this.zzg;
    }

    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzbc zzbc = new zzbc(this);
        this.zzj = zzbc;
        return zzbc;
    }

    /* access modifiers changed from: package-private */
    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    /* access modifiers changed from: package-private */
    public final int zzf(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.zzg) {
            return i11;
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    @CheckForNull
    public final Map zzj() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public final void zzl() {
        this.zzf += 32;
    }

    /* access modifiers changed from: package-private */
    public final void zzm(int i10) {
        this.zzf = zzct.zza(12, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    /* access modifiers changed from: package-private */
    public final void zzn(int i10, int i11) {
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int size = size() - 1;
        if (i10 < size) {
            Object obj2 = objArr[size];
            objArr[i10] = obj2;
            objArr2[i10] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            iArr[i10] = iArr[size];
            iArr[size] = 0;
            int zza2 = zzbf.zza(obj2) & i11;
            int zzc2 = zzbe.zzc(obj, zza2);
            int i12 = size + 1;
            if (zzc2 != i12) {
                while (true) {
                    int i13 = zzc2 - 1;
                    int i14 = iArr[i13];
                    int i15 = i14 & i11;
                    if (i15 != i12) {
                        zzc2 = i15;
                    } else {
                        iArr[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                        return;
                    }
                }
            } else {
                zzbe.zze(obj, zza2, i10 + 1);
            }
        } else {
            objArr[i10] = null;
            objArr2[i10] = null;
            iArr[i10] = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zzo() {
        return this.zze == null;
    }
}
