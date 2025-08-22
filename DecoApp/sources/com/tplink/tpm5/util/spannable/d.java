package com.tplink.tpm5.util.spannable;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.util.spannable.AutoLinkExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f79537a = "d";

    /* renamed from: b  reason: collision with root package name */
    private static final String f79538b = "deco_m6_divider-span-symbol";

    class a extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79539e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79539e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79539e.onClick(view);
        }
    }

    class b extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79541e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79541e = sVar;
        }

        public void onClick(View view) {
            this.f79541e.onClick(view);
        }
    }

    class c extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79543e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79543e = sVar;
        }

        public void onClick(View view) {
            this.f79543e.onClick(view);
        }
    }

    /* renamed from: com.tplink.tpm5.util.spannable.d$d  reason: collision with other inner class name */
    class C0523d extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79545e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0523d(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79545e = sVar;
        }

        public void onClick(View view) {
            this.f79545e.onClick(view);
        }
    }

    class e extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f79547a;

        e(s sVar) {
            this.f79547a = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79547a.onClick(view);
        }
    }

    class f extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f79549a;

        f(s sVar) {
            this.f79549a = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79549a.onClick(view);
        }
    }

    class g extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f79551a;

        g(s sVar) {
            this.f79551a = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79551a.onClick(view);
        }
    }

    class h extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f79553e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Context f79554f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(int i10, int i11, boolean z10, String str, Context context) {
            super(i10, i11, z10);
            this.f79553e = str;
            this.f79554f = context;
        }

        public void onClick(@NonNull View view) {
            this.f79554f.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f79553e)));
        }
    }

    class i extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79556e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79556e = sVar;
        }

        public void onClick(View view) {
            this.f79556e.onClick(view);
        }
    }

    class j extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79558e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79558e = sVar;
        }

        public void onClick(View view) {
            this.f79558e.onClick(view);
        }
    }

    class k extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79560e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79560e = sVar;
        }

        public void onClick(View view) {
            this.f79560e.onClick(view);
        }
    }

    class l extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79562e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79562e = sVar;
        }

        public void onClick(View view) {
            this.f79562e.onClick(view);
        }
    }

    class m extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79564e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79564e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79564e.onClick(view);
        }
    }

    class n extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79566e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79566e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79566e.onClick(view);
        }
    }

    class o extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79568e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79568e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79568e.onClick(view);
        }
    }

    class p extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79570e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79570e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79570e.onClick(view);
        }
    }

    class q extends v {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f79572e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(int i10, int i11, boolean z10, s sVar) {
            super(i10, i11, z10);
            this.f79572e = sVar;
        }

        public void onClick(@NonNull View view) {
            this.f79572e.onClick(view);
        }
    }

    public static class r extends LinkMovementMethod {

        /* renamed from: a  reason: collision with root package name */
        private v f79574a;

        public v a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int x10 = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y10 = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x10 + textView.getScrollX();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y10 + textView.getScrollY()), (float) scrollX);
            v[] vVarArr = (v[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, v.class);
            if (vVarArr.length > 0) {
                return vVarArr[0];
            }
            return null;
        }

        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                v a10 = a(textView, spannable, motionEvent);
                this.f79574a = a10;
                if (a10 != null) {
                    a10.a(true);
                    Selection.setSelection(spannable, spannable.getSpanStart(this.f79574a), spannable.getSpanEnd(this.f79574a));
                }
            } else {
                if (motionEvent.getAction() == 2) {
                    v a11 = a(textView, spannable, motionEvent);
                    v vVar = this.f79574a;
                    if (!(vVar == null || a11 == vVar)) {
                        vVar.a(false);
                    }
                } else {
                    v vVar2 = this.f79574a;
                    if (vVar2 != null) {
                        vVar2.a(false);
                        super.onTouchEvent(textView, spannable, motionEvent);
                    }
                }
                this.f79574a = null;
                Selection.removeSelection(spannable);
            }
            return true;
        }
    }

    public interface s {
        void onClick(View view);
    }

    private static class t {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final d f79575a = new d();

        private t() {
        }
    }

    public static class u implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private View.OnClickListener f79576a;

        public u(View.OnClickListener onClickListener) {
            this.f79576a = onClickListener;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0058, code lost:
            if (r7 != null) goto L_0x005a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0053, code lost:
            if (r7 != null) goto L_0x005a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
            /*
                r5 = this;
                int r0 = r7.getAction()
                r1 = r6
                android.widget.TextView r1 = (android.widget.TextView) r1
                java.lang.CharSequence r2 = r1.getText()
                r3 = 1
                if (r0 != r3) goto L_0x005d
                boolean r0 = r2 instanceof android.text.Spanned
                if (r0 == 0) goto L_0x0056
                float r0 = r7.getX()
                int r0 = (int) r0
                float r7 = r7.getY()
                int r7 = (int) r7
                int r4 = r1.getTotalPaddingLeft()
                int r0 = r0 - r4
                int r4 = r1.getTotalPaddingTop()
                int r7 = r7 - r4
                int r4 = r1.getScrollX()
                int r0 = r0 + r4
                int r4 = r1.getScrollY()
                int r7 = r7 + r4
                android.text.Layout r4 = r1.getLayout()
                int r7 = r4.getLineForVertical(r7)
                float r0 = (float) r0
                int r7 = r4.getOffsetForHorizontal(r7, r0)
                android.text.Spanned r2 = (android.text.Spanned) r2
                java.lang.Class<android.text.style.ClickableSpan> r0 = android.text.style.ClickableSpan.class
                java.lang.Object[] r7 = r2.getSpans(r7, r7, r0)
                android.text.style.ClickableSpan[] r7 = (android.text.style.ClickableSpan[]) r7
                int r0 = r7.length
                if (r0 == 0) goto L_0x0051
                r6 = 0
                r6 = r7[r6]
                r6.onClick(r1)
                goto L_0x005d
            L_0x0051:
                android.view.View$OnClickListener r7 = r5.f79576a
                if (r7 == 0) goto L_0x005d
                goto L_0x005a
            L_0x0056:
                android.view.View$OnClickListener r7 = r5.f79576a
                if (r7 == 0) goto L_0x005d
            L_0x005a:
                r7.onClick(r6)
            L_0x005d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.spannable.d.u.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public static abstract class v extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        private boolean f79577a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f79578b;

        /* renamed from: c  reason: collision with root package name */
        private final int f79579c;

        /* renamed from: d  reason: collision with root package name */
        private final int f79580d;

        public v(int i10, int i11) {
            this.f79579c = i10;
            this.f79580d = i11;
            this.f79578b = false;
        }

        public v(int i10, int i11, boolean z10) {
            this.f79579c = i10;
            this.f79580d = i11;
            this.f79578b = z10;
        }

        public void a(boolean z10) {
            this.f79577a = z10;
        }

        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f79577a ? this.f79580d : this.f79579c);
            textPaint.setUnderlineText(this.f79578b);
        }
    }

    public static class w extends ImageSpan {
        public w(Context context, Bitmap bitmap) {
            super(context, bitmap);
        }

        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Rect bounds = getDrawable().getBounds();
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

    public static class x extends ImageSpan {
        @ColorInt

        /* renamed from: a  reason: collision with root package name */
        private final int f79581a;

        public x(Context context, int i10) {
            this(context, i10, 0);
        }

        public x(@NonNull Context context, int i10, int i11) {
            super(context, i10);
            this.f79581a = i11;
        }

        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            int i15 = this.f79581a;
            if (i15 != 0) {
                drawable.setTint(i15);
            }
            canvas.save();
            canvas.translate(f10, (float) ((((i14 - i12) - drawable.getBounds().bottom) / 2) + i12));
            drawable.draw(canvas);
            canvas.restore();
        }

        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Rect bounds = getDrawable().getBounds();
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

    public static d H() {
        return t.f79575a;
    }

    private Bitmap J(Bitmap bitmap, int i10, int i11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i10) / ((float) width), ((float) i11) / ((float) height));
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private void a(Context context, TPSpannableStringBuilder tPSpannableStringBuilder, e eVar, int i10, int i11) {
        if (eVar.a() != null) {
            tPSpannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(eVar.a().intValue())), i10, i11, 33);
        }
        if (eVar.b() != null) {
            tPSpannableStringBuilder.setSpan(new StyleSpan(eVar.b().intValue()), i10, i11, 33);
        }
    }

    public SpannableStringBuilder A(Context context, String str, int i10, boolean z10, s sVar) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new x(context, i10), matcher.start(), matcher.end(), 33);
            if (sVar != null) {
                spannableStringBuilder.setSpan(new e(sVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public SpannableStringBuilder B(Context context, String str, int i10, boolean z10, boolean z11, s sVar) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(z11 ? new ImageSpan(context, i10, 1) : new x(context, i10), matcher.start(), matcher.end(), 33);
            if (sVar != null) {
                spannableStringBuilder.setSpan(new g(sVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public SpannableStringBuilder C(Context context, List<Integer> list) {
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
            treeMap.put("icon" + i10, Integer.valueOf(intValue2));
            i10++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
        for (String str : arrayList) {
            Matcher matcher = Pattern.compile(str).matcher(sb2);
            while (matcher.find()) {
                if (!treeMap.isEmpty() && treeMap.get(str) != null) {
                    spannableStringBuilder.setSpan(new x(context, ((Integer) treeMap.get(str)).intValue()), matcher.start(), matcher.end(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public SpannableStringBuilder D(Context context, List<Integer> list, int i10, int i11) {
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
            Bitmap J = J(d(context, intValue2), com.tplink.libtputility.platform.a.b(context, (float) i10), com.tplink.libtputility.platform.a.b(context, (float) i11));
            treeMap.put("icon" + i12, J);
            i12++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
        for (String str : arrayList) {
            Matcher matcher = Pattern.compile(str).matcher(sb2);
            while (matcher.find()) {
                if (!treeMap.isEmpty() && treeMap.get(str) != null) {
                    spannableStringBuilder.setSpan(new w(context, (Bitmap) treeMap.get(str)), matcher.start(), matcher.end(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public SpannableStringBuilder E(Context context, String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            int lastIndexOf = str.lastIndexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (lastIndexOf >= 0 && lastIndexOf < str.length() - 2) {
                str = str.substring(0, lastIndexOf) + "\n" + str.substring(lastIndexOf + 1);
            }
        } else {
            str = str.substring(0, str.length() - 1) + "\n" + str.substring(str.length() - 1);
        }
        String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + "icon";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        Matcher matcher = Pattern.compile("icon").matcher(str2);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new x(context, i10), matcher.start(), matcher.end(), 33);
        }
        return spannableStringBuilder;
    }

    public TPSpannableStringBuilder F(Context context, String str, int i10, boolean z10) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            tPSpannableStringBuilder.setSpan(new x(context, i10), matcher.start(), matcher.end(), 33);
        }
        return tPSpannableStringBuilder;
    }

    public SpannableStringBuilder G(Context context, String str, @ColorRes int i10, @ColorRes int i11) {
        Context context2 = context;
        String str2 = str;
        if (TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder("");
        }
        Iterable<AutoLinkExtractor.e> d10 = AutoLinkExtractor.c().c(new HashSet(Arrays.asList(new Integer[]{0, 2}))).a().d(str2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        for (AutoLinkExtractor.e next : d10) {
            spannableStringBuilder.setSpan(new h(ik.b.c(context2, i10), ik.b.c(context2, i11), true, str2.substring(next.a(), next.b()), context), next.a(), next.b(), 33);
        }
        return spannableStringBuilder;
    }

    public LinkMovementMethod I() {
        return new r();
    }

    public TPSpannableStringBuilder b(Context context, @NonNull e eVar, @NonNull String str, String... strArr) {
        int i10;
        RuntimeException e10;
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length == 0) {
            return null;
        }
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(str);
        int length = strArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            try {
                Matcher matcher = Pattern.compile("\\b" + strArr[i12] + "\\b").matcher(str);
                if (matcher.find(i11)) {
                    int start = matcher.start();
                    i10 = matcher.end();
                    try {
                        a(context, tPSpannableStringBuilder, eVar, start, i10);
                    } catch (RuntimeException e11) {
                        e10 = e11;
                    }
                    i11 = i10;
                    i12++;
                } else {
                    i12++;
                }
            } catch (RuntimeException e12) {
                i10 = i11;
                e10 = e12;
                Log.e(f79537a, e10.getMessage(), e10);
                i11 = i10;
                i12++;
            }
        }
        return tPSpannableStringBuilder;
    }

    public TPSpannableStringBuilder c(Context context, @NonNull e eVar, @NonNull String str, String... strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length == 0) {
            return null;
        }
        TPSpannableStringBuilder tPSpannableStringBuilder = new TPSpannableStringBuilder(str);
        for (String str2 : strArr) {
            int indexOf = str.indexOf(str2);
            if (indexOf == -1) {
                return tPSpannableStringBuilder;
            }
            int length = str2.length() + indexOf;
            if (eVar.a() != null) {
                tPSpannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(eVar.a().intValue())), indexOf, length, 33);
            }
            if (eVar.b() != null) {
                tPSpannableStringBuilder.setSpan(new StyleSpan(eVar.b().intValue()), indexOf, length, 33);
            }
        }
        return tPSpannableStringBuilder;
    }

    public Bitmap d(Context context, int i10) {
        Drawable e10 = ik.b.e(context, i10);
        if (e10 == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(e10.getIntrinsicWidth(), e10.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        e10.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        e10.draw(canvas);
        return createBitmap;
    }

    public SpannableString e(Context context, int i10, String str, int i11) {
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
        }
        spannableString.setSpan(new StyleSpan(1), indexOf, length, 33);
        return spannableString;
    }

    public SpannableString f(Context context, int i10, String str, String str2, int i11, @ColorRes int i12) {
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(ik.b.c(context, i12)), indexOf, length, 33);
        spannableString.setSpan(new StyleSpan(1), indexOf, length, 33);
        return spannableString;
    }

    public SpannableString g(Context context, int i10, int i11, int i12) {
        try {
            int indexOf = context.getString(i10, new Object[]{314159}).indexOf(String.valueOf(314159));
            int length = String.valueOf(i11).length() + indexOf;
            SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{Integer.valueOf(i11)}));
            if (i12 > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(i12, true), indexOf, length, 33);
            }
            return spannableString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public SpannableString h(Context context, int i10, int i11, int i12, String str, boolean z10, @ColorRes int i13, @ColorRes int i14, s sVar) {
        Context context2 = context;
        int i15 = i10;
        int indexOf = context.getString(i15, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), "deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i15, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), str}));
        if (sVar != null) {
            spannableString.setSpan(new l(ik.b.c(context, i13), ik.b.c(context, i14), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString i(Context context, int i10, int i11, String str, boolean z10, @ColorRes int i12, @ColorRes int i13, s sVar) {
        Context context2 = context;
        int i14 = i10;
        int indexOf = context.getString(i10, new Object[]{Integer.valueOf(i11), "deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{Integer.valueOf(i11), str}));
        if (sVar != null) {
            spannableString.setSpan(new j(ik.b.c(context, i12), ik.b.c(context, i13), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString j(Context context, int i10, String str, int i11) {
        if (str == null) {
            return null;
        }
        try {
            int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
            int length = str.length() + indexOf;
            SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
            if (i11 > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
            }
            return spannableString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public SpannableString k(Context context, int i10, String str, String str2, int i11) {
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString l(Context context, int i10, String str, String str2, int i11, @ColorRes int i12) {
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(ik.b.c(context, i12)), indexOf, length, 33);
        return spannableString;
    }

    public SpannableString m(Context context, int i10, String str, String str2, int i11, int i12, boolean z10) {
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (i11 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i11, true), indexOf, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(i12), indexOf, length, 33);
        if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString n(Context context, int i10, String str, String str2, String str3, boolean z10, @ColorRes int i11, @ColorRes int i12, s sVar) {
        Context context2 = context;
        int i13 = i10;
        String str4 = str3;
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        String string = context.getString(i10, new Object[]{str});
        if (str4 != null) {
            string = string + str4;
        }
        SpannableString spannableString = new SpannableString(string);
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (sVar != null) {
            spannableString.setSpan(new c(ik.b.c(context, i11), ik.b.c(context, i12), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString o(Context context, int i10, String str, String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, s sVar) {
        Context context2 = context;
        int i13 = i10;
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (indexOf == -1) {
            return spannableString;
        }
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), indexOf, length, 33);
        }
        if (sVar != null) {
            spannableString.setSpan(new b(ik.b.c(context, i11), ik.b.c(context, i12), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString p(Context context, int i10, String str, boolean z10, @ColorRes int i11, @ColorRes int i12, s sVar) {
        Context context2 = context;
        int i13 = i10;
        int indexOf = context.getString(i10, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + indexOf;
        SpannableString spannableString = new SpannableString(context.getString(i10, new Object[]{str}));
        if (sVar != null) {
            spannableString.setSpan(new i(ik.b.c(context, i11), ik.b.c(context, i12), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString q(Context context, String str, int i10, int i11, boolean z10, @ColorRes int i12, @ColorRes int i13, s sVar) {
        Context context2 = context;
        int i14 = i10;
        int i15 = i11;
        String str2 = str;
        SpannableString spannableString = new SpannableString(str);
        if (sVar != null) {
            spannableString.setSpan(new C0523d(ik.b.c(context, i12), ik.b.c(context, i13), z10, sVar), i10, i15, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), i10, i15, 33);
        }
        return spannableString;
    }

    public SpannableString r(Context context, String str, String str2, String str3, boolean z10, @ColorRes int i10, @ColorRes int i11, s sVar) {
        Context context2 = context;
        String str4 = str;
        int indexOf = String.format(str, new Object[]{str2, "deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str3.length() + indexOf;
        SpannableString spannableString = new SpannableString(String.format(str, new Object[]{str2, str3}));
        if (sVar != null) {
            spannableString.setSpan(new k(ik.b.c(context, i10), ik.b.c(context, i11), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString s(String str, String str2, String str3, int i10, int i11) {
        int indexOf = String.format(str, new Object[]{"deco_m6_divider-span-symbol"}).indexOf("deco_m6_divider-span-symbol");
        int length = str2.length() + indexOf;
        SpannableString spannableString = new SpannableString(String.format(str, new Object[]{str2}));
        if (!TextUtils.isEmpty(str3)) {
            spannableString.setSpan(new TypefaceSpan(str3), indexOf, length, 33);
        }
        if (i10 > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(i10, true), indexOf, length, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(i11), indexOf, length, 33);
        return spannableString;
    }

    public SpannableString t(Context context, int i10, String str, String str2, String str3, @ColorRes int i11, @ColorRes int i12, s sVar, s sVar2) {
        Context context2 = context;
        String str4 = str2;
        String str5 = str3;
        int i13 = i11;
        int i14 = i12;
        String string = context2.getString(i10, new Object[]{str, str4, str5});
        int indexOf = string.indexOf(str4);
        int length = str2.length() + indexOf;
        int indexOf2 = string.indexOf(str5);
        int length2 = str3.length() + indexOf2;
        SpannableString spannableString = new SpannableString(string);
        if (sVar != null) {
            spannableString.setSpan(new q(ik.b.c(context2, i13), ik.b.c(context2, i14), false, sVar), indexOf, length, 33);
        }
        if (sVar2 != null) {
            spannableString.setSpan(new a(ik.b.c(context2, i13), ik.b.c(context2, i14), false, sVar2), indexOf2, length2, 33);
        }
        return spannableString;
    }

    public SpannableString u(Context context, int i10, String str, String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, @ColorRes int i13, @ColorRes int i14, int i15, int i16, s sVar, s sVar2) {
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        String string = context.getString(i10, new Object[]{str3, str4});
        int indexOf = string.indexOf(str3);
        int length = indexOf + str.length();
        int indexOf2 = string.indexOf(str4);
        int length2 = indexOf2 + str2.length();
        SpannableString spannableString = new SpannableString(string);
        if (sVar != null) {
            spannableString.setSpan(new o(ik.b.c(context, i11), ik.b.c(context, i12), z10, sVar), indexOf, length, 33);
        } else {
            spannableString.setSpan(z10 ? new UnderlineSpan() : new StyleSpan(i15), indexOf, length, 33);
        }
        if (sVar2 != null) {
            spannableString.setSpan(new p(ik.b.c(context, i13), ik.b.c(context, i14), z10, sVar2), indexOf2, length2, 33);
        } else {
            spannableString.setSpan(z10 ? new UnderlineSpan() : new StyleSpan(i16), indexOf2, length2, 33);
        }
        return spannableString;
    }

    public SpannableString v(Context context, int i10, String str, String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, s sVar) {
        return w(context, i10, str, str2, z10, i11, i12, sVar, sVar);
    }

    public SpannableString w(Context context, int i10, String str, String str2, boolean z10, @ColorRes int i11, @ColorRes int i12, s sVar, s sVar2) {
        Context context2 = context;
        String str3 = str;
        String str4 = str2;
        int i13 = i11;
        int i14 = i12;
        String string = context2.getString(i10, new Object[]{str3, str4});
        int indexOf = string.indexOf(str3);
        int length = indexOf + str.length();
        int indexOf2 = string.indexOf(str4);
        int length2 = indexOf2 + str2.length();
        SpannableString spannableString = new SpannableString(string);
        if (sVar != null) {
            spannableString.setSpan(new m(ik.b.c(context2, i13), ik.b.c(context2, i14), z10, sVar), indexOf, length, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf, length, 33);
        }
        if (sVar2 != null) {
            spannableString.setSpan(new n(ik.b.c(context2, i13), ik.b.c(context2, i14), z10, sVar2), indexOf2, length2, 33);
        } else if (z10) {
            spannableString.setSpan(new UnderlineSpan(), indexOf2, length2, 33);
        }
        return spannableString;
    }

    public SpannableStringBuilder x(Context context, String str, int i10, int i11, boolean z10) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        x xVar = i11 == 0 ? new x(context, i10) : new x(context, i10, ik.b.c(context, i11));
        while (matcher.find()) {
            spannableStringBuilder.setSpan(xVar, matcher.start(), matcher.end(), 33);
        }
        return spannableStringBuilder;
    }

    public SpannableStringBuilder y(Context context, String str, int i10, boolean z10) {
        return x(context, str, i10, 0, z10);
    }

    public SpannableStringBuilder z(Context context, String str, int i10, boolean z10, int i11, int i12, s sVar) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append("icon");
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append("icon");
        }
        String sb3 = sb2.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb3);
        Matcher matcher = Pattern.compile("icon").matcher(sb3);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new w(context, J(d(context, i10), com.tplink.libtputility.platform.a.b(context, (float) i11), com.tplink.libtputility.platform.a.b(context, (float) i12))), matcher.start(), matcher.end(), 33);
            if (sVar != null) {
                spannableStringBuilder.setSpan(new f(sVar), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableStringBuilder;
    }
}
