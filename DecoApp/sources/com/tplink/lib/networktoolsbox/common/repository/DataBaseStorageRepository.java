package com.tplink.lib.networktoolsbox.common.repository;

import android.app.Application;
import androidx.collection.a;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010$\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0016J)\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00058\u0006XD¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00058\u0006XD¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lkotlin/d1;", "clear", "T", "", "recordType", "record", "", "saveHistory", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "id", "updateHistory", "(Ljava/lang/String;JLjava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ljava/lang/Class;", "clz", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Landroidx/collection/a;", "getHistory", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/coroutines/c;)Ljava/lang/Object;", "clearHistory", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "deleteHistoryItem", "(JLjava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "MODULE_NAME", "Ljava/lang/String;", "getMODULE_NAME", "()Ljava/lang/String;", "TOOL_NAME", "getTOOL_NAME", "Landroid/app/Application;", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class DataBaseStorageRepository implements Repository {
    @NotNull
    private final String MODULE_NAME = "DataBaseStorage";
    @NotNull
    private final String TOOL_NAME = "DataBaseStorage";
    @NotNull
    private final Application context;

    public DataBaseStorageRepository(@NotNull Application application) {
        f0.p(application, "application");
        this.context = application;
    }

    public void clear() {
    }

    @Nullable
    public final Object clearHistory(@NotNull String str, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DataBaseStorageRepository$clearHistory$2(this, str, (c<? super DataBaseStorageRepository$clearHistory$2>) null), cVar);
    }

    @Nullable
    public final Object deleteHistoryItem(long j10, @NotNull String str, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DataBaseStorageRepository$deleteHistoryItem$2(this, j10, str, (c<? super DataBaseStorageRepository$deleteHistoryItem$2>) null), cVar);
    }

    @NotNull
    public final Application getContext() {
        return this.context;
    }

    @Nullable
    public final <T> Object getHistory(@NotNull String str, @NotNull Class<T> cls, @NotNull c<? super GeneralResponse<a<Long, T>>> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DataBaseStorageRepository$getHistory$2(this, str, cls, (c<? super DataBaseStorageRepository$getHistory$2>) null), cVar);
    }

    @NotNull
    public final String getMODULE_NAME() {
        return this.MODULE_NAME;
    }

    @NotNull
    public final String getTOOL_NAME() {
        return this.TOOL_NAME;
    }

    @Nullable
    public final <T> Object saveHistory(@NotNull String str, T t10, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DataBaseStorageRepository$saveHistory$2(this, str, t10, (c<? super DataBaseStorageRepository$saveHistory$2>) null), cVar);
    }

    @Nullable
    public final <T> Object updateHistory(@NotNull String str, long j10, T t10, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DataBaseStorageRepository$updateHistory$2(this, j10, str, t10, (c<? super DataBaseStorageRepository$updateHistory$2>) null), cVar);
    }
}
