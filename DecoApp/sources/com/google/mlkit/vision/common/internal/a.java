package com.google.mlkit.vision.common.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.internal.model.c;
import com.google.mlkit.common.model.c;
import com.google.mlkit.common.sdkinternal.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@WorkerThread
@KeepForSdk
public class a {
    private a() {
    }

    @NonNull
    @KeepForSdk
    public static String[] a(@NonNull Context context, @NonNull c cVar, boolean z10) throws IOException {
        String str;
        String str2 = (String) Preconditions.checkNotNull(z10 ? cVar.b() : cVar.a());
        if (cVar.d()) {
            c.a c10 = com.google.mlkit.common.internal.model.c.c(str2, z10, context);
            if (c10 != null) {
                Preconditions.checkState(d.f26367d.equals(c10.c()), "Model type should be: %s.", d.f26367d);
                str2 = new File(new File(str2).getParent(), c10.b()).toString();
                str = new File(new File(str2).getParent(), c10.a()).toString();
            } else {
                throw new IOException("Failed to parse manifest file.");
            }
        } else {
            str = "";
        }
        return new String[]{str2, str};
    }

    @NonNull
    @KeepForSdk
    public static List<String> b(@NonNull Context context, @NonNull String str, boolean z10) throws IOException {
        Class<Throwable> cls = Throwable.class;
        ArrayList arrayList = new ArrayList();
        InputStream open = z10 ? context.getAssets().open(str) : new FileInputStream(new File(str));
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, "UTF-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            if (open != null) {
                open.close();
            }
            return arrayList;
        } catch (Throwable th2) {
            try {
                cls.getDeclaredMethod("addSuppressed", new Class[]{cls}).invoke(th, new Object[]{th2});
            } catch (Exception unused) {
            }
        }
        throw th;
    }
}
