package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

public abstract class a {

    /* renamed from: b  reason: collision with root package name */
    static final String f10990b = "DocumentFile";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final a f10991a;

    a(@Nullable a aVar) {
        this.f10991a = aVar;
    }

    @NonNull
    public static a h(@NonNull File file) {
        return new c((a) null, file);
    }

    @Nullable
    public static a i(@NonNull Context context, @NonNull Uri uri) {
        return new d((a) null, context, uri);
    }

    @Nullable
    public static a j(@NonNull Context context, @NonNull Uri uri) {
        return new e((a) null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public static boolean p(@NonNull Context context, @Nullable Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public abstract boolean a();

    public abstract boolean b();

    @Nullable
    public abstract a c(@NonNull String str);

    @Nullable
    public abstract a d(@NonNull String str, @NonNull String str2);

    public abstract boolean e();

    public abstract boolean f();

    @Nullable
    public a g(@NonNull String str) {
        for (a aVar : u()) {
            if (str.equals(aVar.k())) {
                return aVar;
            }
        }
        return null;
    }

    @Nullable
    public abstract String k();

    @Nullable
    public a l() {
        return this.f10991a;
    }

    @Nullable
    public abstract String m();

    @NonNull
    public abstract Uri n();

    public abstract boolean o();

    public abstract boolean q();

    public abstract boolean r();

    public abstract long s();

    public abstract long t();

    @NonNull
    public abstract a[] u();

    public abstract boolean v(@NonNull String str);
}
