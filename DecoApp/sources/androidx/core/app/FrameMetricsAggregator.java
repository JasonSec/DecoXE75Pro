package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class FrameMetricsAggregator {

    /* renamed from: b  reason: collision with root package name */
    public static final int f8089b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f8090c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f8091d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f8092e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f8093f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f8094g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f8095h = 6;

    /* renamed from: i  reason: collision with root package name */
    public static final int f8096i = 7;

    /* renamed from: j  reason: collision with root package name */
    public static final int f8097j = 8;

    /* renamed from: k  reason: collision with root package name */
    private static final int f8098k = 8;

    /* renamed from: l  reason: collision with root package name */
    public static final int f8099l = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f8100m = 2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f8101n = 4;

    /* renamed from: o  reason: collision with root package name */
    public static final int f8102o = 8;

    /* renamed from: p  reason: collision with root package name */
    public static final int f8103p = 16;

    /* renamed from: q  reason: collision with root package name */
    public static final int f8104q = 32;

    /* renamed from: r  reason: collision with root package name */
    public static final int f8105r = 64;

    /* renamed from: s  reason: collision with root package name */
    public static final int f8106s = 128;

    /* renamed from: t  reason: collision with root package name */
    public static final int f8107t = 256;

    /* renamed from: u  reason: collision with root package name */
    public static final int f8108u = 511;

    /* renamed from: a  reason: collision with root package name */
    private final b f8109a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MetricType {
    }

    @RequiresApi(24)
    private static class a extends b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f8110e = 1000000;

        /* renamed from: f  reason: collision with root package name */
        private static final int f8111f = 500000;

        /* renamed from: g  reason: collision with root package name */
        private static HandlerThread f8112g;

        /* renamed from: h  reason: collision with root package name */
        private static Handler f8113h;

        /* renamed from: a  reason: collision with root package name */
        int f8114a;

        /* renamed from: b  reason: collision with root package name */
        SparseIntArray[] f8115b = new SparseIntArray[9];

        /* renamed from: c  reason: collision with root package name */
        private final ArrayList<WeakReference<Activity>> f8116c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f8117d = new C0054a();

        /* renamed from: androidx.core.app.FrameMetricsAggregator$a$a  reason: collision with other inner class name */
        class C0054a implements Window.OnFrameMetricsAvailableListener {
            C0054a() {
            }

            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f8114a & 1) != 0) {
                    aVar.f(aVar.f8115b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f8114a & 2) != 0) {
                    aVar2.f(aVar2.f8115b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f8114a & 4) != 0) {
                    aVar3.f(aVar3.f8115b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f8114a & 8) != 0) {
                    aVar4.f(aVar4.f8115b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f8114a & 16) != 0) {
                    aVar5.f(aVar5.f8115b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f8114a & 64) != 0) {
                    aVar6.f(aVar6.f8115b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f8114a & 32) != 0) {
                    aVar7.f(aVar7.f8115b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f8114a & 128) != 0) {
                    aVar8.f(aVar8.f8115b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f8114a & 256) != 0) {
                    aVar9.f(aVar9.f8115b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f8114a = i10;
        }

        public void a(Activity activity) {
            if (f8112g == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f8112g = handlerThread;
                handlerThread.start();
                f8113h = new Handler(f8112g.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f8115b;
                if (sparseIntArrayArr[i10] == null && (this.f8114a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f8117d, f8113h);
            this.f8116c.add(new WeakReference(activity));
        }

        public SparseIntArray[] b() {
            return this.f8115b;
        }

        public SparseIntArray[] c(Activity activity) {
            Iterator<WeakReference<Activity>> it2 = this.f8116c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WeakReference next = it2.next();
                if (next.get() == activity) {
                    this.f8116c.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f8117d);
            return this.f8115b;
        }

        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f8115b;
            this.f8115b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        public SparseIntArray[] e() {
            for (int size = this.f8116c.size() - 1; size >= 0; size--) {
                WeakReference weakReference = this.f8116c.get(size);
                Activity activity = (Activity) weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f8117d);
                    this.f8116c.remove(size);
                }
            }
            return this.f8115b;
        }

        /* access modifiers changed from: package-private */
        public void f(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    private static class b {
        b() {
        }

        public void a(Activity activity) {
        }

        public SparseIntArray[] b() {
            return null;
        }

        public SparseIntArray[] c(Activity activity) {
            return null;
        }

        public SparseIntArray[] d() {
            return null;
        }

        public SparseIntArray[] e() {
            return null;
        }
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i10) {
        this.f8109a = new a(i10);
    }

    public void a(@NonNull Activity activity) {
        this.f8109a.a(activity);
    }

    @Nullable
    public SparseIntArray[] b() {
        return this.f8109a.b();
    }

    @Nullable
    public SparseIntArray[] c(@NonNull Activity activity) {
        return this.f8109a.c(activity);
    }

    @Nullable
    public SparseIntArray[] d() {
        return this.f8109a.d();
    }

    @Nullable
    public SparseIntArray[] e() {
        return this.f8109a.e();
    }
}
