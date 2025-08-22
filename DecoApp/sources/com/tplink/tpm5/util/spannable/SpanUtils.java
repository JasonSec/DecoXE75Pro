package com.tplink.tpm5.util.spannable;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.tplink.design.text.TPTextViewDrawable;

public class SpanUtils {

    class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f79531a;

        a(c cVar) {
            this.f79531a = cVar;
        }

        public void onClick(View view) {
            c cVar = this.f79531a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    class b extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f79532a;

        b(c cVar) {
            this.f79532a = cVar;
        }

        public void onClick(View view) {
            c cVar = this.f79532a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    public interface c {
        void a();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(c cVar, View view) {
        if (cVar != null) {
            cVar.a();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(c cVar, View view) {
        if (cVar != null) {
            cVar.a();
        }
    }

    public static void e(TextView textView, String str, String str2, int i10) {
        if (textView != null) {
            int indexOf = str.indexOf(str2);
            int indexOf2 = str.indexOf(str2) + str2.length();
            SpannableString spannableString = new SpannableString(str);
            if (indexOf >= 0 && indexOf < indexOf2) {
                spannableString.setSpan(new ForegroundColorSpan(i10), indexOf, indexOf2, 33);
            }
            textView.setText(spannableString);
        }
    }

    public static void f(TPTextViewDrawable tPTextViewDrawable, String str, String str2, int i10) {
        if (tPTextViewDrawable != null) {
            int indexOf = str.indexOf(str2);
            int indexOf2 = str.indexOf(str2) + str2.length();
            SpannableString spannableString = new SpannableString(str);
            if (indexOf >= 0 && indexOf < indexOf2) {
                spannableString.setSpan(new ForegroundColorSpan(i10), indexOf, indexOf2, 33);
            }
            tPTextViewDrawable.setText(spannableString);
        }
    }

    public static void g(TextView textView, String str, String str2, @ColorRes int i10, c cVar) {
        if (textView != null) {
            int indexOf = str.indexOf(str2);
            int indexOf2 = str.indexOf(str2) + str2.length();
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new b(cVar), indexOf, indexOf2, 33);
            spannableString.setSpan(new ForegroundColorSpan(ik.b.c(textView.getContext(), i10)), indexOf, indexOf2, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void h(Context context, TextView textView, int i10, String str, c cVar) {
        if (textView != null) {
            textView.setText(d.H().p(context, i10, str, true, nk.b.s(context), nk.b.v(context), new b(cVar)));
            textView.setClickable(true);
            textView.setMovementMethod(d.H().I());
        }
    }

    public static void i(TextView textView, String str, String str2, @ColorRes int i10, c cVar) {
        if (textView != null) {
            String format = String.format(str, new Object[]{str2});
            SpannableString spannableString = new SpannableString(format);
            int indexOf = format.indexOf(str2);
            int indexOf2 = format.indexOf(str2) + str2.length();
            spannableString.setSpan(new a(cVar), indexOf, indexOf2, 33);
            spannableString.setSpan(new UnderlineSpan(), indexOf, indexOf2, 33);
            spannableString.setSpan(new ForegroundColorSpan(ik.b.c(textView.getContext(), i10)), indexOf, indexOf2, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void j(final TextView textView, String str, String str2, @ColorRes final int i10) {
        if (textView != null) {
            String format = String.format(str, new Object[]{str2});
            SpannableString spannableString = new SpannableString(format);
            spannableString.setSpan(new UnderlineSpan() {
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(ik.b.c(textView.getContext(), i10));
                }
            }, format.indexOf(str2), format.indexOf(str2) + str2.length(), 33);
            textView.setText(spannableString);
            textView.setSingleLine();
            textView.setMarqueeRepeatLimit(-1);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setFocusable(true);
            textView.requestFocus();
            textView.setFocusableInTouchMode(true);
            textView.requestFocusFromTouch();
        }
    }

    public static void k(Context context, TextView textView, int i10, String str, String str2, c cVar) {
        if (textView != null) {
            textView.setText(d.H().v(context, i10, str, str2, true, nk.b.s(context), nk.b.v(context), new c(cVar)));
            textView.setClickable(true);
            textView.setMovementMethod(d.H().I());
        }
    }
}
