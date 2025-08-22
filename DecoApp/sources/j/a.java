package j;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appsearch.app.l;
import androidx.appsearch.exceptions.AppSearchException;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f16180a = "VS#Pkg";
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    public static final String f16181b = "VS#Db";

    boolean a(@NonNull String str, @NonNull String str2, @NonNull String str3, int i10, boolean z10);

    void b(@NonNull String str, @NonNull String str2, @NonNull Set<String> set, @NonNull Map<String, List<l>> map) throws AppSearchException;
}
