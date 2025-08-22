package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class d implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f11405a;

    /* renamed from: b  reason: collision with root package name */
    private EmojiCompat.e f11406b;

    @RequiresApi(19)
    private static class a extends EmojiCompat.e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<TextView> f11407a;

        /* renamed from: b  reason: collision with root package name */
        private final Reference<d> f11408b;

        a(TextView textView, d dVar) {
            this.f11407a = new WeakReference(textView);
            this.f11408b = new WeakReference(dVar);
        }

        private boolean c(@Nullable TextView textView, @Nullable InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        public void b() {
            CharSequence text;
            CharSequence u10;
            super.b();
            TextView textView = this.f11407a.get();
            if (c(textView, this.f11408b.get()) && textView.isAttachedToWindow() && (text = textView.getText()) != (u10 = EmojiCompat.b().u(text))) {
                int selectionStart = Selection.getSelectionStart(u10);
                int selectionEnd = Selection.getSelectionEnd(u10);
                textView.setText(u10);
                if (u10 instanceof Spannable) {
                    d.b((Spannable) u10, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(@NonNull TextView textView) {
        this.f11405a = textView;
    }

    private EmojiCompat.e a() {
        if (this.f11406b == null) {
            this.f11406b = new a(this.f11405a, this);
        }
        return this.f11406b;
    }

    static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f11405a.isInEditMode()) {
            return charSequence;
        }
        int f10 = EmojiCompat.b().f();
        if (f10 != 0) {
            boolean z10 = true;
            if (f10 == 1) {
                if (i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f11405a.getText()) {
                    z10 = false;
                }
                if (!z10 || charSequence == null) {
                    return charSequence;
                }
                if (!(i10 == 0 && i11 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return EmojiCompat.b().v(charSequence, 0, charSequence.length());
            } else if (f10 != 3) {
                return charSequence;
            }
        }
        EmojiCompat.b().y(a());
        return charSequence;
    }
}
