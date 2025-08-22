package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.view.d;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.h;
import e.a;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f19438a = true;

    private g() {
    }

    public static Drawable a(Context context, @DrawableRes int i10, @Nullable Resources.Theme theme) {
        return c(context, context, i10, theme);
    }

    public static Drawable b(Context context, Context context2, @DrawableRes int i10) {
        return c(context, context2, i10, (Resources.Theme) null);
    }

    private static Drawable c(Context context, Context context2, @DrawableRes int i10, @Nullable Resources.Theme theme) {
        try {
            if (f19438a) {
                return e(context2, i10, theme);
            }
        } catch (NoClassDefFoundError unused) {
            f19438a = false;
        } catch (IllegalStateException e10) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.getDrawable(context2, i10);
            }
            throw e10;
        } catch (Resources.NotFoundException unused2) {
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i10, theme);
    }

    private static Drawable d(Context context, @DrawableRes int i10, @Nullable Resources.Theme theme) {
        return h.g(context.getResources(), i10, theme);
    }

    private static Drawable e(Context context, @DrawableRes int i10, @Nullable Resources.Theme theme) {
        if (theme != null) {
            d dVar = new d(context, theme);
            dVar.a(theme.getResources().getConfiguration());
            context = dVar;
        }
        return a.b(context, i10);
    }
}
