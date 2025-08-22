package nk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import kotlin.d1;

public class b {
    public static void A(Activity activity, Dialog dialog, View view) {
        InputMethodManager inputMethodManager;
        if (!(dialog == null || dialog.getWindow() == null)) {
            dialog.getWindow().clearFlags(131080);
            dialog.getWindow().setSoftInputMode(37);
        }
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && view != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    public static void B(Dialog dialog, String str, int i10) {
        if (dialog != null && dialog.getWindow() != null) {
            TPSnackBar.a aVar = new TPSnackBar.a(dialog.getWindow().getDecorView(), str);
            aVar.U(true);
            aVar.L(true);
            aVar.V(i10);
            aVar.a().q();
        }
    }

    public static void C(Activity activity) {
        InputMethodManager inputMethodManager;
        if (!(activity == null || activity.getWindow() == null)) {
            activity.getWindow().clearFlags(131080);
            activity.getWindow().setSoftInputMode(37);
        }
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.showSoftInput(activity.getCurrentFocus(), 0);
        }
    }

    public static void D(CharSequence charSequence, View view) {
        TPSnackBar.p(view, charSequence, new a());
    }

    public static int b(@NonNull Activity activity, int i10) {
        return c(activity.getTheme(), i10);
    }

    public static int c(@NonNull Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static int d(@NonNull Fragment fragment, int i10) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return b(fragment.getActivity(), i10);
    }

    public static int e(Activity activity) {
        return b(activity, R.attr.colorError);
    }

    public static int f(@NonNull Context context) {
        return c(context.getTheme(), R.attr.colorError);
    }

    public static int g(Fragment fragment) {
        return d(fragment, R.attr.colorError);
    }

    public static int h(Activity activity) {
        return b(activity, R.attr.colorPrimary);
    }

    public static int i(@NonNull Context context) {
        return c(context.getTheme(), R.attr.colorPrimary);
    }

    public static int j(Fragment fragment) {
        return d(fragment, R.attr.colorPrimary);
    }

    public static int k(Activity activity) {
        return b(activity, R.attr.colorPrimaryVariant);
    }

    public static int l(@NonNull Context context) {
        return c(context.getTheme(), R.attr.colorPrimaryVariant);
    }

    public static int m(Fragment fragment) {
        return d(fragment, R.attr.colorPrimaryVariant);
    }

    public static int n(@NonNull Context context) {
        return c(context.getTheme(), R.attr.colorOnSuccessContainer);
    }

    public static int o(@NonNull Context context) {
        return c(context.getTheme(), R.attr.colorSurface);
    }

    public static int p(@NonNull Context context) {
        return c(context.getTheme(), 16842806);
    }

    public static int q(@NonNull Context context) {
        return c(context.getTheme(), 16842808);
    }

    public static int r(Activity activity) {
        return b(activity, 16842907);
    }

    public static int s(@NonNull Context context) {
        return c(context.getTheme(), 16842907);
    }

    public static int t(Fragment fragment) {
        return d(fragment, 16842907);
    }

    public static int u(Activity activity) {
        return b(activity, R.attr.textColorLinkVariant);
    }

    public static int v(@NonNull Context context) {
        return c(context.getTheme(), R.attr.textColorLinkVariant);
    }

    public static int w(Fragment fragment) {
        return d(fragment, R.attr.textColorLinkVariant);
    }

    public static void x(Activity activity, Dialog dialog, View view) {
        InputMethodManager inputMethodManager;
        if (!(dialog == null || dialog.getWindow() == null)) {
            dialog.getWindow().setSoftInputMode(35);
        }
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void y(Activity activity, View view) {
        InputMethodManager inputMethodManager;
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 z(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return d1.f92397a;
    }
}
