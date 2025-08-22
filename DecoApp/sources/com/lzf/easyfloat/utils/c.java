package com.lzf.easyfloat.utils;

import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.lzf.easyfloat.widget.appfloat.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/lzf/easyfloat/utils/c;", "", "Landroid/widget/EditText;", "editText", "", "tag", "Lkotlin/d1;", "e", "b", "(Ljava/lang/String;)Lkotlin/d1;", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f27679a = new c();

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f27680a;

        a(EditText editText) {
            this.f27680a = editText;
        }

        public final void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f27680a.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f27680a, 0);
            }
        }
    }

    private c() {
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 a() {
        return c((String) null, 1, (Object) null);
    }

    @JvmStatic
    @Nullable
    @JvmOverloads
    public static final d1 b(@Nullable String str) {
        com.lzf.easyfloat.widget.appfloat.a e10 = b.f27733c.e(str);
        if (e10 == null) {
            return null;
        }
        e10.n().flags = 40;
        e10.o().updateViewLayout(e10.m(), e10.n());
        return d1.f92397a;
    }

    public static /* synthetic */ d1 c(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return b(str);
    }

    @JvmStatic
    @JvmOverloads
    public static final void d(@NotNull EditText editText) {
        f(editText, (String) null, 2, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(@NotNull EditText editText, @Nullable String str) {
        f0.q(editText, "editText");
        com.lzf.easyfloat.widget.appfloat.a e10 = b.f27733c.e(str);
        if (e10 != null) {
            e10.n().flags = 32;
            e10.o().updateViewLayout(e10.m(), e10.n());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new a(editText), 100);
    }

    public static /* synthetic */ void f(EditText editText, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        e(editText, str);
    }
}
