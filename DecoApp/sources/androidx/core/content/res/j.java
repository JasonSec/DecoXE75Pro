package androidx.core.content.res;

import android.graphics.Typeface;
import androidx.core.content.res.h;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.g f8817a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Typeface f8818b;

    public /* synthetic */ j(h.g gVar, Typeface typeface) {
        this.f8817a = gVar;
        this.f8818b = typeface;
    }

    public final void run() {
        this.f8817a.g(this.f8818b);
    }
}
