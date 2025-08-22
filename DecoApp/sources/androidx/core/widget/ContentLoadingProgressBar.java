package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: g  reason: collision with root package name */
    private static final int f10014g = 500;

    /* renamed from: h  reason: collision with root package name */
    private static final int f10015h = 500;

    /* renamed from: a  reason: collision with root package name */
    long f10016a;

    /* renamed from: b  reason: collision with root package name */
    boolean f10017b;

    /* renamed from: c  reason: collision with root package name */
    boolean f10018c;

    /* renamed from: d  reason: collision with root package name */
    boolean f10019d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f10020e;

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f10021f;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f10016a = -1;
        this.f10017b = false;
        this.f10018c = false;
        this.f10019d = false;
        this.f10020e = new g(this);
        this.f10021f = new h(this);
    }

    /* access modifiers changed from: private */
    @UiThread
    public void f() {
        this.f10019d = true;
        removeCallbacks(this.f10021f);
        this.f10018c = false;
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.f10016a;
        long j11 = currentTimeMillis - j10;
        if (j11 >= 500 || j10 == -1) {
            setVisibility(8);
        } else if (!this.f10017b) {
            postDelayed(this.f10020e, 500 - j11);
            this.f10017b = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.f10017b = false;
        this.f10016a = -1;
        setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f10018c = false;
        if (!this.f10019d) {
            this.f10016a = System.currentTimeMillis();
            setVisibility(0);
        }
    }

    private void i() {
        removeCallbacks(this.f10020e);
        removeCallbacks(this.f10021f);
    }

    /* access modifiers changed from: private */
    @UiThread
    public void k() {
        this.f10016a = -1;
        this.f10019d = false;
        removeCallbacks(this.f10020e);
        this.f10017b = false;
        if (!this.f10018c) {
            postDelayed(this.f10021f, 500);
            this.f10018c = true;
        }
    }

    public void e() {
        post(new f(this));
    }

    public void j() {
        post(new e(this));
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }
}
