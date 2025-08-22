package org.hamcrest.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.hamcrest.Factory;
import org.hamcrest.b;
import org.hamcrest.g;
import org.hamcrest.j;

public class d<T> extends b<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f102861d = Pattern.compile("%([0-9]+)");

    /* renamed from: a  reason: collision with root package name */
    private final String f102862a;

    /* renamed from: b  reason: collision with root package name */
    private final j<T> f102863b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f102864c;

    public d(String str, j<T> jVar, Object[] objArr) {
        this.f102862a = str;
        this.f102863b = jVar;
        this.f102864c = (Object[]) objArr.clone();
    }

    @Factory
    public static <T> j<T> d(String str, j<T> jVar, Object... objArr) {
        return new d(str, jVar, objArr);
    }

    public void a(Object obj, g gVar) {
        this.f102863b.a(obj, gVar);
    }

    public boolean c(Object obj) {
        return this.f102863b.c(obj);
    }

    public void describeTo(g gVar) {
        Matcher matcher = f102861d.matcher(this.f102862a);
        int i10 = 0;
        while (matcher.find()) {
            gVar.c(this.f102862a.substring(i10, matcher.start()));
            gVar.d(this.f102864c[Integer.parseInt(matcher.group(1))]);
            i10 = matcher.end();
        }
        if (i10 < this.f102862a.length()) {
            gVar.c(this.f102862a.substring(i10));
        }
    }
}
