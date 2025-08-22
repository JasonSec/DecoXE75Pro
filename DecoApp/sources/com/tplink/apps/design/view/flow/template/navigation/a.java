package com.tplink.apps.design.view.flow.template.navigation;

import java.util.LinkedHashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, Integer> f29652a = new LinkedHashMap();

    public void a() {
        this.f29652a.clear();
    }

    public boolean b(int i10) {
        return this.f29652a.containsKey(Integer.valueOf(i10));
    }

    public int c(int i10) {
        Integer num = this.f29652a.get(Integer.valueOf(i10));
        if (num == null) {
            return -1;
        }
        this.f29652a.remove(Integer.valueOf(i10));
        return num.intValue();
    }

    public void d(int i10, int i11) {
        this.f29652a.put(Integer.valueOf(i10), Integer.valueOf(i11));
    }
}
