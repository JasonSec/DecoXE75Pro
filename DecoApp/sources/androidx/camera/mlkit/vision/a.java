package androidx.camera.mlkit.vision;

import androidx.camera.core.q1;
import java.util.Map;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f5154a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f5155b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q1 f5156c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Map f5157d;

    public /* synthetic */ a(c cVar, Map map, q1 q1Var, Map map2) {
        this.f5154a = cVar;
        this.f5155b = map;
        this.f5156c = q1Var;
        this.f5157d = map2;
    }

    public final void run() {
        this.f5154a.i(this.f5155b, this.f5156c, this.f5157d);
    }
}
