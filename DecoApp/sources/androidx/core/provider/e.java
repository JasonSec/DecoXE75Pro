package androidx.core.provider;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class e {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<byte[]> f9236a = new d();

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Object obj) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
        }
    }

    private e() {
    }

    private static List<byte[]> b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature byteArray : signatureArr) {
            arrayList.add(byteArray.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static List<List<byte[]>> d(f fVar, Resources resources) {
        return fVar.b() != null ? fVar.b() : FontResourcesParserCompat.c(resources, fVar.c());
    }

    @NonNull
    static FontsContractCompat.b e(@NonNull Context context, @NonNull f fVar, @Nullable CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo f10 = f(context.getPackageManager(), fVar, context.getResources());
        return f10 == null ? FontsContractCompat.b.a(1, (FontsContractCompat.c[]) null) : FontsContractCompat.b.a(0, h(context, fVar, f10.authority, cancellationSignal));
    }

    @VisibleForTesting
    @Nullable
    static ProviderInfo f(@NonNull PackageManager packageManager, @NonNull f fVar, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        String f10 = fVar.f();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(f10, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + f10);
        } else if (resolveContentProvider.packageName.equals(fVar.g())) {
            List<byte[]> b10 = b(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(b10, f9236a);
            List<List<byte[]>> d10 = d(fVar, resources);
            for (int i10 = 0; i10 < d10.size(); i10++) {
                ArrayList arrayList = new ArrayList(d10.get(i10));
                Collections.sort(arrayList, f9236a);
                if (c(b10, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + f10 + ", but package was not " + fVar.g());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    @VisibleForTesting
    @NonNull
    static FontsContractCompat.c[] h(Context context, f fVar, String str, CancellationSignal cancellationSignal) {
        boolean z10;
        int i10;
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str2).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str2).appendPath("file").build();
        Cursor cursor = null;
        try {
            int i11 = 0;
            cursor = a.a(context.getContentResolver(), build, new String[]{"_id", FontsContractCompat.a.f9206a, FontsContractCompat.a.f9207b, FontsContractCompat.a.f9208c, FontsContractCompat.a.f9209d, FontsContractCompat.a.f9210e, FontsContractCompat.a.f9211f}, "query = ?", new String[]{fVar.h()}, (String) null, cancellationSignal);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(FontsContractCompat.a.f9211f);
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex(FontsContractCompat.a.f9206a);
                int columnIndex4 = cursor.getColumnIndex(FontsContractCompat.a.f9207b);
                int columnIndex5 = cursor.getColumnIndex(FontsContractCompat.a.f9209d);
                int columnIndex6 = cursor.getColumnIndex(FontsContractCompat.a.f9210e);
                while (cursor.moveToNext()) {
                    int i12 = columnIndex != -1 ? cursor.getInt(columnIndex) : i11;
                    int i13 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : i11;
                    int i14 = i12;
                    Uri withAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    int i15 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400;
                    if (columnIndex6 == -1 || cursor.getInt(columnIndex6) != 1) {
                        i10 = i14;
                        z10 = false;
                    } else {
                        i10 = i14;
                        z10 = true;
                    }
                    arrayList2.add(FontsContractCompat.c.a(withAppendedId, i13, i15, z10, i10));
                    i11 = 0;
                }
                arrayList = arrayList2;
            }
            return (FontsContractCompat.c[]) arrayList.toArray(new FontsContractCompat.c[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
