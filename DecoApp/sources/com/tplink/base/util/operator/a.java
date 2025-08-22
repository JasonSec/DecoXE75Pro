package com.tplink.base.util.operator;

import java.util.ArrayList;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f45362a = new ArrayList();

    public void a(String str) {
        this.f45362a.add(str);
    }

    public boolean b() {
        return this.f45362a.isEmpty();
    }

    public String c() {
        if (!this.f45362a.isEmpty()) {
            return this.f45362a.remove(0);
        }
        return null;
    }
}
