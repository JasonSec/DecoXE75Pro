package com.skydoves.progressview;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"Landroid/widget/TextView;", "Lcom/skydoves/progressview/TextForm;", "textForm", "Lkotlin/d1;", "applyTextForm", "progressview_release"}, k = 2, mv = {1, 4, 0})
public final class TextViewExtensionKt {
    public static final void applyTextForm(@NotNull TextView textView, @NotNull TextForm textForm) {
        f0.q(textView, "$this$applyTextForm");
        f0.q(textForm, "textForm");
        textView.setText(textForm.getText());
        textView.setTextSize(2, textForm.getTextSize());
        textView.setTextColor(textForm.getTextColor());
        if (textForm.getTextStyleObject() != null) {
            textView.setTypeface(textForm.getTextStyleObject());
        } else {
            textView.setTypeface(textView.getTypeface(), textForm.getTextStyle());
        }
    }
}
