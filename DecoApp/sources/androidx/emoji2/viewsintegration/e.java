package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class e implements KeyListener {

    /* renamed from: a  reason: collision with root package name */
    private final KeyListener f11409a;

    /* renamed from: b  reason: collision with root package name */
    private final a f11410b;

    public static class a {
        public boolean a(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
            return EmojiCompat.h(editable, i10, keyEvent);
        }
    }

    e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    e(KeyListener keyListener, a aVar) {
        this.f11409a = keyListener;
        this.f11410b = aVar;
    }

    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f11409a.clearMetaKeyState(view, editable, i10);
    }

    public int getInputType() {
        return this.f11409a.getInputType();
    }

    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f11410b.a(editable, i10, keyEvent) || this.f11409a.onKeyDown(view, editable, i10, keyEvent);
    }

    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f11409a.onKeyOther(view, editable, keyEvent);
    }

    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f11409a.onKeyUp(view, editable, i10, keyEvent);
    }
}
