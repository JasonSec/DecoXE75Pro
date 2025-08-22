package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

@RequiresApi(21)
class e extends a {

    /* renamed from: c  reason: collision with root package name */
    private Context f10997c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f10998d;

    e(@Nullable a aVar, Context context, Uri uri) {
        super(aVar);
        this.f10997c = context;
        this.f10998d = uri;
    }

    private static void w(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    @Nullable
    private static Uri x(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean a() {
        return b.a(this.f10997c, this.f10998d);
    }

    public boolean b() {
        return b.b(this.f10997c, this.f10998d);
    }

    @Nullable
    public a c(String str) {
        Uri x10 = x(this.f10997c, this.f10998d, "vnd.android.document/directory", str);
        if (x10 != null) {
            return new e(this, this.f10997c, x10);
        }
        return null;
    }

    @Nullable
    public a d(String str, String str2) {
        Uri x10 = x(this.f10997c, this.f10998d, str, str2);
        if (x10 != null) {
            return new e(this, this.f10997c, x10);
        }
        return null;
    }

    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f10997c.getContentResolver(), this.f10998d);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean f() {
        return b.d(this.f10997c, this.f10998d);
    }

    @Nullable
    public String k() {
        return b.f(this.f10997c, this.f10998d);
    }

    @Nullable
    public String m() {
        return b.h(this.f10997c, this.f10998d);
    }

    public Uri n() {
        return this.f10998d;
    }

    public boolean o() {
        return b.i(this.f10997c, this.f10998d);
    }

    public boolean q() {
        return b.j(this.f10997c, this.f10998d);
    }

    public boolean r() {
        return b.k(this.f10997c, this.f10998d);
    }

    public long s() {
        return b.l(this.f10997c, this.f10998d);
    }

    public long t() {
        return b.m(this.f10997c, this.f10998d);
    }

    public a[] u() {
        ContentResolver contentResolver = this.f10997c.getContentResolver();
        Uri uri = this.f10998d;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, (String) null, (String[]) null, (String) null);
            while (cursor.moveToNext()) {
                arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f10998d, cursor.getString(0)));
            }
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
        } catch (Throwable th2) {
            w((AutoCloseable) null);
            throw th2;
        }
        w(cursor);
        Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
        a[] aVarArr = new a[uriArr.length];
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            aVarArr[i10] = new e(this, this.f10997c, uriArr[i10]);
        }
        return aVarArr;
    }

    public boolean v(String str) {
        try {
            Uri renameDocument = DocumentsContract.renameDocument(this.f10997c.getContentResolver(), this.f10998d, str);
            if (renameDocument != null) {
                this.f10998d = renameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
