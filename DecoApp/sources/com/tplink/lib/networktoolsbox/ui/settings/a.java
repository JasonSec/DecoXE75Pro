package com.tplink.lib.networktoolsbox.ui.settings;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/a;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0436a f54606a = new C0436a((u) null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J=\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0014"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/settings/a$a;", "", "Landroid/net/Uri;", "uri", "", "d", "c", "Landroid/content/Context;", "context", "", "selection", "", "selectionArgs", "a", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "f", "e", "b", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.lib.networktoolsbox.ui.settings.a$a  reason: collision with other inner class name */
    public static final class C0436a {
        private C0436a() {
        }

        public /* synthetic */ C0436a(u uVar) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.lang.String a(android.content.Context r9, android.net.Uri r10, java.lang.String r11, java.lang.String[] r12) {
            /*
                r8 = this;
                java.lang.String r0 = "_data"
                java.lang.String[] r3 = new java.lang.String[]{r0}
                r7 = 0
                android.content.ContentResolver r1 = r9.getContentResolver()     // Catch:{ all -> 0x0033 }
                kotlin.jvm.internal.f0.m(r10)     // Catch:{ all -> 0x0033 }
                r6 = 0
                r2 = r10
                r4 = r11
                r5 = r12
                android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0033 }
                if (r9 == 0) goto L_0x002d
                boolean r10 = r9.moveToFirst()     // Catch:{ all -> 0x002a }
                if (r10 == 0) goto L_0x002d
                int r10 = r9.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x002a }
                java.lang.String r10 = r9.getString(r10)     // Catch:{ all -> 0x002a }
                r9.close()
                return r10
            L_0x002a:
                r10 = move-exception
                r7 = r9
                goto L_0x0034
            L_0x002d:
                if (r9 == 0) goto L_0x0032
                r9.close()
            L_0x0032:
                return r7
            L_0x0033:
                r10 = move-exception
            L_0x0034:
                if (r7 == 0) goto L_0x0039
                r7.close()
            L_0x0039:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.settings.a.C0436a.a(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
        }

        private final boolean c(Uri uri) {
            return f0.g("com.android.providers.downloads.documents", uri.getAuthority());
        }

        private final boolean d(Uri uri) {
            return f0.g("com.android.externalstorage.documents", uri.getAuthority());
        }

        private final boolean e(Uri uri) {
            return f0.g("com.google.android.apps.photos.content", uri.getAuthority());
        }

        private final boolean f(Uri uri) {
            return f0.g("com.android.providers.media.documents", uri.getAuthority());
        }

        @Nullable
        public final String b(@NotNull Context context, @NotNull Uri uri) {
            f0.p(context, "context");
            f0.p(uri, "uri");
            Uri uri2 = null;
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (d(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    f0.o(documentId, "docId");
                    Object[] array = StringsKt__StringsKt.T4(documentId, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                    f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    String[] strArr = (String[]) array;
                    if (u.K1("primary", strArr[0], true)) {
                        return Environment.getExternalStorageDirectory().toString() + c.f16177b + strArr[1];
                    }
                } else if (c(uri)) {
                    String documentId2 = DocumentsContract.getDocumentId(uri);
                    Uri parse = Uri.parse("content://downloads/public_downloads");
                    Long valueOf = Long.valueOf(documentId2);
                    f0.o(valueOf, "valueOf(id)");
                    Uri withAppendedId = ContentUris.withAppendedId(parse, valueOf.longValue());
                    f0.o(withAppendedId, "withAppendedId(\n        …id)\n                    )");
                    return a(context, withAppendedId, (String) null, (String[]) null);
                } else if (f(uri)) {
                    String documentId3 = DocumentsContract.getDocumentId(uri);
                    f0.o(documentId3, "docId");
                    Object[] array2 = StringsKt__StringsKt.T4(documentId3, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                    f0.n(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    String[] strArr2 = (String[]) array2;
                    String str = strArr2[0];
                    int hashCode = str.hashCode();
                    if (hashCode != 93166550) {
                        if (hashCode != 100313435) {
                            if (hashCode == 112202875 && str.equals("video")) {
                                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                            }
                        } else if (str.equals(CaptivePortalBean.BackgroundType.IMAGE)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        }
                    } else if (str.equals("audio")) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return a(context, uri2, "_id=?", new String[]{strArr2[1]});
                }
            } else if (u.K1("content", uri.getScheme(), true)) {
                return e(uri) ? uri.getLastPathSegment() : a(context, uri, (String) null, (String[]) null);
            } else {
                if (u.K1("file", uri.getScheme(), true)) {
                    return uri.getPath();
                }
            }
            return null;
        }
    }
}
