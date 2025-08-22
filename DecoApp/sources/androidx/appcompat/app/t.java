package androidx.appcompat.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import org.jetbrains.annotations.Nullable;
import skin.support.app.d;
import skin.support.c;

public class t extends l {
    private <T extends View> T w(Context context, String str, AttributeSet attributeSet, Class<T> cls) {
        for (d a10 : c.l().k()) {
            T a11 = a10.a(context, str, attributeSet);
            if (a11 != null && cls.isAssignableFrom(a11.getClass())) {
                return a11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatAutoCompleteTextView c(Context context, AttributeSet attributeSet) {
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = (AppCompatAutoCompleteTextView) w(context, "AutoCompleteTextView", attributeSet, AppCompatAutoCompleteTextView.class);
        return appCompatAutoCompleteTextView != null ? appCompatAutoCompleteTextView : super.c(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatButton d(Context context, AttributeSet attributeSet) {
        AppCompatButton appCompatButton = (AppCompatButton) w(context, "Button", attributeSet, AppCompatButton.class);
        return appCompatButton != null ? appCompatButton : super.d(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatCheckBox e(Context context, AttributeSet attributeSet) {
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) w(context, "CheckBox", attributeSet, AppCompatCheckBox.class);
        return appCompatCheckBox != null ? appCompatCheckBox : super.e(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatCheckedTextView f(Context context, AttributeSet attributeSet) {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) w(context, "CheckedTextView", attributeSet, AppCompatCheckedTextView.class);
        return appCompatCheckedTextView != null ? appCompatCheckedTextView : super.f(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatEditText g(Context context, AttributeSet attributeSet) {
        AppCompatEditText appCompatEditText = (AppCompatEditText) w(context, "EditText", attributeSet, AppCompatEditText.class);
        return appCompatEditText != null ? appCompatEditText : super.g(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatImageButton h(Context context, AttributeSet attributeSet) {
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) w(context, "ImageButton", attributeSet, AppCompatImageButton.class);
        return appCompatImageButton != null ? appCompatImageButton : super.h(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatImageView i(Context context, AttributeSet attributeSet) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) w(context, "ImageView", attributeSet, AppCompatImageView.class);
        return appCompatImageView != null ? appCompatImageView : super.i(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatMultiAutoCompleteTextView j(Context context, AttributeSet attributeSet) {
        AppCompatMultiAutoCompleteTextView appCompatMultiAutoCompleteTextView = (AppCompatMultiAutoCompleteTextView) w(context, "MultiAutoCompleteTextView", attributeSet, AppCompatMultiAutoCompleteTextView.class);
        return appCompatMultiAutoCompleteTextView != null ? appCompatMultiAutoCompleteTextView : super.j(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatRadioButton k(Context context, AttributeSet attributeSet) {
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) w(context, "RadioButton", attributeSet, AppCompatRadioButton.class);
        return appCompatRadioButton != null ? appCompatRadioButton : super.k(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatRatingBar l(Context context, AttributeSet attributeSet) {
        AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) w(context, "RatingBar", attributeSet, AppCompatRatingBar.class);
        return appCompatRatingBar != null ? appCompatRatingBar : super.l(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatSeekBar m(Context context, AttributeSet attributeSet) {
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) w(context, "SeekBar", attributeSet, AppCompatSeekBar.class);
        return appCompatSeekBar != null ? appCompatSeekBar : super.m(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatSpinner n(Context context, AttributeSet attributeSet) {
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) w(context, "Spinner", attributeSet, AppCompatSpinner.class);
        return appCompatSpinner != null ? appCompatSpinner : super.n(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatTextView o(Context context, AttributeSet attributeSet) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) w(context, "TextView", attributeSet, AppCompatTextView.class);
        return appCompatTextView != null ? appCompatTextView : super.o(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public AppCompatToggleButton p(Context context, AttributeSet attributeSet) {
        AppCompatToggleButton appCompatToggleButton = (AppCompatToggleButton) w(context, "ToggleButton", attributeSet, AppCompatToggleButton.class);
        return appCompatToggleButton != null ? appCompatToggleButton : super.p(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @Nullable
    @androidx.annotation.Nullable
    public View q(Context context, String str, AttributeSet attributeSet) {
        View w10 = w(context, str, attributeSet, View.class);
        return w10 != null ? w10 : super.q(context, str, attributeSet);
    }
}
