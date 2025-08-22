package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import androidx.emoji2.text.EmojiCompat;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final b f11411a;

    @RequiresApi(19)
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f11412a;

        /* renamed from: b  reason: collision with root package name */
        private final d f11413b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11414c = true;

        a(TextView textView) {
            this.f11412a = textView;
            this.f11413b = new d(textView);
        }

        @NonNull
        private InputFilter[] g(@NonNull InputFilter[] inputFilterArr) {
            for (d dVar : inputFilterArr) {
                if (dVar == this.f11413b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length + 1)];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, r0);
            inputFilterArr2[r0] = this.f11413b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> h(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        @NonNull
        private InputFilter[] i(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> h10 = h(inputFilterArr);
            if (h10.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - h10.size())];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (h10.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        @Nullable
        private TransformationMethod k(@Nullable TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void l() {
            this.f11412a.setFilters(a(this.f11412a.getFilters()));
        }

        @NonNull
        private TransformationMethod m(@Nullable TransformationMethod transformationMethod) {
            return (!(transformationMethod instanceof h) && !(transformationMethod instanceof PasswordTransformationMethod)) ? new h(transformationMethod) : transformationMethod;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return !this.f11414c ? i(inputFilterArr) : g(inputFilterArr);
        }

        public boolean b() {
            return this.f11414c;
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            if (z10) {
                e();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            this.f11414c = z10;
            e();
            l();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f11412a.setTransformationMethod(f(this.f11412a.getTransformationMethod()));
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
            return this.f11414c ? m(transformationMethod) : k(transformationMethod);
        }

        /* access modifiers changed from: package-private */
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public void j(boolean z10) {
            this.f11414c = z10;
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public boolean b() {
            return false;
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
        }

        /* access modifiers changed from: package-private */
        public void e() {
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }

    @RequiresApi(19)
    private static class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final a f11415a;

        c(TextView textView) {
            this.f11415a = new a(textView);
        }

        private boolean g() {
            return !EmojiCompat.n();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return g() ? inputFilterArr : this.f11415a.a(inputFilterArr);
        }

        public boolean b() {
            return this.f11415a.b();
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            if (!g()) {
                this.f11415a.c(z10);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            if (g()) {
                this.f11415a.j(z10);
            } else {
                this.f11415a.d(z10);
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (!g()) {
                this.f11415a.e();
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
            return g() ? transformationMethod : this.f11415a.f(transformationMethod);
        }
    }

    public f(@NonNull TextView textView) {
        this(textView, true);
    }

    public f(@NonNull TextView textView, boolean z10) {
        r.m(textView, "textView cannot be null");
        this.f11411a = !z10 ? new c(textView) : new a(textView);
    }

    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f11411a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f11411a.b();
    }

    public void c(boolean z10) {
        this.f11411a.c(z10);
    }

    public void d(boolean z10) {
        this.f11411a.d(z10);
    }

    public void e() {
        this.f11411a.e();
    }

    @Nullable
    public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
        return this.f11411a.f(transformationMethod);
    }
}
