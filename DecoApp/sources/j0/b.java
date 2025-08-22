package j0;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f16184a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Violation f16185b;

    public /* synthetic */ b(String str, Violation violation) {
        this.f16184a = str;
        this.f16185b = violation;
    }

    public final void run() {
        FragmentStrictMode.g(this.f16184a, this.f16185b);
    }
}
