package com.lzf.easyfloat.widget.appfloat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.interfaces.f;
import com.lzf.easyfloat.utils.c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B-\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010(\u001a\u00020%\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010-\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0014J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J\u0012\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u00060"}, d2 = {"Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout;", "Landroid/widget/FrameLayout;", "", "changed", "", "left", "top", "right", "bottom", "Lkotlin/d1;", "onLayout", "Landroid/view/MotionEvent;", "event", "onInterceptTouchEvent", "onTouchEvent", "Landroid/view/KeyEvent;", "dispatchKeyEventPreIme", "onDetachedFromWindow", "Lcom/lzf/easyfloat/interfaces/f;", "a", "Lcom/lzf/easyfloat/interfaces/f;", "getTouchListener", "()Lcom/lzf/easyfloat/interfaces/f;", "setTouchListener", "(Lcom/lzf/easyfloat/interfaces/f;)V", "touchListener", "Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;", "b", "Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;", "getLayoutListener", "()Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;", "setLayoutListener", "(Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;)V", "layoutListener", "c", "Z", "isCreated", "Lx3/a;", "d", "Lx3/a;", "config", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Lx3/a;Landroid/util/AttributeSet;I)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"ViewConstructor"})
public final class ParentFrameLayout extends FrameLayout {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private f f27714a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f27715b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f27716c;

    /* renamed from: d  reason: collision with root package name */
    private final x3.a f27717d;

    /* renamed from: e  reason: collision with root package name */
    private HashMap f27718e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;", "", "Lkotlin/d1;", "a", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public interface a {
        void a();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParentFrameLayout(@NotNull Context context, @NotNull x3.a aVar, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.q(context, "context");
        f0.q(aVar, "config");
        this.f27717d = aVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ParentFrameLayout(Context context, x3.a aVar, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, aVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    public void a() {
        HashMap hashMap = this.f27718e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View b(int i10) {
        if (this.f27718e == null) {
            this.f27718e = new HashMap();
        }
        View view = (View) this.f27718e.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        this.f27718e.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    public boolean dispatchKeyEventPreIme(@Nullable KeyEvent keyEvent) {
        if (this.f27717d.K() && keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            c.b(b.f27733c.g(this.f27717d.I()));
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Nullable
    public final a getLayoutListener() {
        return this.f27715b;
    }

    @Nullable
    public final f getTouchListener() {
        return this.f27714a;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        a.C0280a a10;
        gm.a<d1> f10;
        super.onDetachedFromWindow();
        e B = this.f27717d.B();
        if (B != null) {
            B.dismiss();
        }
        com.lzf.easyfloat.interfaces.a H = this.f27717d.H();
        if (H != null && (a10 = H.a()) != null && (f10 = a10.f()) != null) {
            d1 invoke = f10.invoke();
        }
    }

    public boolean onInterceptTouchEvent(@Nullable MotionEvent motionEvent) {
        f fVar;
        if (!(motionEvent == null || (fVar = this.f27714a) == null)) {
            fVar.a(motionEvent);
        }
        return this.f27717d.W() || super.onInterceptTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f27716c) {
            this.f27716c = true;
            a aVar = this.f27715b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        f fVar;
        if (!(motionEvent == null || (fVar = this.f27714a) == null)) {
            fVar.a(motionEvent);
        }
        return this.f27717d.W() || super.onTouchEvent(motionEvent);
    }

    public final void setLayoutListener(@Nullable a aVar) {
        this.f27715b = aVar;
    }

    public final void setTouchListener(@Nullable f fVar) {
        this.f27714a = fVar;
    }
}
