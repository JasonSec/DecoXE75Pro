package androidx.emoji2.text;

import android.os.Handler;
import java.util.concurrent.Executor;

public final /* synthetic */ class b implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Handler f11195a;

    public /* synthetic */ b(Handler handler) {
        this.f11195a = handler;
    }

    public final void execute(Runnable runnable) {
        this.f11195a.post(runnable);
    }
}
