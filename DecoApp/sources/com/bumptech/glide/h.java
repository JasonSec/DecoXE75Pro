package com.bumptech.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.net.URL;

interface h<T> {
    @CheckResult
    @Deprecated
    T b(@Nullable URL url);

    @CheckResult
    @NonNull
    T d(@Nullable Uri uri);

    @CheckResult
    @NonNull
    T e(@Nullable byte[] bArr);

    @CheckResult
    @NonNull
    T f(@Nullable File file);

    @CheckResult
    @NonNull
    T g(@Nullable Drawable drawable);

    @CheckResult
    @NonNull
    T l(@Nullable Bitmap bitmap);

    @CheckResult
    @NonNull
    T o(@Nullable Object obj);

    @CheckResult
    @NonNull
    T p(@RawRes @DrawableRes @Nullable Integer num);

    @CheckResult
    @NonNull
    T r(@Nullable String str);
}
