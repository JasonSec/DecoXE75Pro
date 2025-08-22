package androidx.camera.mlkit.vision;

import android.graphics.Matrix;
import android.media.Image;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.q1;
import androidx.camera.core.y1;
import androidx.camera.view.TransformExperimental;
import androidx.core.util.d;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.apache.commons.net.nntp.h;

@RequiresApi(21)
public class c implements ImageAnalysis.a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f5165g = "MlKitAnalyzer";

    /* renamed from: h  reason: collision with root package name */
    private static final Size f5166h = new Size(h.G, 360);
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Detector<?>> f5167a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5168b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final d<a> f5169c;

    /* renamed from: d  reason: collision with root package name */
    final androidx.camera.view.transform.c f5170d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Executor f5171e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Matrix f5172f;

    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<Detector<?>, Object> f5173a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Map<Detector<?>, Throwable> f5174b;

        /* renamed from: c  reason: collision with root package name */
        private final long f5175c;

        public a(@NonNull Map<Detector<?>, Object> map, long j10, @NonNull Map<Detector<?>, Throwable> map2) {
            this.f5173a = map;
            this.f5174b = map2;
            this.f5175c = j10;
        }

        private void a(@NonNull Detector<?> detector) {
            Preconditions.checkArgument(this.f5173a.containsKey(detector) || this.f5174b.containsKey(detector), "The detector does not exist");
        }

        @Nullable
        public Throwable b(@NonNull Detector<?> detector) {
            a(detector);
            return this.f5174b.get(detector);
        }

        public long c() {
            return this.f5175c;
        }

        @Nullable
        public <T> T d(@NonNull Detector<T> detector) {
            a(detector);
            return this.f5173a.get(detector);
        }
    }

    @OptIn(markerClass = {TransformExperimental.class})
    public c(@NonNull List<Detector<?>> list, int i10, @NonNull Executor executor, @NonNull d<a> dVar) {
        if (i10 != 0) {
            for (Detector<?> g22 : list) {
                Preconditions.checkArgument(g22.g2() != 7, "Segmentation only works with COORDINATE_SYSTEM_ORIGINAL");
            }
        }
        this.f5167a = new ArrayList(list);
        this.f5168b = i10;
        this.f5169c = dVar;
        this.f5171e = executor;
        androidx.camera.view.transform.c cVar = new androidx.camera.view.transform.c();
        this.f5170d = cVar;
        cVar.h(true);
    }

    @OptIn(markerClass = {ExperimentalGetImage.class})
    private void g(@NonNull q1 q1Var, int i10, @NonNull Matrix matrix, Map<Detector<?>, Object> map, @NonNull Map<Detector<?>, Throwable> map2) {
        int i11 = i10;
        Map<Detector<?>, Throwable> map3 = map2;
        Image v32 = q1Var.v3();
        if (v32 == null) {
            y1.c(f5165g, "Image is null.");
            q1Var.close();
        } else if (i11 > this.f5167a.size() - 1) {
            q1Var.close();
            q1 q1Var2 = q1Var;
            this.f5171e.execute(new a(this, map, q1Var, map3));
        } else {
            q1 q1Var3 = q1Var;
            Map<Detector<?>, Object> map4 = map;
            Detector detector = this.f5167a.get(i10);
            try {
                detector.d2(v32, q1Var.e3().c(), matrix).addOnCompleteListener(this.f5171e, new b(this, map2, detector, map, q1Var, i10, matrix));
            } catch (Exception e10) {
                map3.put(detector, new RuntimeException("Failed to process the image.", e10));
                g(q1Var, i11 + 1, matrix, map, map2);
            }
        }
    }

    @NonNull
    private Size h(int i10) {
        return (i10 == 1 || i10 == 4) ? new Size(1280, 720) : f5166h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Map map, q1 q1Var, Map map2) {
        this.f5169c.accept(new a(map, q1Var.e3().d(), map2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(Map map, Detector detector, Map map2, q1 q1Var, int i10, Matrix matrix, Task task) {
        Object exception;
        if (task.isCanceled()) {
            exception = new CancellationException("The task is canceled.");
        } else if (task.isSuccessful()) {
            map2.put(detector, task.getResult());
            g(q1Var, i10 + 1, matrix, map2, map);
        } else {
            exception = task.getException();
        }
        map.put(detector, exception);
        g(q1Var, i10 + 1, matrix, map2, map);
    }

    @NonNull
    public final Size a() {
        Size size = f5166h;
        for (Detector<?> g22 : this.f5167a) {
            Size h10 = h(g22.g2());
            if (h10.getHeight() * h10.getWidth() > size.getWidth() * size.getHeight()) {
                size = h10;
            }
        }
        return size;
    }

    public final int b() {
        return this.f5168b;
    }

    public final void c(@Nullable Matrix matrix) {
        if (matrix == null) {
            this.f5172f = null;
        } else {
            this.f5172f = new Matrix(matrix);
        }
    }

    @OptIn(markerClass = {TransformExperimental.class})
    public final void d(@NonNull q1 q1Var) {
        Matrix matrix = new Matrix();
        if (this.f5168b != 0) {
            Matrix matrix2 = this.f5172f;
            if (matrix2 == null) {
                y1.a(f5165g, "Transform is null.");
                q1Var.close();
                return;
            }
            new androidx.camera.view.transform.a(this.f5170d.b(q1Var), new androidx.camera.view.transform.d(matrix2, new Size(q1Var.t2().width(), q1Var.t2().height()))).d(matrix);
        }
        g(q1Var, 0, matrix, new HashMap(), new HashMap());
    }
}
