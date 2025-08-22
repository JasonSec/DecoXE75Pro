package com.tplink.base.util.wireless.acceptance;

import androidx.annotation.NonNull;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.util.v;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class f extends b {

    /* renamed from: h  reason: collision with root package name */
    private static final String f45586h = "f";

    /* renamed from: a  reason: collision with root package name */
    private String f45587a;

    /* renamed from: b  reason: collision with root package name */
    private int f45588b;

    /* renamed from: c  reason: collision with root package name */
    private float f45589c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<PingResult> f45590d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public a f45591e;

    /* renamed from: f  reason: collision with root package name */
    private b f45592f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f45593g = false;

    public interface a {
        void a(List<PingResult> list);

        void onStart();
    }

    private class b implements v.c {

        /* renamed from: a  reason: collision with root package name */
        private CountDownLatch f45594a;

        b(CountDownLatch countDownLatch) {
            this.f45594a = countDownLatch;
        }

        public void a(PingResult pingResult) {
            f.this.f45590d.add(pingResult);
            if (f.this.f45593g) {
                if (f.this.f45591e != null) {
                    f.this.f45591e.a(f.this.f45590d);
                }
                CountDownLatch countDownLatch = this.f45594a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }

        public void b(PingResult[] pingResultArr) {
            if (f.this.f45591e != null) {
                f.this.f45591e.a(f.this.f45590d);
            }
            CountDownLatch countDownLatch = this.f45594a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public f(String str, int i10, float f10, @NonNull a aVar) {
        this.f45587a = str;
        this.f45588b = i10;
        this.f45589c = f10;
        this.f45591e = aVar;
    }

    public void a() {
        this.f45593g = true;
        v.m(this.f45592f);
    }

    public void b() {
        a aVar = this.f45591e;
        if (aVar != null) {
            aVar.onStart();
        }
        this.f45590d.clear();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        PingSetting pingSetting = new PingSetting(this.f45587a, Integer.valueOf(this.f45588b * 4), Float.valueOf(this.f45589c));
        b bVar = new b(countDownLatch);
        this.f45592f = bVar;
        v.l(pingSetting, bVar);
        try {
            countDownLatch.await();
        } catch (Exception e10) {
            td.a.g(f45586h, e10.getMessage());
        }
        v.m(this.f45592f);
    }
}
