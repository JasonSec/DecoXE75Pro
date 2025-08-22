package com.lzf.easyfloat.utils;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import w3.c;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/lzf/easyfloat/utils/e;", "", "msg", "Lkotlin/d1;", "e", "g", "a", "i", "c", "", "tag", "f", "h", "b", "j", "d", "Ljava/lang/String;", "", "Z", "logEnable", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static String f27684a = "EasyFloat--->";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f27685b = c.f35179d.P();

    /* renamed from: c  reason: collision with root package name */
    public static final e f27686c = new e();

    private e() {
    }

    public final void a(@NotNull Object obj) {
        f0.q(obj, NotificationCompat.f8188s0);
        b(f27684a, obj.toString());
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        f0.q(str, "tag");
        f0.q(str2, NotificationCompat.f8188s0);
        if (f27685b) {
            Log.d(str, str2);
        }
    }

    public final void c(@NotNull Object obj) {
        f0.q(obj, NotificationCompat.f8188s0);
        d(f27684a, obj.toString());
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        f0.q(str, "tag");
        f0.q(str2, NotificationCompat.f8188s0);
        if (f27685b) {
            Log.e(str, str2);
        }
    }

    public final void e(@NotNull Object obj) {
        f0.q(obj, NotificationCompat.f8188s0);
        f(f27684a, obj.toString());
    }

    public final void f(@NotNull String str, @NotNull String str2) {
        f0.q(str, "tag");
        f0.q(str2, NotificationCompat.f8188s0);
        if (f27685b) {
            Log.i(str, str2);
        }
    }

    public final void g(@NotNull Object obj) {
        f0.q(obj, NotificationCompat.f8188s0);
        h(f27684a, obj.toString());
    }

    public final void h(@NotNull String str, @NotNull String str2) {
        f0.q(str, "tag");
        f0.q(str2, NotificationCompat.f8188s0);
        if (f27685b) {
            Log.v(str, str2);
        }
    }

    public final void i(@NotNull Object obj) {
        f0.q(obj, NotificationCompat.f8188s0);
        j(f27684a, obj.toString());
    }

    public final void j(@NotNull String str, @NotNull String str2) {
        f0.q(str, "tag");
        f0.q(str2, NotificationCompat.f8188s0);
        if (f27685b) {
            Log.w(str, str2);
        }
    }
}
