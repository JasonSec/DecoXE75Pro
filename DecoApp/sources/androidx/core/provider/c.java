package androidx.core.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9234a = "tree";

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f9235a = 512;

        private a() {
        }
    }

    @RequiresApi(19)
    private static class b {
        private b() {
        }

        @DoNotInline
        public static Uri a(String str, String str2) {
            return DocumentsContract.buildDocumentUri(str, str2);
        }

        @DoNotInline
        static boolean b(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
            return DocumentsContract.deleteDocument(contentResolver, uri);
        }

        @DoNotInline
        static String c(Uri uri) {
            return DocumentsContract.getDocumentId(uri);
        }

        @DoNotInline
        static boolean d(Context context, @Nullable Uri uri) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
    }

    @RequiresApi(21)
    /* renamed from: androidx.core.provider.c$c  reason: collision with other inner class name */
    private static class C0069c {
        private C0069c() {
        }

        @DoNotInline
        static Uri a(String str, String str2) {
            return DocumentsContract.buildChildDocumentsUri(str, str2);
        }

        @DoNotInline
        static Uri b(Uri uri, String str) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
        }

        @DoNotInline
        static Uri c(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        @DoNotInline
        public static Uri d(String str, String str2) {
            return DocumentsContract.buildTreeDocumentUri(str, str2);
        }

        @DoNotInline
        static Uri e(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
            return DocumentsContract.createDocument(contentResolver, uri, str, str2);
        }

        @DoNotInline
        static String f(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }

        @DoNotInline
        static Uri g(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
            return DocumentsContract.renameDocument(contentResolver, uri, str);
        }
    }

    @RequiresApi(24)
    private static class d {
        private d() {
        }

        @DoNotInline
        static boolean a(@NonNull Uri uri) {
            return DocumentsContract.isTreeUri(uri);
        }

        @DoNotInline
        static boolean b(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
            return DocumentsContract.removeDocument(contentResolver, uri, uri2);
        }
    }

    private c() {
    }

    @Nullable
    public static Uri a(@NonNull String str, @Nullable String str2) {
        return C0069c.a(str, str2);
    }

    @Nullable
    public static Uri b(@NonNull Uri uri, @NonNull String str) {
        return C0069c.b(uri, str);
    }

    @Nullable
    public static Uri c(@NonNull String str, @NonNull String str2) {
        return b.a(str, str2);
    }

    @Nullable
    public static Uri d(@NonNull Uri uri, @NonNull String str) {
        return C0069c.c(uri, str);
    }

    @Nullable
    public static Uri e(@NonNull String str, @NonNull String str2) {
        return C0069c.d(str, str2);
    }

    @Nullable
    public static Uri f(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull String str, @NonNull String str2) throws FileNotFoundException {
        return C0069c.e(contentResolver, uri, str, str2);
    }

    @Nullable
    public static String g(@NonNull Uri uri) {
        return b.c(uri);
    }

    @Nullable
    public static String h(@NonNull Uri uri) {
        return C0069c.f(uri);
    }

    public static boolean i(@NonNull Context context, @Nullable Uri uri) {
        return b.d(context, uri);
    }

    public static boolean j(@NonNull Uri uri) {
        return d.a(uri);
    }

    public static boolean k(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull Uri uri2) throws FileNotFoundException {
        return d.b(contentResolver, uri, uri2);
    }

    @Nullable
    public static Uri l(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
        return C0069c.g(contentResolver, uri, str);
    }
}
