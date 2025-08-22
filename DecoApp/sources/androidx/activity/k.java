package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.CallSuper;
import androidx.annotation.StyleRes;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c1;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0007\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0003\u0010&\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0015J\b\u0010\u000b\u001a\u00020\u0004H\u0015J\b\u0010\f\u001a\u00020\u0004H\u0015J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\u0004H\u0017J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001a\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\r8\u0002X\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00188BX\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006)"}, d2 = {"Landroidx/activity/k;", "Landroid/app/Dialog;", "Landroidx/lifecycle/x;", "Landroidx/activity/q;", "Lkotlin/d1;", "e", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "onStop", "Landroidx/activity/OnBackPressedDispatcher;", "P", "onBackPressed", "", "layoutResID", "setContentView", "Landroid/view/View;", "view", "Landroid/view/ViewGroup$LayoutParams;", "params", "addContentView", "Landroidx/lifecycle/z;", "a", "Landroidx/lifecycle/z;", "_lifecycleRegistry", "b", "Landroidx/activity/OnBackPressedDispatcher;", "getOnBackPressedDispatcher$annotations", "()V", "onBackPressedDispatcher", "c", "()Landroidx/lifecycle/z;", "lifecycleRegistry", "Landroid/content/Context;", "context", "themeResId", "<init>", "(Landroid/content/Context;I)V", "activity_release"}, k = 1, mv = {1, 7, 1})
public class k extends Dialog implements x, q {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private z f107a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final OnBackPressedDispatcher f108b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@NotNull Context context) {
        this(context, 0, 2, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@NotNull Context context, @StyleRes int i10) {
        super(context, i10);
        f0.p(context, "context");
        this.f108b = new OnBackPressedDispatcher(new j(this));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Context context, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? 0 : i10);
    }

    private final z c() {
        z zVar = this.f107a;
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this);
        this.f107a = zVar2;
        return zVar2;
    }

    private static /* synthetic */ void d() {
    }

    private final void e() {
        Window window = getWindow();
        f0.m(window);
        c1.b(window.getDecorView(), this);
        Window window2 = getWindow();
        f0.m(window2);
        View decorView = window2.getDecorView();
        f0.o(decorView, "window!!.decorView");
        ViewTreeOnBackPressedDispatcherOwner.b(decorView, this);
    }

    /* access modifiers changed from: private */
    public static final void f(k kVar) {
        f0.p(kVar, "this$0");
        super.onBackPressed();
    }

    @NotNull
    public final OnBackPressedDispatcher P() {
        return this.f108b;
    }

    public void addContentView(@NotNull View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        f0.p(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @NotNull
    public final Lifecycle getLifecycle() {
        return c();
    }

    @CallSuper
    public void onBackPressed() {
        this.f108b.g();
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            this.f108b.h(getOnBackInvokedDispatcher());
        }
        c().j(Lifecycle.Event.ON_CREATE);
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onStart() {
        super.onStart();
        c().j(Lifecycle.Event.ON_RESUME);
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onStop() {
        c().j(Lifecycle.Event.ON_DESTROY);
        this.f107a = null;
        super.onStop();
    }

    public void setContentView(int i10) {
        e();
        super.setContentView(i10);
    }

    public void setContentView(@NotNull View view) {
        f0.p(view, "view");
        e();
        super.setContentView(view);
    }

    public void setContentView(@NotNull View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        f0.p(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
