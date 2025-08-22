package com.google.mlkit.vision.text;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

public interface TextRecognizerOptionsInterface {

    /* renamed from: a  reason: collision with root package name */
    public static final int f26722a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f26723b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f26724c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f26725d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f26726e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f26727f = 6;

    /* renamed from: g  reason: collision with root package name */
    public static final int f26728g = 7;

    @Retention(RetentionPolicy.CLASS)
    public @interface LanguageOption {
    }

    @KeepForSdk
    @Nullable
    Executor a();

    @NonNull
    @KeepForSdk
    String b();

    @NonNull
    @KeepForSdk
    String c();

    @KeepForSdk
    boolean d();

    @KeepForSdk
    int e();

    @NonNull
    @KeepForSdk
    String f();

    @NonNull
    @KeepForSdk
    String g();

    @KeepForSdk
    @LanguageOption
    int h();

    @NonNull
    @KeepForSdk
    String i();
}
