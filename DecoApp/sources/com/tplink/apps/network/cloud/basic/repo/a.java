package com.tplink.apps.network.cloud.basic.repo;

import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&JB\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH&JH\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\u000b\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH&J;\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0013\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J)\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00028\u0000H&¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0004\b\u001e\u0010\u0017J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0004\b\u001f\u0010\u001aJ'\u0010 \u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00028\u0000H&¢\u0006\u0004\b \u0010\u001d¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/a;", "", "Lcom/tplink/libtputility/security/a;", "g", "R", "", "accountKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "h", "", "j", "result", "Lkotlin/d1;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "i", "tag", "defaultValue", "a", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "e", "(Ljava/lang/String;Ljava/lang/Object;)V", "d", "b", "c", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @Nullable
    <R> R a(@Nullable String str, R r10);

    @NotNull
    <R> z<R> b(@Nullable String str, R r10);

    <R> void c(@Nullable String str, R r10);

    @Nullable
    <R> R d(@Nullable String str, R r10);

    <R> void e(@Nullable String str, R r10);

    @NotNull
    <R> z<R> f(@Nullable String str, R r10);

    @Nullable
    com.tplink.libtputility.security.a g();

    @NotNull
    <R> q<R> h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls);

    void i(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @NotNull
    <R> q<List<R>> j(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls);

    <R> void k(@Nullable String str, @Nullable String str2, @Nullable String str3, R r10);
}
