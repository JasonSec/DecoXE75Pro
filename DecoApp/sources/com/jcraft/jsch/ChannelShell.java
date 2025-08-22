package com.jcraft.jsch;

import java.util.Hashtable;

public class ChannelShell extends ChannelSession {
    ChannelShell() {
        this.pty = true;
    }

    /* access modifiers changed from: package-private */
    public void init() throws JSchException {
        this.f27585io.setInputStream(getSession().f27605in);
        this.f27585io.setOutputStream(getSession().out);
    }

    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    public /* bridge */ /* synthetic */ void setAgentForwarding(boolean z10) {
        super.setAgentForwarding(z10);
    }

    public /* bridge */ /* synthetic */ void setEnv(String str, String str2) {
        super.setEnv(str, str2);
    }

    public /* bridge */ /* synthetic */ void setEnv(Hashtable hashtable) {
        super.setEnv(hashtable);
    }

    public /* bridge */ /* synthetic */ void setEnv(byte[] bArr, byte[] bArr2) {
        super.setEnv(bArr, bArr2);
    }

    public /* bridge */ /* synthetic */ void setPty(boolean z10) {
        super.setPty(z10);
    }

    public /* bridge */ /* synthetic */ void setPtySize(int i10, int i11, int i12, int i13) {
        super.setPtySize(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ void setPtyType(String str) {
        super.setPtyType(str);
    }

    public /* bridge */ /* synthetic */ void setPtyType(String str, int i10, int i11, int i12, int i13) {
        super.setPtyType(str, i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ void setTerminalMode(byte[] bArr) {
        super.setTerminalMode(bArr);
    }

    public /* bridge */ /* synthetic */ void setXForwarding(boolean z10) {
        super.setXForwarding(z10);
    }

    public void start() throws JSchException {
        Session session = getSession();
        try {
            sendRequests();
            new RequestShell().request(session, this);
            if (this.f27585io.f27601in != null) {
                Thread thread = new Thread(this);
                this.thread = thread;
                thread.setName("Shell for " + session.host);
                boolean z10 = session.daemon_thread;
                if (z10) {
                    this.thread.setDaemon(z10);
                }
                this.thread.start();
            }
        } catch (Exception e10) {
            if (!(e10 instanceof JSchException)) {
                throw new JSchException("ChannelShell", e10);
            }
            throw ((JSchException) e10);
        }
    }
}
