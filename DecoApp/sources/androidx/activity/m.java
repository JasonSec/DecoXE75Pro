package androidx.activity;

import androidx.core.util.d;

public final /* synthetic */ class m implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnBackPressedDispatcher f112a;

    public /* synthetic */ m(OnBackPressedDispatcher onBackPressedDispatcher) {
        this.f112a = onBackPressedDispatcher;
    }

    public final void accept(Object obj) {
        this.f112a.f((Boolean) obj);
    }
}
