package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Point;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzcs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzv;
import com.google.mlkit.vision.text.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class n {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    static final zzv f26777a = zzv.zza("\n");

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator f26778b = m.f26776a;

    static b a(zzl[] zzlArr, @Nullable Matrix matrix) {
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (zzl zzl : zzlArr) {
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(zzl.zzj);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.append(zzl.zzj, sparseArray2);
            }
            sparseArray2.append(zzl.zzk, zzl);
        }
        zzbk zzbk = new zzbk();
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            SparseArray sparseArray3 = (SparseArray) sparseArray.valueAt(i11);
            zzbk zzbk2 = new zzbk();
            for (int i12 = i10; i12 < sparseArray3.size(); i12++) {
                zzbk2.zza((zzl) sparseArray3.valueAt(i12));
            }
            zzbn zzb = zzbk2.zzb();
            List zza = zzbx.zza(zzb, new i(matrix));
            zzf zzf = ((zzl) zzb.get(i10)).zzb;
            zzcs zzj = zzb.listIterator(i10);
            int i13 = Integer.MIN_VALUE;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MIN_VALUE;
            while (zzj.hasNext()) {
                zzf zzf2 = ((zzl) zzj.next()).zzb;
                zzcs zzcs = zzj;
                double sin = Math.sin(Math.toRadians((double) zzf.zze));
                SparseArray sparseArray4 = sparseArray;
                int i17 = i11;
                double cos = Math.cos(Math.toRadians((double) zzf.zze));
                Point[] pointArr = new Point[4];
                zzbk zzbk3 = zzbk;
                List list = zza;
                Point point = new Point(zzf2.zza, zzf2.zzb);
                pointArr[0] = point;
                point.offset(-zzf.zza, -zzf.zzb);
                Point point2 = pointArr[0];
                int i18 = point2.x;
                int i19 = point2.y;
                int i20 = (int) ((((double) i18) * cos) + (((double) i19) * sin));
                point2.x = i20;
                int i21 = (int) ((((double) (-i18)) * sin) + (((double) i19) * cos));
                point2.y = i21;
                pointArr[1] = new Point(zzf2.zzc + i20, i21);
                pointArr[2] = new Point(zzf2.zzc + i20, zzf2.zzd + i21);
                pointArr[3] = new Point(i20, i21 + zzf2.zzd);
                i13 = i13;
                i16 = i16;
                i14 = i14;
                i15 = i15;
                for (int i22 = 0; i22 < 4; i22++) {
                    Point point3 = pointArr[i22];
                    i14 = Math.min(i14, point3.x);
                    i13 = Math.max(i13, point3.x);
                    i15 = Math.min(i15, point3.y);
                    i16 = Math.max(i16, point3.y);
                }
                Matrix matrix2 = matrix;
                zzj = zzcs;
                sparseArray = sparseArray4;
                i11 = i17;
                zzbk = zzbk3;
                zza = list;
            }
            zzbk zzbk4 = zzbk;
            SparseArray sparseArray5 = sparseArray;
            int i23 = i11;
            int i24 = i14;
            int i25 = i15;
            List list2 = zza;
            int i26 = zzf.zza;
            int i27 = zzf.zzb;
            double sin2 = Math.sin(Math.toRadians((double) zzf.zze));
            double cos2 = Math.cos(Math.toRadians((double) zzf.zze));
            int i28 = i13;
            int i29 = i16;
            Point[] pointArr2 = {new Point(i14, i15), new Point(i28, i15), new Point(i28, i29), new Point(i14, i29)};
            int i30 = 0;
            for (int i31 = 4; i30 < i31; i31 = 4) {
                Point point4 = pointArr2[i30];
                int i32 = point4.x;
                int i33 = point4.y;
                Point point5 = point4;
                point5.x = (int) ((((double) i32) * cos2) - (((double) i33) * sin2));
                point5.y = (int) ((((double) i32) * sin2) + (((double) i33) * cos2));
                point5.offset(i26, i27);
                i30++;
                pointArr2 = pointArr2;
            }
            List asList = Arrays.asList(pointArr2);
            List list3 = list2;
            zzbk zzbk5 = zzbk4;
            zzbk5.zza(new b.e(f26777a.zzb(zzbx.zza(list3, j.f26773a)), e.a(asList), asList, b(list3), matrix, list3));
            i11 = i23 + 1;
            zzbk = zzbk5;
            sparseArray = sparseArray5;
            i10 = 0;
        }
        zzbn zzb2 = zzbk.zzb();
        return new b(f26777a.zzb(zzbx.zza(zzb2, k.f26774a)), (List) zzb2);
    }

    private static String b(List list) {
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String c10 = ((b.C0278b) it2.next()).c();
            hashMap.put(c10, Integer.valueOf((hashMap.containsKey(c10) ? ((Integer) hashMap.get(c10)).intValue() : 0) + 1));
        }
        Set entrySet = hashMap.entrySet();
        if (entrySet.isEmpty()) {
            return "und";
        }
        String str = (String) ((Map.Entry) Collections.max(entrySet, f26778b)).getKey();
        return zzab.zzb(str) ? "und" : str;
    }
}
