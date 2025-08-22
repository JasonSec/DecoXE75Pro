package com.tplink.apps.extensions.spannable;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006\u0019\u001c\u0017_a\fB\t\b\u0002¢\u0006\u0004\bl\u0010mJ\b\u0010\u0002\u001a\u00020\u0000H\u0007J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007J\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J0\u0010\u0017\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u001a\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\tH\u0002J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u001a\u001a\u00020\tH\u0002J*\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\tJ(\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tJ&\u0010%\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\tJ:\u0010(\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\t2\b\b\u0001\u0010'\u001a\u00020\tJ0\u0010)\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\tJ:\u0010*\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\t2\b\b\u0001\u0010'\u001a\u00020\tJ2\u0010,\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\t2\u0006\u0010'\u001a\u00020\tJ@\u0010/\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010.\u001a\u00020-JD\u00104\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JL\u00107\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JP\u00109\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010\u001e2\b\u00105\u001a\u0004\u0018\u00010\u001e2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JT\u0010;\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JL\u0010<\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JV\u0010?\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u0001022\b\u0010>\u001a\u0004\u0018\u000102Jz\u0010F\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u0010@\u001a\u00020\t2\b\b\u0001\u0010A\u001a\u00020\t2\b\b\u0001\u0010B\u001a\u00020\t2\b\b\u0001\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u0001022\b\u0010>\u001a\u0004\u0018\u000102JN\u0010G\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JX\u0010I\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010H\u001a\u0004\u0018\u00010\u001e2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102JN\u0010K\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\b\u0010J\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\b\b\u0001\u00100\u001a\u00020\t2\b\b\u0001\u00101\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102J(\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010M\u001a\u00020-J0\u0010Q\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010P\u001a\u00020\t2\u0006\u0010M\u001a\u00020-J\u001c\u0010T\u001a\u00020N2\u0006\u0010\b\u001a\u00020\u00072\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0RJ,\u0010U\u001a\u00020N2\u0006\u0010\b\u001a\u00020\u00072\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0R2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ(\u0010V\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010M\u001a\u00020-J \u0010W\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\tJ2\u0010X\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010M\u001a\u00020-2\b\u00103\u001a\u0004\u0018\u000102JB\u0010Y\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010M\u001a\u00020-2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102J:\u0010[\u001a\u0004\u0018\u00010N2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010M\u001a\u00020-2\u0006\u0010Z\u001a\u00020-2\b\u00103\u001a\u0004\u0018\u000102J;\u0010_\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u001e2\u0012\u0010^\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0]\"\u00020\u001e¢\u0006\u0004\b_\u0010`J;\u0010a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u001e2\u0012\u0010^\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0]\"\u00020\u001e¢\u0006\u0004\ba\u0010`R\u001c\u0010d\u001a\n b*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010cR\u0014\u0010e\u001a\u00020\u001e8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010cR\u0018\u0010g\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010fR\u0011\u0010k\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006n"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a;", "", "H", "Lcom/tplink/apps/extensions/spannable/a$a;", "delegate", "Lkotlin/d1;", "K", "Landroid/content/Context;", "context", "", "drawableId", "Landroid/graphics/Bitmap;", "f", "bitmap", "width", "height", "J", "Lcom/tplink/apps/extensions/spannable/TPSpannableStringBuilder;", "spannableStringBuilder", "Lcom/tplink/apps/extensions/spannable/b;", "spannableTextProperties", "startIndex", "endIndex", "c", "colorResId", "a", "resId", "Landroid/graphics/drawable/Drawable;", "b", "resourceId", "", "formatData", "fontSize", "Landroid/text/SpannableString;", "l", "data", "i", "g", "fontFamily", "color", "h", "m", "n", "resourceData", "u", "", "underline", "o", "primaryColor", "secondaryColor", "Lcom/tplink/apps/extensions/spannable/a$c;", "listener", "r", "formatData1", "formatData2", "k", "resourceString", "t", "formatData3", "j", "w", "listener1", "listener2", "x", "primaryColor1", "secondaryColor1", "primaryColor2", "secondaryColor2", "formatData1Typeface", "formatData2Typeface", "v", "q", "appendData", "p", "sampleText", "s", "text", "drawAtStart", "Landroid/text/SpannableStringBuilder;", "z", "tintColorId", "y", "", "images", "D", "E", "G", "F", "B", "A", "isBaseLine", "C", "fullText", "", "modifiedTextArray", "d", "(Landroid/content/Context;Lcom/tplink/apps/extensions/spannable/b;Ljava/lang/String;[Ljava/lang/String;)Lcom/tplink/apps/extensions/spannable/TPSpannableStringBuilder;", "e", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "SPAN_SYMBOL", "Lcom/tplink/apps/extensions/spannable/a$a;", "resourcesDelegate", "Landroid/text/method/LinkMovementMethod;", "I", "()Landroid/text/method/LinkMovementMethod;", "linkMovementMethod", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29779a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f29780b = a.class.getSimpleName();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f29781c = "deco_m6_divider-span-symbol";
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private static C0288a f29782d;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0004H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$a;", "", "Landroid/content/Context;", "context", "", "colorResId", "b", "(Landroid/content/Context;I)Ljava/lang/Integer;", "resId", "Landroid/graphics/drawable/Drawable;", "a", "extensions_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.extensions.spannable.a$a  reason: collision with other inner class name */
    public interface C0288a {
        @Nullable
        Drawable a(@NotNull Context context, @DrawableRes int i10);

        @Nullable
        Integer b(@NotNull Context context, @ColorRes int i10);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$b;", "Landroid/text/method/LinkMovementMethod;", "Landroid/widget/TextView;", "textView", "Landroid/text/Spannable;", "spannable", "Landroid/view/MotionEvent;", "event", "Lcom/tplink/apps/extensions/spannable/a$d;", "a", "", "onTouchEvent", "Lcom/tplink/apps/extensions/spannable/a$d;", "mPressedSpan", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends LinkMovementMethod {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private d f29783a;

        private final d a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int x10 = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y10 = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x10 + textView.getScrollX();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y10 + textView.getScrollY()), (float) scrollX);
            d[] dVarArr = (d[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, d.class);
            f0.o(dVarArr, "link");
            if (!(dVarArr.length == 0)) {
                return dVarArr[0];
            }
            return null;
        }

        public boolean onTouchEvent(@NotNull TextView textView, @NotNull Spannable spannable, @NotNull MotionEvent motionEvent) {
            f0.p(textView, "textView");
            f0.p(spannable, "spannable");
            f0.p(motionEvent, NotificationCompat.f8192u0);
            if (motionEvent.getAction() == 0) {
                d a10 = a(textView, spannable, motionEvent);
                this.f29783a = a10;
                if (a10 != null) {
                    f0.m(a10);
                    a10.a(true);
                    Selection.setSelection(spannable, spannable.getSpanStart(this.f29783a), spannable.getSpanEnd(this.f29783a));
                }
            } else {
                if (motionEvent.getAction() == 2) {
                    d a11 = a(textView, spannable, motionEvent);
                    d dVar = this.f29783a;
                    if (!(dVar == null || a11 == dVar)) {
                        f0.m(dVar);
                        dVar.a(false);
                    }
                } else {
                    d dVar2 = this.f29783a;
                    if (dVar2 != null) {
                        f0.m(dVar2);
                        dVar2.a(false);
                        super.onTouchEvent(textView, spannable, motionEvent);
                    }
                }
                this.f29783a = null;
                Selection.removeSelection(spannable);
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$c;", "", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void onClick(@Nullable View view);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/text/style/ClickableSpan;", "", "isSelected", "Lkotlin/d1;", "a", "Landroid/text/TextPaint;", "ds", "updateDrawState", "Z", "mIsPressed", "b", "mIsUnderLine", "", "c", "I", "mNormalTextColor", "d", "mPressedTextColor", "normalTextColor", "pressedTextColor", "<init>", "(II)V", "isUnderLine", "(IIZ)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class d extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        private boolean f29784a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f29785b;

        /* renamed from: c  reason: collision with root package name */
        private final int f29786c;

        /* renamed from: d  reason: collision with root package name */
        private final int f29787d;

        public d(int i10, int i11) {
            this.f29786c = i10;
            this.f29787d = i11;
            this.f29785b = false;
        }

        public d(int i10, int i11, boolean z10) {
            this.f29786c = i10;
            this.f29787d = i11;
            this.f29785b = z10;
        }

        public final void a(boolean z10) {
            this.f29784a = z10;
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            f0.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f29784a ? this.f29787d : this.f29786c);
            textPaint.setUnderlineText(this.f29785b);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016JP\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$e;", "Landroid/text/style/ImageSpan;", "Landroid/graphics/Paint;", "paint", "", "text", "", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "Landroid/graphics/Canvas;", "canvas", "", "x", "top", "y", "bottom", "Lkotlin/d1;", "draw", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends ImageSpan {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@Nullable Context context, @Nullable Bitmap bitmap) {
            super(context, bitmap);
            f0.m(context);
            f0.m(bitmap);
        }

        public void draw(@NotNull Canvas canvas, @NotNull CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NotNull Paint paint) {
            f0.p(canvas, "canvas");
            f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
            f0.p(paint, "paint");
            Drawable drawable = getDrawable();
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(@NotNull Paint paint, @NotNull CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            f0.p(paint, "paint");
            f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
            Rect bounds = getDrawable().getBounds();
            f0.o(bounds, "d.bounds");
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i13 = (bounds.bottom - bounds.top) / 2;
                int i14 = i12 / 4;
                int i15 = i13 - i14;
                int i16 = -(i13 + i14);
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = i16;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
            return bounds.right;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001dJ2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016JP\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/extensions/spannable/a$f;", "Landroid/text/style/ImageSpan;", "Landroid/graphics/Paint;", "paint", "", "text", "", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "Landroid/graphics/Canvas;", "canvas", "", "x", "top", "y", "bottom", "Lkotlin/d1;", "draw", "a", "I", "tintColor", "Landroid/content/Context;", "context", "resourceId", "<init>", "(Landroid/content/Context;II)V", "(Landroid/content/Context;I)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends ImageSpan {
        @ColorInt

        /* renamed from: a  reason: collision with root package name */
        private final int f29788a;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public f(@NotNull Context context, int i10) {
            this(context, i10, 0);
            f0.p(context, "context");
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(@NotNull Context context, int i10, int i11) {
            super(context, i10);
            f0.p(context, "context");
            this.f29788a = i11;
        }

        public void draw(@NotNull Canvas canvas, @NotNull CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NotNull Paint paint) {
            f0.p(canvas, "canvas");
            f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
            f0.p(paint, "paint");
            Drawable drawable = getDrawable();
            int i15 = this.f29788a;
            if (i15 != 0) {
                drawable.setTint(i15);
            }
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(@NotNull Paint paint, @NotNull CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            f0.p(paint, "paint");
            f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
            Rect bounds = getDrawable().getBounds();
            f0.o(bounds, "d.bounds");
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i13 = (bounds.bottom - bounds.top) / 2;
                int i14 = i12 / 4;
                int i15 = i13 - i14;
                int i16 = -(i13 + i14);
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = i16;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
            return bounds.right;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$g", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29789e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29789e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29789e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$h", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29790e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29790e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29790e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$i", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class i extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29791e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29791e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29791e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$j", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class j extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29792e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29792e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29792e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$k", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class k extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29793e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29793e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29793e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$l", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class l extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29794e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29794e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29794e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$m", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class m extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29795e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29795e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29795e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$n", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class n extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29796e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29796e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29796e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$o", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class o extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29797e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29797e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29797e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$p", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class p extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29798e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29798e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29798e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$q", "Lcom/tplink/apps/extensions/spannable/a$d;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class q extends d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f29799e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(boolean z10, c cVar, int i10, int i11) {
            super(i10, i11, z10);
            this.f29799e = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29799e.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$r", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class r extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f29800a;

        r(c cVar) {
            this.f29800a = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29800a.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$s", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class s extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f29801a;

        s(c cVar) {
            this.f29801a = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29801a.onClick(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/extensions/spannable/a$t", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onClick", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class t extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f29802a;

        t(c cVar) {
            this.f29802a = cVar;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "view");
            this.f29802a.onClick(view);
        }
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final a H() {
        return f29779a;
    }

    private final Bitmap J(Bitmap bitmap, int i10, int i11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i10) / ((float) width), ((float) i11) / ((float) height));
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    @JvmStatic
    public static final void K(@Nullable C0288a aVar) {
        f29782d = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.b(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int a(android.content.Context r2, @androidx.annotation.ColorRes int r3) {
        /*
            r1 = this;
            com.tplink.apps.extensions.spannable.a$a r0 = f29782d
            if (r0 == 0) goto L_0x000f
            java.lang.Integer r0 = r0.b(r2, r3)
            if (r0 == 0) goto L_0x000f
            int r2 = r0.intValue()
            goto L_0x0013
        L_0x000f:
            int r2 = androidx.core.content.ContextCompat.getColor(r2, r3)
        L_0x0013:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.spannable.a.a(android.content.Context, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.a(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.graphics.drawable.Drawable b(android.content.Context r2, @androidx.annotation.DrawableRes int r3) {
        /*
            r1 = this;
            com.tplink.apps.extensions.spannable.a$a r0 = f29782d
            if (r0 == 0) goto L_0x000a
            android.graphics.drawable.Drawable r0 = r0.a(r2, r3)
            if (r0 != 0) goto L_0x000e
        L_0x000a:
            android.graphics.drawable.Drawable r0 = e.a.b(r2, r3)
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.spannable.a.b(android.content.Context, int):android.graphics.drawable.Drawable");
    }

    private final void c(Context context, TPSpannableStringBuilder tPSpannableStringBuilder, b bVar, int i10, int i11) {
        if (bVar.a() != null) {
            tPSpannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, bVar.a().intValue())), i10, i11, 33);
        }
        if (bVar.b() != null) {
            tPSpannableStringBuilder.setSpan(new StyleSpan(bVar.b().intValue()), i10, i11, 33);
        }
    }

    private final Bitmap f(Context context, int i10) {
        Drawable b10 = b(context, i10);
        if (b10 == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(b10.getIntrinsicWidth(), b10.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        Canvas canvas = new Canvas(createBitmap);
        b10.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        b10.draw(canvas);
        return createBitmap;
    }

    @Nullable
    public final SpannableStringBuilder A(@NotNull Context context, @NotNull String str, int i10, boolean z10, int i11, int i12, @Nullable c cVar) {
        StringBuilder sb2;
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(' ');
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(' ');
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new e(context, J(f(context, i10), com.tplink.libtputility.platform.a.b(context, (float) i11), com.tplink.libtputility.platform.a.b(context, (float) i12))), matcher.start(), matcher.end(), 33);
            if (cVar != null) {
                spannableStringBuilder.setSpan(new s(cVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    @Nullable
    public final SpannableStringBuilder B(@NotNull Context context, @NotNull String str, int i10, boolean z10, @Nullable c cVar) {
        StringBuilder sb2;
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(' ');
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(' ');
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new f(context, i10), matcher.start(), matcher.end(), 33);
            if (cVar != null) {
                spannableStringBuilder.setSpan(new r(cVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    @Nullable
    public final SpannableStringBuilder C(@NotNull Context context, @NotNull String str, int i10, boolean z10, boolean z11, @Nullable c cVar) {
        StringBuilder sb2;
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(' ');
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(' ');
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(z11 ? new ImageSpan(context, i10, 1) : new f(context, i10), matcher.start(), matcher.end(), 33);
            if (cVar != null) {
                spannableStringBuilder.setSpan(new t(cVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    @NotNull
    public final SpannableStringBuilder D(@NotNull Context context, @NotNull List<Integer> list) {
        f0.p(context, "context");
        f0.p(list, "images");
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList<>();
        TreeMap treeMap = new TreeMap();
        int i10 = 0;
        for (Integer intValue : list) {
            int intValue2 = intValue.intValue();
            sb2.append("icon");
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            arrayList.add("icon" + i10);
            Integer valueOf = Integer.valueOf(intValue2);
            treeMap.put("icon" + i10, valueOf);
            i10++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
        for (String str : arrayList) {
            Matcher matcher = Pattern.compile(str).matcher(sb2);
            while (matcher.find()) {
                if ((!treeMap.isEmpty()) && treeMap.get(str) != null) {
                    Object obj = treeMap.get(str);
                    f0.m(obj);
                    spannableStringBuilder.setSpan(new f(context, ((Number) obj).intValue()), matcher.start(), matcher.end(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    @NotNull
    public final SpannableStringBuilder E(@NotNull Context context, @NotNull List<Integer> list, int i10, int i11) {
        f0.p(context, "context");
        f0.p(list, "images");
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList<>();
        TreeMap treeMap = new TreeMap();
        int i12 = 0;
        for (Integer intValue : list) {
            int intValue2 = intValue.intValue();
            sb2.append("icon");
            sb2.append(i12);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            arrayList.add("icon" + i12);
            Bitmap J = J(f(context, intValue2), com.tplink.libtputility.platform.a.b(context, (float) i10), com.tplink.libtputility.platform.a.b(context, (float) i11));
            treeMap.put("icon" + i12, J);
            i12++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
        for (String str : arrayList) {
            Matcher matcher = Pattern.compile(str).matcher(sb2);
            while (matcher.find()) {
                if ((!treeMap.isEmpty()) && treeMap.get(str) != null) {
                    spannableStringBuilder.setSpan(new e(context, (Bitmap) treeMap.get(str)), matcher.start(), matcher.end(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x00bf A[LOOP:0: B:12:0x00b9->B:14:0x00bf, LOOP_END] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.text.SpannableStringBuilder F(@org.jetbrains.annotations.NotNull android.content.Context r12, @org.jetbrains.annotations.NotNull java.lang.String r13, int r14) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "text"
            kotlin.jvm.internal.f0.p(r13, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r1 = 0
            if (r0 != 0) goto L_0x00d2
            java.lang.String r0 = " "
            r2 = 0
            r3 = 2
            boolean r0 = kotlin.text.StringsKt__StringsKt.V2(r13, r0, r2, r3, r1)
            java.lang.String r1 = "this as java.lang.String).substring(startIndex)"
            java.lang.String r4 = "this as java.lang.String…ing(startIndex, endIndex)"
            if (r0 == 0) goto L_0x005e
            java.lang.String r6 = " "
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r13
            int r0 = kotlin.text.StringsKt__StringsKt.F3(r5, r6, r7, r8, r9, r10)
            if (r0 < 0) goto L_0x0096
            int r5 = r13.length()
            int r5 = r5 - r3
            if (r0 >= r5) goto L_0x0096
            java.lang.String r2 = r13.substring(r2, r0)
            kotlin.jvm.internal.f0.o(r2, r4)
            int r0 = r0 + 1
            java.lang.String r13 = r13.substring(r0)
            kotlin.jvm.internal.f0.o(r13, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "\n                        "
            r0.append(r1)
            r0.append(r2)
            r0.append(r1)
            r0.append(r13)
            r0.append(r1)
            java.lang.String r13 = r0.toString()
            goto L_0x0092
        L_0x005e:
            int r0 = r13.length()
            int r0 = r0 + -1
            java.lang.String r0 = r13.substring(r2, r0)
            kotlin.jvm.internal.f0.o(r0, r4)
            int r2 = r13.length()
            int r2 = r2 + -1
            java.lang.String r13 = r13.substring(r2)
            kotlin.jvm.internal.f0.o(r13, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "\n                    "
            r1.append(r2)
            r1.append(r0)
            r1.append(r2)
            r1.append(r13)
            r1.append(r2)
            java.lang.String r13 = r1.toString()
        L_0x0092:
            java.lang.String r13 = kotlin.text.StringsKt__IndentKt.p(r13)
        L_0x0096:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r13 = 32
            r0.append(r13)
            java.lang.String r13 = "icon"
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>(r0)
            java.util.regex.Pattern r13 = java.util.regex.Pattern.compile(r13)
            java.util.regex.Matcher r13 = r13.matcher(r0)
        L_0x00b9:
            boolean r0 = r13.find()
            if (r0 == 0) goto L_0x00d2
            com.tplink.apps.extensions.spannable.a$f r0 = new com.tplink.apps.extensions.spannable.a$f
            r0.<init>(r12, r14)
            int r2 = r13.start()
            int r3 = r13.end()
            r4 = 33
            r1.setSpan(r0, r2, r3, r4)
            goto L_0x00b9
        L_0x00d2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.spannable.a.F(android.content.Context, java.lang.String, int):android.text.SpannableStringBuilder");
    }

    @Nullable
    public final TPSpannableStringBuilder G(@NotNull Context context, @NotNull String str, int i10, boolean z10) {
        StringBuilder sb2;
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(' ');
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(' ');
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            tPSpannableStringBuilder.setSpan(new f(context, i10), matcher.start(), matcher.end(), 33);
        }
        return tPSpannableStringBuilder;
    }

    @NotNull
    public final LinkMovementMethod I() {
        return new b();
    }

    @Nullable
    public final TPSpannableStringBuilder d(@NotNull Context context, @NotNull b bVar, @NotNull String str, @NotNull String... strArr) {
        int i10;
        RuntimeException e10;
        f0.p(context, "context");
        f0.p(bVar, "spannableTextProperties");
        f0.p(str, "fullText");
        f0.p(strArr, "modifiedTextArray");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i11 = 0;
        if (strArr.length == 0) {
            return null;
        }
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(str);
        int length = strArr.length;
        int i12 = 0;
        while (i11 < length) {
            try {
                Matcher matcher = Pattern.compile("\\b" + strArr[i11] + "\\b").matcher(str);
                if (matcher.find(i12)) {
                    int start = matcher.start();
                    i10 = matcher.end();
                    try {
                        c(context, tPSpannableStringBuilder, bVar, start, i10);
                    } catch (RuntimeException e11) {
                        e10 = e11;
                    }
                    i12 = i10;
                    i11++;
                } else {
                    i11++;
                }
            } catch (RuntimeException e12) {
                i10 = i12;
                e10 = e12;
                Log.e(f29780b, e10.getMessage(), e10);
                i12 = i10;
                i11++;
            }
        }
        return tPSpannableStringBuilder;
    }

    @Nullable
    public final TPSpannableStringBuilder e(@NotNull Context context, @NotNull b bVar, @NotNull String str, @NotNull String... strArr) {
        f0.p(context, "context");
        f0.p(bVar, "spannableTextProperties");
        f0.p(str, "fullText");
        f0.p(strArr, "modifiedTextArray");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (strArr.length == 0) {
            return null;
        }
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(str);
        for (String str2 : strArr) {
            int r32 = StringsKt__StringsKt.r3(str, str2, 0, false, 6, (Object) null);
            if (r32 == -1) {
                return tPSpannableStringBuilder;
            }
            int length = str2.length() + r32;
            if (bVar.a() != null) {
                tPSpannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, bVar.a().intValue())), r32, length, 33);
            }
            if (bVar.b() != null) {
                tPSpannableStringBuilder.setSpan(new StyleSpan(bVar.b().intValue()), r32, length, 33);
            }
        }
        return tPSpannableStringBuilder;
    }

    @NotNull
    public final SpannableString g(@NotNull Context context, int i10, @NotNull String str, int i11) {
        f0.p(context, "context");
        f0.p(str, "formatData");
        String string = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context.getString(i10, new Object[]{str});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), r32, length, 33);
        }
        spannableString.setSpan(new StyleSpan(1), r32, length, 33);
        return spannableString;
    }

    @NotNull
    public final SpannableString h(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, int i11, @ColorRes int i12) {
        Context context2 = context;
        int i13 = i10;
        String str3 = str;
        int i14 = i11;
        f0.p(context, "context");
        f0.p(str3, "formatData");
        String string = context.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context.getString(i13, new Object[]{str3});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (i14 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i14, true), r32, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(a(context, i12)), r32, length, 33);
        spannableString.setSpan(new StyleSpan(1), r32, length, 33);
        return spannableString;
    }

    @Nullable
    public final SpannableString i(@NotNull Context context, int i10, int i11, int i12) {
        f0.p(context, "context");
        try {
            String string = context.getString(i10, new Object[]{314159});
            f0.o(string, "context.getString(resourceId, dataSymbol)");
            int r32 = StringsKt__StringsKt.r3(string, String.valueOf(314159), 0, false, 6, (Object) null);
            int length = String.valueOf(i11).length() + r32;
            String string2 = context.getString(i10, new Object[]{Integer.valueOf(i11)});
            f0.o(string2, "context.getString(resourceId, data)");
            SpannableString spannableString = new SpannableString(string2);
            if (i12 > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(i12, true), r32, length, 33);
            }
            return spannableString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final SpannableString j(@NotNull Context context, int i10, int i11, int i12, @NotNull String str, boolean z10, @ColorRes int i13, @ColorRes int i14, @Nullable c cVar) {
        Context context2 = context;
        int i15 = i10;
        String str2 = str;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str2, "formatData3");
        String string = context2.getString(i15, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), "deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resour…formatData2, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context2.getString(i15, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), str2});
        f0.o(string2, "context.getString(resour…formatData2, formatData3)");
        SpannableString spannableString = new SpannableString(string2);
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new j(z11, cVar2, aVar.a(context2, i13), aVar.a(context2, i14)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString k(@NotNull Context context, int i10, int i11, @NotNull String str, boolean z10, @ColorRes int i12, @ColorRes int i13, @Nullable c cVar) {
        Context context2 = context;
        int i14 = i10;
        String str2 = str;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str2, "formatData2");
        String string = context2.getString(i14, new Object[]{Integer.valueOf(i11), "deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resour…formatData1, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context2.getString(i14, new Object[]{Integer.valueOf(i11), str2});
        f0.o(string2, "context.getString(resour…formatData1, formatData2)");
        SpannableString spannableString = new SpannableString(string2);
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new h(z11, cVar2, aVar.a(context2, i12), aVar.a(context2, i13)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @Nullable
    public final SpannableString l(@NotNull Context context, int i10, @Nullable String str, int i11) {
        f0.p(context, "context");
        if (str == null) {
            return null;
        }
        try {
            String string = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"});
            f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
            int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
            int length = str.length() + r32;
            String string2 = context.getString(i10, new Object[]{str});
            f0.o(string2, "context.getString(resourceId, formatData)");
            SpannableString spannableString = new SpannableString(string2);
            if (i11 > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(i11, true), r32, length, 33);
            }
            return spannableString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final SpannableString m(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, int i11) {
        f0.p(context, "context");
        f0.p(str, "formatData");
        String string = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context.getString(i10, new Object[]{str});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString n(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, int i11, @ColorRes int i12) {
        Context context2 = context;
        int i13 = i10;
        String str3 = str;
        int i14 = i11;
        f0.p(context, "context");
        f0.p(str3, "formatData");
        String string = context.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context.getString(i13, new Object[]{str3});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (i14 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i14, true), r32, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(a(context, i12)), r32, length, 33);
        return spannableString;
    }

    @NotNull
    public final SpannableString o(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, int i11, int i12, boolean z10) {
        Context context2 = context;
        int i13 = i10;
        String str3 = str;
        int i14 = i11;
        f0.p(context, "context");
        f0.p(str3, "formatData");
        String string = context.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context.getString(i13, new Object[]{str3});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (i14 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i14, true), r32, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(i12), r32, length, 33);
        if (z10) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString p(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, @Nullable String str3, boolean z10, @ColorRes int i11, @ColorRes int i12, @Nullable c cVar) {
        Context context2 = context;
        int i13 = i10;
        String str4 = str;
        String str5 = str3;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str4, "formatData");
        String string = context2.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context2.getString(i13, new Object[]{str4});
        f0.o(string2, "context.getString(resourceId, formatData)");
        if (str5 != null) {
            string2 = string2 + str5;
        }
        SpannableString spannableString = new SpannableString(string2);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new l(z11, cVar2, aVar.a(context2, i11), aVar.a(context2, i12)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString q(@NotNull Context context, int i10, @NotNull String str, @Nullable String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, @Nullable c cVar) {
        Context context2 = context;
        int i13 = i10;
        String str3 = str;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str3, "formatData");
        String string = context2.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context2.getString(i13, new Object[]{str3});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (r32 == -1) {
            return spannableString;
        }
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), r32, length, 33);
        }
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new k(z11, cVar2, aVar.a(context2, i11), aVar.a(context2, i12)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString r(@NotNull Context context, int i10, @NotNull String str, boolean z10, @ColorRes int i11, @ColorRes int i12, @Nullable c cVar) {
        Context context2 = context;
        int i13 = i10;
        String str2 = str;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str2, "formatData");
        String string = context2.getString(i13, new Object[]{"deco_m6_divider-span-symbol"});
        f0.o(string, "context.getString(resourceId, SPAN_SYMBOL)");
        int r32 = StringsKt__StringsKt.r3(string, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str.length() + r32;
        String string2 = context2.getString(i13, new Object[]{str2});
        f0.o(string2, "context.getString(resourceId, formatData)");
        SpannableString spannableString = new SpannableString(string2);
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new g(z11, cVar2, aVar.a(context2, i11), aVar.a(context2, i12)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString s(@NotNull Context context, @Nullable String str, int i10, int i11, boolean z10, @ColorRes int i12, @ColorRes int i13, @Nullable c cVar) {
        f0.p(context, "context");
        SpannableString spannableString = new SpannableString(str);
        if (cVar != null) {
            a aVar = f29779a;
            spannableString.setSpan(new m(z10, cVar, aVar.a(context, i12), aVar.a(context, i13)), i10, i11, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString t(@NotNull Context context, @Nullable String str, @Nullable String str2, @NotNull String str3, boolean z10, @ColorRes int i10, @ColorRes int i11, @Nullable c cVar) {
        Context context2 = context;
        String str4 = str;
        String str5 = str3;
        boolean z11 = z10;
        c cVar2 = cVar;
        f0.p(context2, "context");
        f0.p(str5, "formatData2");
        s0 s0Var = s0.f92571a;
        f0.m(str);
        String format = String.format(str4, Arrays.copyOf(new Object[]{str2, "deco_m6_divider-span-symbol"}, 2));
        f0.o(format, "format(format, *args)");
        int r32 = StringsKt__StringsKt.r3(format, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str3.length() + r32;
        String format2 = String.format(str4, Arrays.copyOf(new Object[]{str2, str5}, 2));
        f0.o(format2, "format(format, *args)");
        SpannableString spannableString = new SpannableString(format2);
        if (cVar2 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new i(z11, cVar2, aVar.a(context2, i10), aVar.a(context2, i11)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString u(@Nullable String str, @NotNull String str2, @Nullable String str3, int i10, int i11) {
        f0.p(str2, "formatData");
        s0 s0Var = s0.f92571a;
        f0.m(str);
        String format = String.format(str, Arrays.copyOf(new Object[]{"deco_m6_divider-span-symbol"}, 1));
        f0.o(format, "format(format, *args)");
        int r32 = StringsKt__StringsKt.r3(format, "deco_m6_divider-span-symbol", 0, false, 6, (Object) null);
        int length = str2.length() + r32;
        String format2 = String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
        f0.o(format2, "format(format, *args)");
        SpannableString spannableString = new SpannableString(format2);
        if (!TextUtils.isEmpty(str3)) {
            spannableString.setSpan(new TypefaceSpan(str3), r32, length, 33);
        }
        if (i10 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i10, true), r32, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(i11), r32, length, 33);
        return spannableString;
    }

    @NotNull
    public final SpannableString v(@NotNull Context context, int i10, @NotNull String str, @NotNull String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, @ColorRes int i13, @ColorRes int i14, int i15, int i16, @Nullable c cVar, @Nullable c cVar2) {
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        boolean z11 = z10;
        c cVar3 = cVar;
        c cVar4 = cVar2;
        f0.p(context, "context");
        f0.p(str3, "formatData1");
        f0.p(str4, "formatData2");
        String string = context.getString(i10, new Object[]{str3, str4});
        f0.o(string, "context.getString(resour…formatData1, formatData2)");
        int r32 = StringsKt__StringsKt.r3(string, str, 0, false, 6, (Object) null);
        int length = r32 + str.length();
        int r33 = StringsKt__StringsKt.r3(string, str2, 0, false, 6, (Object) null);
        int length2 = str2.length() + r33;
        SpannableString spannableString = new SpannableString(string);
        if (cVar3 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new p(z11, cVar3, aVar.a(context, i11), aVar.a(context, i12)), r32, length, 33);
        } else {
            spannableString.setSpan(z11 ? new UnderlineSpan() : new StyleSpan(i15), r32, length, 33);
        }
        if (cVar4 != null) {
            a aVar2 = f29779a;
            spannableString.setSpan(new q(z11, cVar4, aVar2.a(context, i13), aVar2.a(context, i14)), r33, length2, 33);
        } else {
            spannableString.setSpan(z11 ? new UnderlineSpan() : new StyleSpan(i16), r33, length2, 33);
        }
        return spannableString;
    }

    @NotNull
    public final SpannableString w(@NotNull Context context, int i10, @NotNull String str, @NotNull String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, @Nullable c cVar) {
        f0.p(context, "context");
        f0.p(str, "formatData1");
        f0.p(str2, "formatData2");
        return x(context, i10, str, str2, z10, i11, i12, cVar, cVar);
    }

    @NotNull
    public final SpannableString x(@NotNull Context context, int i10, @NotNull String str, @NotNull String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, @Nullable c cVar, @Nullable c cVar2) {
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        boolean z11 = z10;
        int i13 = i11;
        int i14 = i12;
        c cVar3 = cVar;
        c cVar4 = cVar2;
        f0.p(context2, "context");
        f0.p(str3, "formatData1");
        f0.p(str4, "formatData2");
        String string = context2.getString(i10, new Object[]{str3, str4});
        f0.o(string, "context.getString(resour…formatData1, formatData2)");
        int r32 = StringsKt__StringsKt.r3(string, str, 0, false, 6, (Object) null);
        int length = r32 + str.length();
        int r33 = StringsKt__StringsKt.r3(string, str2, 0, false, 6, (Object) null);
        int length2 = str2.length() + r33;
        SpannableString spannableString = new SpannableString(string);
        if (cVar3 != null) {
            a aVar = f29779a;
            spannableString.setSpan(new n(z11, cVar3, aVar.a(context2, i13), aVar.a(context2, i14)), r32, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r32, length, 33);
        }
        if (cVar4 != null) {
            a aVar2 = f29779a;
            spannableString.setSpan(new o(z11, cVar4, aVar2.a(context2, i13), aVar2.a(context2, i14)), r33, length2, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), r33, length2, 33);
        }
        return spannableString;
    }

    @Nullable
    public final SpannableStringBuilder y(@NotNull Context context, @NotNull String str, int i10, int i11, boolean z10) {
        StringBuilder sb2;
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(' ');
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(' ');
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        f fVar = i11 == 0 ? new f(context, i10) : new f(context, i10, a(context, i11));
        while (matcher.find()) {
            spannableStringBuilder.setSpan(fVar, matcher.start(), matcher.end(), 33);
        }
        return spannableStringBuilder;
    }

    @Nullable
    public final SpannableStringBuilder z(@NotNull Context context, @NotNull String str, int i10, boolean z10) {
        f0.p(context, "context");
        f0.p(str, org.bouncycastle.i18n.e.f16351i);
        return y(context, str, i10, 0, z10);
    }
}
