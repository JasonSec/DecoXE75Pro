package com.google.zxing.pdf417.decoder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import u3.a;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, Integer> f27420a = new HashMap();

    b() {
    }

    /* access modifiers changed from: package-private */
    public Integer a(int i10) {
        return this.f27420a.get(Integer.valueOf(i10));
    }

    /* access modifiers changed from: package-private */
    public int[] b() {
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        for (Map.Entry next : this.f27420a.entrySet()) {
            if (((Integer) next.getValue()).intValue() > i10) {
                i10 = ((Integer) next.getValue()).intValue();
                arrayList.clear();
            } else if (((Integer) next.getValue()).intValue() != i10) {
            }
            arrayList.add(next.getKey());
        }
        return a.c(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void c(int i10) {
        Integer num = this.f27420a.get(Integer.valueOf(i10));
        if (num == null) {
            num = 0;
        }
        this.f27420a.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
    }
}
