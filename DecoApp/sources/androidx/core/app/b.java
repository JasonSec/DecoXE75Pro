package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Display;
import android.view.DragEvent;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.content.i0;
import androidx.core.os.BuildCompat;
import androidx.core.view.y;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class b extends ContextCompat {

    /* renamed from: a  reason: collision with root package name */
    private static j f8443a;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f8444a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f8445b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8446c;

        a(String[] strArr, Activity activity, int i10) {
            this.f8444a = strArr;
            this.f8445b = activity;
            this.f8446c = i10;
        }

        public void run() {
            int[] iArr = new int[this.f8444a.length];
            PackageManager packageManager = this.f8445b.getPackageManager();
            String packageName = this.f8445b.getPackageName();
            int length = this.f8444a.length;
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = packageManager.checkPermission(this.f8444a[i10], packageName);
            }
            ((i) this.f8445b).onRequestPermissionsResult(this.f8446c, this.f8444a, iArr);
        }
    }

    @RequiresApi(16)
    /* renamed from: androidx.core.app.b$b  reason: collision with other inner class name */
    static class C0057b {
        private C0057b() {
        }

        @DoNotInline
        static void a(Activity activity) {
            activity.finishAffinity();
        }

        @DoNotInline
        static void b(Activity activity, Intent intent, int i10, Bundle bundle) {
            activity.startActivityForResult(intent, i10, bundle);
        }

        @DoNotInline
        static void c(Activity activity, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
            activity.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    @RequiresApi(21)
    static class c {
        private c() {
        }

        @DoNotInline
        static void a(Activity activity) {
            activity.finishAfterTransition();
        }

        @DoNotInline
        static void b(Activity activity) {
            activity.postponeEnterTransition();
        }

        @DoNotInline
        static void c(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        static void d(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        @DoNotInline
        static void e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    @RequiresApi(22)
    static class d {
        private d() {
        }

        @DoNotInline
        static Uri a(Activity activity) {
            return activity.getReferrer();
        }
    }

    @RequiresApi(23)
    static class e {
        private e() {
        }

        /* access modifiers changed from: package-private */
        @DoNotInline
        public static void a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        @DoNotInline
        static void b(Activity activity, String[] strArr, int i10) {
            activity.requestPermissions(strArr, i10);
        }

        @DoNotInline
        static boolean c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    @RequiresApi(28)
    static class f {
        private f() {
        }

        @DoNotInline
        static <T> T a(Activity activity, int i10) {
            return activity.requireViewById(i10);
        }
    }

    @RequiresApi(30)
    static class g {
        private g() {
        }

        @DoNotInline
        static Display a(ContextWrapper contextWrapper) {
            return contextWrapper.getDisplay();
        }

        @DoNotInline
        static void b(@NonNull Activity activity, @Nullable i0 i0Var, @Nullable Bundle bundle) {
            activity.setLocusContext(i0Var == null ? null : i0Var.c(), bundle);
        }
    }

    @RequiresApi(31)
    static class h {
        private h() {
        }

        @DoNotInline
        static boolean a(@NonNull Activity activity) {
            return activity.isLaunchedFromBubble();
        }
    }

    public interface i {
        void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr);
    }

    public interface j {
        boolean a(@NonNull Activity activity, @IntRange(from = 0) int i10, int i11, @Nullable Intent intent);

        boolean b(@NonNull Activity activity, @NonNull String[] strArr, @IntRange(from = 0) int i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface k {
        void I(int i10);
    }

    @RequiresApi(21)
    static class l extends SharedElementCallback {

        /* renamed from: a  reason: collision with root package name */
        private final z4 f8447a;

        l(z4 z4Var) {
            this.f8447a = z4Var;
        }

        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f8447a.b(view, matrix, rectF);
        }

        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f8447a.c(context, parcelable);
        }

        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f8447a.d(list, map);
        }

        public void onRejectSharedElements(List<View> list) {
            this.f8447a.e(list);
        }

        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f8447a.f(list, list2, list3);
        }

        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f8447a.g(list, list2, list3);
        }

        @RequiresApi(23)
        public void onSharedElementsArrived(List<String> list, List<View> list2, SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f8447a.h(list, list2, new g(onSharedElementsReadyListener));
        }
    }

    protected b() {
    }

    public static void b(@NonNull Activity activity) {
        C0057b.a(activity);
    }

    public static void c(@NonNull Activity activity) {
        c.a(activity);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static j d() {
        return f8443a;
    }

    @Nullable
    public static Uri e(@NonNull Activity activity) {
        return d.a(activity);
    }

    @Deprecated
    public static boolean f(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    public static boolean g(@NonNull Activity activity) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return h.a(activity);
        }
        if (i10 == 30) {
            return (g.a(activity) == null || g.a(activity).getDisplayId() == 0) ? false : true;
        }
        if (i10 == 29) {
            return (activity.getWindowManager().getDefaultDisplay() == null || activity.getWindowManager().getDefaultDisplay().getDisplayId() == 0) ? false : true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(Activity activity) {
        if (!activity.isFinishing() && !j.i(activity)) {
            activity.recreate();
        }
    }

    public static void i(@NonNull Activity activity) {
        c.b(activity);
    }

    public static void j(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new a(activity));
        }
    }

    @Nullable
    public static y k(@NonNull Activity activity, @NonNull DragEvent dragEvent) {
        return y.b(activity, dragEvent);
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static void l(@NonNull Activity activity, @NonNull String[] strArr, @IntRange(from = 0) int i10) {
        j jVar = f8443a;
        if (jVar == null || !jVar.b(activity, strArr, i10)) {
            HashSet hashSet = new HashSet();
            int i11 = 0;
            while (i11 < strArr.length) {
                if (!TextUtils.isEmpty(strArr[i11])) {
                    if (!BuildCompat.k() && TextUtils.equals(strArr[i11], "android.permission.POST_NOTIFICATIONS")) {
                        hashSet.add(Integer.valueOf(i11));
                    }
                    i11++;
                } else {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
            }
            int size = hashSet.size();
            String[] strArr2 = size > 0 ? new String[(strArr.length - size)] : strArr;
            if (size > 0) {
                if (size != strArr.length) {
                    int i12 = 0;
                    for (int i13 = 0; i13 < strArr.length; i13++) {
                        if (!hashSet.contains(Integer.valueOf(i13))) {
                            strArr2[i12] = strArr[i13];
                            i12++;
                        }
                    }
                } else {
                    return;
                }
            }
            if (activity instanceof k) {
                ((k) activity).I(i10);
            }
            e.b(activity, strArr, i10);
        }
    }

    @NonNull
    public static <T extends View> T m(@NonNull Activity activity, @IdRes int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) f.a(activity, i10);
        }
        T findViewById = activity.findViewById(i10);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    public static void n(@NonNull Activity activity, @Nullable z4 z4Var) {
        c.c(activity, z4Var != null ? new l(z4Var) : null);
    }

    public static void o(@NonNull Activity activity, @Nullable z4 z4Var) {
        c.d(activity, z4Var != null ? new l(z4Var) : null);
    }

    public static void p(@NonNull Activity activity, @Nullable i0 i0Var, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 30) {
            g.b(activity, i0Var, bundle);
        }
    }

    public static void q(@Nullable j jVar) {
        f8443a = jVar;
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static boolean r(@NonNull Activity activity, @NonNull String str) {
        if (BuildCompat.k() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return e.c(activity, str);
        }
        return false;
    }

    public static void s(@NonNull Activity activity, @NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        C0057b.b(activity, intent, i10, bundle);
    }

    public static void t(@NonNull Activity activity, @NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        C0057b.c(activity, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public static void u(@NonNull Activity activity) {
        c.e(activity);
    }
}
