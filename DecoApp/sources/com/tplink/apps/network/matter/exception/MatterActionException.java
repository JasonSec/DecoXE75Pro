package com.tplink.apps.network.matter.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0012¢\u0006\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/matter/exception/MatterActionException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()V", "code", "", "message", "", "(ILjava/lang/String;)V", "cause", "", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()I", "matter_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterActionException extends RuntimeException {
    private final int code;

    private MatterActionException() {
        this.code = -1;
    }

    public MatterActionException(int i10, @Nullable String str) {
        super(str);
        this.code = i10;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MatterActionException(int i10, @Nullable String str, @NotNull Throwable th2) {
        super(str, th2);
        f0.p(th2, "cause");
        this.code = i10;
    }

    public final int getCode() {
        return this.code;
    }
}
