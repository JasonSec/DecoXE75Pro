package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import com.airbnb.lottie.model.content.j;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<j> f16909a;

    /* renamed from: b  reason: collision with root package name */
    private final char f16910b;

    /* renamed from: c  reason: collision with root package name */
    private final double f16911c;

    /* renamed from: d  reason: collision with root package name */
    private final double f16912d;

    /* renamed from: e  reason: collision with root package name */
    private final String f16913e;

    /* renamed from: f  reason: collision with root package name */
    private final String f16914f;

    public c(List<j> list, char c10, double d10, double d11, String str, String str2) {
        this.f16909a = list;
        this.f16910b = c10;
        this.f16911c = d10;
        this.f16912d = d11;
        this.f16913e = str;
        this.f16914f = str2;
    }

    public static int e(char c10, String str, String str2) {
        return ((((0 + c10) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<j> a() {
        return this.f16909a;
    }

    /* access modifiers changed from: package-private */
    public double b() {
        return this.f16911c;
    }

    /* access modifiers changed from: package-private */
    public String c() {
        return this.f16913e;
    }

    public double d() {
        return this.f16912d;
    }

    public int hashCode() {
        return e(this.f16910b, this.f16914f, this.f16913e);
    }
}
