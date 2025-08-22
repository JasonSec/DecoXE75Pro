package jcifs.smb;

class f1 extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f91841a;

    /* renamed from: b  reason: collision with root package name */
    private int f91842b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f91843c = false;

    /* renamed from: d  reason: collision with root package name */
    private g0 f91844d;

    /* renamed from: e  reason: collision with root package name */
    private SmbException f91845e = null;

    f1() {
        super("JCIFS-WriterThread");
    }

    public void a() throws SmbException {
        SmbException smbException = this.f91845e;
        if (smbException != null) {
            throw smbException;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b() {
        return this.f91843c;
    }

    /* access modifiers changed from: package-private */
    public synchronized void c(byte[] bArr, int i10, g0 g0Var) {
        this.f91841a = bArr;
        this.f91842b = i10;
        this.f91844d = g0Var;
        this.f91843c = false;
        notify();
    }

    public void run() {
        synchronized (this) {
            while (true) {
                try {
                    notify();
                    this.f91843c = true;
                    while (this.f91843c) {
                        wait();
                    }
                    int i10 = this.f91842b;
                    if (i10 != -1) {
                        this.f91844d.write(this.f91841a, 0, i10);
                    } else {
                        return;
                    }
                } catch (SmbException e10) {
                    this.f91845e = e10;
                } catch (Exception e11) {
                    this.f91845e = new SmbException("WriterThread", (Throwable) e11);
                }
            }
        }
        notify();
    }
}
