package i;

import androidx.concurrent.futures.b;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f16174a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f16175b;

    public /* synthetic */ a(b bVar, Callable callable) {
        this.f16174a = bVar;
        this.f16175b = callable;
    }

    public final void run() {
        b.c(this.f16174a, this.f16175b);
    }
}
