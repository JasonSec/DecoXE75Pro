package com.lzf.easyfloat.widget.activityfloat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u0012"}, d2 = {"Lcom/lzf/easyfloat/widget/activityfloat/FloatingView;", "Lcom/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView;", "Lx3/a;", "config", "Lkotlin/d1;", "setFloatConfig", "", "getLayoutId", "()Ljava/lang/Integer;", "Landroid/view/View;", "view", "k", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class FloatingView extends AbstractDragFloatingView {

    /* renamed from: q  reason: collision with root package name */
    private HashMap f27708q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        f0.q(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FloatingView(Context context, AttributeSet attributeSet, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    public void a() {
        HashMap hashMap = this.f27708q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View b(int i10) {
        if (this.f27708q == null) {
            this.f27708q = new HashMap();
        }
        View view = (View) this.f27708q.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        this.f27708q.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    @Nullable
    public Integer getLayoutId() {
        return getConfig().N();
    }

    public void k(@NotNull View view) {
        f0.q(view, "view");
    }

    public final void setFloatConfig(@NotNull a aVar) {
        f0.q(aVar, "config");
        setConfig(aVar);
        Context context = getContext();
        f0.h(context, "context");
        j(context);
        requestLayout();
    }
}
