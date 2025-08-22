package com.github.florent37.runtimepermission;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final e f20323a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f20324b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f20325c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f20326d;

    protected c(e eVar, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3) {
        ArrayList arrayList = new ArrayList();
        this.f20324b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f20325c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f20326d = arrayList3;
        this.f20323a = eVar;
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        if (list3 != null) {
            arrayList3.addAll(list3);
        }
    }

    public void a() {
        this.f20323a.c();
    }

    @NonNull
    public List<String> b() {
        return this.f20324b;
    }

    @NonNull
    public List<String> c() {
        return this.f20326d;
    }

    @NonNull
    public List<String> d() {
        return this.f20325c;
    }

    @NonNull
    public e e() {
        return this.f20323a;
    }

    public void f() {
        this.f20323a.j();
    }

    public boolean g() {
        return !this.f20326d.isEmpty();
    }

    public boolean h() {
        return !this.f20325c.isEmpty();
    }

    public boolean i() {
        return this.f20325c.isEmpty() && this.f20326d.isEmpty();
    }
}
