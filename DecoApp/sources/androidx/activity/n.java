package androidx.activity;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnBackPressedDispatcher f113a;

    public /* synthetic */ n(OnBackPressedDispatcher onBackPressedDispatcher) {
        this.f113a = onBackPressedDispatcher;
    }

    public final void run() {
        this.f113a.g();
    }
}
