package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okio.ByteString;
import okio.d;
import okio.o;
import okio.y;

public abstract class c0 {

    class a extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f93332a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ByteString f93333b;

        a(x xVar, ByteString byteString) {
            this.f93332a = xVar;
            this.f93333b = byteString;
        }

        public long a() throws IOException {
            return (long) this.f93333b.size();
        }

        @Nullable
        public x b() {
            return this.f93332a;
        }

        public void h(d dVar) throws IOException {
            dVar.D3(this.f93333b);
        }
    }

    class b extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f93334a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93335b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f93336c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f93337d;

        b(x xVar, int i10, byte[] bArr, int i11) {
            this.f93334a = xVar;
            this.f93335b = i10;
            this.f93336c = bArr;
            this.f93337d = i11;
        }

        public long a() {
            return (long) this.f93335b;
        }

        @Nullable
        public x b() {
            return this.f93334a;
        }

        public void h(d dVar) throws IOException {
            dVar.write(this.f93336c, this.f93337d, this.f93335b);
        }
    }

    class c extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f93338a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f93339b;

        c(x xVar, File file) {
            this.f93338a = xVar;
            this.f93339b = file;
        }

        public long a() {
            return this.f93339b.length();
        }

        @Nullable
        public x b() {
            return this.f93338a;
        }

        public void h(d dVar) throws IOException {
            y yVar = null;
            try {
                yVar = o.k(this.f93339b);
                dVar.U0(yVar);
            } finally {
                okhttp3.internal.c.g(yVar);
            }
        }
    }

    public static c0 c(@Nullable x xVar, File file) {
        if (file != null) {
            return new c(xVar, file);
        }
        throw new NullPointerException("file == null");
    }

    public static c0 d(@Nullable x xVar, String str) {
        Charset charset = okhttp3.internal.c.f93491j;
        if (xVar != null) {
            Charset a10 = xVar.a();
            if (a10 == null) {
                xVar = x.d(xVar + "; charset=utf-8");
            } else {
                charset = a10;
            }
        }
        return f(xVar, str.getBytes(charset));
    }

    public static c0 e(@Nullable x xVar, ByteString byteString) {
        return new a(xVar, byteString);
    }

    public static c0 f(@Nullable x xVar, byte[] bArr) {
        return g(xVar, bArr, 0, bArr.length);
    }

    public static c0 g(@Nullable x xVar, byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            okhttp3.internal.c.f((long) bArr.length, (long) i10, (long) i11);
            return new b(xVar, i11, bArr, i10);
        }
        throw new NullPointerException("content == null");
    }

    public long a() throws IOException {
        return -1;
    }

    @Nullable
    public abstract x b();

    public abstract void h(d dVar) throws IOException;
}
