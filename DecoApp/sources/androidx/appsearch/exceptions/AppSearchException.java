package androidx.appsearch.exceptions;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appsearch.app.AppSearchResult;

public class AppSearchException extends Exception {
    private final int mResultCode;

    public AppSearchException(int i10) {
        this(i10, (String) null);
    }

    public AppSearchException(int i10, @Nullable String str) {
        this(i10, str, (Throwable) null);
    }

    public AppSearchException(int i10, @Nullable String str, @Nullable Throwable th2) {
        super(str, th2);
        this.mResultCode = i10;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    @NonNull
    public <T> AppSearchResult<T> toAppSearchResult() {
        return AppSearchResult.e(this.mResultCode, getMessage());
    }
}
