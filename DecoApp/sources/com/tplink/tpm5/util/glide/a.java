package com.tplink.tpm5.util.glide;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import java.io.File;

public final class a {
    private a() {
    }

    @VisibleForTesting
    @SuppressLint({"VisibleForTests"})
    public static void a() {
        c.d();
    }

    @NonNull
    public static c b(@NonNull Context context) {
        return c.e(context);
    }

    @Nullable
    public static File c(@NonNull Context context) {
        return c.l(context);
    }

    @Nullable
    public static File d(@NonNull Context context, @NonNull String str) {
        return c.m(context, str);
    }

    @VisibleForTesting
    @SuppressLint({"VisibleForTests"})
    public static void e(@NonNull Context context, @NonNull d dVar) {
        c.q(context, dVar);
    }

    @VisibleForTesting
    @SuppressLint({"VisibleForTests"})
    @Deprecated
    public static void f(c cVar) {
        c.r(cVar);
    }

    @VisibleForTesting
    @SuppressLint({"VisibleForTests"})
    public static void g() {
        c.y();
    }

    @NonNull
    @Deprecated
    public static d h(@NonNull Activity activity) {
        return (d) c.C(activity);
    }

    @NonNull
    @Deprecated
    public static d i(@NonNull Fragment fragment) {
        return (d) c.D(fragment);
    }

    @NonNull
    public static d j(@NonNull Context context) {
        return (d) c.E(context);
    }

    @NonNull
    public static d k(@NonNull View view) {
        return (d) c.F(view);
    }

    @NonNull
    public static d l(@NonNull androidx.fragment.app.Fragment fragment) {
        return (d) c.G(fragment);
    }

    @NonNull
    public static d m(@NonNull FragmentActivity fragmentActivity) {
        return (d) c.H(fragmentActivity);
    }
}
