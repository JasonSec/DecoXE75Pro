package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.base.lifecycle.e;
import gm.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/core/lifecycle/AppFailMsgDefaultUiTool;", "", "", "content", "actionText", "Lkotlin/Function0;", "Lkotlin/d1;", "onClickCallBack", "c", "Landroid/os/Bundle;", "bundle", "e", "(Landroid/os/Bundle;)V", "tipMsg", "Ljava/lang/Class;", "target", "a", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Class;)Landroid/os/Bundle;", "", "b", "Ljava/lang/String;", "EXTRAS_SNACK_BAR_CONTENT", "EXTRAS_SNACK_BAR_ACTION", "d", "EXTRAS_SNACK_BAR_TARGET", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AppFailMsgDefaultUiTool {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final AppFailMsgDefaultUiTool f60592a = new AppFailMsgDefaultUiTool();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f60593b = "extras_snack_bar_content";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f60594c = "extras_snack_bar_action";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f60595d = "extras_snack_bar_target";

    private AppFailMsgDefaultUiTool() {
    }

    public static /* synthetic */ Bundle b(AppFailMsgDefaultUiTool appFailMsgDefaultUiTool, CharSequence charSequence, CharSequence charSequence2, Class cls, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charSequence2 = null;
        }
        return appFailMsgDefaultUiTool.a(charSequence, charSequence2, cls);
    }

    private final void c(CharSequence charSequence, CharSequence charSequence2, a<d1> aVar) {
        View findViewById;
        Activity p10 = e.p();
        if (p10 != null && (findViewById = p10.findViewById(16908290)) != null) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            View rootView = findViewById.getRootView();
            f0.o(rootView, "view.rootView");
            if (charSequence == null) {
                charSequence = "";
            }
            companion.b(rootView, charSequence, new AppFailMsgDefaultUiTool$showErrorSnackBar$1$1(charSequence2, aVar));
        }
    }

    static /* synthetic */ void d(AppFailMsgDefaultUiTool appFailMsgDefaultUiTool, CharSequence charSequence, CharSequence charSequence2, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charSequence2 = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        appFailMsgDefaultUiTool.c(charSequence, charSequence2, aVar);
    }

    @NotNull
    public final Bundle a(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull Class<?> cls) {
        f0.p(cls, v.a.M);
        Bundle bundle = new Bundle();
        bundle.putString(f60593b, String.valueOf(charSequence));
        bundle.putString(f60594c, String.valueOf(charSequence2));
        bundle.putSerializable(f60595d, cls);
        return bundle;
    }

    public final void e(@NotNull Bundle bundle) {
        f0.p(bundle, "bundle");
        String string = bundle.getString(f60593b);
        String string2 = bundle.getString(f60594c);
        Serializable serializable = bundle.getSerializable(f60595d);
        f0.n(serializable, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) serializable;
        Activity p10 = e.p();
        if (p10 != null) {
            Intent intent = new Intent(p10, cls);
            String name = p10.getClass().getName();
            ComponentName component = intent.getComponent();
            if (!f0.g(name, component != null ? component.getClassName() : null)) {
                f60592a.c(string, string2, new AppFailMsgDefaultUiTool$showErrorSnackBarGoToActivity$1$1(intent, bundle, p10));
            }
        }
    }
}
