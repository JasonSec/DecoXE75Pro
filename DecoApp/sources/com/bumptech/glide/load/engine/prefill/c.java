package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<d, Integer> f19049a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f19050b;

    /* renamed from: c  reason: collision with root package name */
    private int f19051c;

    /* renamed from: d  reason: collision with root package name */
    private int f19052d;

    public c(Map<d, Integer> map) {
        this.f19049a = map;
        this.f19050b = new ArrayList(map.keySet());
        for (Integer intValue : map.values()) {
            this.f19051c += intValue.intValue();
        }
    }

    public int a() {
        return this.f19051c;
    }

    public boolean b() {
        return this.f19051c == 0;
    }

    public d c() {
        d dVar = this.f19050b.get(this.f19052d);
        Integer num = this.f19049a.get(dVar);
        if (num.intValue() == 1) {
            this.f19049a.remove(dVar);
            this.f19050b.remove(this.f19052d);
        } else {
            this.f19049a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f19051c--;
        this.f19052d = this.f19050b.isEmpty() ? 0 : (this.f19052d + 1) % this.f19050b.size();
        return dVar;
    }
}
