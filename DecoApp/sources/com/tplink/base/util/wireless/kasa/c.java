package com.tplink.base.util.wireless.kasa;

import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.z;
import java.util.ArrayList;

public class c {

    class a implements c0<ArrayList<a>> {

        /* renamed from: a  reason: collision with root package name */
        b f45719a = new b();

        a() {
        }

        public void subscribe(b0<ArrayList<a>> b0Var) {
            b0Var.onNext(this.f45719a.b());
            b0Var.onComplete();
        }
    }

    public static z<ArrayList<a>> a() {
        return z.create(new a());
    }
}
