package com.google.android.material.transition.platform;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.o;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import v2.a;

@RequiresApi(21)
public class l extends SharedElementCallback {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public static WeakReference<View> f25732f;

    /* renamed from: a  reason: collision with root package name */
    private boolean f25733a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f25734b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25735c = false;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Rect f25736d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private d f25737e = new e();

    class a extends r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Window f25738a;

        a(Window window) {
            this.f25738a = window;
        }

        public void onTransitionEnd(Transition transition) {
            l.j(this.f25738a);
        }

        public void onTransitionStart(Transition transition) {
            l.i(this.f25738a);
        }
    }

    class b extends r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f25740a;

        b(Activity activity) {
            this.f25740a = activity;
        }

        public void onTransitionEnd(Transition transition) {
            View view;
            if (!(l.f25732f == null || (view = (View) l.f25732f.get()) == null)) {
                view.setAlpha(1.0f);
                WeakReference unused = l.f25732f = null;
            }
            this.f25740a.finish();
            this.f25740a.overridePendingTransition(0, 0);
        }
    }

    class c extends r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Window f25742a;

        c(Window window) {
            this.f25742a = window;
        }

        public void onTransitionStart(Transition transition) {
            l.i(this.f25742a);
        }
    }

    public interface d {
        @Nullable
        n a(@NonNull View view);
    }

    public static class e implements d {
        @Nullable
        public n a(@NonNull View view) {
            if (view instanceof r) {
                return ((r) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    @Nullable
    private static Drawable f(Window window) {
        return window.getDecorView().getBackground();
    }

    /* access modifiers changed from: private */
    public static void i(Window window) {
        Drawable f10 = f(window);
        if (f10 != null) {
            f10.mutate().setColorFilter(o.a(0, BlendModeCompat.CLEAR));
        }
    }

    /* access modifiers changed from: private */
    public static void j(Window window) {
        Drawable f10 = f(window);
        if (f10 != null) {
            f10.mutate().clearColorFilter();
        }
    }

    private void n(Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementEnterTransition;
            if (!this.f25735c) {
                window.setSharedElementReenterTransition((Transition) null);
            }
            if (this.f25734b) {
                p(window, materialContainerTransform);
                materialContainerTransform.addListener(new a(window));
            }
        }
    }

    private void o(Activity activity, Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementReturnTransition;
            materialContainerTransform.X(true);
            materialContainerTransform.addListener(new b(activity));
            if (this.f25734b) {
                p(window, materialContainerTransform);
                materialContainerTransform.addListener(new c(window));
            }
        }
    }

    private static void p(Window window, MaterialContainerTransform materialContainerTransform) {
        if (materialContainerTransform.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(materialContainerTransform.getDuration());
        }
    }

    @Nullable
    public d e() {
        return this.f25737e;
    }

    public boolean g() {
        return this.f25735c;
    }

    public boolean h() {
        return this.f25734b;
    }

    public void k(@Nullable d dVar) {
        this.f25737e = dVar;
    }

    public void l(boolean z10) {
        this.f25735c = z10;
    }

    public void m(boolean z10) {
        this.f25734b = z10;
    }

    @Nullable
    public Parcelable onCaptureSharedElementSnapshot(@NonNull View view, @NonNull Matrix matrix, @NonNull RectF rectF) {
        f25732f = new WeakReference<>(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Nullable
    public View onCreateSnapshotView(@NonNull Context context, @Nullable Parcelable parcelable) {
        WeakReference<View> weakReference;
        View view;
        n a10;
        View onCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (!(onCreateSnapshotView == null || (weakReference = f25732f) == null || this.f25737e == null || (view = weakReference.get()) == null || (a10 = this.f25737e.a(view)) == null)) {
            onCreateSnapshotView.setTag(a.h.mtrl_motion_snapshot_view, a10);
        }
        return onCreateSnapshotView;
    }

    public void onMapSharedElements(@NonNull List<String> list, @NonNull Map<String, View> map) {
        View view;
        Activity a10;
        if (!list.isEmpty() && !map.isEmpty() && (view = map.get(list.get(0))) != null && (a10 = com.google.android.material.internal.c.a(view.getContext())) != null) {
            Window window = a10.getWindow();
            if (this.f25733a) {
                n(window);
            } else {
                o(a10, window);
            }
        }
    }

    public void onSharedElementEnd(@NonNull List<String> list, @NonNull List<View> list2, @NonNull List<View> list3) {
        if (!list2.isEmpty()) {
            int i10 = a.h.mtrl_motion_snapshot_view;
            if (list2.get(0).getTag(i10) instanceof View) {
                list2.get(0).setTag(i10, (Object) null);
            }
        }
        if (!this.f25733a && !list2.isEmpty()) {
            this.f25736d = t.j(list2.get(0));
        }
        this.f25733a = false;
    }

    public void onSharedElementStart(@NonNull List<String> list, @NonNull List<View> list2, @NonNull List<View> list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            list2.get(0).setTag(a.h.mtrl_motion_snapshot_view, list3.get(0));
        }
        if (!this.f25733a && !list2.isEmpty() && this.f25736d != null) {
            View view = list2.get(0);
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f25736d.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f25736d.height(), 1073741824));
            Rect rect = this.f25736d;
            view.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }
}
