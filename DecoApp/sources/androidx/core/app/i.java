package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.n;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8495a = "android.activity.usage_time";

    /* renamed from: b  reason: collision with root package name */
    public static final String f8496b = "android.usage_time_packages";

    @RequiresApi(16)
    private static class a extends i {

        /* renamed from: c  reason: collision with root package name */
        private final ActivityOptions f8497c;

        a(ActivityOptions activityOptions) {
            this.f8497c = activityOptions;
        }

        public Rect a() {
            return e.a(this.f8497c);
        }

        public void j(@NonNull PendingIntent pendingIntent) {
            d.c(this.f8497c, pendingIntent);
        }

        @NonNull
        public i k(@Nullable Rect rect) {
            return new a(e.b(this.f8497c, rect));
        }

        public Bundle l() {
            return this.f8497c.toBundle();
        }

        public void m(@NonNull i iVar) {
            if (iVar instanceof a) {
                this.f8497c.update(((a) iVar).f8497c);
            }
        }
    }

    @RequiresApi(16)
    static class b {
        private b() {
        }

        @DoNotInline
        static ActivityOptions a(Context context, int i10, int i11) {
            return ActivityOptions.makeCustomAnimation(context, i10, i11);
        }

        @DoNotInline
        static ActivityOptions b(View view, int i10, int i11, int i12, int i13) {
            return ActivityOptions.makeScaleUpAnimation(view, i10, i11, i12, i13);
        }

        @DoNotInline
        static ActivityOptions c(View view, Bitmap bitmap, int i10, int i11) {
            return ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i10, i11);
        }
    }

    @RequiresApi(21)
    static class c {
        private c() {
        }

        @DoNotInline
        static ActivityOptions a(Activity activity, View view, String str) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
        }

        @DoNotInline
        @SafeVarargs
        static ActivityOptions b(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }

        @DoNotInline
        static ActivityOptions c() {
            return ActivityOptions.makeTaskLaunchBehind();
        }
    }

    @RequiresApi(23)
    static class d {
        private d() {
        }

        @DoNotInline
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }

        @DoNotInline
        static ActivityOptions b(View view, int i10, int i11, int i12, int i13) {
            return ActivityOptions.makeClipRevealAnimation(view, i10, i11, i12, i13);
        }

        @DoNotInline
        static void c(ActivityOptions activityOptions, PendingIntent pendingIntent) {
            activityOptions.requestUsageTimeReport(pendingIntent);
        }
    }

    @RequiresApi(24)
    static class e {
        private e() {
        }

        @DoNotInline
        static Rect a(ActivityOptions activityOptions) {
            return activityOptions.getLaunchBounds();
        }

        @DoNotInline
        static ActivityOptions b(ActivityOptions activityOptions, Rect rect) {
            return activityOptions.setLaunchBounds(rect);
        }
    }

    protected i() {
    }

    @NonNull
    public static i b() {
        return new a(d.a());
    }

    @NonNull
    public static i c(@NonNull View view, int i10, int i11, int i12, int i13) {
        return new a(d.b(view, i10, i11, i12, i13));
    }

    @NonNull
    public static i d(@NonNull Context context, int i10, int i11) {
        return new a(b.a(context, i10, i11));
    }

    @NonNull
    public static i e(@NonNull View view, int i10, int i11, int i12, int i13) {
        return new a(b.b(view, i10, i11, i12, i13));
    }

    @NonNull
    public static i f(@NonNull Activity activity, @NonNull View view, @NonNull String str) {
        return new a(c.a(activity, view, str));
    }

    @NonNull
    public static i g(@NonNull Activity activity, @Nullable n<View, String>... nVarArr) {
        Pair[] pairArr;
        if (nVarArr != null) {
            pairArr = new Pair[nVarArr.length];
            for (int i10 = 0; i10 < nVarArr.length; i10++) {
                n<View, String> nVar = nVarArr[i10];
                pairArr[i10] = Pair.create((View) nVar.f9452a, (String) nVar.f9453b);
            }
        } else {
            pairArr = null;
        }
        return new a(c.b(activity, pairArr));
    }

    @NonNull
    public static i h() {
        return new a(c.c());
    }

    @NonNull
    public static i i(@NonNull View view, @NonNull Bitmap bitmap, int i10, int i11) {
        return new a(b.c(view, bitmap, i10, i11));
    }

    @Nullable
    public Rect a() {
        return null;
    }

    public void j(@NonNull PendingIntent pendingIntent) {
    }

    @NonNull
    public i k(@Nullable Rect rect) {
        return this;
    }

    @Nullable
    public Bundle l() {
        return null;
    }

    public void m(@NonNull i iVar) {
    }
}
