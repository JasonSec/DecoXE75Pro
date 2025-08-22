package org.extra.relinker;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.extra.relinker.c;
import org.extra.relinker.elf.i;

public class d {

    /* renamed from: a  reason: collision with root package name */
    protected final Set f102598a;

    /* renamed from: b  reason: collision with root package name */
    protected final c.b f102599b;

    /* renamed from: c  reason: collision with root package name */
    protected final c.a f102600c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f102601d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f102602e;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f102603a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f102604b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f102605c;

        a(Context context, String str, String str2, c.C0697c cVar) {
            this.f102603a = context;
            this.f102604b = str;
            this.f102605c = str2;
        }

        public void run() {
            try {
                d.this.i(this.f102603a, this.f102604b, this.f102605c);
                throw null;
            } catch (UnsatisfiedLinkError unused) {
                throw null;
            } catch (b unused2) {
                throw null;
            }
        }
    }

    class b implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f102607a;

        b(String str) {
            this.f102607a = str;
        }

        public boolean accept(File file, String str) {
            return str.startsWith(this.f102607a);
        }
    }

    protected d() {
        this(new e(), new a());
    }

    protected d(c.b bVar, c.a aVar) {
        this.f102598a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        } else if (aVar != null) {
            this.f102599b = bVar;
            this.f102600c = aVar;
        } else {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
    }

    /* access modifiers changed from: private */
    public void i(Context context, String str, String str2) {
        i iVar;
        if (!this.f102598a.contains(str) || this.f102601d) {
            try {
                this.f102599b.d(str);
                this.f102598a.add(str);
                f("%s (%s) was loaded normally!", str, str2);
            } catch (UnsatisfiedLinkError e10) {
                f("Loading the library normally failed: %s", Log.getStackTraceString(e10));
                f("%s (%s) was not loaded normally, re-linking...", str, str2);
                File h10 = h(context, str, str2);
                if (!h10.exists() || this.f102601d) {
                    if (this.f102601d) {
                        f("Forcing a re-link of %s (%s)...", str, str2);
                    }
                    c(context, str, str2);
                    this.f102600c.a(context, this.f102599b.a(), this.f102599b.e(str), h10, this);
                }
                try {
                    if (this.f102602e) {
                        iVar = new i(h10);
                        List<String> j10 = iVar.j();
                        iVar.close();
                        for (String c10 : j10) {
                            b(context, this.f102599b.c(c10));
                        }
                    }
                } catch (IOException unused) {
                }
                this.f102599b.b(h10.getAbsolutePath());
                this.f102598a.add(str);
                f("%s (%s) was re-linked!", str, str2);
            } catch (Throwable th2) {
                th = th2;
                iVar.close();
                throw th;
            }
        } else {
            f("%s already loaded previously!", str);
        }
    }

    /* access modifiers changed from: protected */
    public File a(Context context) {
        return context.getDir("lib", 0);
    }

    public void b(Context context, String str) {
        d(context, str, (String) null, (c.C0697c) null);
    }

    /* access modifiers changed from: protected */
    public void c(Context context, String str, String str2) {
        File a10 = a(context);
        File h10 = h(context, str, str2);
        File[] listFiles = a10.listFiles(new b(this.f102599b.e(str)));
        if (listFiles != null) {
            for (File file : listFiles) {
                if (this.f102601d || !file.getAbsolutePath().equals(h10.getAbsolutePath())) {
                    try {
                        file.delete();
                    } catch (SecurityException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    public void d(Context context, String str, String str2, c.C0697c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        } else if (!f.a(str)) {
            f("Beginning load of %s...", str);
            if (cVar == null) {
                i(context, str, str2);
                return;
            }
            try {
                new Thread(new a(context, str, str2, cVar)).start();
            } catch (Error | Exception e10) {
                cVar.a(e10);
            }
        } else {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
    }

    public void e(String str) {
    }

    public void f(String str, Object... objArr) {
        e(String.format(Locale.US, str, objArr));
    }

    /* access modifiers changed from: protected */
    public File h(Context context, String str, String str2) {
        String e10 = this.f102599b.e(str);
        if (f.a(str2)) {
            return new File(a(context), e10);
        }
        File a10 = a(context);
        return new File(a10, e10 + com.alibaba.android.arouter.utils.b.f17338h + str2);
    }
}
