package com.tplink.design.text;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0015J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/design/text/TPTextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "", "changed", "", "left", "top", "right", "bottom", "Lkotlin/d1;", "onLayout", "", "getPrefixText", "prefixText", "setPrefixText", "getSuffixText", "suffixText", "setSuffixText", "Ljava/lang/CharSequence;", "prefixTextDescription", "getPrefixTextDescription", "()Ljava/lang/CharSequence;", "setPrefixTextDescription", "(Ljava/lang/CharSequence;)V", "suffixTextDescription", "getSuffixTextDescription", "setSuffixTextDescription", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTextInputLayout extends TextInputLayout {
    @NotNull
    public static final a Companion = new a((u) null);
    private static final int PLACEHOLDER_TEXT_MAX_LENGTH = 20;
    @Nullable
    private CharSequence prefixText;
    @Nullable
    private CharSequence prefixTextDescription;
    @Nullable
    private CharSequence suffixText;
    @Nullable
    private CharSequence suffixTextDescription;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/design/text/TPTextInputLayout$a;", "", "", "PLACEHOLDER_TEXT_MAX_LENGTH", "I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextInputLayout(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTextInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTextInputLayout(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? b.c.textInputStyle : i10);
    }

    @Nullable
    public CharSequence getPrefixText() {
        CharSequence charSequence = this.prefixText;
        return charSequence != null ? charSequence : super.getPrefixText();
    }

    @Nullable
    public final CharSequence getPrefixTextDescription() {
        return this.prefixTextDescription;
    }

    @Nullable
    public CharSequence getSuffixText() {
        CharSequence charSequence = this.suffixText;
        return charSequence != null ? charSequence : super.getSuffixText();
    }

    @Nullable
    public final CharSequence getSuffixTextDescription() {
        return this.suffixTextDescription;
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"RestrictedApi"})
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Object obj;
        Field field;
        Class cls = getClass();
        while (true) {
            obj = null;
            if (f0.g(cls != null ? cls.getName() : null, TextInputLayout.class.getName())) {
                break;
            }
            if (f0.g(cls != null ? cls.getName() : null, LinearLayout.class.getName())) {
                break;
            }
            cls = cls != null ? cls.getSuperclass() : null;
        }
        if (cls != null) {
            try {
                field = cls.getDeclaredField("collapsingTextHelper");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            field = null;
        }
        if (field != null) {
            field.setAccessible(true);
        }
        if (field != null) {
            obj = field.get(this);
        }
        f0.n(obj, "null cannot be cast to non-null type com.google.android.material.internal.CollapsingTextHelper");
        ((com.google.android.material.internal.b) obj).J0(false);
        super.onLayout(z10, i10, i11, i12, i13);
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        this.prefixText = TextUtils.isEmpty(charSequence) ? null : charSequence;
        CharSequence suffixText2 = getSuffixText();
        int i10 = !(suffixText2 == null || suffixText2.length() == 0) ? 10 : 20;
        if (charSequence == null || charSequence.length() <= i10) {
            charSequence2 = charSequence;
        } else {
            TextPaint paint = getPrefixTextView().getPaint();
            f0.o(paint, "prefixTextView.paint");
            charSequence2 = TextUtils.ellipsize(charSequence, paint, paint.measureText(charSequence.subSequence(0, i10).toString()), TextUtils.TruncateAt.END);
        }
        super.setPrefixText(charSequence2);
        if (charSequence == null && (charSequence3 = this.suffixText) != null) {
            setSuffixText(charSequence3);
        }
    }

    public final void setPrefixTextDescription(@Nullable CharSequence charSequence) {
        this.prefixTextDescription = charSequence;
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        this.suffixText = TextUtils.isEmpty(charSequence) ? null : charSequence;
        CharSequence prefixText2 = getPrefixText();
        int i10 = !(prefixText2 == null || prefixText2.length() == 0) ? 10 : 20;
        if (charSequence == null || charSequence.length() <= i10) {
            charSequence2 = charSequence;
        } else {
            TextPaint paint = getSuffixTextView().getPaint();
            f0.o(paint, "suffixTextView.paint");
            charSequence2 = TextUtils.ellipsize(charSequence, paint, paint.measureText(charSequence.subSequence(0, i10).toString()), TextUtils.TruncateAt.END);
        }
        super.setSuffixText(charSequence2);
        if (charSequence == null && (charSequence3 = this.prefixText) != null) {
            setPrefixText(charSequence3);
        }
    }

    public final void setSuffixTextDescription(@Nullable CharSequence charSequence) {
        this.suffixTextDescription = charSequence;
    }
}
