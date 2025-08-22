package org.apache.commons.net.ftp;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final h f94866a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final h f94867b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static final h f94868c = new c();

    static class a implements h {
        a() {
        }

        public boolean a(FTPFile fTPFile) {
            return true;
        }
    }

    static class b implements h {
        b() {
        }

        public boolean a(FTPFile fTPFile) {
            return fTPFile != null;
        }
    }

    static class c implements h {
        c() {
        }

        public boolean a(FTPFile fTPFile) {
            return fTPFile != null && fTPFile.isDirectory();
        }
    }
}
