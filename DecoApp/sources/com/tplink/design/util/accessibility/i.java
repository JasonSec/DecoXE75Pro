package com.tplink.design.util.accessibility;

import android.graphics.Rect;
import java.util.TreeMap;

public class i {

    /* renamed from: i  reason: collision with root package name */
    public static final int f47003i = 255;

    /* renamed from: j  reason: collision with root package name */
    public static final int f47004j = 127;

    /* renamed from: a  reason: collision with root package name */
    private int f47005a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f47006b;

    /* renamed from: c  reason: collision with root package name */
    private String f47007c;

    /* renamed from: d  reason: collision with root package name */
    private String f47008d;

    /* renamed from: e  reason: collision with root package name */
    private int f47009e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f47010f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f47011g;

    /* renamed from: h  reason: collision with root package name */
    private final TreeMap<Integer, b> f47012h;

    public i(int i10, Rect rect, String str) {
        this(i10, rect, str, (String) null);
    }

    public i(int i10, Rect rect, String str, String str2) {
        this.f47010f = false;
        this.f47011g = true;
        this.f47012h = new TreeMap<>();
        this.f47005a = i10;
        this.f47006b = rect;
        this.f47007c = str;
        this.f47008d = str2;
        this.f47009e = 127;
    }

    public void a(int i10, String str, a aVar) {
        b bVar = this.f47012h.get(Integer.valueOf(i10));
        if (bVar != null) {
            bVar.h(str);
            bVar.g(aVar);
            this.f47012h.put(Integer.valueOf(i10), bVar);
            return;
        }
        this.f47012h.put(Integer.valueOf(i10), new b(str, aVar));
    }

    public void b() {
        this.f47012h.clear();
    }

    public int c() {
        return this.f47009e;
    }

    public Rect d() {
        return this.f47006b;
    }

    public String e() {
        return this.f47008d;
    }

    public TreeMap<Integer, b> f() {
        return this.f47012h;
    }

    public int g() {
        return this.f47005a;
    }

    public String h() {
        return this.f47007c;
    }

    public boolean i() {
        return this.f47011g;
    }

    public boolean j() {
        return this.f47010f;
    }

    public void k(int i10) {
        this.f47009e = i10;
    }

    public void l(Rect rect) {
        this.f47006b = rect;
    }

    public void m(boolean z10) {
        this.f47011g = z10;
    }

    public void n(String str) {
        this.f47008d = str;
    }

    public void o(boolean z10) {
        this.f47010f = z10;
    }

    public void p(int i10) {
        this.f47005a = i10;
    }

    public void q(String str) {
        this.f47007c = str;
    }
}
