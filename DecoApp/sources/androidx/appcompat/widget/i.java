package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.emoji2.viewsintegration.f;
import d.a;

class i {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1489a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f f1490b;

    i(@NonNull TextView textView) {
        this.f1489a = textView;
        this.f1490b = new f(textView, false);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f1490b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1490b.b();
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void c(@Nullable AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f1489a.getContext().obtainStyledAttributes(attributeSet, a.m.AppCompatTextView, i10, 0);
        try {
            int i11 = a.m.AppCompatTextView_emojiCompatEnabled;
            boolean z10 = true;
            if (obtainStyledAttributes.hasValue(i11)) {
                z10 = obtainStyledAttributes.getBoolean(i11, true);
            }
            obtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(boolean z10) {
        this.f1490b.c(z10);
    }

    /* access modifiers changed from: package-private */
    public void e(boolean z10) {
        this.f1490b.d(z10);
    }

    @Nullable
    public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
        return this.f1490b.f(transformationMethod);
    }
}
