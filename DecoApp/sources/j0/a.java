package j0;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentStrictMode.b f16182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Violation f16183b;

    public /* synthetic */ a(FragmentStrictMode.b bVar, Violation violation) {
        this.f16182a = bVar;
        this.f16183b = violation;
    }

    public final void run() {
        FragmentStrictMode.f(this.f16182a, this.f16183b);
    }
}
