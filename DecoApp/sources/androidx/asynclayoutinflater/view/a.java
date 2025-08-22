package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.util.q;
import java.util.concurrent.ArrayBlockingQueue;

public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f2318e = "AsyncLayoutInflater";

    /* renamed from: a  reason: collision with root package name */
    LayoutInflater f2319a;

    /* renamed from: b  reason: collision with root package name */
    Handler f2320b;

    /* renamed from: c  reason: collision with root package name */
    d f2321c;

    /* renamed from: d  reason: collision with root package name */
    private Handler.Callback f2322d = new C0021a();

    /* renamed from: androidx.asynclayoutinflater.view.a$a  reason: collision with other inner class name */
    class C0021a implements Handler.Callback {
        C0021a() {
        }

        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f2328d == null) {
                cVar.f2328d = a.this.f2319a.inflate(cVar.f2327c, cVar.f2326b, false);
            }
            cVar.f2329e.a(cVar.f2328d, cVar.f2327c, cVar.f2326b);
            a.this.f2321c.d(cVar);
            return true;
        }
    }

    private static class b extends LayoutInflater {

        /* renamed from: a  reason: collision with root package name */
        private static final String[] f2324a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        /* access modifiers changed from: protected */
        public View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            String[] strArr = f2324a;
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                try {
                    View createView = createView(str, strArr[i10], attributeSet);
                    if (createView != null) {
                        return createView;
                    }
                    i10++;
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        a f2325a;

        /* renamed from: b  reason: collision with root package name */
        ViewGroup f2326b;

        /* renamed from: c  reason: collision with root package name */
        int f2327c;

        /* renamed from: d  reason: collision with root package name */
        View f2328d;

        /* renamed from: e  reason: collision with root package name */
        e f2329e;

        c() {
        }
    }

    private static class d extends Thread {

        /* renamed from: c  reason: collision with root package name */
        private static final d f2330c;

        /* renamed from: a  reason: collision with root package name */
        private ArrayBlockingQueue<c> f2331a = new ArrayBlockingQueue<>(10);

        /* renamed from: b  reason: collision with root package name */
        private q.c<c> f2332b = new q.c<>(10);

        static {
            d dVar = new d();
            f2330c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f2330c;
        }

        public void a(c cVar) {
            try {
                this.f2331a.put(cVar);
            } catch (InterruptedException e10) {
                throw new RuntimeException("Failed to enqueue async inflate request", e10);
            }
        }

        public c c() {
            c acquire = this.f2332b.acquire();
            return acquire == null ? new c() : acquire;
        }

        public void d(c cVar) {
            cVar.f2329e = null;
            cVar.f2325a = null;
            cVar.f2326b = null;
            cVar.f2327c = 0;
            cVar.f2328d = null;
            this.f2332b.a(cVar);
        }

        public void e() {
            try {
                c take = this.f2331a.take();
                try {
                    take.f2328d = take.f2325a.f2319a.inflate(take.f2327c, take.f2326b, false);
                } catch (RuntimeException e10) {
                    Log.w(a.f2318e, "Failed to inflate resource in the background! Retrying on the UI thread", e10);
                }
                Message.obtain(take.f2325a.f2320b, 0, take).sendToTarget();
            } catch (InterruptedException e11) {
                Log.w(a.f2318e, e11);
            }
        }

        public void run() {
            while (true) {
                e();
            }
        }
    }

    public interface e {
        void a(@NonNull View view, @LayoutRes int i10, @Nullable ViewGroup viewGroup);
    }

    public a(@NonNull Context context) {
        this.f2319a = new b(context);
        this.f2320b = new Handler(this.f2322d);
        this.f2321c = d.b();
    }

    @UiThread
    public void a(@LayoutRes int i10, @Nullable ViewGroup viewGroup, @NonNull e eVar) {
        if (eVar != null) {
            c c10 = this.f2321c.c();
            c10.f2325a = this;
            c10.f2327c = i10;
            c10.f2326b = viewGroup;
            c10.f2329e = eVar;
            this.f2321c.a(c10);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }
}
