package com.tplink.design.text;

import android.widget.TextView;
import gm.p;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/widget/TextView;", "textView", "", "pwd", "", "a", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TPTextFieldStrengthTextIndicator$excludeMethodOfIndicatorItemChecked$1 extends Lambda implements p<TextView, CharSequence, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TPTextFieldStrengthTextIndicator$excludeMethodOfIndicatorItemChecked$1 f46820a = new TPTextFieldStrengthTextIndicator$excludeMethodOfIndicatorItemChecked$1();

    TPTextFieldStrengthTextIndicator$excludeMethodOfIndicatorItemChecked$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull TextView textView, @NotNull CharSequence charSequence) {
        f0.p(textView, "textView");
        f0.p(charSequence, "pwd");
        return Boolean.valueOf(Pattern.compile(textView.getTag().toString()).matcher(charSequence).find());
    }
}
