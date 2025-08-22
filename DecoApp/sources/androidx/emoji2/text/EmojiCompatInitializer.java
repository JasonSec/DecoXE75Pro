package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.os.b0;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

public class EmojiCompatInitializer implements androidx.startup.b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    private static final long f11179a = 500;

    /* renamed from: b  reason: collision with root package name */
    private static final String f11180b = "EmojiCompatInitializer";

    @RequiresApi(19)
    static class a extends EmojiCompat.c {
        protected a(Context context) {
            super(new b(context));
            f(1);
        }
    }

    @RequiresApi(19)
    static class b implements EmojiCompat.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f11183a;

        class a extends EmojiCompat.h {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ EmojiCompat.h f11184a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f11185b;

            a(EmojiCompat.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f11184a = hVar;
                this.f11185b = threadPoolExecutor;
            }

            public void a(@Nullable Throwable th2) {
                try {
                    this.f11184a.a(th2);
                } finally {
                    this.f11185b.shutdown();
                }
            }

            public void b(@NonNull n nVar) {
                try {
                    this.f11184a.b(nVar);
                } finally {
                    this.f11185b.shutdown();
                }
            }
        }

        b(Context context) {
            this.f11183a = context.getApplicationContext();
        }

        public void a(@NonNull EmojiCompat.h hVar) {
            ThreadPoolExecutor c10 = c.c(EmojiCompatInitializer.f11180b);
            c10.execute(new f(this, hVar, c10));
        }

        /* access modifiers changed from: package-private */
        @WorkerThread
        /* renamed from: c */
        public void d(@NonNull EmojiCompat.h hVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                j a10 = d.a(this.f11183a);
                if (a10 != null) {
                    a10.l(threadPoolExecutor);
                    a10.a().a(new a(hVar, threadPoolExecutor));
                    return;
                }
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            } catch (Throwable th2) {
                hVar.a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class c implements Runnable {
        c() {
        }

        public void run() {
            try {
                b0.b("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.n()) {
                    EmojiCompat.b().q();
                }
            } finally {
                b0.d();
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public Boolean create(@NonNull Context context) {
        EmojiCompat.m(new a(context));
        b(context);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(19)
    public void b(@NonNull Context context) {
        final Lifecycle lifecycle = ((x) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new i() {
            public void onResume(@NonNull x xVar) {
                EmojiCompatInitializer.this.c();
                lifecycle.c(this);
            }
        });
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(19)
    public void c() {
        c.e().postDelayed(new c(), 500);
    }

    @NonNull
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
