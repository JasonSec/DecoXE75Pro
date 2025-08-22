package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f18633a = "UTF-8";

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f18634b = Charset.forName("UTF-8");

    void b(@NonNull MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
