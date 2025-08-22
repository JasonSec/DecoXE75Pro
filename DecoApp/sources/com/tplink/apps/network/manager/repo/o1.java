package com.tplink.apps.network.manager.repo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¨\u0006\u0002"}, d2 = {"", "a", "manager_release"}, k = 2, mv = {1, 7, 1})
public final class o1 {
    @NotNull
    public static final String a(@Nullable String str) {
        if (str == null) {
            return "";
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA256");
            byte[] bytes = str.getBytes(d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            String x10 = a.x(instance.digest(bytes));
            f0.o(x10, "toHexString(buffer)");
            return x10;
        } catch (NoSuchAlgorithmException e10) {
            td.a.f(e10.toString());
            return "";
        }
    }
}
