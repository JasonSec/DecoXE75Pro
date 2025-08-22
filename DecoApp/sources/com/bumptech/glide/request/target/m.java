package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.l;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.transition.f;

public final class m<Z> extends e<Z> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f19758e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final Handler f19759f = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: d  reason: collision with root package name */
    private final l f19760d;

    class a implements Handler.Callback {
        a() {
        }

        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((m) message.obj).b();
            return true;
        }
    }

    private m(l lVar, int i10, int i11) {
        super(i10, i11);
        this.f19760d = lVar;
    }

    public static <Z> m<Z> c(l lVar, int i10, int i11) {
        return new m<>(lVar, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f19760d.z(this);
    }

    public void j(@Nullable Drawable drawable) {
    }

    public void k(@NonNull Z z10, @Nullable f<? super Z> fVar) {
        e i10 = i();
        if (i10 != null && i10.h()) {
            f19759f.obtainMessage(1, this).sendToTarget();
        }
    }
}
