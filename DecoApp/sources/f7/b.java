package f7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.ColorInt;
import androidx.core.view.s1;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\u0007J.\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J&\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0007Jv\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007JJ\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0003J&\u0010\u001d\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¨\u0006 "}, d2 = {"Lf7/b;", "", "", "content", "", "size", "colorBlack", "colorWhite", "Landroid/graphics/Bitmap;", "c", "logoBitmap", "", "logoPercent", "e", "targetBitmap", "d", "characterSet", "errorCorrection", "margin", "m", "Lcom/google/zxing/common/b;", "bitMatrix", "", "pixels", "x", "y", "Lkotlin/d1;", "o", "srcBitmap", "a", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f33121a = new b();

    private b() {
    }

    @JvmStatic
    @Nullable
    public static final Bitmap a(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, float f10) {
        if (bitmap == null) {
            return null;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            f10 = 0.2f;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = (float) width;
        float width2 = (float) bitmap2.getWidth();
        float f12 = (float) height;
        float height2 = (float) bitmap2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(srcWidth, s… Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        float f13 = f11 / 2.0f;
        float f14 = f12 / 2.0f;
        canvas.scale((f11 * f10) / width2, (f10 * f12) / height2, f13, f14);
        canvas.drawBitmap(bitmap2, f13 - (width2 / 2.0f), f14 - (height2 / 2.0f), (Paint) null);
        return createBitmap;
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap b(@Nullable String str, int i10) {
        return n(str, i10, (String) null, (String) null, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, s1.f9989v, (Object) null);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap c(@Nullable String str, int i10, @ColorInt int i11, @ColorInt int i12) {
        return m(str, i10, "UTF-8", "H", "0", i11, i12, (Bitmap) null, (Bitmap) null, 0.0f);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap d(@Nullable String str, int i10, @Nullable Bitmap bitmap) {
        return m(str, i10, "UTF-8", "H", "0", -16777216, -1, bitmap, (Bitmap) null, 0.0f);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap e(@Nullable String str, int i10, @Nullable Bitmap bitmap, float f10) {
        return m(str, i10, "UTF-8", "H", "0", -16777216, -1, (Bitmap) null, bitmap, f10);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap f(@Nullable String str, int i10, @Nullable String str2) {
        return n(str, i10, str2, (String) null, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, s1.f9985r, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap g(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3) {
        return n(str, i10, str2, str3, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, 1008, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap h(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return n(str, i10, str2, str3, str4, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, 992, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap i(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i11) {
        return n(str, i10, str2, str3, str4, i11, 0, (Bitmap) null, (Bitmap) null, 0.0f, 960, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap j(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i11, @ColorInt int i12) {
        return n(str, i10, str2, str3, str4, i11, i12, (Bitmap) null, (Bitmap) null, 0.0f, 896, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap k(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i11, @ColorInt int i12, @Nullable Bitmap bitmap) {
        return n(str, i10, str2, str3, str4, i11, i12, bitmap, (Bitmap) null, 0.0f, 768, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap l(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i11, @ColorInt int i12, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
        return n(str, i10, str2, str3, str4, i11, i12, bitmap, bitmap2, 0.0f, 512, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final Bitmap m(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i11, @ColorInt int i12, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, float f10) {
        int i13 = i10;
        Bitmap bitmap3 = bitmap;
        Bitmap bitmap4 = bitmap2;
        if (xd.b.i(str) || i13 <= 0) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            if (!xd.b.i(str2)) {
                hashMap.put(EncodeHintType.CHARACTER_SET, str2);
            }
            if (!xd.b.i(str3)) {
                hashMap.put(EncodeHintType.ERROR_CORRECTION, str3);
            }
            if (!xd.b.i(str4)) {
                hashMap.put(EncodeHintType.MARGIN, str4);
            }
            com.google.zxing.common.b a10 = new com.google.zxing.qrcode.b().a(str, BarcodeFormat.QR_CODE, i10, i10, hashMap);
            Bitmap createScaledBitmap = bitmap3 != null ? Bitmap.createScaledBitmap(bitmap3, i13, i13, false) : bitmap3;
            int[] iArr = new int[(i13 * i13)];
            for (int i14 = 0; i14 < i13; i14++) {
                for (int i15 = 0; i15 < i13; i15++) {
                    f0.o(a10, "bitMatrix");
                    o(a10, createScaledBitmap, iArr, i10, i11, i12, i15, i14);
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i13, i13, Bitmap.Config.ARGB_8888);
            f0.o(createBitmap, "createBitmap(size, size, Bitmap.Config.ARGB_8888)");
            createBitmap.setPixels(iArr, 0, i10, 0, 0, i10, i10);
            return bitmap4 != null ? a(createBitmap, bitmap4, f10) : createBitmap;
        } catch (WriterException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static /* synthetic */ Bitmap n(String str, int i10, String str2, String str3, String str4, int i11, int i12, Bitmap bitmap, Bitmap bitmap2, float f10, int i13, Object obj) {
        int i14 = i13;
        String str5 = (i14 & 4) != 0 ? "UTF-8" : str2;
        String str6 = (i14 & 8) != 0 ? "H" : str3;
        String str7 = (i14 & 16) != 0 ? "0" : str4;
        int i15 = (i14 & 32) != 0 ? -16777216 : i11;
        int i16 = (i14 & 64) != 0 ? -1 : i12;
        Bitmap bitmap3 = null;
        Bitmap bitmap4 = (i14 & 128) != 0 ? null : bitmap;
        if ((i14 & 256) == 0) {
            bitmap3 = bitmap2;
        }
        return m(str, i10, str5, str6, str7, i15, i16, bitmap4, bitmap3, (i14 & 512) != 0 ? 0.0f : f10);
    }

    @JvmStatic
    private static final void o(com.google.zxing.common.b bVar, Bitmap bitmap, int[] iArr, int i10, int i11, int i12, int i13, int i14) {
        if (!bVar.f(i13, i14)) {
            iArr[(i14 * i10) + i13] = i12;
        } else if (bitmap != null) {
            iArr[(i10 * i14) + i13] = bitmap.getPixel(i13, i14);
        } else {
            iArr[(i14 * i10) + i13] = i11;
        }
    }
}
