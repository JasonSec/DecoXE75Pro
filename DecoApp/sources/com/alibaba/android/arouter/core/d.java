package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Route(path = "/arouter/service/interceptor")
public class d implements InterceptorService {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static boolean f17261a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Object f17262b = new Object();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Postcard f17263a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InterceptorCallback f17264b;

        a(Postcard postcard, InterceptorCallback interceptorCallback) {
            this.f17263a = postcard;
            this.f17264b = interceptorCallback;
        }

        public void run() {
            InterceptorCallback interceptorCallback;
            Throwable th2;
            com.alibaba.android.arouter.thread.a aVar = new com.alibaba.android.arouter.thread.a(f.f17280f.size());
            try {
                d.a(0, aVar, this.f17263a);
                aVar.await((long) this.f17263a.getTimeout(), TimeUnit.SECONDS);
                if (aVar.getCount() > 0) {
                    interceptorCallback = this.f17264b;
                    th2 = new HandlerException("The interceptor processing timed out.");
                } else if (this.f17263a.getTag() != null) {
                    interceptorCallback = this.f17264b;
                    th2 = (Throwable) this.f17263a.getTag();
                } else {
                    this.f17264b.onContinue(this.f17263a);
                    return;
                }
                interceptorCallback.onInterrupt(th2);
            } catch (Exception e10) {
                this.f17264b.onInterrupt(e10);
            }
        }
    }

    static class b implements InterceptorCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.alibaba.android.arouter.thread.a f17266a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f17267b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Postcard f17268c;

        b(com.alibaba.android.arouter.thread.a aVar, int i10, Postcard postcard) {
            this.f17266a = aVar;
            this.f17267b = i10;
            this.f17268c = postcard;
        }

        public void onContinue(Postcard postcard) {
            this.f17266a.countDown();
            d.a(this.f17267b + 1, this.f17266a, postcard);
        }

        public void onInterrupt(Throwable th2) {
            Postcard postcard = this.f17268c;
            if (th2 == null) {
                th2 = new HandlerException("No message.");
            }
            postcard.setTag(th2);
            this.f17266a.a();
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17269a;

        c(Context context) {
            this.f17269a = context;
        }

        public void run() {
            if (com.alibaba.android.arouter.utils.d.b(f.f17279e)) {
                for (Map.Entry<Integer, Class<? extends IInterceptor>> value : f.f17279e.entrySet()) {
                    Class cls = (Class) value.getValue();
                    try {
                        IInterceptor iInterceptor = (IInterceptor) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                        iInterceptor.init(this.f17269a);
                        f.f17280f.add(iInterceptor);
                    } catch (Exception e10) {
                        throw new HandlerException("ARouter::ARouter init interceptor error! name = [" + cls.getName() + "], reason = [" + e10.getMessage() + "]");
                    }
                }
                boolean unused = d.f17261a = true;
                com.alibaba.android.arouter.launcher.a.f17286e.info("ARouter::", "ARouter interceptors init over.");
                synchronized (d.f17262b) {
                    d.f17262b.notifyAll();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static void a(int i10, com.alibaba.android.arouter.thread.a aVar, Postcard postcard) {
        if (i10 < f.f17280f.size()) {
            f.f17280f.get(i10).process(postcard, new b(aVar, i10, postcard));
        }
    }

    private static void e() {
        synchronized (f17262b) {
            while (!f17261a) {
                try {
                    f17262b.wait(10000);
                } catch (InterruptedException e10) {
                    throw new HandlerException("ARouter::Interceptor init cost too much time error! reason = [" + e10.getMessage() + "]");
                }
            }
        }
    }

    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (com.alibaba.android.arouter.utils.d.b(f.f17279e)) {
            e();
            if (!f17261a) {
                interceptorCallback.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
            } else {
                e.f17272b.execute(new a(postcard, interceptorCallback));
            }
        } else {
            interceptorCallback.onContinue(postcard);
        }
    }

    public void init(Context context) {
        e.f17272b.execute(new c(context));
    }
}
