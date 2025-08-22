package com.skydoves.progressview;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/skydoves/progressview/TextForm;", "", "builder", "Lcom/skydoves/progressview/TextForm$Builder;", "(Lcom/skydoves/progressview/TextForm$Builder;)V", "text", "", "getText", "()Ljava/lang/CharSequence;", "textColor", "", "getTextColor", "()I", "textSize", "", "getTextSize", "()F", "textStyle", "getTextStyle", "textStyleObject", "Landroid/graphics/Typeface;", "getTextStyleObject", "()Landroid/graphics/Typeface;", "Builder", "progressview_release"}, k = 1, mv = {1, 1, 16})
public final class TextForm {
    @Nullable
    private final CharSequence text;
    @ColorInt
    private final int textColor;
    @Px
    private final float textSize;
    private final int textStyle;
    @Nullable
    private final Typeface textStyleObject;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/skydoves/progressview/TextForm$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "text", "", "textColor", "", "textSize", "", "textTypeface", "textTypefaceObject", "Landroid/graphics/Typeface;", "build", "Lcom/skydoves/progressview/TextForm;", "setText", "value", "setTextColor", "setTextColorResource", "setTextResource", "setTextSize", "setTextTypeface", "progressview_release"}, k = 1, mv = {1, 1, 16})
    @TextFormDsl
    public static final class Builder {
        private final Context context;
        @Nullable
        @JvmField
        public CharSequence text = "";
        @ColorInt
        @JvmField
        public int textColor = -1;
        @Px
        @JvmField
        public float textSize = 12.0f;
        @JvmField
        public int textTypeface;
        @Nullable
        @JvmField
        public Typeface textTypefaceObject;

        public Builder(@NotNull Context context2) {
            f0.q(context2, "context");
            this.context = context2;
        }

        @NotNull
        public final TextForm build() {
            return new TextForm(this);
        }

        @NotNull
        public final Builder setText(@NotNull CharSequence charSequence) {
            f0.q(charSequence, "value");
            this.text = charSequence;
            return this;
        }

        @NotNull
        public final Builder setTextColor(@ColorInt int i10) {
            this.textColor = i10;
            return this;
        }

        @NotNull
        public final Builder setTextColorResource(@ColorRes int i10) {
            this.textColor = ContextCompat.getColor(this.context, i10);
            return this;
        }

        @NotNull
        public final Builder setTextResource(@StringRes int i10) {
            this.text = this.context.getString(i10);
            return this;
        }

        @NotNull
        public final Builder setTextSize(@Px float f10) {
            this.textSize = f10;
            return this;
        }

        @NotNull
        public final Builder setTextTypeface(int i10) {
            this.textTypeface = i10;
            return this;
        }

        @NotNull
        public final Builder setTextTypeface(@NotNull Typeface typeface) {
            f0.q(typeface, "value");
            this.textTypefaceObject = typeface;
            return this;
        }
    }

    public TextForm(@NotNull Builder builder) {
        f0.q(builder, "builder");
        this.text = builder.text;
        this.textSize = builder.textSize;
        this.textColor = builder.textColor;
        this.textStyle = builder.textTypeface;
        this.textStyleObject = builder.textTypefaceObject;
    }

    @Nullable
    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final int getTextStyle() {
        return this.textStyle;
    }

    @Nullable
    public final Typeface getTextStyleObject() {
        return this.textStyleObject;
    }
}
