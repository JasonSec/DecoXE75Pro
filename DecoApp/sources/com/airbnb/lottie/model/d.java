package com.airbnb.lottie.model;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f17006a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private e f17007b;

    private d(d dVar) {
        this.f17006a = new ArrayList(dVar.f17006a);
        this.f17007b = dVar.f17007b;
    }

    public d(String... strArr) {
        this.f17006a = Arrays.asList(strArr);
    }

    private boolean b() {
        List<String> list = this.f17006a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d a(String str) {
        d dVar = new d(this);
        dVar.f17006a.add(str);
        return dVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean c(String str, int i10) {
        if (i10 >= this.f17006a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f17006a.size() - 1;
        String str2 = this.f17006a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f17006a.size() + -2 && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f17006a.get(i10 + 1).equals(str)) {
            return i10 == this.f17006a.size() + -2 || (i10 == this.f17006a.size() + -3 && b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f17006a.size() - 1) {
            return false;
        }
        return this.f17006a.get(i11).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public e d() {
        return this.f17007b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int e(String str, int i10) {
        if (f(str)) {
            return 0;
        }
        if (!this.f17006a.get(i10).equals("**")) {
            return 1;
        }
        return (i10 != this.f17006a.size() - 1 && this.f17006a.get(i10 + 1).equals(str)) ? 2 : 0;
    }

    public String g() {
        return this.f17006a.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean h(String str, int i10) {
        if (f(str)) {
            return true;
        }
        if (i10 >= this.f17006a.size()) {
            return false;
        }
        return this.f17006a.get(i10).equals(str) || this.f17006a.get(i10).equals("**") || this.f17006a.get(i10).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean i(String str, int i10) {
        return "__container".equals(str) || i10 < this.f17006a.size() - 1 || this.f17006a.get(i10).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d j(e eVar) {
        d dVar = new d(this);
        dVar.f17007b = eVar;
        return dVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f17006a);
        sb2.append(",resolved=");
        sb2.append(this.f17007b != null);
        sb2.append('}');
        return sb2.toString();
    }
}
