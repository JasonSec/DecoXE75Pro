package com.tplink.base.util.wireless.kasa;

import java.io.IOException;
import java.util.ArrayList;

public class b {

    /* renamed from: b  reason: collision with root package name */
    public static final int f45715b = 9999;

    /* renamed from: c  reason: collision with root package name */
    public static final String f45716c = "255.255.255.255";

    /* renamed from: d  reason: collision with root package name */
    public static final int f45717d = 5000;

    /* renamed from: a  reason: collision with root package name */
    private d f45718a = new d();

    private ArrayList<a> a(int i10, String str, int i11) {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<a> arrayList = new ArrayList<>();
        try {
            byte[] c10 = e.c();
            this.f45718a.d();
            this.f45718a.a(c10, i10, str);
            while (true) {
                byte[] e10 = this.f45718a.e(500);
                if (e10 != null && e10.length > 0) {
                    a e11 = e.e(e10);
                    e11.f(this.f45718a.c());
                    arrayList.add(e11);
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (e10 == null && currentTimeMillis2 >= (((long) i11) + currentTimeMillis) - 1) {
                    break;
                }
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (Throwable th2) {
            this.f45718a.b();
            throw th2;
        }
        this.f45718a.b();
        return arrayList;
    }

    public ArrayList<a> b() {
        return a(9999, "255.255.255.255", 5000);
    }
}
