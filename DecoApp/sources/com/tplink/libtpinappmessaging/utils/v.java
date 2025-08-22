package com.tplink.libtpinappmessaging.utils;

import android.webkit.WebSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Landroid/webkit/WebSettings;", "Lkotlin/d1;", "a", "libtpinappmessaging_release"}, k = 2, mv = {1, 6, 0})
public final class v {
    public static final void a(@NotNull WebSettings webSettings) {
        f0.p(webSettings, "<this>");
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        webSettings.setSavePassword(false);
    }
}
