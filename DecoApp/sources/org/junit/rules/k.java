package org.junit.rules;

import org.junit.runner.Description;

public class k extends m {

    /* renamed from: a  reason: collision with root package name */
    private String f103380a;

    /* access modifiers changed from: protected */
    public void n(Description description) {
        this.f103380a = description.getMethodName();
    }

    public String r() {
        return this.f103380a;
    }
}
