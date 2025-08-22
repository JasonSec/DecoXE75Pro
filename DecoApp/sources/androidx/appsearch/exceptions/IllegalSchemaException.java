package androidx.appsearch.exceptions;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class IllegalSchemaException extends IllegalArgumentException {
    public IllegalSchemaException(@NonNull String str) {
        super(str);
    }
}
