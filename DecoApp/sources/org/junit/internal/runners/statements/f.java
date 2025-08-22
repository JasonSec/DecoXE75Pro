package org.junit.internal.runners.statements;

import java.util.List;
import org.junit.runners.model.d;
import org.junit.runners.model.h;

public class f extends h {

    /* renamed from: a  reason: collision with root package name */
    private final h f103354a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f103355b;

    /* renamed from: c  reason: collision with root package name */
    private final List<d> f103356c;

    public f(h hVar, List<d> list, Object obj) {
        this.f103354a = hVar;
        this.f103356c = list;
        this.f103355b = obj;
    }

    public void a() throws Throwable {
        for (d m10 : this.f103356c) {
            m10.m(this.f103355b, new Object[0]);
        }
        this.f103354a.a();
    }
}
