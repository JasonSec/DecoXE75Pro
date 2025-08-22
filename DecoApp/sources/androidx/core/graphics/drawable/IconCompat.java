package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.h;
import androidx.core.util.m;
import androidx.core.util.r;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

public class IconCompat extends CustomVersionedParcelable {
    @VisibleForTesting
    static final String A = "obj";
    @VisibleForTesting
    static final String B = "int1";
    @VisibleForTesting
    static final String C = "int2";
    @VisibleForTesting
    static final String D = "tint_list";
    @VisibleForTesting
    static final String E = "tint_mode";
    @VisibleForTesting
    static final String F = "string1";
    static final PorterDuff.Mode G = PorterDuff.Mode.SRC_IN;

    /* renamed from: k  reason: collision with root package name */
    private static final String f8857k = "IconCompat";

    /* renamed from: l  reason: collision with root package name */
    public static final int f8858l = -1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f8859m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f8860n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f8861o = 3;

    /* renamed from: p  reason: collision with root package name */
    public static final int f8862p = 4;

    /* renamed from: q  reason: collision with root package name */
    public static final int f8863q = 5;

    /* renamed from: r  reason: collision with root package name */
    public static final int f8864r = 6;

    /* renamed from: s  reason: collision with root package name */
    private static final float f8865s = 0.25f;

    /* renamed from: t  reason: collision with root package name */
    private static final float f8866t = 0.6666667f;

    /* renamed from: u  reason: collision with root package name */
    private static final float f8867u = 0.9166667f;

    /* renamed from: v  reason: collision with root package name */
    private static final float f8868v = 0.010416667f;

    /* renamed from: w  reason: collision with root package name */
    private static final float f8869w = 0.020833334f;

    /* renamed from: x  reason: collision with root package name */
    private static final int f8870x = 61;

    /* renamed from: y  reason: collision with root package name */
    private static final int f8871y = 30;
    @VisibleForTesting

    /* renamed from: z  reason: collision with root package name */
    static final String f8872z = "type";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a  reason: collision with root package name */
    public int f8873a;

    /* renamed from: b  reason: collision with root package name */
    Object f8874b;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: c  reason: collision with root package name */
    public byte[] f8875c;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f8876d;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e  reason: collision with root package name */
    public int f8877e;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: f  reason: collision with root package name */
    public int f8878f;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f8879g;

    /* renamed from: h  reason: collision with root package name */
    PorterDuff.Mode f8880h;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: i  reason: collision with root package name */
    public String f8881i;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: j  reason: collision with root package name */
    public String f8882j;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IconType {
    }

    @RequiresApi(23)
    static class a {
        private a() {
        }

        @Nullable
        static IconCompat a(@NonNull Context context, @NonNull Icon icon) {
            int e10 = e(icon);
            if (e10 == 2) {
                String d10 = d(icon);
                try {
                    return IconCompat.w(IconCompat.A(context, d10), d10, c(icon));
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else if (e10 == 4) {
                return IconCompat.s(f(icon));
            } else {
                if (e10 == 6) {
                    return IconCompat.p(f(icon));
                }
                IconCompat iconCompat = new IconCompat(-1);
                iconCompat.f8874b = icon;
                return iconCompat;
            }
        }

        static IconCompat b(@NonNull Object obj) {
            r.l(obj);
            int e10 = e(obj);
            if (e10 == 2) {
                return IconCompat.w((Resources) null, d(obj), c(obj));
            }
            if (e10 == 4) {
                return IconCompat.s(f(obj));
            }
            if (e10 == 6) {
                return IconCompat.p(f(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f8874b = obj;
            return iconCompat;
        }

        @IdRes
        @DrawableRes
        static int c(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e(IconCompat.f8857k, "Unable to get icon resource", e10);
                return 0;
            } catch (InvocationTargetException e11) {
                Log.e(IconCompat.f8857k, "Unable to get icon resource", e11);
                return 0;
            } catch (NoSuchMethodException e12) {
                Log.e(IconCompat.f8857k, "Unable to get icon resource", e12);
                return 0;
            }
        }

        @Nullable
        static String d(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e(IconCompat.f8857k, "Unable to get icon package", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e(IconCompat.f8857k, "Unable to get icon package", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e(IconCompat.f8857k, "Unable to get icon package", e12);
                return null;
            }
        }

        static int e(@NonNull Object obj) {
            StringBuilder sb2;
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                e = e10;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e(IconCompat.f8857k, sb2.toString(), e);
                return -1;
            } catch (InvocationTargetException e11) {
                e = e11;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e(IconCompat.f8857k, sb2.toString(), e);
                return -1;
            } catch (NoSuchMethodException e12) {
                e = e12;
                sb2 = new StringBuilder();
                sb2.append("Unable to get icon type ");
                sb2.append(obj);
                Log.e(IconCompat.f8857k, sb2.toString(), e);
                return -1;
            }
        }

        @DoNotInline
        @Nullable
        static Uri f(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e(IconCompat.f8857k, "Unable to get icon uri", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e(IconCompat.f8857k, "Unable to get icon uri", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e(IconCompat.f8857k, "Unable to get icon uri", e12);
                return null;
            }
        }

        @DoNotInline
        static Drawable g(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
            if (r0 >= 26) goto L_0x006d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006d, code lost:
            r5 = androidx.core.graphics.drawable.IconCompat.b.b(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0076, code lost:
            r5 = androidx.core.graphics.drawable.IconCompat.n(r5, false);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a0, code lost:
            r5 = android.graphics.drawable.Icon.createWithBitmap(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a4, code lost:
            r0 = r4.f8879g;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a6, code lost:
            if (r0 == null) goto L_0x00ab;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a8, code lost:
            r5.setTintList(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ab, code lost:
            r4 = r4.f8880h;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00af, code lost:
            if (r4 == androidx.core.graphics.drawable.IconCompat.G) goto L_0x00b4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b1, code lost:
            r5.setTintMode(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
            return r5;
         */
        @androidx.annotation.DoNotInline
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static android.graphics.drawable.Icon h(androidx.core.graphics.drawable.IconCompat r4, android.content.Context r5) {
            /*
                int r0 = r4.f8873a
                r1 = 0
                r2 = 26
                switch(r0) {
                    case -1: goto L_0x00b5;
                    case 0: goto L_0x0008;
                    case 1: goto L_0x009c;
                    case 2: goto L_0x0091;
                    case 3: goto L_0x0084;
                    case 4: goto L_0x007b;
                    case 5: goto L_0x0065;
                    case 6: goto L_0x0010;
                    default: goto L_0x0008;
                }
            L_0x0008:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Unknown type"
                r4.<init>(r5)
                throw r4
            L_0x0010:
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 30
                if (r0 < r3) goto L_0x0020
                android.net.Uri r5 = r4.C()
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.IconCompat.d.a(r5)
                goto L_0x00a4
            L_0x0020:
                if (r5 == 0) goto L_0x004a
                java.io.InputStream r5 = r4.D(r5)
                if (r5 == 0) goto L_0x002f
                android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)
                if (r0 < r2) goto L_0x0076
                goto L_0x006d
            L_0x002f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Cannot load adaptive icon from uri: "
                r0.append(r1)
                android.net.Uri r4 = r4.C()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r5.<init>(r4)
                throw r5
            L_0x004a:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
                r0.append(r1)
                android.net.Uri r4 = r4.C()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r5.<init>(r4)
                throw r5
            L_0x0065:
                int r5 = android.os.Build.VERSION.SDK_INT
                if (r5 < r2) goto L_0x0072
                java.lang.Object r5 = r4.f8874b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            L_0x006d:
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.IconCompat.b.b(r5)
                goto L_0x00a4
            L_0x0072:
                java.lang.Object r5 = r4.f8874b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            L_0x0076:
                android.graphics.Bitmap r5 = androidx.core.graphics.drawable.IconCompat.n(r5, r1)
                goto L_0x00a0
            L_0x007b:
                java.lang.Object r5 = r4.f8874b
                java.lang.String r5 = (java.lang.String) r5
                android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithContentUri(r5)
                goto L_0x00a4
            L_0x0084:
                java.lang.Object r5 = r4.f8874b
                byte[] r5 = (byte[]) r5
                int r0 = r4.f8877e
                int r1 = r4.f8878f
                android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithData(r5, r0, r1)
                goto L_0x00a4
            L_0x0091:
                java.lang.String r5 = r4.z()
                int r0 = r4.f8877e
                android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithResource(r5, r0)
                goto L_0x00a4
            L_0x009c:
                java.lang.Object r5 = r4.f8874b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            L_0x00a0:
                android.graphics.drawable.Icon r5 = android.graphics.drawable.Icon.createWithBitmap(r5)
            L_0x00a4:
                android.content.res.ColorStateList r0 = r4.f8879g
                if (r0 == 0) goto L_0x00ab
                r5.setTintList(r0)
            L_0x00ab:
                android.graphics.PorterDuff$Mode r4 = r4.f8880h
                android.graphics.PorterDuff$Mode r0 = androidx.core.graphics.drawable.IconCompat.G
                if (r4 == r0) goto L_0x00b4
                r5.setTintMode(r4)
            L_0x00b4:
                return r5
            L_0x00b5:
                java.lang.Object r4 = r4.f8874b
                android.graphics.drawable.Icon r4 = (android.graphics.drawable.Icon) r4
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.a.h(androidx.core.graphics.drawable.IconCompat, android.content.Context):android.graphics.drawable.Icon");
        }
    }

    @RequiresApi(26)
    static class b {
        private b() {
        }

        @DoNotInline
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        @DoNotInline
        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @RequiresApi(28)
    static class c {
        private c() {
        }

        @DoNotInline
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        @DoNotInline
        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        @DoNotInline
        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        @DoNotInline
        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    @RequiresApi(30)
    static class d {
        private d() {
        }

        @DoNotInline
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.f8873a = -1;
        this.f8875c = null;
        this.f8876d = null;
        this.f8877e = 0;
        this.f8878f = 0;
        this.f8879g = null;
        this.f8880h = G;
        this.f8881i = null;
    }

    IconCompat(int i10) {
        this.f8875c = null;
        this.f8876d = null;
        this.f8877e = 0;
        this.f8878f = 0;
        this.f8879g = null;
        this.f8880h = G;
        this.f8881i = null;
        this.f8873a = i10;
    }

    static Resources A(Context context, String str) {
        if (AppPlatform.ANDROID.equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e(f8857k, String.format("Unable to find pkg=%s for icon", new Object[]{str}), e10);
            return null;
        }
    }

    private Drawable F(Context context) {
        switch (this.f8873a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f8874b);
            case 2:
                String z10 = z();
                if (TextUtils.isEmpty(z10)) {
                    z10 = context.getPackageName();
                }
                try {
                    return h.g(A(context, z10), this.f8877e, context.getTheme());
                } catch (RuntimeException e10) {
                    Log.e(f8857k, String.format("Unable to load resource 0x%08x from pkg=%s", new Object[]{Integer.valueOf(this.f8877e), this.f8874b}), e10);
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f8874b, this.f8877e, this.f8878f));
            case 4:
                InputStream D2 = D(context);
                if (D2 != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(D2));
                }
                break;
            case 5:
                return new BitmapDrawable(context.getResources(), n((Bitmap) this.f8874b, false));
            case 6:
                InputStream D3 = D(context);
                if (D3 != null) {
                    return Build.VERSION.SDK_INT >= 26 ? b.a((Drawable) null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(D3))) : new BitmapDrawable(context.getResources(), n(BitmapFactory.decodeStream(D3), false));
                }
                break;
        }
        return null;
    }

    private static String L(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return AntivirusInfoType.UNKNOWN;
        }
    }

    @Nullable
    public static IconCompat j(@NonNull Bundle bundle) {
        Object obj;
        int i10 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f8877e = bundle.getInt(B);
        iconCompat.f8878f = bundle.getInt(C);
        iconCompat.f8882j = bundle.getString(F);
        if (bundle.containsKey(D)) {
            iconCompat.f8879g = (ColorStateList) bundle.getParcelable(D);
        }
        if (bundle.containsKey(E)) {
            iconCompat.f8880h = PorterDuff.Mode.valueOf(bundle.getString(E));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                obj = bundle.getParcelable(A);
                break;
            case 2:
            case 4:
            case 6:
                obj = bundle.getString(A);
                break;
            case 3:
                iconCompat.f8874b = bundle.getByteArray(A);
                break;
            default:
                Log.w(f8857k, "Unknown type " + i10);
                return null;
        }
        iconCompat.f8874b = obj;
        return iconCompat;
    }

    @RequiresApi(23)
    @Nullable
    public static IconCompat k(@NonNull Context context, @NonNull Icon icon) {
        r.l(icon);
        return a.a(context, icon);
    }

    @RequiresApi(23)
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat l(@NonNull Icon icon) {
        return a.b(icon);
    }

    @RequiresApi(23)
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat m(@NonNull Icon icon) {
        if (a.e(icon) == 2 && a.c(icon) == 0) {
            return null;
        }
        return a.b(icon);
    }

    @VisibleForTesting
    static Bitmap n(Bitmap bitmap, boolean z10) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * f8866t);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f10 = (float) min;
        float f11 = 0.5f * f10;
        float f12 = f8867u * f11;
        if (z10) {
            float f13 = f8868v * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * f8869w, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(((float) (-(bitmap.getWidth() - min))) / 2.0f, ((float) (-(bitmap.getHeight() - min))) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    @NonNull
    public static IconCompat o(@NonNull Bitmap bitmap) {
        m.d(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f8874b = bitmap;
        return iconCompat;
    }

    @NonNull
    public static IconCompat p(@NonNull Uri uri) {
        m.d(uri);
        return q(uri.toString());
    }

    @NonNull
    public static IconCompat q(@NonNull String str) {
        m.d(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f8874b = str;
        return iconCompat;
    }

    @NonNull
    public static IconCompat r(@NonNull Bitmap bitmap) {
        m.d(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f8874b = bitmap;
        return iconCompat;
    }

    @NonNull
    public static IconCompat s(@NonNull Uri uri) {
        m.d(uri);
        return t(uri.toString());
    }

    @NonNull
    public static IconCompat t(@NonNull String str) {
        m.d(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f8874b = str;
        return iconCompat;
    }

    @NonNull
    public static IconCompat u(@NonNull byte[] bArr, int i10, int i11) {
        m.d(bArr);
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.f8874b = bArr;
        iconCompat.f8877e = i10;
        iconCompat.f8878f = i11;
        return iconCompat;
    }

    @NonNull
    public static IconCompat v(@NonNull Context context, @DrawableRes int i10) {
        m.d(context);
        return w(context.getResources(), context.getPackageName(), i10);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat w(@Nullable Resources resources, @NonNull String str, @DrawableRes int i10) {
        m.d(str);
        if (i10 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f8877e = i10;
            if (resources != null) {
                try {
                    iconCompat.f8874b = resources.getResourceName(i10);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f8874b = str;
            }
            iconCompat.f8882j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public int B() {
        int i10 = this.f8873a;
        return i10 == -1 ? a.e(this.f8874b) : i10;
    }

    @NonNull
    public Uri C() {
        int i10 = this.f8873a;
        if (i10 == -1) {
            return a.f(this.f8874b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f8874b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public InputStream D(@NonNull Context context) {
        String str;
        StringBuilder sb2;
        Uri C2 = C();
        String scheme = C2.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(C2);
            } catch (Exception e10) {
                e = e10;
                sb2 = new StringBuilder();
                str = "Unable to load image from URI: ";
                sb2.append(str);
                sb2.append(C2);
                Log.w(f8857k, sb2.toString(), e);
                return null;
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f8874b));
            } catch (FileNotFoundException e11) {
                e = e11;
                sb2 = new StringBuilder();
                str = "Unable to load image from path: ";
                sb2.append(str);
                sb2.append(C2);
                Log.w(f8857k, sb2.toString(), e);
                return null;
            }
        }
    }

    @Nullable
    public Drawable E(@NonNull Context context) {
        i(context);
        return a.g(K(context), context);
    }

    @NonNull
    public IconCompat G(@ColorInt int i10) {
        return H(ColorStateList.valueOf(i10));
    }

    @NonNull
    public IconCompat H(@Nullable ColorStateList colorStateList) {
        this.f8879g = colorStateList;
        return this;
    }

    @NonNull
    public IconCompat I(@Nullable PorterDuff.Mode mode) {
        this.f8880h = mode;
        return this;
    }

    @RequiresApi(23)
    @NonNull
    @Deprecated
    public Icon J() {
        return K((Context) null);
    }

    @RequiresApi(23)
    @NonNull
    public Icon K(@Nullable Context context) {
        return a.h(this, context);
    }

    public void f() {
        Parcelable parcelable;
        this.f8880h = PorterDuff.Mode.valueOf(this.f8881i);
        switch (this.f8873a) {
            case -1:
                parcelable = this.f8876d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 1:
            case 5:
                parcelable = this.f8876d;
                if (parcelable == null) {
                    byte[] bArr = this.f8875c;
                    this.f8874b = bArr;
                    this.f8873a = 3;
                    this.f8877e = 0;
                    this.f8878f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f8875c, Charset.forName(um.c.f98361c));
                this.f8874b = str;
                if (this.f8873a == 2 && this.f8882j == null) {
                    this.f8882j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f8874b = this.f8875c;
                return;
            default:
                return;
        }
        this.f8874b = parcelable;
    }

    public void g(boolean z10) {
        this.f8881i = this.f8880h.name();
        switch (this.f8873a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 1:
            case 5:
                if (z10) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f8874b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f8875c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f8875c = ((String) this.f8874b).getBytes(Charset.forName(um.c.f98361c));
                return;
            case 3:
                this.f8875c = (byte[]) this.f8874b;
                return;
            case 4:
            case 6:
                this.f8875c = this.f8874b.toString().getBytes(Charset.forName(um.c.f98361c));
                return;
            default:
                return;
        }
        this.f8876d = (Parcelable) this.f8874b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void h(@NonNull Intent intent, @Nullable Drawable drawable, @NonNull Context context) {
        Bitmap bitmap;
        i(context);
        int i10 = this.f8873a;
        if (i10 == 1) {
            bitmap = (Bitmap) this.f8874b;
            if (drawable != null) {
                bitmap = bitmap.copy(bitmap.getConfig(), true);
            }
        } else if (i10 == 2) {
            try {
                Context createPackageContext = context.createPackageContext(z(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(createPackageContext, this.f8877e));
                    return;
                }
                Drawable drawable2 = ContextCompat.getDrawable(createPackageContext, this.f8877e);
                if (drawable2.getIntrinsicWidth() > 0) {
                    if (drawable2.getIntrinsicHeight() > 0) {
                        bitmap = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        drawable2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        drawable2.draw(new Canvas(bitmap));
                    }
                }
                int launcherLargeIconSize = ((ActivityManager) createPackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                bitmap = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                drawable2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                drawable2.draw(new Canvas(bitmap));
            } catch (PackageManager.NameNotFoundException e10) {
                throw new IllegalArgumentException("Can't find package " + this.f8874b, e10);
            }
        } else if (i10 == 5) {
            bitmap = n((Bitmap) this.f8874b, true);
        } else {
            throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
        }
        if (drawable != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmap));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void i(@NonNull Context context) {
        Object obj;
        if (this.f8873a == 2 && (obj = this.f8874b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split(com.tplink.tpm5.component.more.wan.b.K, -1)[0];
                String str4 = str2.split(com.tplink.tpm5.component.more.wan.b.K, -1)[1];
                String str5 = str.split(":", -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i(f8857k, "Found obfuscated resource, not trying to update resource id for it");
                    return;
                }
                String z10 = z();
                int identifier = A(context, z10).getIdentifier(str4, str3, str5);
                if (this.f8877e != identifier) {
                    Log.i(f8857k, "Id has changed for " + z10 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
                    this.f8877e = identifier;
                }
            }
        }
    }

    @NonNull
    public Bundle toBundle() {
        Parcelable parcelable;
        Bundle bundle = new Bundle();
        switch (this.f8873a) {
            case -1:
                parcelable = (Parcelable) this.f8874b;
                break;
            case 1:
            case 5:
                parcelable = (Bitmap) this.f8874b;
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString(A, (String) this.f8874b);
                break;
            case 3:
                bundle.putByteArray(A, (byte[]) this.f8874b);
                break;
            default:
                throw new IllegalArgumentException("Invalid icon");
        }
        bundle.putParcelable(A, parcelable);
        bundle.putInt("type", this.f8873a);
        bundle.putInt(B, this.f8877e);
        bundle.putInt(C, this.f8878f);
        bundle.putString(F, this.f8882j);
        ColorStateList colorStateList = this.f8879g;
        if (colorStateList != null) {
            bundle.putParcelable(D, colorStateList);
        }
        PorterDuff.Mode mode = this.f8880h;
        if (mode != G) {
            bundle.putString(E, mode.name());
        }
        return bundle;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r4 = this;
            int r0 = r4.f8873a
            r1 = -1
            if (r0 != r1) goto L_0x000c
            java.lang.Object r0 = r4.f8874b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L_0x000c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Icon(typ="
            r0.<init>(r1)
            int r1 = r4.f8873a
            java.lang.String r1 = L(r1)
            r0.append(r1)
            int r1 = r4.f8873a
            switch(r1) {
                case 1: goto L_0x006a;
                case 2: goto L_0x0043;
                case 3: goto L_0x002d;
                case 4: goto L_0x0022;
                case 5: goto L_0x006a;
                case 6: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x008a
        L_0x0022:
            java.lang.String r1 = " uri="
            r0.append(r1)
            java.lang.Object r1 = r4.f8874b
            r0.append(r1)
            goto L_0x008a
        L_0x002d:
            java.lang.String r1 = " len="
            r0.append(r1)
            int r1 = r4.f8877e
            r0.append(r1)
            int r1 = r4.f8878f
            if (r1 == 0) goto L_0x008a
            java.lang.String r1 = " off="
            r0.append(r1)
            int r1 = r4.f8878f
            goto L_0x0087
        L_0x0043:
            java.lang.String r1 = " pkg="
            r0.append(r1)
            java.lang.String r1 = r4.f8882j
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r2 = r4.y()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = "0x%08x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.append(r1)
            goto L_0x008a
        L_0x006a:
            java.lang.String r1 = " size="
            r0.append(r1)
            java.lang.Object r1 = r4.f8874b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getWidth()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            java.lang.Object r1 = r4.f8874b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getHeight()
        L_0x0087:
            r0.append(r1)
        L_0x008a:
            android.content.res.ColorStateList r1 = r4.f8879g
            if (r1 == 0) goto L_0x0098
            java.lang.String r1 = " tint="
            r0.append(r1)
            android.content.res.ColorStateList r1 = r4.f8879g
            r0.append(r1)
        L_0x0098:
            android.graphics.PorterDuff$Mode r1 = r4.f8880h
            android.graphics.PorterDuff$Mode r2 = G
            if (r1 == r2) goto L_0x00a8
            java.lang.String r1 = " mode="
            r0.append(r1)
            android.graphics.PorterDuff$Mode r1 = r4.f8880h
            r0.append(r1)
        L_0x00a8:
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.toString():java.lang.String");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Bitmap x() {
        int i10 = this.f8873a;
        if (i10 == -1) {
            Object obj = this.f8874b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        } else if (i10 == 1) {
            return (Bitmap) this.f8874b;
        } else {
            if (i10 == 5) {
                return n((Bitmap) this.f8874b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
    }

    @DrawableRes
    public int y() {
        int i10 = this.f8873a;
        if (i10 == -1) {
            return a.c(this.f8874b);
        }
        if (i10 == 2) {
            return this.f8877e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public String z() {
        int i10 = this.f8873a;
        if (i10 == -1) {
            return a.d(this.f8874b);
        }
        if (i10 == 2) {
            String str = this.f8882j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f8874b).split(":", -1)[0] : this.f8882j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }
}
