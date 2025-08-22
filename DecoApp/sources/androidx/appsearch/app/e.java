package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.appsearch.exceptions.AppSearchException;

public interface e<T> {
    @NonNull
    T fromGenericDocument(@NonNull g gVar) throws AppSearchException;

    @NonNull
    AppSearchSchema getSchema() throws AppSearchException;

    @NonNull
    String getSchemaName();

    @NonNull
    g toGenericDocument(@NonNull T t10) throws AppSearchException;
}
