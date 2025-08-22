package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.widget.q;
import d.a;

class AppCompatPopupWindow extends PopupWindow {

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f1059b = false;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1060a;

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet, i10, 0);
    }

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        e1 G = e1.G(context, attributeSet, a.m.PopupWindow, i10, i11);
        int i12 = a.m.PopupWindow_overlapAnchor;
        if (G.C(i12)) {
            b(G.a(i12, false));
        }
        setBackgroundDrawable(G.h(a.m.PopupWindow_android_popupBackground));
        G.I();
    }

    private void b(boolean z10) {
        if (f1059b) {
            this.f1060a = z10;
        } else {
            q.c(this, z10);
        }
    }

    public void showAsDropDown(View view, int i10, int i11) {
        if (f1059b && this.f1060a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1059b && this.f1060a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }

    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1059b && this.f1060a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }
}
