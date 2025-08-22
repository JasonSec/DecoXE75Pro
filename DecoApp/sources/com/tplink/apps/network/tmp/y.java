package com.tplink.apps.network.tmp;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\nH\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tmp/y;", "", "", "l", "", "b", "", "d", "", "a", "", "e", "k", "pairCmdOpCode", "c", "(S)Ljava/lang/Boolean;", "j", "tmp_release"}, k = 1, mv = {1, 7, 1})
public interface y {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static int a(@NotNull y yVar) {
            return y.super.b();
        }

        @Deprecated
        public static long b(@NotNull y yVar) {
            return y.super.d();
        }

        @NotNull
        @Deprecated
        public static String c(@NotNull y yVar) {
            return y.super.a();
        }

        @Deprecated
        public static boolean d(@NotNull y yVar) {
            return y.super.j();
        }

        @Nullable
        @Deprecated
        public static Boolean e(@NotNull y yVar, short s10) {
            return y.super.c(s10);
        }

        @Deprecated
        public static boolean f(@NotNull y yVar) {
            return y.super.e();
        }

        @Deprecated
        public static boolean g(@NotNull y yVar) {
            return y.super.k();
        }
    }

    @NotNull
    String a() {
        return "";
    }

    int b() {
        return 0;
    }

    @Nullable
    Boolean c(short s10) {
        return Boolean.FALSE;
    }

    long d() {
        return 1;
    }

    boolean e() {
        return false;
    }

    boolean j() {
        return true;
    }

    boolean k() {
        return true;
    }

    short l();
}
