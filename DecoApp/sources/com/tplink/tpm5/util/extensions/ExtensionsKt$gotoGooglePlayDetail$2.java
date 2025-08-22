package com.tplink.tpm5.util.extensions;

import com.tplink.design.toast.TPToast;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/design/toast/TPToast$a;", "Lkotlin/d1;", "a", "(Lcom/tplink/design/toast/TPToast$a;)V"}, k = 3, mv = {1, 7, 1})
final class ExtensionsKt$gotoGooglePlayDetail$2 extends Lambda implements l<TPToast.a, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final ExtensionsKt$gotoGooglePlayDetail$2 f79442a = new ExtensionsKt$gotoGooglePlayDetail$2();

    ExtensionsKt$gotoGooglePlayDetail$2() {
        super(1);
    }

    public final void a(@NotNull TPToast.a aVar) {
        f0.p(aVar, "$this$showFailed");
        aVar.o(Integer.valueOf(R.string.open_google_play_failed_tip));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TPToast.a) obj);
        return d1.f92397a;
    }
}
