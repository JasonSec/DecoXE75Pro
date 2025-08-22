package androidx.window.embedding;

import androidx.window.embedding.p;
import java.util.List;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p.c f15346a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f15347b;

    public /* synthetic */ q(p.c cVar, List list) {
        this.f15346a = cVar;
        this.f15347b = list;
    }

    public final void run() {
        p.c.c(this.f15346a, this.f15347b);
    }
}
