package com.tplink.tpm5.component.core.lifecycle;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.libtpnetwork.resource.lifecycle.GlobalMsgLooper;
import com.tplink.libtpnetwork.resource.lifecycle.a;
import com.tplink.libtpnetwork.resource.lifecycle.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\u000f\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/core/lifecycle/c;", "Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "", "tipMsg", "actionText", "Ljava/lang/Class;", "target", "Landroid/os/Bundle;", "b", "Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "msg", "Lkotlin/d1;", "a", "", "Ljava/lang/String;", "MSG_KEY", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class c implements b.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f60602a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f60603b = "AppFailMsgDefaultStrike";

    static {
        c cVar = new c();
        f60602a = cVar;
        GlobalMsgLooper.f56976a.i(f60603b, cVar);
    }

    private c() {
    }

    public static /* synthetic */ Bundle c(c cVar, CharSequence charSequence, CharSequence charSequence2, Class cls, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charSequence2 = null;
        }
        return cVar.b(charSequence, charSequence2, cls);
    }

    public void a(@Nullable a aVar) {
        if (aVar != null) {
            AppFailMsgDefaultUiTool.f60592a.e(aVar.e());
        }
    }

    @NotNull
    public final Bundle b(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull Class<?> cls) {
        f0.p(cls, v.a.M);
        Bundle a10 = AppFailMsgDefaultUiTool.f60592a.a(charSequence, charSequence2, cls);
        a10.putString(com.tplink.libtpnetwork.resource.lifecycle.c.f56988a, f60603b);
        return a10;
    }
}
