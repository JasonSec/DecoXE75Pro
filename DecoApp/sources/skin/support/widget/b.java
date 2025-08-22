package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.widget.c;
import d.a;
import skin.support.content.res.e;
import skin.support.content.res.k;
import yp.b;

public class b extends d {
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final CheckedTextView f104325c;

    /* renamed from: d  reason: collision with root package name */
    private int f104326d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f104327e = 0;

    public b(@NonNull CheckedTextView checkedTextView) {
        this.f104325c = checkedTextView;
    }

    private void c() {
        int b10 = d.b(this.f104326d);
        this.f104326d = b10;
        if (b10 != 0) {
            CheckedTextView checkedTextView = this.f104325c;
            checkedTextView.setCheckMarkDrawable(k.a(checkedTextView.getContext(), this.f104326d));
            d();
        }
    }

    public void a() {
        c();
        d();
    }

    public void d() {
        int b10 = d.b(this.f104327e);
        this.f104327e = b10;
        if (b10 != 0) {
            CheckedTextView checkedTextView = this.f104325c;
            c.d(checkedTextView, e.f(checkedTextView.getContext(), this.f104327e));
        }
    }

    /* JADX INFO: finally extract failed */
    public void e(@Nullable AttributeSet attributeSet, int i10) {
        boolean z10;
        Context context = this.f104325c.getContext();
        int[] iArr = b.n.CheckedTextView;
        m E = m.E(context, attributeSet, iArr, i10, 0);
        CheckedTextView checkedTextView = this.f104325c;
        ViewCompat.z1(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, E.z(), i10, 0);
        try {
            int i11 = a.m.CheckedTextView_checkMarkCompat;
            if (E.A(i11)) {
                this.f104326d = E.s(i11, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                int i12 = b.n.CheckedTextView_android_checkMark;
                if (E.A(i12)) {
                    this.f104326d = E.s(i12, 0);
                }
            }
            int i13 = a.m.CheckedTextView_checkMarkTint;
            if (E.A(i13)) {
                this.f104327e = E.s(i13, 0);
            }
            E.G();
            a();
        } catch (Throwable th2) {
            E.G();
            throw th2;
        }
    }

    public void f(@DrawableRes int i10) {
        this.f104326d = i10;
        c();
    }
}
