package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.base.util.speed.m;
import com.tplink.base.util.speed.o;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class d extends b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f45563i = "d";

    /* renamed from: a  reason: collision with root package name */
    private Context f45564a;

    /* renamed from: b  reason: collision with root package name */
    private int f45565b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<Float> f45566c = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<Float> f45567d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<Float> f45568e = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List<Float> f45569f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private b f45570g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45571h = false;

    class a implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f45572a;

        a(CountDownLatch countDownLatch) {
            this.f45572a = countDownLatch;
        }

        public void a(float f10) {
            if (f10 > 0.0f) {
                d.this.f45567d.add(Float.valueOf(f10));
            }
        }

        public void b(float f10) {
            if (f10 > 0.0f) {
                d.this.f45566c.add(Float.valueOf(f10));
            }
        }

        public void c() {
            List e10 = d.this.f45568e;
            d dVar = d.this;
            e10.add(Float.valueOf(dVar.i(dVar.f45566c)));
            List g10 = d.this.f45569f;
            d dVar2 = d.this;
            g10.add(Float.valueOf(dVar2.i(dVar2.f45567d)));
            this.f45572a.countDown();
        }

        public void d() {
        }

        public void onError(String str) {
            d.this.f45568e.add((Object) null);
            d.this.f45569f.add((Object) null);
            this.f45572a.countDown();
        }
    }

    public interface b {
        void a(List<Float> list, List<Float> list2);

        void onStart();
    }

    public d(Context context, int i10, @NonNull b bVar) {
        this.f45564a = context;
        this.f45565b = i10;
        this.f45570g = bVar;
    }

    private void h(CountDownLatch countDownLatch) {
        m.v(this.f45564a, new ConnectionIpInfoResult(), 1000, 20, new a(countDownLatch));
    }

    /* access modifiers changed from: private */
    public float i(List<Float> list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return 0.0f;
            }
            Float f10 = list.get(size);
            if (f10 != null && f10.floatValue() > 0.0f) {
                return f10.floatValue();
            }
        }
    }

    public void a() {
        this.f45571h = true;
        m.h0();
    }

    public void b() {
        b bVar = this.f45570g;
        if (bVar != null) {
            bVar.onStart();
        }
        this.f45568e.clear();
        this.f45569f.clear();
        for (int i10 = 0; i10 < this.f45565b; i10++) {
            if (this.f45571h) {
                b bVar2 = this.f45570g;
                if (bVar2 != null) {
                    bVar2.a(this.f45568e, this.f45569f);
                    return;
                }
                return;
            }
            this.f45566c.clear();
            this.f45567d.clear();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            h(countDownLatch);
            try {
                countDownLatch.await();
            } catch (InterruptedException e10) {
                td.a.g(f45563i, e10.getMessage());
            }
        }
        b bVar3 = this.f45570g;
        if (bVar3 != null) {
            bVar3.a(this.f45568e, this.f45569f);
        }
    }
}
