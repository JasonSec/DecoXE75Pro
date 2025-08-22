package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10125a = "PopupWindowCompatApi21";

    /* renamed from: b  reason: collision with root package name */
    private static Method f10126b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f10127c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f10128d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f10129e;

    /* renamed from: f  reason: collision with root package name */
    private static Field f10130f;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f10131g;

    @RequiresApi(19)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
            popupWindow.showAsDropDown(view, i10, i11, i12);
        }
    }

    @RequiresApi(23)
    static class b {
        private b() {
        }

        @DoNotInline
        static boolean a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        @DoNotInline
        static int b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        @DoNotInline
        static void c(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }

        @DoNotInline
        static void d(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }
    }

    private q() {
    }

    public static boolean a(@NonNull PopupWindow popupWindow) {
        return b.a(popupWindow);
    }

    public static int b(@NonNull PopupWindow popupWindow) {
        return b.b(popupWindow);
    }

    public static void c(@NonNull PopupWindow popupWindow, boolean z10) {
        b.c(popupWindow, z10);
    }

    public static void d(@NonNull PopupWindow popupWindow, int i10) {
        b.d(popupWindow, i10);
    }

    public static void e(@NonNull PopupWindow popupWindow, @NonNull View view, int i10, int i11, int i12) {
        a.a(popupWindow, view, i10, i11, i12);
    }
}
