package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

public class n1 {

    /* renamed from: a  reason: collision with root package name */
    private int f9931a;

    /* renamed from: b  reason: collision with root package name */
    private int f9932b;

    public n1(@NonNull ViewGroup viewGroup) {
    }

    public int a() {
        return this.f9931a | this.f9932b;
    }

    public void b(@NonNull View view, @NonNull View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(@NonNull View view, @NonNull View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f9932b = i10;
        } else {
            this.f9931a = i10;
        }
    }

    public void d(@NonNull View view) {
        e(view, 0);
    }

    public void e(@NonNull View view, int i10) {
        if (i10 == 1) {
            this.f9932b = 0;
        } else {
            this.f9931a = 0;
        }
    }
}
