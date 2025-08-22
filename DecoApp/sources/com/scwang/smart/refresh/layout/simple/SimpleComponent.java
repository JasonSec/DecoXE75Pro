package com.scwang.smart.refresh.layout.simple;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.b;
import z3.a;
import z3.c;
import z3.d;
import z3.e;
import z3.f;

public abstract class SimpleComponent extends RelativeLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    protected View f28038a;

    /* renamed from: b  reason: collision with root package name */
    protected b f28039b;

    /* renamed from: c  reason: collision with root package name */
    protected a f28040c;

    protected SimpleComponent(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    protected SimpleComponent(@NonNull View view) {
        this(view, view instanceof a ? (a) view : null);
    }

    protected SimpleComponent(@NonNull View view, @Nullable a aVar) {
        super(view.getContext(), (AttributeSet) null, 0);
        this.f28038a = view;
        this.f28040c = aVar;
        if (!(this instanceof c) || !(aVar instanceof d) || aVar.getSpinnerStyle() != b.f28033h) {
            if (this instanceof d) {
                a aVar2 = this.f28040c;
                if (!(aVar2 instanceof c) || aVar2.getSpinnerStyle() != b.f28033h) {
                    return;
                }
            } else {
                return;
            }
        }
        aVar.getView().setScaleY(-1.0f);
    }

    @SuppressLint({"RestrictedApi"})
    public boolean a(boolean z10) {
        a aVar = this.f28040c;
        return (aVar instanceof c) && ((c) aVar).a(z10);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof a) {
            return getView() == ((a) obj).getView();
        }
        return false;
    }

    public void f(@NonNull f fVar, int i10, int i11) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            aVar.f(fVar, i10, i11);
        }
    }

    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            if ((this instanceof c) && (aVar instanceof d)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof d) && (aVar instanceof c)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            a aVar2 = this.f28040c;
            if (aVar2 != null) {
                aVar2.g(fVar, refreshState, refreshState2);
            }
        }
    }

    @NonNull
    public b getSpinnerStyle() {
        int i10;
        b bVar = this.f28039b;
        if (bVar != null) {
            return bVar;
        }
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            return aVar.getSpinnerStyle();
        }
        View view = this.f28038a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.m) {
                b bVar2 = ((SmartRefreshLayout.m) layoutParams).f28011b;
                this.f28039b = bVar2;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i10 = layoutParams.height) == 0 || i10 == -1)) {
                for (b bVar3 : b.f28034i) {
                    if (bVar3.f28037c) {
                        this.f28039b = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        b bVar4 = b.f28029d;
        this.f28039b = bVar4;
        return bVar4;
    }

    @NonNull
    public View getView() {
        View view = this.f28038a;
        return view == null ? this : view;
    }

    public void h(@NonNull f fVar, int i10, int i11) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            aVar.h(fVar, i10, i11);
        }
    }

    public void l(float f10, int i10, int i11) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            aVar.l(f10, i10, i11);
        }
    }

    public boolean n() {
        a aVar = this.f28040c;
        return (aVar == null || aVar == this || !aVar.n()) ? false : true;
    }

    public void o(@NonNull e eVar, int i10, int i11) {
        a aVar = this.f28040c;
        if (aVar == null || aVar == this) {
            View view = this.f28038a;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof SmartRefreshLayout.m) {
                    eVar.e(this, ((SmartRefreshLayout.m) layoutParams).f28010a);
                    return;
                }
                return;
            }
            return;
        }
        aVar.o(eVar, i10, i11);
    }

    public int p(@NonNull f fVar, boolean z10) {
        a aVar = this.f28040c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.p(fVar, z10);
    }

    public void q(boolean z10, float f10, int i10, int i11, int i12) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            aVar.q(z10, f10, i10, i11, i12);
        }
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        a aVar = this.f28040c;
        if (aVar != null && aVar != this) {
            aVar.setPrimaryColors(iArr);
        }
    }
}
