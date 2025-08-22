package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class r6 {

    /* renamed from: a  reason: collision with root package name */
    private static final double f23553a = 15.0d;

    /* renamed from: b  reason: collision with root package name */
    private static final double f23554b = 0.01d;

    /* renamed from: c  reason: collision with root package name */
    private static final double f23555c = 10.0d;

    /* renamed from: d  reason: collision with root package name */
    private static final double f23556d = 48.0d;

    /* renamed from: e  reason: collision with root package name */
    private static final double f23557e = 0.7d;

    /* renamed from: f  reason: collision with root package name */
    private static final double f23558f = 0.3d;

    /* renamed from: g  reason: collision with root package name */
    private static final double f23559g = 0.1d;

    static class a implements Comparator<Map.Entry<Integer, Double>> {
        /* renamed from: a */
        public int compare(Map.Entry<Integer, Double> entry, Map.Entry<Integer, Double> entry2) {
            return -entry.getValue().compareTo(entry2.getValue());
        }
    }

    private r6() {
    }

    private static List<Integer> a(Map<Integer, Double> map, Map<Integer, b> map2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : map2.entrySet()) {
            int intValue = ((Integer) next.getKey()).intValue();
            double doubleValue = map.get(Integer.valueOf(intValue)).doubleValue();
            if (((b) next.getValue()).k() >= f23553a && c.o(intValue) >= f23555c && doubleValue >= f23554b) {
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        return arrayList;
    }

    public static List<Integer> b(Map<Integer, Integer> map) {
        boolean z10;
        double d10 = 0.0d;
        for (Map.Entry<Integer, Integer> value : map.entrySet()) {
            d10 += (double) ((Integer) value.getValue()).intValue();
        }
        HashMap hashMap = new HashMap();
        double[] dArr = new double[361];
        for (Map.Entry next : map.entrySet()) {
            int intValue = ((Integer) next.getKey()).intValue();
            b b10 = b.b(intValue);
            hashMap.put(Integer.valueOf(intValue), b10);
            int round = (int) Math.round(b10.l());
            dArr[round] = dArr[round] + (((double) ((Integer) next.getValue()).intValue()) / d10);
        }
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            int intValue2 = ((Integer) entry.getKey()).intValue();
            int round2 = (int) Math.round(((b) entry.getValue()).l());
            double d11 = 0.0d;
            for (int i10 = round2 - 15; i10 < round2 + 15; i10++) {
                d11 += dArr[b6.h(i10)];
            }
            hashMap2.put(Integer.valueOf(intValue2), Double.valueOf(d11));
        }
        HashMap hashMap3 = new HashMap();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            int intValue3 = ((Integer) entry2.getKey()).intValue();
            b bVar = (b) entry2.getValue();
            hashMap3.put(Integer.valueOf(intValue3), Double.valueOf((((Double) hashMap2.get(Integer.valueOf(intValue3))).doubleValue() * 100.0d * f23557e) + ((bVar.k() - f23556d) * (bVar.k() < f23556d ? f23559g : f23558f))));
        }
        List<Integer> a10 = a(hashMap2, hashMap);
        HashMap hashMap4 = new HashMap();
        for (Integer intValue4 : a10) {
            int intValue5 = intValue4.intValue();
            hashMap4.put(Integer.valueOf(intValue5), (Double) hashMap3.get(Integer.valueOf(intValue5)));
        }
        ArrayList<Map.Entry> arrayList = new ArrayList<>(hashMap4.entrySet());
        Collections.sort(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry3 : arrayList) {
            b bVar2 = (b) hashMap.get(Integer.valueOf(((Integer) entry3.getKey()).intValue()));
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (b6.c(bVar2.l(), ((b) hashMap.get((Integer) it2.next())).l()) < f23553a) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                arrayList2.add((Integer) entry3.getKey());
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(-12417548);
        }
        return arrayList2;
    }
}
