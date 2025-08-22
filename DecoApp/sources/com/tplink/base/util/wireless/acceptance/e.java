package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.base.entity.speed.LanSpeedParams;
import com.tplink.base.entity.speed.Protocol;
import com.tplink.base.util.speed.LanSpeedUtil;
import com.tplink.base.util.speed.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class e extends b {

    /* renamed from: j  reason: collision with root package name */
    private static final String f45574j = "e";

    /* renamed from: a  reason: collision with root package name */
    private String f45575a;

    /* renamed from: b  reason: collision with root package name */
    private int f45576b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<Float> f45577c = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<Float> f45578d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<Float> f45579e = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List<Float> f45580f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private b f45581g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45582h = false;

    /* renamed from: i  reason: collision with root package name */
    private WeakReference<Context> f45583i;

    class a implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f45584a;

        a(CountDownLatch countDownLatch) {
            this.f45584a = countDownLatch;
        }

        public void a(float f10) {
            if (f10 > 0.0f) {
                e.this.f45578d.add(Float.valueOf(f10));
            }
        }

        public void b(float f10) {
            if (f10 > 0.0f) {
                e.this.f45577c.add(Float.valueOf(f10));
            }
        }

        public void c() {
            e.this.f45579e.add(Float.valueOf(e.i(e.this.f45577c)));
            e.this.f45580f.add(Float.valueOf(e.i(e.this.f45578d)));
            this.f45584a.countDown();
        }

        public void d() {
        }

        public void onError(String str) {
            e.this.f45579e.add((Object) null);
            e.this.f45580f.add((Object) null);
            this.f45584a.countDown();
        }
    }

    public interface b {
        void a(List<Float> list, List<Float> list2);

        void onStart();
    }

    public e(Context context, String str, int i10, @NonNull b bVar) {
        this.f45575a = str;
        this.f45576b = i10;
        this.f45581g = bVar;
        this.f45583i = new WeakReference<>(context);
    }

    private void h(CountDownLatch countDownLatch) {
        LanSpeedUtil.r(this.f45583i.get(), new LanSpeedParams(this.f45575a, 10, Protocol.TCP, 10), new a(countDownLatch));
    }

    /* access modifiers changed from: private */
    public static float i(List<Float> list) {
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (Float next : list) {
            if (next != null && next.floatValue() > 0.0f) {
                f11 += next.floatValue();
                f10 += 1.0f;
            }
        }
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return f11 / f10;
    }

    public void a() {
        this.f45582h = true;
        LanSpeedUtil.s();
    }

    public void b() {
        this.f45581g.onStart();
        this.f45579e.clear();
        this.f45580f.clear();
        for (int i10 = 0; i10 < this.f45576b && !this.f45582h; i10++) {
            this.f45577c.clear();
            this.f45578d.clear();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            h(countDownLatch);
            try {
                countDownLatch.await();
                Thread.sleep(1500);
            } catch (InterruptedException e10) {
                td.a.g(f45574j, e10.getMessage());
            }
        }
        this.f45581g.a(this.f45579e, this.f45580f);
    }
}
