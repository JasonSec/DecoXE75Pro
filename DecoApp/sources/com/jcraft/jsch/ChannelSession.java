package com.jcraft.jsch;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import org.apache.commons.net.nntp.h;

class ChannelSession extends Channel {
    private static byte[] _session = Util.str2byte("session");
    protected boolean agent_forwarding = false;
    protected Hashtable env = null;
    protected boolean pty = false;
    protected int tcol = 80;
    protected byte[] terminal_mode = null;
    protected int thp = h.G;
    protected int trow = 24;
    protected String ttype = "vt100";
    protected int twp = 640;
    protected boolean xforwading = false;

    ChannelSession() {
        this.type = _session;
        this.f27585io = new IO();
    }

    private Hashtable getEnv() {
        if (this.env == null) {
            this.env = new Hashtable();
        }
        return this.env;
    }

    private byte[] toByteArray(Object obj) {
        return obj instanceof String ? Util.str2byte((String) obj) : (byte[]) obj;
    }

    public void run() {
        IO io2;
        InputStream inputStream;
        Buffer buffer = new Buffer(this.rmpsize);
        Packet packet = new Packet(buffer);
        while (true) {
            try {
                if (!isConnected() || this.thread == null || (io2 = this.f27585io) == null || (inputStream = io2.f27601in) == null) {
                    break;
                }
                byte[] bArr = buffer.buffer;
                int read = inputStream.read(bArr, 14, (bArr.length - 14) - 128);
                if (read != 0) {
                    if (read == -1) {
                        eof();
                        break;
                    } else if (this.close) {
                        break;
                    } else {
                        packet.reset();
                        buffer.putByte((byte) 94);
                        buffer.putInt(this.recipient);
                        buffer.putInt(read);
                        buffer.skip(read);
                        getSession().write(packet, this, read);
                    }
                }
            } catch (Exception unused) {
            }
        }
        Thread thread = this.thread;
        if (thread != null) {
            synchronized (thread) {
                thread.notifyAll();
            }
        }
        this.thread = null;
    }

    /* access modifiers changed from: protected */
    public void sendRequests() throws Exception {
        Session session = getSession();
        if (this.agent_forwarding) {
            new RequestAgentForwarding().request(session, this);
        }
        if (this.xforwading) {
            new RequestX11().request(session, this);
        }
        if (this.pty) {
            RequestPtyReq requestPtyReq = new RequestPtyReq();
            requestPtyReq.setTType(this.ttype);
            requestPtyReq.setTSize(this.tcol, this.trow, this.twp, this.thp);
            byte[] bArr = this.terminal_mode;
            if (bArr != null) {
                requestPtyReq.setTerminalMode(bArr);
            }
            requestPtyReq.request(session, this);
        }
        Hashtable hashtable = this.env;
        if (hashtable != null) {
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                Object nextElement = keys.nextElement();
                Object obj = this.env.get(nextElement);
                RequestEnv requestEnv = new RequestEnv();
                requestEnv.setEnv(toByteArray(nextElement), toByteArray(obj));
                requestEnv.request(session, this);
            }
        }
    }

    public void setAgentForwarding(boolean z10) {
        this.agent_forwarding = z10;
    }

    public void setEnv(String str, String str2) {
        setEnv(Util.str2byte(str), Util.str2byte(str2));
    }

    public void setEnv(Hashtable hashtable) {
        synchronized (this) {
            this.env = hashtable;
        }
    }

    public void setEnv(byte[] bArr, byte[] bArr2) {
        synchronized (this) {
            getEnv().put(bArr, bArr2);
        }
    }

    public void setPty(boolean z10) {
        this.pty = z10;
    }

    public void setPtySize(int i10, int i11, int i12, int i13) {
        setPtyType(this.ttype, i10, i11, i12, i13);
        if (this.pty && isConnected()) {
            try {
                RequestWindowChange requestWindowChange = new RequestWindowChange();
                requestWindowChange.setSize(i10, i11, i12, i13);
                requestWindowChange.request(getSession(), this);
            } catch (Exception unused) {
            }
        }
    }

    public void setPtyType(String str) {
        setPtyType(str, 80, 24, 640, h.G);
    }

    public void setPtyType(String str, int i10, int i11, int i12, int i13) {
        this.ttype = str;
        this.tcol = i10;
        this.trow = i11;
        this.twp = i12;
        this.thp = i13;
    }

    public void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }

    public void setXForwarding(boolean z10) {
        this.xforwading = z10;
    }
}
