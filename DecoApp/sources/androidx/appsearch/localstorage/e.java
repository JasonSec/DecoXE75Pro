package androidx.appsearch.localstorage;

import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.appsearch.app.AppSearchSchema;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.app.g;
import androidx.appsearch.app.k;
import androidx.appsearch.app.u;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.localstorage.stats.SearchStats;
import androidx.appsearch.localstorage.stats.c;
import androidx.collection.c;
import androidx.core.util.r;
import com.google.android.icing.proto.PersistType;
import com.google.android.icing.protobuf.CodedOutputStream;
import com.google.android.icing.protobuf.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

class e implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final b f2001a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2002b;

    /* renamed from: c  reason: collision with root package name */
    private final String f2003c;

    /* renamed from: d  reason: collision with root package name */
    private final File f2004d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f2005e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2006f = false;

    e(@NonNull b bVar, @NonNull String str, @NonNull String str2, @NonNull Set<AppSearchSchema> set) throws IOException {
        this.f2001a = (b) r.l(bVar);
        this.f2002b = (String) r.l(str);
        this.f2003c = (String) r.l(str2);
        r.l(set);
        this.f2004d = File.createTempFile("appsearch", (String) null);
        this.f2005e = new c(set.size());
        for (AppSearchSchema e10 : set) {
            this.f2005e.add(e10.e());
        }
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    private static g e(@NonNull w wVar) throws IOException {
        byte[] v10 = wVar.v();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(v10, 0, v10.length);
            obtain.setDataPosition(0);
            Bundle readBundle = obtain.readBundle();
            obtain.recycle();
            return new g(readBundle);
        } catch (Throwable th2) {
            obtain.recycle();
            throw th2;
        }
    }

    @WorkerThread
    public void a(@NonNull Map<String, k> map, int i10, int i11, @Nullable c.a aVar) throws IOException, AppSearchException {
        Parcel obtain;
        r.o(this.f2004d.exists(), "Internal temp file does not exist.");
        FileOutputStream fileOutputStream = new FileOutputStream(this.f2004d, true);
        try {
            CodedOutputStream j12 = CodedOutputStream.j1(fileOutputStream);
            androidx.appsearch.app.r g12 = this.f2001a.g1(this.f2002b, this.f2003c, "", new SearchSpec.a().g(map.keySet()).s(1).j(), (c) null);
            int i12 = 0;
            while (!g12.c().isEmpty()) {
                int i13 = 0;
                while (i13 < g12.c().size()) {
                    g d10 = g12.c().get(i13).d();
                    k kVar = map.get(d10.y());
                    g b10 = i10 < i11 ? kVar.b(i10, i11, d10) : kVar.a(i10, i11, d10);
                    if (this.f2005e.contains(b10.y())) {
                        Bundle e10 = b10.e();
                        obtain = Parcel.obtain();
                        obtain.writeBundle(e10);
                        byte[] marshall = obtain.marshall();
                        obtain.recycle();
                        j12.w1(marshall);
                        i13++;
                    } else {
                        throw new AppSearchException(7, "Receive a migrated document with schema type: " + b10.y() + ". But the schema types doesn't exist in the request");
                    }
                }
                j12.e1();
                i12 += g12.c().size();
                g12 = this.f2001a.I(this.f2002b, g12.b(), (SearchStats.a) null);
                fileOutputStream.flush();
            }
            fileOutputStream.close();
            this.f2006f = true;
            if (aVar != null) {
                aVar.d(i12);
            }
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @WorkerThread
    @NonNull
    public u c(@NonNull u.a aVar, c.a aVar2) throws IOException, AppSearchException {
        g e10;
        r.o(this.f2004d.exists(), "Internal temp file does not exist.");
        if (!this.f2006f) {
            return aVar.i();
        }
        FileInputStream fileInputStream = new FileInputStream(this.f2004d);
        try {
            w j10 = w.j(fileInputStream);
            int i10 = 0;
            while (!j10.i()) {
                e10 = e(j10);
                this.f2001a.a1(this.f2002b, this.f2003c, e10, (c) null);
                i10++;
            }
            this.f2001a.E0(PersistType.Code.FULL);
            if (aVar2 != null) {
                aVar2.g(i10);
            }
            fileInputStream.close();
            return aVar.i();
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void close() {
        this.f2004d.delete();
    }
}
