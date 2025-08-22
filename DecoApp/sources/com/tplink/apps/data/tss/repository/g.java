package com.tplink.apps.data.tss.repository;

import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/tss/repository/g;", "", "", "", "l", "", "j", "mac", "meshType", "", "p", "Lkotlin/d1;", "b", "Lcom/tplink/apps/data/tss/model/a;", "deviceImageResourceParams", "", "k", "r", "o", "tss_release"}, k = 1, mv = {1, 7, 1})
public interface g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@NotNull g gVar) {
            return g.super.r();
        }

        @Deprecated
        public static void b(@NotNull g gVar) {
            g.super.o();
        }
    }

    void b();

    @NotNull
    Set<String> j();

    int k(@NotNull com.tplink.apps.data.tss.model.a aVar);

    @NotNull
    Set<String> l();

    void o() {
    }

    boolean p(@NotNull String str, @NotNull String str2);

    boolean r() {
        return false;
    }
}
