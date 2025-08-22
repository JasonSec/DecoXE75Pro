package androidx.camera.mlkit.vision;

import android.graphics.Matrix;
import androidx.camera.core.q1;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.Map;

public final /* synthetic */ class b implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f5158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f5159b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Detector f5160c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Map f5161d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1 f5162e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f5163f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Matrix f5164g;

    public /* synthetic */ b(c cVar, Map map, Detector detector, Map map2, q1 q1Var, int i10, Matrix matrix) {
        this.f5158a = cVar;
        this.f5159b = map;
        this.f5160c = detector;
        this.f5161d = map2;
        this.f5162e = q1Var;
        this.f5163f = i10;
        this.f5164g = matrix;
    }

    public final void onComplete(Task task) {
        this.f5158a.j(this.f5159b, this.f5160c, this.f5161d, this.f5162e, this.f5163f, this.f5164g, task);
    }
}
