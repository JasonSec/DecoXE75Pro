package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f11416a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f11417b;

    /* renamed from: c  reason: collision with root package name */
    private EmojiCompat.e f11418c;

    /* renamed from: d  reason: collision with root package name */
    private int f11419d = Integer.MAX_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f11420e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11421f;

    @RequiresApi(19)
    private static class a extends EmojiCompat.e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f11422a;

        a(EditText editText) {
            this.f11422a = new WeakReference(editText);
        }

        public void b() {
            super.b();
            g.e(this.f11422a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f11416a = editText;
        this.f11417b = z10;
        this.f11421f = true;
    }

    private EmojiCompat.e b() {
        if (this.f11418c == null) {
            this.f11418c = new a(this.f11416a);
        }
        return this.f11418c;
    }

    static void e(@Nullable EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.b().u(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean i() {
        return !this.f11421f || (!this.f11417b && !EmojiCompat.n());
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f11420e;
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f11419d;
    }

    public boolean d() {
        return this.f11421f;
    }

    /* access modifiers changed from: package-private */
    public void f(int i10) {
        this.f11420e = i10;
    }

    public void g(boolean z10) {
        if (this.f11421f != z10) {
            if (this.f11418c != null) {
                EmojiCompat.b().C(this.f11418c);
            }
            this.f11421f = z10;
            if (z10) {
                e(this.f11416a, EmojiCompat.b().f());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h(int i10) {
        this.f11419d = i10;
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (!this.f11416a.isInEditMode() && !i() && i11 <= i12 && (charSequence instanceof Spannable)) {
            int f10 = EmojiCompat.b().f();
            if (f10 != 0) {
                if (f10 == 1) {
                    EmojiCompat.b().x((Spannable) charSequence, i10, i10 + i12, this.f11419d, this.f11420e);
                    return;
                } else if (f10 != 3) {
                    return;
                }
            }
            EmojiCompat.b().y(b());
        }
    }
}
