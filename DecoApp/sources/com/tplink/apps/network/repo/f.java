package com.tplink.apps.network.repo;

import io.reactivex.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J:\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J@\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\t\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&J5\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&J)\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H&¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b\u001e\u0010\u0016J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b\u001f\u0010\u0019J'\u0010 \u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H&¢\u0006\u0004\b \u0010\u001dJ)\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b!\u0010\u0016J-\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00028\u0000H&¢\u0006\u0004\b\"\u0010\u0019J'\u0010#\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0000H&¢\u0006\u0004\b#\u0010\u001d¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/repo/f;", "", "ResultType", "", "networkKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "i", "", "h", "result", "Lio/reactivex/a;", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/a;", "g", "R", "tag", "defaultValue", "a", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "Lkotlin/d1;", "e", "(Ljava/lang/String;Ljava/lang/Object;)V", "d", "b", "c", "k", "l", "j", "tmp_release"}, k = 1, mv = {1, 7, 1})
public interface f {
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

    @NotNull
    a g(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @NotNull
    <ResultType> q<List<ResultType>> h(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Class<ResultType> cls);

    @NotNull
    <ResultType> q<ResultType> i(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Class<ResultType> cls);

    <R> void j(@Nullable String str, R r10);

    @Nullable
    <R> R k(@Nullable String str, R r10);

    @NotNull
    <R> z<R> l(@Nullable String str, R r10);

    @NotNull
    <ResultType> a m(@NotNull String str, @NotNull String str2, @NotNull String str3, ResultType resulttype);
}
