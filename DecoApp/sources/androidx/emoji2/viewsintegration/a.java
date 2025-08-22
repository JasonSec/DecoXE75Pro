package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f11395a;

    /* renamed from: b  reason: collision with root package name */
    private int f11396b;

    /* renamed from: c  reason: collision with root package name */
    private int f11397c;

    @RequiresApi(19)
    /* renamed from: androidx.emoji2.viewsintegration.a$a  reason: collision with other inner class name */
    private static class C0099a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f11398a;

        /* renamed from: b  reason: collision with root package name */
        private final g f11399b;

        C0099a(@NonNull EditText editText, boolean z10) {
            this.f11398a = editText;
            g gVar = new g(editText, z10);
            this.f11399b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(b.getInstance());
        }

        /* access modifiers changed from: package-private */
        public KeyListener a(@Nullable KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f11399b.d();
        }

        /* access modifiers changed from: package-private */
        public InputConnection c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f11398a, inputConnection, editorInfo);
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            this.f11399b.f(i10);
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
            this.f11399b.g(z10);
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
            this.f11399b.h(i10);
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public KeyListener a(@Nullable KeyListener keyListener) {
            return keyListener;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public InputConnection c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            return inputConnection;
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
        }
    }

    public a(@NonNull EditText editText) {
        this(editText, true);
    }

    public a(@NonNull EditText editText, boolean z10) {
        this.f11396b = Integer.MAX_VALUE;
        this.f11397c = 0;
        r.m(editText, "editText cannot be null");
        this.f11395a = new C0099a(editText, z10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int a() {
        return this.f11397c;
    }

    @Nullable
    public KeyListener b(@Nullable KeyListener keyListener) {
        return this.f11395a.a(keyListener);
    }

    public int c() {
        return this.f11396b;
    }

    public boolean d() {
        return this.f11395a.b();
    }

    @Nullable
    public InputConnection e(@Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f11395a.c(inputConnection, editorInfo);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void f(int i10) {
        this.f11397c = i10;
        this.f11395a.d(i10);
    }

    public void g(boolean z10) {
        this.f11395a.e(z10);
    }

    public void h(@IntRange(from = 0) int i10) {
        r.j(i10, "maxEmojiCount should be greater than 0");
        this.f11396b = i10;
        this.f11395a.f(i10);
    }
}
