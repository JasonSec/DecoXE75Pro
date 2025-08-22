package com.tplink.tpm5.component.onboarding.template.navigation;

import java.util.LinkedHashMap;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, Integer> f75308a = new LinkedHashMap();

    public void a() {
        this.f75308a.clear();
    }

    public boolean b(int i10) {
        return this.f75308a.containsKey(Integer.valueOf(i10));
    }

    public int c(int i10) {
        Integer num = this.f75308a.get(Integer.valueOf(i10));
        if (num == null) {
            return -1;
        }
        this.f75308a.remove(Integer.valueOf(i10));
        return num.intValue();
    }

    public void d(int i10, int i11) {
        this.f75308a.put(Integer.valueOf(i10), Integer.valueOf(i11));
    }
}
