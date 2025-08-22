package com.tplink.apps.extensions.inputmethod;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.IBinder;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0016\u0010\u0007\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001a\u0014\u0010\t\u001a\u00020\u0003*\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0016\u0010\r\u001a\u00020\u0003*\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u001a \u0010\u0010\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001a \u0010\u0011\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001a\f\u0010\u0012\u001a\u00020\u0003*\u0004\u0018\u00010\u0000\u001a\n\u0010\u0013\u001a\u00020\u0003*\u00020\u0001¨\u0006\u0014"}, d2 = {"Landroid/app/Activity;", "Landroid/widget/EditText;", "editText", "Lkotlin/d1;", "d", "Landroid/view/View;", "currentFocus", "b", "Landroidx/fragment/app/Fragment;", "e", "Landroid/content/Context;", "Landroid/os/IBinder;", "windowToken", "c", "Landroid/app/Dialog;", "dialog", "g", "a", "h", "f", "extensions_release"}, k = 2, mv = {1, 7, 1})
public final class a {

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/extensions/inputmethod/a$a", "Landroid/view/ActionMode$Callback;", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "Lkotlin/d1;", "onDestroyActionMode", "extensions_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.extensions.inputmethod.a$a  reason: collision with other inner class name */
    public static final class C0287a implements ActionMode.Callback {
        C0287a() {
        }

        public boolean onActionItemClicked(@Nullable ActionMode actionMode, @Nullable MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return true;
        }

        public void onDestroyActionMode(@Nullable ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            if (!(menu == null || menu.findItem(16908320) == null)) {
                menu.removeItem(16908320);
            }
            if (!(menu == null || menu.findItem(16908321) == null)) {
                menu.removeItem(16908321);
            }
            if (!(menu == null || menu.findItem(16908323) == null)) {
                menu.removeItem(16908323);
            }
            if (!(menu == null || menu.findItem(16908330) == null)) {
                menu.removeItem(16908330);
            }
            if (menu == null || menu.findItem(16908341) == null) {
                return true;
            }
            menu.removeItem(16908341);
            return true;
        }
    }

    public static final void a(@Nullable Activity activity, @Nullable Dialog dialog, @Nullable View view) {
        if (!(dialog == null || dialog.getWindow() == null)) {
            Window window = dialog.getWindow();
            f0.m(window);
            window.setSoftInputMode(35);
        }
        if (view != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    public static final void b(@Nullable Activity activity, @Nullable View view) {
        if (view != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    public static final void c(@Nullable Context context, @Nullable IBinder iBinder) {
        if (iBinder != null) {
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            f0.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(iBinder, 0);
        }
    }

    public static final void d(@NotNull Activity activity, @NotNull EditText editText) {
        f0.p(activity, "<this>");
        f0.p(editText, "editText");
        b(activity, editText);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r1 = r1.requireActivity();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(@org.jetbrains.annotations.Nullable androidx.fragment.app.Fragment r1, @org.jetbrains.annotations.NotNull android.widget.EditText r2) {
        /*
            java.lang.String r0 = "editText"
            kotlin.jvm.internal.f0.p(r2, r0)
            if (r1 == 0) goto L_0x0014
            androidx.fragment.app.FragmentActivity r1 = r1.requireActivity()
            if (r1 == 0) goto L_0x0014
            java.lang.String r0 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r0)
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            java.lang.String r0 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.f0.n(r1, r0)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            android.os.IBinder r2 = r2.getWindowToken()
            r0 = 0
            r1.hideSoftInputFromWindow(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.inputmethod.a.e(androidx.fragment.app.Fragment, android.widget.EditText):void");
    }

    public static final void f(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        editText.setCustomSelectionActionModeCallback(new C0287a());
    }

    public static final void g(@Nullable Activity activity, @Nullable Dialog dialog, @Nullable View view) {
        if (!(dialog == null || dialog.getWindow() == null)) {
            Window window = dialog.getWindow();
            f0.m(window);
            window.clearFlags(131080);
            Window window2 = dialog.getWindow();
            f0.m(window2);
            window2.setSoftInputMode(37);
        }
        if (view != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 0);
            }
        }
    }

    public static final void h(@Nullable Activity activity) {
        Window window;
        Window window2;
        if (!(activity == null || (window2 = activity.getWindow()) == null)) {
            window2.clearFlags(131080);
        }
        if (!(activity == null || (window = activity.getWindow()) == null)) {
            window.setSoftInputMode(37);
        }
        View view = null;
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            if (activity != null) {
                view = activity.getCurrentFocus();
            }
            inputMethodManager.showSoftInput(view, 0);
        }
    }
}
