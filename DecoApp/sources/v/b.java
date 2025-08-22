package v;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface b extends MenuItem {

    /* renamed from: g  reason: collision with root package name */
    public static final int f16450g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f16451h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f16452i = 2;

    /* renamed from: j  reason: collision with root package name */
    public static final int f16453j = 4;

    /* renamed from: k  reason: collision with root package name */
    public static final int f16454k = 8;

    @Nullable
    androidx.core.view.b a();

    boolean b();

    @NonNull
    b c(@Nullable androidx.core.view.b bVar);

    boolean collapseActionView();

    boolean d();

    boolean expandActionView();

    @Nullable
    View getActionView();

    int getAlphabeticModifiers();

    @Nullable
    CharSequence getContentDescription();

    @Nullable
    ColorStateList getIconTintList();

    @Nullable
    PorterDuff.Mode getIconTintMode();

    int getNumericModifiers();

    @Nullable
    CharSequence getTooltipText();

    boolean isActionViewExpanded();

    @NonNull
    MenuItem setActionView(int i10);

    @NonNull
    MenuItem setActionView(@Nullable View view);

    @NonNull
    MenuItem setAlphabeticShortcut(char c10, int i10);

    @NonNull
    b setContentDescription(@Nullable CharSequence charSequence);

    @NonNull
    MenuItem setIconTintList(@Nullable ColorStateList colorStateList);

    @NonNull
    MenuItem setIconTintMode(@Nullable PorterDuff.Mode mode);

    @NonNull
    MenuItem setNumericShortcut(char c10, int i10);

    @NonNull
    MenuItem setShortcut(char c10, char c11, int i10, int i11);

    void setShowAsAction(int i10);

    @NonNull
    MenuItem setShowAsActionFlags(int i10);

    @NonNull
    b setTooltipText(@Nullable CharSequence charSequence);
}
