package okhttp3.internal.cache;

import java.io.IOException;
import okio.c;
import okio.g;
import okio.x;

class e extends g {

    /* renamed from: b  reason: collision with root package name */
    private boolean f93574b;

    e(x xVar) {
        super(xVar);
    }

    public void R0(c cVar, long j10) throws IOException {
        if (this.f93574b) {
            cVar.skip(j10);
            return;
        }
        try {
            super.R0(cVar, j10);
        } catch (IOException e10) {
            this.f93574b = true;
            c(e10);
        }
    }

    /* access modifiers changed from: protected */
    public void c(IOException iOException) {
    }

    public void close() throws IOException {
        if (!this.f93574b) {
            try {
                super.close();
            } catch (IOException e10) {
                this.f93574b = true;
                c(e10);
            }
        }
    }

    public void flush() throws IOException {
        if (!this.f93574b) {
            try {
                super.flush();
            } catch (IOException e10) {
                this.f93574b = true;
                c(e10);
            }
        }
    }
}
