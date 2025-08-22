package com.jcraft.jsch;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.jcraft.jsch.ConfigRepository;
import com.jcraft.jsch.IdentityRepository;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;

public class Session implements Runnable {
    private static final int PACKET_MAX_SIZE = 262144;
    static final int SSH_MSG_CHANNEL_CLOSE = 97;
    static final int SSH_MSG_CHANNEL_DATA = 94;
    static final int SSH_MSG_CHANNEL_EOF = 96;
    static final int SSH_MSG_CHANNEL_EXTENDED_DATA = 95;
    static final int SSH_MSG_CHANNEL_FAILURE = 100;
    static final int SSH_MSG_CHANNEL_OPEN = 90;
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_REQUEST = 98;
    static final int SSH_MSG_CHANNEL_SUCCESS = 99;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_MSG_DEBUG = 4;
    static final int SSH_MSG_DISCONNECT = 1;
    static final int SSH_MSG_GLOBAL_REQUEST = 80;
    static final int SSH_MSG_IGNORE = 2;
    static final int SSH_MSG_KEXDH_INIT = 30;
    static final int SSH_MSG_KEXDH_REPLY = 31;
    static final int SSH_MSG_KEXINIT = 20;
    static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static final int SSH_MSG_NEWKEYS = 21;
    static final int SSH_MSG_REQUEST_FAILURE = 82;
    static final int SSH_MSG_REQUEST_SUCCESS = 81;
    static final int SSH_MSG_SERVICE_ACCEPT = 6;
    static final int SSH_MSG_SERVICE_REQUEST = 5;
    static final int SSH_MSG_UNIMPLEMENTED = 3;
    static final int buffer_margin = 128;
    private static final byte[] keepalivemsg = Util.str2byte("keepalive@jcraft.com");
    private static final byte[] nomoresessions = Util.str2byte("no-more-sessions@openssh.com");
    static Random random;
    private byte[] Ec2s;
    private byte[] Es2c;
    private byte[] IVc2s;
    private byte[] IVs2c;
    private byte[] I_C;
    private byte[] I_S;
    private byte[] K_S;
    private byte[] MACc2s;
    private byte[] MACs2c;
    private byte[] V_C = Util.str2byte("SSH-2.0-JSCH-0.1.54");
    private byte[] V_S;
    boolean agent_forwarding = false;
    int auth_failures = 0;
    Buffer buf;
    private Cipher c2scipher;
    private int c2scipher_size = 8;
    private MAC c2smac;
    int[] compress_len = new int[1];
    private Hashtable config = null;
    private Thread connectThread = null;
    protected boolean daemon_thread = false;
    private Compression deflater;
    private GlobalRequestReply grr = new GlobalRequestReply();
    String[] guess = null;
    String host = "127.0.0.1";
    private String hostKeyAlias = null;
    private HostKey hostkey = null;
    private HostKeyRepository hostkeyRepository = null;
    private IdentityRepository identityRepository = null;

    /* renamed from: in  reason: collision with root package name */
    InputStream f27605in = null;
    private volatile boolean in_kex = false;
    private volatile boolean in_prompt = false;
    private Compression inflater;

    /* renamed from: io  reason: collision with root package name */
    private IO f27606io;
    private boolean isAuthed = false;
    private volatile boolean isConnected = false;
    JSch jsch;
    private long kex_start_time = 0;
    private Object lock = new Object();
    int max_auth_tries = 6;
    String org_host = "127.0.0.1";
    OutputStream out = null;
    Packet packet;
    byte[] password = null;
    int port = 22;
    private Proxy proxy = null;
    private Cipher s2ccipher;
    private int s2ccipher_size = 8;
    private MAC s2cmac;
    private byte[] s2cmac_result1;
    private byte[] s2cmac_result2;
    private int seqi = 0;
    private int seqo = 0;
    private int serverAliveCountMax = 1;
    private int serverAliveInterval = 0;
    private byte[] session_id;
    private Socket socket;
    SocketFactory socket_factory = null;
    Runnable thread;
    private int timeout = 0;
    int[] uncompress_len = new int[1];
    private UserInfo userinfo;
    String username = null;
    boolean x11_forwarding = false;

    private class Forwarding {
        String bind_address;
        String host;
        int hostport;
        int port;

        private Forwarding() {
            this.bind_address = null;
            this.port = -1;
            this.host = null;
            this.hostport = -1;
        }
    }

    private class GlobalRequestReply {
        private int port;
        private int reply;
        private Thread thread;

        private GlobalRequestReply() {
            this.thread = null;
            this.reply = -1;
            this.port = 0;
        }

        /* access modifiers changed from: package-private */
        public int getPort() {
            return this.port;
        }

        /* access modifiers changed from: package-private */
        public int getReply() {
            return this.reply;
        }

        /* access modifiers changed from: package-private */
        public Thread getThread() {
            return this.thread;
        }

        /* access modifiers changed from: package-private */
        public void setPort(int i10) {
            this.port = i10;
        }

        /* access modifiers changed from: package-private */
        public void setReply(int i10) {
            this.reply = i10;
        }

        /* access modifiers changed from: package-private */
        public void setThread(Thread thread2) {
            this.thread = thread2;
            this.reply = -1;
        }
    }

    Session(JSch jSch, String str, String str2, int i10) throws JSchException {
        this.jsch = jSch;
        this.buf = new Buffer();
        this.packet = new Packet(this.buf);
        this.username = str;
        this.host = str2;
        this.org_host = str2;
        this.port = i10;
        applyConfig();
        if (this.username == null) {
            try {
                this.username = (String) System.getProperties().get("user.name");
            } catch (SecurityException unused) {
            }
        }
        if (this.username == null) {
            throw new JSchException("username is not given.");
        }
    }

    private int _setPortForwardingR(String str, int i10) throws JSchException {
        int port2;
        synchronized (this.grr) {
            Buffer buffer = new Buffer(100);
            Packet packet2 = new Packet(buffer);
            String normalize = ChannelForwardedTCPIP.normalize(str);
            this.grr.setThread(Thread.currentThread());
            this.grr.setPort(i10);
            try {
                packet2.reset();
                buffer.putByte((byte) 80);
                buffer.putString(Util.str2byte("tcpip-forward"));
                buffer.putByte((byte) 1);
                buffer.putString(Util.str2byte(normalize));
                buffer.putInt(i10);
                write(packet2);
                int reply = this.grr.getReply();
                int i11 = 0;
                while (i11 < 10 && reply == -1) {
                    try {
                        Thread.sleep(1000);
                    } catch (Exception unused) {
                    }
                    i11++;
                    reply = this.grr.getReply();
                }
                this.grr.setThread((Thread) null);
                if (reply == 1) {
                    port2 = this.grr.getPort();
                } else {
                    throw new JSchException("remote port forwarding failed for listen port " + i10);
                }
            } catch (Exception e10) {
                this.grr.setThread((Thread) null);
                throw new JSchException(e10.toString(), e10);
            }
        }
        return port2;
    }

    private void _write(Packet packet2) throws Exception {
        synchronized (this.lock) {
            encode(packet2);
            IO io2 = this.f27606io;
            if (io2 != null) {
                io2.put(packet2);
                this.seqo++;
            }
        }
    }

    private void applyConfig() throws JSchException {
        String user;
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository != null) {
            ConfigRepository.Config config2 = configRepository.getConfig(this.org_host);
            if (this.username == null && (user = config2.getUser()) != null) {
                this.username = user;
            }
            String hostname = config2.getHostname();
            if (hostname != null) {
                this.host = hostname;
            }
            int port2 = config2.getPort();
            if (port2 != -1) {
                this.port = port2;
            }
            checkConfig(config2, "kex");
            checkConfig(config2, "server_host_key");
            checkConfig(config2, "cipher.c2s");
            checkConfig(config2, "cipher.s2c");
            checkConfig(config2, "mac.c2s");
            checkConfig(config2, "mac.s2c");
            checkConfig(config2, "compression.c2s");
            checkConfig(config2, "compression.s2c");
            checkConfig(config2, "compression_level");
            checkConfig(config2, "StrictHostKeyChecking");
            checkConfig(config2, "HashKnownHosts");
            checkConfig(config2, "PreferredAuthentications");
            checkConfig(config2, "MaxAuthTries");
            checkConfig(config2, "ClearAllForwardings");
            String value = config2.getValue("HostKeyAlias");
            if (value != null) {
                setHostKeyAlias(value);
            }
            String value2 = config2.getValue("UserKnownHostsFile");
            if (value2 != null) {
                KnownHosts knownHosts = new KnownHosts(this.jsch);
                knownHosts.setKnownHosts(value2);
                setHostKeyRepository(knownHosts);
            }
            String[] values = config2.getValues("IdentityFile");
            if (values != null) {
                String[] values2 = configRepository.getConfig("").getValues("IdentityFile");
                if (values2 != null) {
                    for (String addIdentity : values2) {
                        this.jsch.addIdentity(addIdentity);
                    }
                } else {
                    values2 = new String[0];
                }
                if (values.length - values2.length > 0) {
                    IdentityRepository.Wrapper wrapper = new IdentityRepository.Wrapper(this.jsch.getIdentityRepository(), true);
                    for (String str : values) {
                        int i10 = 0;
                        while (true) {
                            if (i10 < values2.length) {
                                if (str.equals(values2[i10])) {
                                    str = null;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        if (str != null) {
                            wrapper.add((Identity) IdentityFile.newInstance(str, (String) null, this.jsch));
                        }
                    }
                    setIdentityRepository(wrapper);
                }
            }
            String value3 = config2.getValue("ServerAliveInterval");
            if (value3 != null) {
                try {
                    setServerAliveInterval(Integer.parseInt(value3));
                } catch (NumberFormatException unused) {
                }
            }
            String value4 = config2.getValue("ConnectTimeout");
            if (value4 != null) {
                try {
                    setTimeout(Integer.parseInt(value4));
                } catch (NumberFormatException unused2) {
                }
            }
            String value5 = config2.getValue("MaxAuthTries");
            if (value5 != null) {
                setConfig("MaxAuthTries", value5);
            }
            String value6 = config2.getValue("ClearAllForwardings");
            if (value6 != null) {
                setConfig("ClearAllForwardings", value6);
            }
        }
    }

    private void applyConfigChannel(ChannelSession channelSession) throws JSchException {
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository != null) {
            ConfigRepository.Config config2 = configRepository.getConfig(this.org_host);
            String value = config2.getValue("ForwardAgent");
            if (value != null) {
                channelSession.setAgentForwarding(value.equals("yes"));
            }
            String value2 = config2.getValue("RequestTTY");
            if (value2 != null) {
                channelSession.setPty(value2.equals("yes"));
            }
        }
    }

    static boolean checkCipher(String str) {
        try {
            Cipher cipher = (Cipher) Class.forName(str).newInstance();
            cipher.init(0, new byte[cipher.getBlockSize()], new byte[cipher.getIVSize()]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String[] checkCiphers(String str) {
        String[] strArr = null;
        if (!(str == null || str.length() == 0)) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckCiphers: " + str);
            }
            String config2 = getConfig("cipher.c2s");
            String config3 = getConfig("cipher.s2c");
            Vector vector = new Vector();
            String[] split = Util.split(str, AppInfo.f17638o);
            for (String str2 : split) {
                if (!(config3.indexOf(str2) == -1 && config2.indexOf(str2) == -1) && !checkCipher(getConfig(str2))) {
                    vector.addElement(str2);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i10 = 0; i10 < size; i10++) {
                    JSch.getLogger().log(1, strArr[i10] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private void checkConfig(ConfigRepository.Config config2, String str) {
        String value = config2.getValue(str);
        if (value != null) {
            setConfig(str, value);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void checkHost(java.lang.String r12, int r13, com.jcraft.jsch.KeyExchange r14) throws com.jcraft.jsch.JSchException {
        /*
            r11 = this;
            java.lang.String r0 = "StrictHostKeyChecking"
            java.lang.String r0 = r11.getConfig(r0)
            java.lang.String r1 = r11.hostKeyAlias
            if (r1 == 0) goto L_0x000b
            r12 = r1
        L_0x000b:
            byte[] r1 = r14.getHostKey()
            java.lang.String r2 = r14.getKeyType()
            java.lang.String r3 = r14.getFingerPrint()
            java.lang.String r4 = r11.hostKeyAlias
            if (r4 != 0) goto L_0x0038
            r4 = 22
            if (r13 == r4) goto L_0x0038
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "["
            r4.append(r5)
            r4.append(r12)
            java.lang.String r12 = "]:"
            r4.append(r12)
            r4.append(r13)
            java.lang.String r12 = r4.toString()
        L_0x0038:
            com.jcraft.jsch.HostKeyRepository r13 = r11.getHostKeyRepository()
            java.lang.String r4 = "HashKnownHosts"
            java.lang.String r4 = r11.getConfig(r4)
            java.lang.String r5 = "yes"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0056
            boolean r4 = r13 instanceof com.jcraft.jsch.KnownHosts
            if (r4 == 0) goto L_0x0056
            r4 = r13
            com.jcraft.jsch.KnownHosts r4 = (com.jcraft.jsch.KnownHosts) r4
            com.jcraft.jsch.HostKey r4 = r4.createHashedHostKey(r12, r1)
            goto L_0x005b
        L_0x0056:
            com.jcraft.jsch.HostKey r4 = new com.jcraft.jsch.HostKey
            r4.<init>(r12, r1)
        L_0x005b:
            r11.hostkey = r4
            monitor-enter(r13)
            int r4 = r13.check(r12, r1)     // Catch:{ all -> 0x030c }
            monitor-exit(r13)     // Catch:{ all -> 0x030c }
            java.lang.String r5 = "ask"
            boolean r5 = r0.equals(r5)
            r6 = 2
            r7 = 0
            r8 = 1
            if (r5 != 0) goto L_0x0076
            java.lang.String r5 = "yes"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x011c
        L_0x0076:
            if (r4 != r6) goto L_0x011c
            monitor-enter(r13)
            java.lang.String r5 = r13.getKnownHostsRepositoryID()     // Catch:{ all -> 0x0119 }
            monitor-exit(r13)     // Catch:{ all -> 0x0119 }
            if (r5 != 0) goto L_0x0082
            java.lang.String r5 = "known_hosts"
        L_0x0082:
            com.jcraft.jsch.UserInfo r9 = r11.userinfo
            if (r9 == 0) goto L_0x00f0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "WARNING: REMOTE HOST IDENTIFICATION HAS CHANGED!\nIT IS POSSIBLE THAT SOMEONE IS DOING SOMETHING NASTY!\nSomeone could be eavesdropping on you right now (man-in-the-middle attack)!\nIt is also possible that the "
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = " host key has just been changed.\n"
            r9.append(r10)
            java.lang.String r10 = "The fingerprint for the "
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = " key sent by the remote host "
            r9.append(r10)
            r9.append(r12)
            java.lang.String r10 = " is\n"
            r9.append(r10)
            r9.append(r3)
            java.lang.String r10 = ".\n"
            r9.append(r10)
            java.lang.String r10 = "Please contact your system administrator.\n"
            r9.append(r10)
            java.lang.String r10 = "Add correct host key in "
            r9.append(r10)
            r9.append(r5)
            java.lang.String r5 = " to get rid of this message."
            r9.append(r5)
            java.lang.String r5 = r9.toString()
            java.lang.String r9 = "ask"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L_0x00eb
            com.jcraft.jsch.UserInfo r9 = r11.userinfo
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            java.lang.String r5 = "\nDo you want to delete the old key and insert the new key?"
            r10.append(r5)
            java.lang.String r5 = r10.toString()
            boolean r5 = r9.promptYesNo(r5)
            goto L_0x00f1
        L_0x00eb:
            com.jcraft.jsch.UserInfo r9 = r11.userinfo
            r9.showMessage(r5)
        L_0x00f0:
            r5 = r7
        L_0x00f1:
            if (r5 == 0) goto L_0x0102
            monitor-enter(r13)
            java.lang.String r5 = r14.getKeyAlgorithName()     // Catch:{ all -> 0x00ff }
            r9 = 0
            r13.remove(r12, r5, r9)     // Catch:{ all -> 0x00ff }
            monitor-exit(r13)     // Catch:{ all -> 0x00ff }
            r5 = r8
            goto L_0x011d
        L_0x00ff:
            r12 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x00ff }
            throw r12
        L_0x0102:
            com.jcraft.jsch.JSchException r13 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "HostKey has been changed: "
            r14.append(r0)
            r14.append(r12)
            java.lang.String r12 = r14.toString()
            r13.<init>(r12)
            throw r13
        L_0x0119:
            r12 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x0119 }
            throw r12
        L_0x011c:
            r5 = r7
        L_0x011d:
            java.lang.String r9 = "ask"
            boolean r9 = r0.equals(r9)
            if (r9 != 0) goto L_0x012d
            java.lang.String r9 = "yes"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L_0x01e4
        L_0x012d:
            if (r4 == 0) goto L_0x01e4
            if (r5 != 0) goto L_0x01e4
            java.lang.String r5 = "yes"
            boolean r5 = r0.equals(r5)
            if (r5 != 0) goto L_0x01cb
            com.jcraft.jsch.UserInfo r5 = r11.userinfo
            if (r5 == 0) goto L_0x018b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "The authenticity of host '"
            r9.append(r10)
            java.lang.String r10 = r11.host
            r9.append(r10)
            java.lang.String r10 = "' can't be established.\n"
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = " key fingerprint is "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r3 = ".\n"
            r9.append(r3)
            java.lang.String r3 = "Are you sure you want to continue connecting?"
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            boolean r3 = r5.promptYesNo(r3)
            if (r3 == 0) goto L_0x0172
            r5 = r8
            goto L_0x01e4
        L_0x0172:
            com.jcraft.jsch.JSchException r12 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "reject HostKey: "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x018b:
            com.jcraft.jsch.JSchException r12 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            if (r4 != r8) goto L_0x01b6
            r13.<init>()
            java.lang.String r14 = "UnknownHostKey: "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r14 = ". "
            r13.append(r14)
            r13.append(r2)
            java.lang.String r14 = " key fingerprint is "
            r13.append(r14)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x01b6:
            r13.<init>()
            java.lang.String r14 = "HostKey has been changed: "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x01cb:
            com.jcraft.jsch.JSchException r12 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "reject HostKey: "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x01e4:
            java.lang.String r3 = "no"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x01ef
            if (r8 != r4) goto L_0x01ef
            r5 = r8
        L_0x01ef:
            if (r4 != 0) goto L_0x0296
            java.lang.String r14 = r14.getKeyAlgorithName()
            com.jcraft.jsch.HostKey[] r12 = r13.getHostKey(r12, r14)
            int r14 = r1.length
            byte[] r14 = com.jcraft.jsch.Util.toBase64(r1, r7, r14)
            java.lang.String r14 = com.jcraft.jsch.Util.byte2str(r14)
        L_0x0202:
            int r0 = r12.length
            if (r7 >= r0) goto L_0x0296
            r0 = r12[r4]
            java.lang.String r0 = r0.getKey()
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L_0x0292
            r0 = r12[r7]
            java.lang.String r0 = r0.getMarker()
            java.lang.String r1 = "@revoked"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0292
            com.jcraft.jsch.UserInfo r12 = r11.userinfo
            if (r12 == 0) goto L_0x0250
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "The "
            r13.append(r14)
            r13.append(r2)
            java.lang.String r14 = " host key for "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r14 = " is marked as revoked.\n"
            r13.append(r14)
            java.lang.String r14 = "This could mean that a stolen key is being used to "
            r13.append(r14)
            java.lang.String r14 = "impersonate this host."
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.showMessage(r13)
        L_0x0250:
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            boolean r12 = r12.isEnabled(r8)
            if (r12 == 0) goto L_0x0279
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "Host '"
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r14 = "' has provided revoked key."
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.log(r8, r13)
        L_0x0279:
            com.jcraft.jsch.JSchException r12 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "revoked HostKey: "
            r13.append(r14)
            java.lang.String r14 = r11.host
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x0292:
            int r7 = r7 + 1
            goto L_0x0202
        L_0x0296:
            if (r4 != 0) goto L_0x02c9
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            boolean r12 = r12.isEnabled(r8)
            if (r12 == 0) goto L_0x02c9
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Host '"
            r14.append(r0)
            java.lang.String r0 = r11.host
            r14.append(r0)
            java.lang.String r0 = "' is known and matches the "
            r14.append(r0)
            r14.append(r2)
            java.lang.String r0 = " host key"
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r12.log(r8, r14)
        L_0x02c9:
            if (r5 == 0) goto L_0x02fc
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            boolean r12 = r12.isEnabled(r6)
            if (r12 == 0) goto L_0x02fc
            com.jcraft.jsch.Logger r12 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Permanently added '"
            r14.append(r0)
            java.lang.String r0 = r11.host
            r14.append(r0)
            java.lang.String r0 = "' ("
            r14.append(r0)
            r14.append(r2)
            java.lang.String r0 = ") to the list of known hosts."
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r12.log(r6, r14)
        L_0x02fc:
            if (r5 == 0) goto L_0x030b
            monitor-enter(r13)
            com.jcraft.jsch.HostKey r12 = r11.hostkey     // Catch:{ all -> 0x0308 }
            com.jcraft.jsch.UserInfo r14 = r11.userinfo     // Catch:{ all -> 0x0308 }
            r13.add(r12, r14)     // Catch:{ all -> 0x0308 }
            monitor-exit(r13)     // Catch:{ all -> 0x0308 }
            goto L_0x030b
        L_0x0308:
            r12 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x0308 }
            throw r12
        L_0x030b:
            return
        L_0x030c:
            r12 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x030c }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.checkHost(java.lang.String, int, com.jcraft.jsch.KeyExchange):void");
    }

    static boolean checkKex(Session session, String str) {
        try {
            ((KeyExchange) Class.forName(str).newInstance()).init(session, (byte[]) null, (byte[]) null, (byte[]) null, (byte[]) null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String[] checkKexes(String str) {
        String[] strArr = null;
        if (!(str == null || str.length() == 0)) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckKexes: " + str);
            }
            Vector vector = new Vector();
            String[] split = Util.split(str, AppInfo.f17638o);
            for (int i10 = 0; i10 < split.length; i10++) {
                if (!checkKex(this, getConfig(split[i10]))) {
                    vector.addElement(split[i10]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i11 = 0; i11 < size; i11++) {
                    JSch.getLogger().log(1, strArr[i11] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private String[] checkSignatures(String str) {
        String[] strArr = null;
        if (!(str == null || str.length() == 0)) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckSignatures: " + str);
            }
            Vector vector = new Vector();
            String[] split = Util.split(str, AppInfo.f17638o);
            for (int i10 = 0; i10 < split.length; i10++) {
                try {
                    ((Signature) Class.forName(JSch.getConfig(split[i10])).newInstance()).init();
                } catch (Exception unused) {
                    vector.addElement(split[i10]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i11 = 0; i11 < size; i11++) {
                    JSch.getLogger().log(1, strArr[i11] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private byte[] expandKey(Buffer buffer, byte[] bArr, byte[] bArr2, byte[] bArr3, HASH hash, int i10) throws Exception {
        int blockSize = hash.getBlockSize();
        while (bArr3.length < i10) {
            buffer.reset();
            buffer.putMPInt(bArr);
            buffer.putByte(bArr2);
            buffer.putByte(bArr3);
            hash.update(buffer.buffer, 0, buffer.index);
            byte[] bArr4 = new byte[(bArr3.length + blockSize)];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            System.arraycopy(hash.digest(), 0, bArr4, bArr3.length, blockSize);
            Util.bzero(bArr3);
            bArr3 = bArr4;
        }
        return bArr3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
        r3 = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
        throw new com.jcraft.jsch.JSchException(r3.toString(), r3);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050 A[ExcHandler: NoClassDefFoundError (r3v1 'e' java.lang.NoClassDefFoundError A[CUSTOM_DECLARE]), Splitter:B:12:0x0026] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initDeflater(java.lang.String r3) throws com.jcraft.jsch.JSchException {
        /*
            r2 = this;
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x000c
            r3 = 0
            r2.deflater = r3
            return
        L_0x000c:
            java.lang.String r0 = r2.getConfig(r3)
            if (r0 == 0) goto L_0x005b
            java.lang.String r1 = "zlib"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L_0x0026
            boolean r1 = r2.isAuthed
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = "zlib@openssh.com"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x005b
        L_0x0026:
            java.lang.Class r3 = java.lang.Class.forName(r0)     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            com.jcraft.jsch.Compression r3 = (com.jcraft.jsch.Compression) r3     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            r2.deflater = r3     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            java.lang.String r3 = "compression_level"
            java.lang.String r3 = r2.getConfig(r3)     // Catch:{ Exception -> 0x003d, NoClassDefFoundError -> 0x0050 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ Exception -> 0x003d, NoClassDefFoundError -> 0x0050 }
            goto L_0x003e
        L_0x003d:
            r3 = 6
        L_0x003e:
            com.jcraft.jsch.Compression r0 = r2.deflater     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            r1 = 1
            r0.init(r1, r3)     // Catch:{ NoClassDefFoundError -> 0x0050, Exception -> 0x0045 }
            goto L_0x005b
        L_0x0045:
            r3 = move-exception
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = r3.toString()
            r0.<init>(r1, r3)
            throw r0
        L_0x0050:
            r3 = move-exception
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r1 = r3.toString()
            r0.<init>(r1, r3)
            throw r0
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.initDeflater(java.lang.String):void");
    }

    private void initInflater(String str) throws JSchException {
        if (str.equals("none")) {
            this.inflater = null;
            return;
        }
        String config2 = getConfig(str);
        if (config2 == null) {
            return;
        }
        if (str.equals("zlib") || (this.isAuthed && str.equals("zlib@openssh.com"))) {
            try {
                Compression compression = (Compression) Class.forName(config2).newInstance();
                this.inflater = compression;
                compression.init(0, 0);
            } catch (Exception e10) {
                throw new JSchException(e10.toString(), e10);
            }
        }
    }

    private Forwarding parseForwarding(String str) throws JSchException {
        String[] split = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        if (split.length > 1) {
            Vector vector = new Vector();
            for (int i10 = 0; i10 < split.length; i10++) {
                if (split[i10].length() != 0) {
                    vector.addElement(split[i10].trim());
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            int i11 = 0;
            while (i11 < vector.size()) {
                stringBuffer.append((String) vector.elementAt(i11));
                i11++;
                if (i11 < vector.size()) {
                    stringBuffer.append(":");
                }
            }
            str = stringBuffer.toString();
        }
        Forwarding forwarding = new Forwarding();
        try {
            if (str.lastIndexOf(":") != -1) {
                forwarding.hostport = Integer.parseInt(str.substring(str.lastIndexOf(":") + 1));
                String substring = str.substring(0, str.lastIndexOf(":"));
                if (substring.lastIndexOf(":") != -1) {
                    forwarding.host = substring.substring(substring.lastIndexOf(":") + 1);
                    String substring2 = substring.substring(0, substring.lastIndexOf(":"));
                    String str2 = "127.0.0.1";
                    if (substring2.lastIndexOf(":") != -1) {
                        forwarding.port = Integer.parseInt(substring2.substring(substring2.lastIndexOf(":") + 1));
                        String substring3 = substring2.substring(0, substring2.lastIndexOf(":"));
                        if (substring3.length() == 0 || substring3.equals("*")) {
                            substring3 = "0.0.0.0";
                        }
                        if (!substring3.equals("localhost")) {
                            str2 = substring3;
                        }
                    } else {
                        forwarding.port = Integer.parseInt(substring2);
                    }
                    forwarding.bind_address = str2;
                    return forwarding;
                }
                throw new JSchException("parseForwarding: " + str);
            }
            throw new JSchException("parseForwarding: " + str);
        } catch (NumberFormatException e10) {
            throw new JSchException("parseForwarding: " + e10.toString());
        }
    }

    private KeyExchange receive_kexinit(Buffer buffer) throws Exception {
        int i10 = buffer.getInt();
        if (i10 != buffer.getLength()) {
            buffer.getByte();
            this.I_S = new byte[(buffer.index - 5)];
        } else {
            this.I_S = new byte[((i10 - 1) - buffer.getByte())];
        }
        byte[] bArr = buffer.buffer;
        int i11 = buffer.f27583s;
        byte[] bArr2 = this.I_S;
        System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
        if (!this.in_kex) {
            send_kexinit();
        }
        String[] guess2 = KeyExchange.guess(this.I_S, this.I_C);
        this.guess = guess2;
        if (guess2 == null) {
            throw new JSchException("Algorithm negotiation fail");
        } else if (this.isAuthed || (!guess2[2].equals("none") && !this.guess[3].equals("none"))) {
            try {
                KeyExchange keyExchange = (KeyExchange) Class.forName(getConfig(this.guess[0])).newInstance();
                keyExchange.init(this, this.V_S, this.V_C, this.I_S, this.I_C);
                return keyExchange;
            } catch (Exception e10) {
                throw new JSchException(e10.toString(), e10);
            }
        } else {
            throw new JSchException("NONE Cipher should not be chosen before authentification is successed.");
        }
    }

    private void receive_newkeys(Buffer buffer, KeyExchange keyExchange) throws Exception {
        updateKeys(keyExchange);
        this.in_kex = false;
    }

    private void requestPortForwarding() throws JSchException {
        ConfigRepository configRepository;
        if (!getConfig("ClearAllForwardings").equals("yes") && (configRepository = this.jsch.getConfigRepository()) != null) {
            ConfigRepository.Config config2 = configRepository.getConfig(this.org_host);
            String[] values = config2.getValues("LocalForward");
            if (values != null) {
                for (String portForwardingL : values) {
                    setPortForwardingL(portForwardingL);
                }
            }
            String[] values2 = config2.getValues("RemoteForward");
            if (values2 != null) {
                for (String portForwardingR : values2) {
                    setPortForwardingR(portForwardingR);
                }
            }
        }
    }

    private void send_kexinit() throws Exception {
        if (!this.in_kex) {
            String config2 = getConfig("cipher.c2s");
            String config3 = getConfig("cipher.s2c");
            String[] checkCiphers = checkCiphers(getConfig("CheckCiphers"));
            if (checkCiphers != null && checkCiphers.length > 0) {
                config2 = Util.diffString(config2, checkCiphers);
                config3 = Util.diffString(config3, checkCiphers);
                if (config2 == null || config3 == null) {
                    throw new JSchException("There are not any available ciphers.");
                }
            }
            String config4 = getConfig("kex");
            String[] checkKexes = checkKexes(getConfig("CheckKexes"));
            if (checkKexes == null || checkKexes.length <= 0 || (config4 = Util.diffString(config4, checkKexes)) != null) {
                String config5 = getConfig("server_host_key");
                String[] checkSignatures = checkSignatures(getConfig("CheckSignatures"));
                if (checkSignatures == null || checkSignatures.length <= 0 || (config5 = Util.diffString(config5, checkSignatures)) != null) {
                    this.in_kex = true;
                    this.kex_start_time = System.currentTimeMillis();
                    Buffer buffer = new Buffer();
                    Packet packet2 = new Packet(buffer);
                    packet2.reset();
                    buffer.putByte((byte) 20);
                    synchronized (random) {
                        random.fill(buffer.buffer, buffer.index, 16);
                        buffer.skip(16);
                    }
                    buffer.putString(Util.str2byte(config4));
                    buffer.putString(Util.str2byte(config5));
                    buffer.putString(Util.str2byte(config2));
                    buffer.putString(Util.str2byte(config3));
                    buffer.putString(Util.str2byte(getConfig("mac.c2s")));
                    buffer.putString(Util.str2byte(getConfig("mac.s2c")));
                    buffer.putString(Util.str2byte(getConfig("compression.c2s")));
                    buffer.putString(Util.str2byte(getConfig("compression.s2c")));
                    buffer.putString(Util.str2byte(getConfig("lang.c2s")));
                    buffer.putString(Util.str2byte(getConfig("lang.s2c")));
                    buffer.putByte((byte) 0);
                    buffer.putInt(0);
                    buffer.setOffSet(5);
                    byte[] bArr = new byte[buffer.getLength()];
                    this.I_C = bArr;
                    buffer.getByte(bArr);
                    write(packet2);
                    if (JSch.getLogger().isEnabled(1)) {
                        JSch.getLogger().log(1, "SSH_MSG_KEXINIT sent");
                        return;
                    }
                    return;
                }
                throw new JSchException("There are not any available sig algorithm.");
            }
            throw new JSchException("There are not any available kexes.");
        }
    }

    private void send_newkeys() throws Exception {
        this.packet.reset();
        this.buf.putByte((byte) BinaryMemcacheOpcodes.INCREMENTQ);
        write(this.packet);
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "SSH_MSG_NEWKEYS sent");
        }
    }

    private void start_discard(Buffer buffer, Cipher cipher, MAC mac, int i10, int i11) throws JSchException, IOException {
        if (cipher.isCBC()) {
            if (i10 == 262144 || mac == null) {
                mac = null;
            }
            int i12 = i11 - buffer.index;
            while (i12 > 0) {
                buffer.reset();
                byte[] bArr = buffer.buffer;
                int length = i12 > bArr.length ? bArr.length : i12;
                this.f27606io.getByte(bArr, 0, length);
                if (mac != null) {
                    mac.update(buffer.buffer, 0, length);
                }
                i12 -= length;
            }
            if (mac != null) {
                mac.doFinal(buffer.buffer, 0);
            }
            throw new JSchException("Packet corrupt");
        }
        throw new JSchException("Packet corrupt");
    }

    private void updateKeys(KeyExchange keyExchange) throws Exception {
        byte[] bArr;
        byte[] k10 = keyExchange.getK();
        byte[] h10 = keyExchange.getH();
        HASH hash = keyExchange.getHash();
        if (this.session_id == null) {
            byte[] bArr2 = new byte[h10.length];
            this.session_id = bArr2;
            System.arraycopy(h10, 0, bArr2, 0, h10.length);
        }
        this.buf.reset();
        this.buf.putMPInt(k10);
        this.buf.putByte(h10);
        this.buf.putByte((byte) 65);
        this.buf.putByte(this.session_id);
        Buffer buffer = this.buf;
        hash.update(buffer.buffer, 0, buffer.index);
        this.IVc2s = hash.digest();
        Buffer buffer2 = this.buf;
        int i10 = buffer2.index;
        int length = (i10 - this.session_id.length) - 1;
        byte[] bArr3 = buffer2.buffer;
        bArr3[length] = (byte) (bArr3[length] + 1);
        hash.update(bArr3, 0, i10);
        this.IVs2c = hash.digest();
        Buffer buffer3 = this.buf;
        byte[] bArr4 = buffer3.buffer;
        bArr4[length] = (byte) (bArr4[length] + 1);
        hash.update(bArr4, 0, buffer3.index);
        this.Ec2s = hash.digest();
        Buffer buffer4 = this.buf;
        byte[] bArr5 = buffer4.buffer;
        bArr5[length] = (byte) (bArr5[length] + 1);
        hash.update(bArr5, 0, buffer4.index);
        this.Es2c = hash.digest();
        Buffer buffer5 = this.buf;
        byte[] bArr6 = buffer5.buffer;
        bArr6[length] = (byte) (bArr6[length] + 1);
        hash.update(bArr6, 0, buffer5.index);
        this.MACc2s = hash.digest();
        Buffer buffer6 = this.buf;
        byte[] bArr7 = buffer6.buffer;
        bArr7[length] = (byte) (bArr7[length] + 1);
        hash.update(bArr7, 0, buffer6.index);
        this.MACs2c = hash.digest();
        try {
            this.s2ccipher = (Cipher) Class.forName(getConfig(this.guess[3])).newInstance();
            while (true) {
                int blockSize = this.s2ccipher.getBlockSize();
                bArr = this.Es2c;
                if (blockSize <= bArr.length) {
                    break;
                }
                this.buf.reset();
                this.buf.putMPInt(k10);
                this.buf.putByte(h10);
                this.buf.putByte(this.Es2c);
                Buffer buffer7 = this.buf;
                hash.update(buffer7.buffer, 0, buffer7.index);
                byte[] digest = hash.digest();
                byte[] bArr8 = this.Es2c;
                byte[] bArr9 = new byte[(bArr8.length + digest.length)];
                System.arraycopy(bArr8, 0, bArr9, 0, bArr8.length);
                System.arraycopy(digest, 0, bArr9, this.Es2c.length, digest.length);
                this.Es2c = bArr9;
            }
            this.s2ccipher.init(1, bArr, this.IVs2c);
            this.s2ccipher_size = this.s2ccipher.getIVSize();
            MAC mac = (MAC) Class.forName(getConfig(this.guess[5])).newInstance();
            this.s2cmac = mac;
            byte[] expandKey = expandKey(this.buf, k10, h10, this.MACs2c, hash, mac.getBlockSize());
            this.MACs2c = expandKey;
            this.s2cmac.init(expandKey);
            this.s2cmac_result1 = new byte[this.s2cmac.getBlockSize()];
            this.s2cmac_result2 = new byte[this.s2cmac.getBlockSize()];
            this.c2scipher = (Cipher) Class.forName(getConfig(this.guess[2])).newInstance();
            while (true) {
                int blockSize2 = this.c2scipher.getBlockSize();
                byte[] bArr10 = this.Ec2s;
                if (blockSize2 > bArr10.length) {
                    this.buf.reset();
                    this.buf.putMPInt(k10);
                    this.buf.putByte(h10);
                    this.buf.putByte(this.Ec2s);
                    Buffer buffer8 = this.buf;
                    hash.update(buffer8.buffer, 0, buffer8.index);
                    byte[] digest2 = hash.digest();
                    byte[] bArr11 = this.Ec2s;
                    byte[] bArr12 = new byte[(bArr11.length + digest2.length)];
                    System.arraycopy(bArr11, 0, bArr12, 0, bArr11.length);
                    System.arraycopy(digest2, 0, bArr12, this.Ec2s.length, digest2.length);
                    this.Ec2s = bArr12;
                } else {
                    this.c2scipher.init(0, bArr10, this.IVc2s);
                    this.c2scipher_size = this.c2scipher.getIVSize();
                    MAC mac2 = (MAC) Class.forName(getConfig(this.guess[4])).newInstance();
                    this.c2smac = mac2;
                    byte[] expandKey2 = expandKey(this.buf, k10, h10, this.MACc2s, hash, mac2.getBlockSize());
                    this.MACc2s = expandKey2;
                    this.c2smac.init(expandKey2);
                    initDeflater(this.guess[6]);
                    initInflater(this.guess[7]);
                    return;
                }
            }
        } catch (Exception e10) {
            if (e10 instanceof JSchException) {
                throw e10;
            }
            throw new JSchException(e10.toString(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public void addChannel(Channel channel) {
        channel.setSession(this);
    }

    public void connect() throws JSchException {
        connect(this.timeout);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:266|267|268|269|(1:271)|272|273|274|276|277|(2:279|(2:281|282)(2:283|284))(2:285|286)) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:140|141|(1:143)) */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x035f, code lost:
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(2) != false) goto L_0x0361;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0361, code lost:
        com.jcraft.jsch.JSch.getLogger().log(2, "failed to load " + r13 + " method");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:140:0x0357 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:272:0x05ae */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0381 A[SYNTHETIC, Splitter:B:146:0x0381] */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0572 A[Catch:{ Exception -> 0x05ae }] */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x05b8 A[Catch:{ all -> 0x0566 }] */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x05d6 A[Catch:{ all -> 0x0566 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void connect(int r17) throws com.jcraft.jsch.JSchException {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            boolean r3 = r1.isConnected
            if (r3 != 0) goto L_0x05e1
            com.jcraft.jsch.IO r3 = new com.jcraft.jsch.IO
            r3.<init>()
            r1.f27606io = r3
            com.jcraft.jsch.Random r3 = random
            if (r3 != 0) goto L_0x0032
            java.lang.String r3 = "random"
            java.lang.String r3 = r1.getConfig(r3)     // Catch:{ Exception -> 0x0026 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x0026 }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x0026 }
            com.jcraft.jsch.Random r3 = (com.jcraft.jsch.Random) r3     // Catch:{ Exception -> 0x0026 }
            random = r3     // Catch:{ Exception -> 0x0026 }
            goto L_0x0032
        L_0x0026:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException
            java.lang.String r4 = r2.toString()
            r3.<init>(r4, r2)
            throw r3
        L_0x0032:
            com.jcraft.jsch.Random r3 = random
            com.jcraft.jsch.Packet.setRandom(r3)
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()
            r4 = 1
            boolean r3 = r3.isEnabled(r4)
            if (r3 == 0) goto L_0x0066
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Connecting to "
            r5.append(r6)
            java.lang.String r6 = r1.host
            r5.append(r6)
            java.lang.String r6 = " port "
            r5.append(r6)
            int r6 = r1.port
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.log(r4, r5)
        L_0x0066:
            r3 = 13
            r5 = 3
            r6 = 0
            r7 = 2
            r8 = 0
            com.jcraft.jsch.Proxy r9 = r1.proxy     // Catch:{ Exception -> 0x0569 }
            if (r9 != 0) goto L_0x00b1
            com.jcraft.jsch.SocketFactory r9 = r1.socket_factory     // Catch:{ Exception -> 0x0569 }
            if (r9 != 0) goto L_0x0089
            java.lang.String r9 = r1.host     // Catch:{ Exception -> 0x0569 }
            int r10 = r1.port     // Catch:{ Exception -> 0x0569 }
            java.net.Socket r9 = com.jcraft.jsch.Util.createSocket(r9, r10, r2)     // Catch:{ Exception -> 0x0569 }
            r1.socket = r9     // Catch:{ Exception -> 0x0569 }
            java.io.InputStream r9 = r9.getInputStream()     // Catch:{ Exception -> 0x0569 }
            java.net.Socket r10 = r1.socket     // Catch:{ Exception -> 0x0569 }
            java.io.OutputStream r10 = r10.getOutputStream()     // Catch:{ Exception -> 0x0569 }
            goto L_0x00a1
        L_0x0089:
            java.lang.String r10 = r1.host     // Catch:{ Exception -> 0x0569 }
            int r11 = r1.port     // Catch:{ Exception -> 0x0569 }
            java.net.Socket r9 = r9.createSocket(r10, r11)     // Catch:{ Exception -> 0x0569 }
            r1.socket = r9     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.SocketFactory r10 = r1.socket_factory     // Catch:{ Exception -> 0x0569 }
            java.io.InputStream r9 = r10.getInputStream(r9)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.SocketFactory r10 = r1.socket_factory     // Catch:{ Exception -> 0x0569 }
            java.net.Socket r11 = r1.socket     // Catch:{ Exception -> 0x0569 }
            java.io.OutputStream r10 = r10.getOutputStream(r11)     // Catch:{ Exception -> 0x0569 }
        L_0x00a1:
            java.net.Socket r11 = r1.socket     // Catch:{ Exception -> 0x0569 }
            r11.setTcpNoDelay(r4)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.IO r11 = r1.f27606io     // Catch:{ Exception -> 0x0569 }
            r11.setInputStream(r9)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.IO r9 = r1.f27606io     // Catch:{ Exception -> 0x0569 }
            r9.setOutputStream(r10)     // Catch:{ Exception -> 0x0569 }
            goto L_0x00dc
        L_0x00b1:
            monitor-enter(r9)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Proxy r10 = r1.proxy     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.SocketFactory r11 = r1.socket_factory     // Catch:{ all -> 0x055e }
            java.lang.String r12 = r1.host     // Catch:{ all -> 0x055e }
            int r13 = r1.port     // Catch:{ all -> 0x055e }
            r10.connect(r11, r12, r13, r2)     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.IO r10 = r1.f27606io     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.Proxy r11 = r1.proxy     // Catch:{ all -> 0x055e }
            java.io.InputStream r11 = r11.getInputStream()     // Catch:{ all -> 0x055e }
            r10.setInputStream(r11)     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.IO r10 = r1.f27606io     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.Proxy r11 = r1.proxy     // Catch:{ all -> 0x055e }
            java.io.OutputStream r11 = r11.getOutputStream()     // Catch:{ all -> 0x055e }
            r10.setOutputStream(r11)     // Catch:{ all -> 0x055e }
            com.jcraft.jsch.Proxy r10 = r1.proxy     // Catch:{ all -> 0x055e }
            java.net.Socket r10 = r10.getSocket()     // Catch:{ all -> 0x055e }
            r1.socket = r10     // Catch:{ all -> 0x055e }
            monitor-exit(r9)     // Catch:{ all -> 0x055e }
        L_0x00dc:
            if (r2 <= 0) goto L_0x00e5
            java.net.Socket r9 = r1.socket     // Catch:{ Exception -> 0x0569 }
            if (r9 == 0) goto L_0x00e5
            r9.setSoTimeout(r2)     // Catch:{ Exception -> 0x0569 }
        L_0x00e5:
            r1.isConnected = r4     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            boolean r9 = r9.isEnabled(r4)     // Catch:{ Exception -> 0x0569 }
            if (r9 == 0) goto L_0x00fa
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            java.lang.String r10 = "Connection established"
            r9.log(r4, r10)     // Catch:{ Exception -> 0x0569 }
        L_0x00fa:
            com.jcraft.jsch.JSch r9 = r1.jsch     // Catch:{ Exception -> 0x0569 }
            r9.addSession(r1)     // Catch:{ Exception -> 0x0569 }
            byte[] r9 = r1.V_C     // Catch:{ Exception -> 0x0569 }
            int r10 = r9.length     // Catch:{ Exception -> 0x0569 }
            int r10 = r10 + r4
            byte[] r11 = new byte[r10]     // Catch:{ Exception -> 0x0569 }
            int r12 = r9.length     // Catch:{ Exception -> 0x0569 }
            java.lang.System.arraycopy(r9, r8, r11, r8, r12)     // Catch:{ Exception -> 0x0569 }
            int r9 = r10 + -1
            r12 = 10
            r11[r9] = r12     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.IO r9 = r1.f27606io     // Catch:{ Exception -> 0x0569 }
            r9.put(r11, r8, r10)     // Catch:{ Exception -> 0x0569 }
        L_0x0114:
            r9 = r8
            r10 = r9
        L_0x0116:
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ Exception -> 0x0569 }
            byte[] r11 = r11.buffer     // Catch:{ Exception -> 0x0569 }
            int r11 = r11.length     // Catch:{ Exception -> 0x0569 }
            if (r9 >= r11) goto L_0x0131
            com.jcraft.jsch.IO r10 = r1.f27606io     // Catch:{ Exception -> 0x0569 }
            int r10 = r10.getByte()     // Catch:{ Exception -> 0x0569 }
            if (r10 >= 0) goto L_0x0126
            goto L_0x0131
        L_0x0126:
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ Exception -> 0x0569 }
            byte[] r11 = r11.buffer     // Catch:{ Exception -> 0x0569 }
            byte r13 = (byte) r10     // Catch:{ Exception -> 0x0569 }
            r11[r9] = r13     // Catch:{ Exception -> 0x0569 }
            int r9 = r9 + 1
            if (r10 != r12) goto L_0x0116
        L_0x0131:
            if (r10 < 0) goto L_0x0556
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ Exception -> 0x0569 }
            byte[] r10 = r10.buffer     // Catch:{ Exception -> 0x0569 }
            int r11 = r9 + -1
            byte r11 = r10[r11]     // Catch:{ Exception -> 0x0569 }
            if (r11 != r12) goto L_0x0149
            int r9 = r9 + -1
            if (r9 <= 0) goto L_0x0149
            int r11 = r9 + -1
            byte r11 = r10[r11]     // Catch:{ Exception -> 0x0569 }
            if (r11 != r3) goto L_0x0149
            int r9 = r9 + -1
        L_0x0149:
            if (r9 <= r5) goto L_0x0114
            int r11 = r10.length     // Catch:{ Exception -> 0x0569 }
            if (r9 == r11) goto L_0x0165
            byte r11 = r10[r8]     // Catch:{ Exception -> 0x0569 }
            r13 = 83
            if (r11 != r13) goto L_0x0114
            byte r11 = r10[r4]     // Catch:{ Exception -> 0x0569 }
            if (r11 != r13) goto L_0x0114
            byte r11 = r10[r7]     // Catch:{ Exception -> 0x0569 }
            r13 = 72
            if (r11 != r13) goto L_0x0114
            byte r11 = r10[r5]     // Catch:{ Exception -> 0x0569 }
            r13 = 45
            if (r11 == r13) goto L_0x0165
            goto L_0x0114
        L_0x0165:
            int r11 = r10.length     // Catch:{ Exception -> 0x0569 }
            if (r9 == r11) goto L_0x054e
            r11 = 7
            if (r9 < r11) goto L_0x054e
            r11 = 4
            byte r11 = r10[r11]     // Catch:{ Exception -> 0x0569 }
            r12 = 49
            if (r11 != r12) goto L_0x0179
            r11 = 6
            byte r11 = r10[r11]     // Catch:{ Exception -> 0x0569 }
            r12 = 57
            if (r11 != r12) goto L_0x054e
        L_0x0179:
            byte[] r11 = new byte[r9]     // Catch:{ Exception -> 0x0569 }
            r1.V_S = r11     // Catch:{ Exception -> 0x0569 }
            java.lang.System.arraycopy(r10, r8, r11, r8, r9)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            boolean r9 = r9.isEnabled(r4)     // Catch:{ Exception -> 0x0569 }
            if (r9 == 0) goto L_0x01c6
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0569 }
            r10.<init>()     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = "Remote version string: "
            r10.append(r11)     // Catch:{ Exception -> 0x0569 }
            byte[] r11 = r1.V_S     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = com.jcraft.jsch.Util.byte2str(r11)     // Catch:{ Exception -> 0x0569 }
            r10.append(r11)     // Catch:{ Exception -> 0x0569 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0569 }
            r9.log(r4, r10)     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0569 }
            r10.<init>()     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = "Local version string: "
            r10.append(r11)     // Catch:{ Exception -> 0x0569 }
            byte[] r11 = r1.V_C     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = com.jcraft.jsch.Util.byte2str(r11)     // Catch:{ Exception -> 0x0569 }
            r10.append(r11)     // Catch:{ Exception -> 0x0569 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0569 }
            r9.log(r4, r10)     // Catch:{ Exception -> 0x0569 }
        L_0x01c6:
            r16.send_kexinit()     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r9 = r1.buf     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r9 = r1.read(r9)     // Catch:{ Exception -> 0x0569 }
            r1.buf = r9     // Catch:{ Exception -> 0x0569 }
            byte r9 = r9.getCommand()     // Catch:{ Exception -> 0x0569 }
            r10 = 20
            if (r9 != r10) goto L_0x052a
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            boolean r9 = r9.isEnabled(r4)     // Catch:{ Exception -> 0x0569 }
            if (r9 == 0) goto L_0x01ec
            com.jcraft.jsch.Logger r9 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            java.lang.String r10 = "SSH_MSG_KEXINIT received"
            r9.log(r4, r10)     // Catch:{ Exception -> 0x0569 }
        L_0x01ec:
            com.jcraft.jsch.Buffer r9 = r1.buf     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.KeyExchange r9 = r1.receive_kexinit(r9)     // Catch:{ Exception -> 0x0569 }
        L_0x01f2:
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r10 = r1.read(r10)     // Catch:{ Exception -> 0x0569 }
            r1.buf = r10     // Catch:{ Exception -> 0x0569 }
            int r10 = r9.getState()     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r11 = r1.buf     // Catch:{ Exception -> 0x0569 }
            byte r11 = r11.getCommand()     // Catch:{ Exception -> 0x0569 }
            if (r10 != r11) goto L_0x050a
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0569 }
            r1.kex_start_time = r10     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ Exception -> 0x0569 }
            boolean r10 = r9.next(r10)     // Catch:{ Exception -> 0x0569 }
            if (r10 == 0) goto L_0x04f0
            int r10 = r9.getState()     // Catch:{ Exception -> 0x0569 }
            if (r10 != 0) goto L_0x01f2
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ JSchException -> 0x04e6 }
            r1.in_prompt = r4     // Catch:{ JSchException -> 0x04e6 }
            java.lang.String r12 = r1.host     // Catch:{ JSchException -> 0x04e6 }
            int r13 = r1.port     // Catch:{ JSchException -> 0x04e6 }
            r1.checkHost(r12, r13, r9)     // Catch:{ JSchException -> 0x04e6 }
            r1.in_prompt = r8     // Catch:{ JSchException -> 0x04e6 }
            long r12 = r1.kex_start_time     // Catch:{ JSchException -> 0x04e6 }
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ JSchException -> 0x04e6 }
            long r14 = r14 - r10
            long r12 = r12 + r14
            r1.kex_start_time = r12     // Catch:{ JSchException -> 0x04e6 }
            r16.send_newkeys()     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ Exception -> 0x0569 }
            com.jcraft.jsch.Buffer r10 = r1.read(r10)     // Catch:{ Exception -> 0x0569 }
            r1.buf = r10     // Catch:{ Exception -> 0x0569 }
            byte r10 = r10.getCommand()     // Catch:{ Exception -> 0x0569 }
            r11 = 21
            if (r10 != r11) goto L_0x04c6
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            boolean r10 = r10.isEnabled(r4)     // Catch:{ Exception -> 0x0569 }
            if (r10 == 0) goto L_0x0259
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = "SSH_MSG_NEWKEYS received"
            r10.log(r4, r11)     // Catch:{ Exception -> 0x0569 }
        L_0x0259:
            com.jcraft.jsch.Buffer r10 = r1.buf     // Catch:{ Exception -> 0x0569 }
            r1.receive_newkeys(r10, r9)     // Catch:{ Exception -> 0x0569 }
            java.lang.String r9 = "MaxAuthTries"
            java.lang.String r9 = r1.getConfig(r9)     // Catch:{ NumberFormatException -> 0x04a7 }
            if (r9 == 0) goto L_0x026c
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x04a7 }
            r1.max_auth_tries = r9     // Catch:{ NumberFormatException -> 0x04a7 }
        L_0x026c:
            java.lang.String r9 = "userauth.none"
            java.lang.String r9 = r1.getConfig(r9)     // Catch:{ Exception -> 0x049b }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ Exception -> 0x049b }
            java.lang.Object r9 = r9.newInstance()     // Catch:{ Exception -> 0x049b }
            com.jcraft.jsch.UserAuth r9 = (com.jcraft.jsch.UserAuth) r9     // Catch:{ Exception -> 0x049b }
            boolean r10 = r9.start(r1)     // Catch:{ Exception -> 0x0569 }
            java.lang.String r11 = "PreferredAuthentications"
            java.lang.String r11 = r1.getConfig(r11)     // Catch:{ Exception -> 0x0569 }
            java.lang.String r12 = ","
            java.lang.String[] r12 = com.jcraft.jsch.Util.split(r11, r12)     // Catch:{ Exception -> 0x0569 }
            if (r10 != 0) goto L_0x029b
            com.jcraft.jsch.UserAuthNone r9 = (com.jcraft.jsch.UserAuthNone) r9     // Catch:{ Exception -> 0x0569 }
            java.lang.String r9 = r9.getMethods()     // Catch:{ Exception -> 0x0569 }
            if (r9 == 0) goto L_0x029c
            java.lang.String r11 = r9.toLowerCase()     // Catch:{ Exception -> 0x0569 }
            goto L_0x029c
        L_0x029b:
            r11 = r6
        L_0x029c:
            java.lang.String r9 = ","
            java.lang.String[] r9 = com.jcraft.jsch.Util.split(r11, r9)     // Catch:{ Exception -> 0x0569 }
            r13 = r8
            r14 = r13
        L_0x02a4:
            if (r10 != 0) goto L_0x0405
            if (r12 == 0) goto L_0x0405
            int r15 = r12.length     // Catch:{ Exception -> 0x0569 }
            if (r13 >= r15) goto L_0x0405
            int r15 = r13 + 1
            r13 = r12[r13]     // Catch:{ Exception -> 0x0569 }
            r5 = r8
        L_0x02b0:
            int r3 = r9.length     // Catch:{ Exception -> 0x0569 }
            if (r5 >= r3) goto L_0x02c0
            r3 = r9[r5]     // Catch:{ Exception -> 0x0569 }
            boolean r3 = r3.equals(r13)     // Catch:{ Exception -> 0x0569 }
            if (r3 == 0) goto L_0x02bd
            r3 = r4
            goto L_0x02c1
        L_0x02bd:
            int r5 = r5 + 1
            goto L_0x02b0
        L_0x02c0:
            r3 = r8
        L_0x02c1:
            if (r3 != 0) goto L_0x02c8
            r13 = r15
            r3 = 13
            r5 = 3
            goto L_0x02a4
        L_0x02c8:
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0569 }
            boolean r3 = r3.isEnabled(r4)     // Catch:{ Exception -> 0x0569 }
            if (r3 == 0) goto L_0x0320
            java.lang.String r3 = "Authentications that can continue: "
            int r5 = r15 + -1
        L_0x02d6:
            int r8 = r12.length     // Catch:{ Exception -> 0x0562 }
            if (r5 >= r8) goto L_0x0301
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r8.<init>()     // Catch:{ Exception -> 0x0562 }
            r8.append(r3)     // Catch:{ Exception -> 0x0562 }
            r3 = r12[r5]     // Catch:{ Exception -> 0x0562 }
            r8.append(r3)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r8.toString()     // Catch:{ Exception -> 0x0562 }
            int r5 = r5 + 1
            int r8 = r12.length     // Catch:{ Exception -> 0x0562 }
            if (r5 >= r8) goto L_0x02d6
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r8.<init>()     // Catch:{ Exception -> 0x0562 }
            r8.append(r3)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = ","
            r8.append(r3)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r8.toString()     // Catch:{ Exception -> 0x0562 }
            goto L_0x02d6
        L_0x0301:
            com.jcraft.jsch.Logger r5 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            r5.log(r4, r3)     // Catch:{ Exception -> 0x0562 }
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r5.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r8 = "Next authentication method: "
            r5.append(r8)     // Catch:{ Exception -> 0x0562 }
            r5.append(r13)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0562 }
            r3.log(r4, r5)     // Catch:{ Exception -> 0x0562 }
        L_0x0320:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0357 }
            r3.<init>()     // Catch:{ Exception -> 0x0357 }
            java.lang.String r5 = "userauth."
            r3.append(r5)     // Catch:{ Exception -> 0x0357 }
            r3.append(r13)     // Catch:{ Exception -> 0x0357 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0357 }
            java.lang.String r3 = r1.getConfig(r3)     // Catch:{ Exception -> 0x0357 }
            if (r3 == 0) goto L_0x037e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0357 }
            r3.<init>()     // Catch:{ Exception -> 0x0357 }
            java.lang.String r5 = "userauth."
            r3.append(r5)     // Catch:{ Exception -> 0x0357 }
            r3.append(r13)     // Catch:{ Exception -> 0x0357 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0357 }
            java.lang.String r3 = r1.getConfig(r3)     // Catch:{ Exception -> 0x0357 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x0357 }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x0357 }
            com.jcraft.jsch.UserAuth r3 = (com.jcraft.jsch.UserAuth) r3     // Catch:{ Exception -> 0x0357 }
            goto L_0x037f
        L_0x0357:
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            boolean r3 = r3.isEnabled(r7)     // Catch:{ Exception -> 0x0562 }
            if (r3 == 0) goto L_0x037e
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r5.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r8 = "failed to load "
            r5.append(r8)     // Catch:{ Exception -> 0x0562 }
            r5.append(r13)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r8 = " method"
            r5.append(r8)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0562 }
            r3.log(r7, r5)     // Catch:{ Exception -> 0x0562 }
        L_0x037e:
            r3 = r6
        L_0x037f:
            if (r3 == 0) goto L_0x03fe
            boolean r10 = r3.start(r1)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            if (r10 == 0) goto L_0x03ae
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            boolean r3 = r3.isEnabled(r4)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            if (r3 == 0) goto L_0x03ae
            com.jcraft.jsch.Logger r3 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            r5.<init>()     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            java.lang.String r8 = "Authentication succeeded ("
            r5.append(r8)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            r5.append(r13)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            java.lang.String r8 = ")."
            r5.append(r8)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
            r3.log(r4, r5)     // Catch:{ JSchAuthCancelException -> 0x03fd, JSchPartialAuthException -> 0x03e0, RuntimeException -> 0x03dd, JSchException -> 0x03da, Exception -> 0x03b0 }
        L_0x03ae:
            r14 = 0
            goto L_0x03fe
        L_0x03b0:
            r0 = move-exception
            r3 = r0
            com.jcraft.jsch.Logger r5 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            boolean r5 = r5.isEnabled(r7)     // Catch:{ Exception -> 0x0562 }
            if (r5 == 0) goto L_0x03d8
            com.jcraft.jsch.Logger r5 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r8.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r9 = "an exception during authentication\n"
            r8.append(r9)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r8.append(r3)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r8.toString()     // Catch:{ Exception -> 0x0562 }
            r5.log(r7, r3)     // Catch:{ Exception -> 0x0562 }
        L_0x03d8:
            r14 = 0
            goto L_0x0405
        L_0x03da:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x03dd:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x03e0:
            r0 = move-exception
            r3 = r0
            java.lang.String r3 = r3.getMethods()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = ","
            java.lang.String[] r9 = com.jcraft.jsch.Util.split(r3, r5)     // Catch:{ Exception -> 0x0562 }
            boolean r5 = r11.equals(r3)     // Catch:{ Exception -> 0x0562 }
            if (r5 != 0) goto L_0x03f4
            r13 = 0
            goto L_0x03f5
        L_0x03f4:
            r13 = r15
        L_0x03f5:
            r11 = r3
            r3 = 13
            r5 = 3
            r8 = 0
            r14 = 0
            goto L_0x02a4
        L_0x03fd:
            r14 = r4
        L_0x03fe:
            r13 = r15
            r3 = 13
            r5 = 3
            r8 = 0
            goto L_0x02a4
        L_0x0405:
            if (r10 != 0) goto L_0x0443
            int r2 = r1.auth_failures     // Catch:{ Exception -> 0x0562 }
            int r3 = r1.max_auth_tries     // Catch:{ Exception -> 0x0562 }
            if (r2 < r3) goto L_0x0431
            com.jcraft.jsch.Logger r2 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            boolean r2 = r2.isEnabled(r4)     // Catch:{ Exception -> 0x0562 }
            if (r2 == 0) goto L_0x0431
            com.jcraft.jsch.Logger r2 = com.jcraft.jsch.JSch.getLogger()     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r3.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = "Login trials exceeds "
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            int r5 = r1.max_auth_tries     // Catch:{ Exception -> 0x0562 }
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r2.log(r4, r3)     // Catch:{ Exception -> 0x0562 }
        L_0x0431:
            if (r14 == 0) goto L_0x043b
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = "Auth cancel"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x043b:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = "Auth fail"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x0443:
            java.net.Socket r3 = r1.socket     // Catch:{ Exception -> 0x0562 }
            if (r3 == 0) goto L_0x0452
            if (r2 > 0) goto L_0x044d
            int r2 = r1.timeout     // Catch:{ Exception -> 0x0562 }
            if (r2 <= 0) goto L_0x0452
        L_0x044d:
            int r2 = r1.timeout     // Catch:{ Exception -> 0x0562 }
            r3.setSoTimeout(r2)     // Catch:{ Exception -> 0x0562 }
        L_0x0452:
            r1.isAuthed = r4     // Catch:{ Exception -> 0x0562 }
            java.lang.Object r2 = r1.lock     // Catch:{ Exception -> 0x0562 }
            monitor-enter(r2)     // Catch:{ Exception -> 0x0562 }
            boolean r3 = r1.isConnected     // Catch:{ all -> 0x0497 }
            if (r3 == 0) goto L_0x048e
            java.lang.Thread r3 = new java.lang.Thread     // Catch:{ all -> 0x0497 }
            r3.<init>(r1)     // Catch:{ all -> 0x0497 }
            r1.connectThread = r3     // Catch:{ all -> 0x0497 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0497 }
            r5.<init>()     // Catch:{ all -> 0x0497 }
            java.lang.String r8 = "Connect thread "
            r5.append(r8)     // Catch:{ all -> 0x0497 }
            java.lang.String r8 = r1.host     // Catch:{ all -> 0x0497 }
            r5.append(r8)     // Catch:{ all -> 0x0497 }
            java.lang.String r8 = " session"
            r5.append(r8)     // Catch:{ all -> 0x0497 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0497 }
            r3.setName(r5)     // Catch:{ all -> 0x0497 }
            boolean r3 = r1.daemon_thread     // Catch:{ all -> 0x0497 }
            if (r3 == 0) goto L_0x0486
            java.lang.Thread r5 = r1.connectThread     // Catch:{ all -> 0x0497 }
            r5.setDaemon(r3)     // Catch:{ all -> 0x0497 }
        L_0x0486:
            java.lang.Thread r3 = r1.connectThread     // Catch:{ all -> 0x0497 }
            r3.start()     // Catch:{ all -> 0x0497 }
            r16.requestPortForwarding()     // Catch:{ all -> 0x0497 }
        L_0x048e:
            monitor-exit(r2)     // Catch:{ all -> 0x0497 }
            byte[] r2 = r1.password
            com.jcraft.jsch.Util.bzero(r2)
            r1.password = r6
            return
        L_0x0497:
            r0 = move-exception
            r3 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x0497 }
            throw r3     // Catch:{ Exception -> 0x0562 }
        L_0x049b:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = r2.toString()     // Catch:{ Exception -> 0x0562 }
            r3.<init>(r5, r2)     // Catch:{ Exception -> 0x0562 }
            throw r3     // Catch:{ Exception -> 0x0562 }
        L_0x04a7:
            r0 = move-exception
            r2 = r0
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r5.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r8 = "MaxAuthTries: "
            r5.append(r8)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r8 = "MaxAuthTries"
            java.lang.String r8 = r1.getConfig(r8)     // Catch:{ Exception -> 0x0562 }
            r5.append(r8)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0562 }
            r3.<init>(r5, r2)     // Catch:{ Exception -> 0x0562 }
            throw r3     // Catch:{ Exception -> 0x0562 }
        L_0x04c6:
            r2 = r8
            r1.in_kex = r2     // Catch:{ Exception -> 0x054a }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r3.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = "invalid protocol(newkyes): "
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ Exception -> 0x0562 }
            byte r5 = r5.getCommand()     // Catch:{ Exception -> 0x0562 }
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x04e6:
            r0 = move-exception
            r2 = r0
            r3 = r8
            r1.in_kex = r3     // Catch:{ Exception -> 0x04ee }
            r1.in_prompt = r3     // Catch:{ Exception -> 0x04ee }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x04ee:
            r0 = move-exception
            goto L_0x054c
        L_0x04f0:
            r2 = r8
            r1.in_kex = r2     // Catch:{ Exception -> 0x054a }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r3.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = "verify: "
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            r3.append(r10)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x050a:
            r2 = r8
            r1.in_kex = r2     // Catch:{ Exception -> 0x054a }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r3.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = "invalid protocol(kex): "
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ Exception -> 0x0562 }
            byte r5 = r5.getCommand()     // Catch:{ Exception -> 0x0562 }
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x052a:
            r2 = r8
            r1.in_kex = r2     // Catch:{ Exception -> 0x054a }
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0562 }
            r3.<init>()     // Catch:{ Exception -> 0x0562 }
            java.lang.String r5 = "invalid protocol: "
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ Exception -> 0x0562 }
            byte r5 = r5.getCommand()     // Catch:{ Exception -> 0x0562 }
            r3.append(r5)     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0562 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x054a:
            r0 = move-exception
            r3 = r2
        L_0x054c:
            r2 = r0
            goto L_0x056c
        L_0x054e:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = "invalid server's version string"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x0556:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0562 }
            java.lang.String r3 = "connection is closed by foreign host"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0562 }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x055e:
            r0 = move-exception
            r2 = r0
            monitor-exit(r9)     // Catch:{ all -> 0x055e }
            throw r2     // Catch:{ Exception -> 0x0562 }
        L_0x0562:
            r0 = move-exception
            r2 = r0
            r3 = 0
            goto L_0x056c
        L_0x0566:
            r0 = move-exception
            r2 = r0
            goto L_0x05d9
        L_0x0569:
            r0 = move-exception
            r2 = r0
            r3 = r8
        L_0x056c:
            r1.in_kex = r3     // Catch:{ all -> 0x0566 }
            boolean r3 = r1.isConnected     // Catch:{ Exception -> 0x05ae }
            if (r3 == 0) goto L_0x05ae
            java.lang.String r3 = r2.toString()     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Packet r5 = r1.packet     // Catch:{ Exception -> 0x05ae }
            r5.reset()     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ Exception -> 0x05ae }
            int r8 = r3.length()     // Catch:{ Exception -> 0x05ae }
            r9 = 13
            int r8 = r8 + r9
            int r8 = r8 + r7
            int r8 = r8 + 128
            r5.checkFreeSize(r8)     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Buffer r5 = r1.buf     // Catch:{ Exception -> 0x05ae }
            r5.putByte((byte) r4)     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Buffer r4 = r1.buf     // Catch:{ Exception -> 0x05ae }
            r5 = 3
            r4.putInt(r5)     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Buffer r4 = r1.buf     // Catch:{ Exception -> 0x05ae }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r3)     // Catch:{ Exception -> 0x05ae }
            r4.putString(r3)     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Buffer r3 = r1.buf     // Catch:{ Exception -> 0x05ae }
            java.lang.String r4 = "en"
            byte[] r4 = com.jcraft.jsch.Util.str2byte(r4)     // Catch:{ Exception -> 0x05ae }
            r3.putString(r4)     // Catch:{ Exception -> 0x05ae }
            com.jcraft.jsch.Packet r3 = r1.packet     // Catch:{ Exception -> 0x05ae }
            r1.write(r3)     // Catch:{ Exception -> 0x05ae }
        L_0x05ae:
            r16.disconnect()     // Catch:{ Exception -> 0x05b1 }
        L_0x05b1:
            r3 = 0
            r1.isConnected = r3     // Catch:{ all -> 0x0566 }
            boolean r3 = r2 instanceof java.lang.RuntimeException     // Catch:{ all -> 0x0566 }
            if (r3 != 0) goto L_0x05d6
            boolean r3 = r2 instanceof com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0566 }
            if (r3 == 0) goto L_0x05bf
            com.jcraft.jsch.JSchException r2 = (com.jcraft.jsch.JSchException) r2     // Catch:{ all -> 0x0566 }
            throw r2     // Catch:{ all -> 0x0566 }
        L_0x05bf:
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0566 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0566 }
            r4.<init>()     // Catch:{ all -> 0x0566 }
            java.lang.String r5 = "Session.connect: "
            r4.append(r5)     // Catch:{ all -> 0x0566 }
            r4.append(r2)     // Catch:{ all -> 0x0566 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x0566 }
            r3.<init>(r2)     // Catch:{ all -> 0x0566 }
            throw r3     // Catch:{ all -> 0x0566 }
        L_0x05d6:
            java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2     // Catch:{ all -> 0x0566 }
            throw r2     // Catch:{ all -> 0x0566 }
        L_0x05d9:
            byte[] r3 = r1.password
            com.jcraft.jsch.Util.bzero(r3)
            r1.password = r6
            throw r2
        L_0x05e1:
            com.jcraft.jsch.JSchException r2 = new com.jcraft.jsch.JSchException
            java.lang.String r3 = "session is already connected"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.connect(int):void");
    }

    public void delPortForwardingL(int i10) throws JSchException {
        delPortForwardingL("127.0.0.1", i10);
    }

    public void delPortForwardingL(String str, int i10) throws JSchException {
        PortWatcher.delPort(this, str, i10);
    }

    public void delPortForwardingR(int i10) throws JSchException {
        delPortForwardingR((String) null, i10);
    }

    public void delPortForwardingR(String str, int i10) throws JSchException {
        ChannelForwardedTCPIP.delPort(this, str, i10);
    }

    public void disconnect() {
        if (this.isConnected) {
            if (JSch.getLogger().isEnabled(1)) {
                Logger logger = JSch.getLogger();
                logger.log(1, "Disconnecting from " + this.host + " port " + this.port);
            }
            Channel.disconnect(this);
            this.isConnected = false;
            PortWatcher.delPort(this);
            ChannelForwardedTCPIP.delPort(this);
            ChannelX11.removeFakedCookie(this);
            synchronized (this.lock) {
                if (this.connectThread != null) {
                    Thread.yield();
                    this.connectThread.interrupt();
                    this.connectThread = null;
                }
            }
            this.thread = null;
            try {
                IO io2 = this.f27606io;
                if (io2 != null) {
                    InputStream inputStream = io2.f27601in;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    OutputStream outputStream = this.f27606io.out;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    OutputStream outputStream2 = this.f27606io.out_ext;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                }
                Proxy proxy2 = this.proxy;
                if (proxy2 == null) {
                    Socket socket2 = this.socket;
                    if (socket2 != null) {
                        socket2.close();
                    }
                } else {
                    synchronized (proxy2) {
                        this.proxy.close();
                    }
                    this.proxy = null;
                }
            } catch (Exception unused) {
            }
            this.f27606io = null;
            this.socket = null;
            this.jsch.removeSession(this);
        }
    }

    public void encode(Packet packet2) throws Exception {
        Compression compression = this.deflater;
        if (compression != null) {
            int[] iArr = this.compress_len;
            Buffer buffer = packet2.buffer;
            iArr[0] = buffer.index;
            buffer.buffer = compression.compress(buffer.buffer, 5, iArr);
            packet2.buffer.index = this.compress_len[0];
        }
        if (this.c2scipher != null) {
            packet2.padding(this.c2scipher_size);
            byte b10 = packet2.buffer.buffer[4];
            synchronized (random) {
                Random random2 = random;
                Buffer buffer2 = packet2.buffer;
                random2.fill(buffer2.buffer, buffer2.index - b10, b10);
            }
        } else {
            packet2.padding(8);
        }
        MAC mac = this.c2smac;
        if (mac != null) {
            mac.update(this.seqo);
            MAC mac2 = this.c2smac;
            Buffer buffer3 = packet2.buffer;
            mac2.update(buffer3.buffer, 0, buffer3.index);
            MAC mac3 = this.c2smac;
            Buffer buffer4 = packet2.buffer;
            mac3.doFinal(buffer4.buffer, buffer4.index);
        }
        Cipher cipher = this.c2scipher;
        if (cipher != null) {
            Buffer buffer5 = packet2.buffer;
            byte[] bArr = buffer5.buffer;
            cipher.update(bArr, 0, buffer5.index, bArr, 0);
        }
        MAC mac4 = this.c2smac;
        if (mac4 != null) {
            packet2.buffer.skip(mac4.getBlockSize());
        }
    }

    public String getClientVersion() {
        return Util.byte2str(this.V_C);
    }

    public String getConfig(String str) {
        Hashtable hashtable = this.config;
        if (hashtable != null) {
            Object obj = hashtable.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        String config2 = JSch.getConfig(str);
        if (config2 instanceof String) {
            return config2;
        }
        return null;
    }

    public String getHost() {
        return this.host;
    }

    public HostKey getHostKey() {
        return this.hostkey;
    }

    public String getHostKeyAlias() {
        return this.hostKeyAlias;
    }

    public HostKeyRepository getHostKeyRepository() {
        HostKeyRepository hostKeyRepository = this.hostkeyRepository;
        return hostKeyRepository == null ? this.jsch.getHostKeyRepository() : hostKeyRepository;
    }

    /* access modifiers changed from: package-private */
    public IdentityRepository getIdentityRepository() {
        IdentityRepository identityRepository2 = this.identityRepository;
        return identityRepository2 == null ? this.jsch.getIdentityRepository() : identityRepository2;
    }

    public int getPort() {
        return this.port;
    }

    public String[] getPortForwardingL() throws JSchException {
        return PortWatcher.getPortForwarding(this);
    }

    public String[] getPortForwardingR() throws JSchException {
        return ChannelForwardedTCPIP.getPortForwarding(this);
    }

    public int getServerAliveCountMax() {
        return this.serverAliveCountMax;
    }

    public int getServerAliveInterval() {
        return this.serverAliveInterval;
    }

    public String getServerVersion() {
        return Util.byte2str(this.V_S);
    }

    /* access modifiers changed from: package-private */
    public byte[] getSessionId() {
        return this.session_id;
    }

    public Channel getStreamForwarder(String str, int i10) throws JSchException {
        ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
        channelDirectTCPIP.init();
        addChannel(channelDirectTCPIP);
        channelDirectTCPIP.setHost(str);
        channelDirectTCPIP.setPort(i10);
        return channelDirectTCPIP;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public UserInfo getUserInfo() {
        return this.userinfo;
    }

    public String getUserName() {
        return this.username;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void noMoreSessionChannels() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet2 = new Packet(buffer);
        packet2.reset();
        buffer.putByte((byte) 80);
        buffer.putString(nomoresessions);
        buffer.putByte((byte) 0);
        write(packet2);
    }

    public Channel openChannel(String str) throws JSchException {
        if (this.isConnected) {
            try {
                Channel channel = Channel.getChannel(str);
                addChannel(channel);
                channel.init();
                if (channel instanceof ChannelSession) {
                    applyConfigChannel((ChannelSession) channel);
                }
                return channel;
            } catch (Exception unused) {
                return null;
            }
        } else {
            throw new JSchException("session is down");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01e2 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.jcraft.jsch.Buffer read(com.jcraft.jsch.Buffer r22) throws java.lang.Exception {
        /*
            r21 = this;
            r6 = r21
            r7 = r22
        L_0x0004:
            r22.reset()
            com.jcraft.jsch.IO r0 = r6.f27606io
            byte[] r1 = r7.buffer
            int r2 = r7.index
            int r3 = r6.s2ccipher_size
            r0.getByte(r1, r2, r3)
            int r0 = r7.index
            int r11 = r6.s2ccipher_size
            int r0 = r0 + r11
            r7.index = r0
            com.jcraft.jsch.Cipher r8 = r6.s2ccipher
            if (r8 == 0) goto L_0x0025
            byte[] r12 = r7.buffer
            r10 = 0
            r13 = 0
            r9 = r12
            r8.update(r9, r10, r11, r12, r13)
        L_0x0025:
            byte[] r0 = r7.buffer
            r8 = 0
            byte r1 = r0[r8]
            int r1 = r1 << 24
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r2
            r9 = 1
            byte r2 = r0[r9]
            int r2 = r2 << 16
            r3 = 16711680(0xff0000, float:2.3418052E-38)
            r2 = r2 & r3
            r1 = r1 | r2
            r10 = 2
            byte r2 = r0[r10]
            int r2 = r2 << 8
            r3 = 65280(0xff00, float:9.1477E-41)
            r2 = r2 & r3
            r1 = r1 | r2
            r11 = 3
            byte r0 = r0[r11]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r12 = r1 | r0
            r13 = 262144(0x40000, float:3.67342E-40)
            r14 = 5
            if (r12 < r14) goto L_0x0050
            if (r12 <= r13) goto L_0x005e
        L_0x0050:
            com.jcraft.jsch.Cipher r2 = r6.s2ccipher
            com.jcraft.jsch.MAC r3 = r6.s2cmac
            r5 = 262144(0x40000, float:3.67342E-40)
            r0 = r21
            r1 = r22
            r4 = r12
            r0.start_discard(r1, r2, r3, r4, r5)
        L_0x005e:
            int r0 = r12 + 4
            int r1 = r6.s2ccipher_size
            int r15 = r0 - r1
            int r0 = r7.index
            int r1 = r0 + r15
            byte[] r2 = r7.buffer
            int r3 = r2.length
            if (r1 <= r3) goto L_0x0076
            int r1 = r0 + r15
            byte[] r1 = new byte[r1]
            java.lang.System.arraycopy(r2, r8, r1, r8, r0)
            r7.buffer = r1
        L_0x0076:
            int r0 = r6.s2ccipher_size
            int r0 = r15 % r0
            r5 = 4
            if (r0 == 0) goto L_0x00b3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Bad packet length "
            r0.append(r1)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            boolean r1 = r1.isEnabled(r5)
            if (r1 == 0) goto L_0x009f
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            r1.log(r5, r0)
        L_0x009f:
            com.jcraft.jsch.Cipher r2 = r6.s2ccipher
            com.jcraft.jsch.MAC r3 = r6.s2cmac
            int r0 = r6.s2ccipher_size
            int r16 = r13 - r0
            r0 = r21
            r1 = r22
            r4 = r12
            r11 = r5
            r5 = r16
            r0.start_discard(r1, r2, r3, r4, r5)
            goto L_0x00b4
        L_0x00b3:
            r11 = r5
        L_0x00b4:
            if (r15 <= 0) goto L_0x00dc
            com.jcraft.jsch.IO r0 = r6.f27606io
            byte[] r1 = r7.buffer
            int r2 = r7.index
            r0.getByte(r1, r2, r15)
            int r0 = r7.index
            int r0 = r0 + r15
            r7.index = r0
            com.jcraft.jsch.Cipher r0 = r6.s2ccipher
            if (r0 == 0) goto L_0x00dc
            byte[] r1 = r7.buffer
            int r2 = r6.s2ccipher_size
            r3 = r15
            r15 = r0
            r16 = r1
            r17 = r2
            r18 = r3
            r19 = r1
            r20 = r2
            r15.update(r16, r17, r18, r19, r20)
            goto L_0x00dd
        L_0x00dc:
            r3 = r15
        L_0x00dd:
            com.jcraft.jsch.MAC r0 = r6.s2cmac
            if (r0 == 0) goto L_0x0123
            int r1 = r6.seqi
            r0.update(r1)
            com.jcraft.jsch.MAC r0 = r6.s2cmac
            byte[] r1 = r7.buffer
            int r2 = r7.index
            r0.update(r1, r8, r2)
            com.jcraft.jsch.MAC r0 = r6.s2cmac
            byte[] r1 = r6.s2cmac_result1
            r0.doFinal(r1, r8)
            com.jcraft.jsch.IO r0 = r6.f27606io
            byte[] r1 = r6.s2cmac_result2
            int r2 = r1.length
            r0.getByte(r1, r8, r2)
            byte[] r0 = r6.s2cmac_result1
            byte[] r1 = r6.s2cmac_result2
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 != 0) goto L_0x0123
            if (r3 > r13) goto L_0x011b
            com.jcraft.jsch.Cipher r2 = r6.s2ccipher
            com.jcraft.jsch.MAC r4 = r6.s2cmac
            int r5 = r13 - r3
            r0 = r21
            r1 = r22
            r3 = r4
            r4 = r12
            r0.start_discard(r1, r2, r3, r4, r5)
            goto L_0x0004
        L_0x011b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "MAC Error"
            r0.<init>(r1)
            throw r0
        L_0x0123:
            int r0 = r6.seqi
            int r0 = r0 + r9
            r6.seqi = r0
            com.jcraft.jsch.Compression r0 = r6.inflater
            if (r0 == 0) goto L_0x0151
            byte[] r1 = r7.buffer
            byte r2 = r1[r11]
            int[] r3 = r6.uncompress_len
            int r4 = r7.index
            int r4 = r4 - r14
            int r4 = r4 - r2
            r3[r8] = r4
            byte[] r0 = r0.uncompress(r1, r14, r3)
            if (r0 == 0) goto L_0x0148
            r7.buffer = r0
            int[] r0 = r6.uncompress_len
            r0 = r0[r8]
            int r0 = r0 + r14
            r7.index = r0
            goto L_0x0151
        L_0x0148:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.String r1 = "fail in inflater"
            r0.println(r1)
            goto L_0x01de
        L_0x0151:
            byte r0 = r22.getCommand()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == r9) goto L_0x01e2
            if (r0 != r10) goto L_0x015d
            goto L_0x0004
        L_0x015d:
            r1 = 3
            if (r0 != r1) goto L_0x0191
            r22.rewind()
            r22.getInt()
            r22.getShort()
            int r0 = r22.getInt()
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            boolean r1 = r1.isEnabled(r9)
            if (r1 == 0) goto L_0x0004
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Received SSH_MSG_UNIMPLEMENTED for "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.log(r9, r0)
            goto L_0x0004
        L_0x0191:
            if (r0 != r11) goto L_0x019e
            r22.rewind()
            r22.getInt()
            r22.getShort()
            goto L_0x0004
        L_0x019e:
            r1 = 93
            if (r0 != r1) goto L_0x01c0
            r22.rewind()
            r22.getInt()
            r22.getShort()
            int r0 = r22.getInt()
            com.jcraft.jsch.Channel r0 = com.jcraft.jsch.Channel.getChannel(r0, r6)
            if (r0 != 0) goto L_0x01b7
            goto L_0x0004
        L_0x01b7:
            long r1 = r22.getUInt()
            r0.addRemoteWindowSize(r1)
            goto L_0x0004
        L_0x01c0:
            r1 = 52
            if (r0 != r1) goto L_0x01de
            r6.isAuthed = r9
            com.jcraft.jsch.Compression r0 = r6.inflater
            if (r0 != 0) goto L_0x01de
            com.jcraft.jsch.Compression r0 = r6.deflater
            if (r0 != 0) goto L_0x01de
            java.lang.String[] r0 = r6.guess
            r1 = 6
            r0 = r0[r1]
            r6.initDeflater(r0)
            java.lang.String[] r0 = r6.guess
            r1 = 7
            r0 = r0[r1]
            r6.initInflater(r0)
        L_0x01de:
            r22.rewind()
            return r7
        L_0x01e2:
            r22.rewind()
            r22.getInt()
            r22.getShort()
            int r0 = r22.getInt()
            byte[] r1 = r22.getString()
            byte[] r2 = r22.getString()
            com.jcraft.jsch.JSchException r3 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "SSH_MSG_DISCONNECT: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = " "
            r4.append(r0)
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r1)
            r4.append(r1)
            r4.append(r0)
            java.lang.String r0 = com.jcraft.jsch.Util.byte2str(r2)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.read(com.jcraft.jsch.Buffer):com.jcraft.jsch.Buffer");
    }

    public void rekey() throws Exception {
        send_kexinit();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:105:?, code lost:
        r7.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x016b, code lost:
        r7.setLocalWindowSize(r9);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:104:0x01cb */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r13 = this;
            r13.thread = r13
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            r0.<init>()
            com.jcraft.jsch.Packet r1 = new com.jcraft.jsch.Packet
            r1.<init>(r0)
            r2 = 1
            int[] r3 = new int[r2]
            int[] r4 = new int[r2]
            r5 = 0
            r6 = 0
        L_0x0013:
            r8 = r5
        L_0x0014:
            r7 = r6
        L_0x0015:
            boolean r9 = r13.isConnected     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x035c
            java.lang.Runnable r9 = r13.thread     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x035c
            com.jcraft.jsch.Buffer r0 = r13.read(r0)     // Catch:{ InterruptedIOException -> 0x0319 }
            byte r7 = r0.getCommand()     // Catch:{ Exception -> 0x0333 }
            r7 = r7 & 255(0xff, float:3.57E-43)
            if (r8 == 0) goto L_0x0053
            int r9 = r8.getState()     // Catch:{ Exception -> 0x0333 }
            if (r9 != r7) goto L_0x0053
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0333 }
            r13.kex_start_time = r9     // Catch:{ Exception -> 0x0333 }
            boolean r7 = r8.next(r0)     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x003c
            goto L_0x0014
        L_0x003c:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x0333 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0333 }
            r1.<init>()     // Catch:{ Exception -> 0x0333 }
            java.lang.String r3 = "verify: "
            r1.append(r3)     // Catch:{ Exception -> 0x0333 }
            r1.append(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0333 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0333 }
            throw r0     // Catch:{ Exception -> 0x0333 }
        L_0x0053:
            r9 = 20
            if (r7 == r9) goto L_0x0312
            r9 = 21
            if (r7 == r9) goto L_0x030a
            switch(r7) {
                case 80: goto L_0x02ec;
                case 81: goto L_0x02ba;
                case 82: goto L_0x02ba;
                default: goto L_0x005e;
            }     // Catch:{ Exception -> 0x0333 }
        L_0x005e:
            r9 = 93
            switch(r7) {
                case 90: goto L_0x0234;
                case 91: goto L_0x020b;
                case 92: goto L_0x01eb;
                case 93: goto L_0x01d0;
                case 94: goto L_0x0173;
                case 95: goto L_0x0117;
                case 96: goto L_0x0102;
                case 97: goto L_0x00ed;
                case 98: goto L_0x00a4;
                case 99: goto L_0x008e;
                case 100: goto L_0x007a;
                default: goto L_0x0063;
            }     // Catch:{ Exception -> 0x0333 }
        L_0x0063:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x0333 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0333 }
            r1.<init>()     // Catch:{ Exception -> 0x0333 }
            java.lang.String r3 = "Unknown SSH message type "
            r1.append(r3)     // Catch:{ Exception -> 0x0333 }
            r1.append(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0333 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0333 }
            throw r0     // Catch:{ Exception -> 0x0333 }
        L_0x007a:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x008b
            goto L_0x0014
        L_0x008b:
            r7.reply = r6     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x008e:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x00a0
            goto L_0x0014
        L_0x00a0:
            r7.reply = r2     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x00a4:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            byte[] r9 = r0.getString()     // Catch:{ Exception -> 0x0333 }
            int r10 = r0.getByte()     // Catch:{ Exception -> 0x0333 }
            if (r10 == 0) goto L_0x00ba
            r10 = r2
            goto L_0x00bb
        L_0x00ba:
            r10 = r6
        L_0x00bb:
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x0014
            java.lang.String r9 = com.jcraft.jsch.Util.byte2str(r9)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r11 = "exit-status"
            boolean r9 = r9.equals(r11)     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x00d7
            int r9 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r7.setExitStatus(r9)     // Catch:{ Exception -> 0x0333 }
            r9 = 99
            goto L_0x00d9
        L_0x00d7:
            r9 = 100
        L_0x00d9:
            if (r10 == 0) goto L_0x0014
            r1.reset()     // Catch:{ Exception -> 0x0333 }
            r0.putByte((byte) r9)     // Catch:{ Exception -> 0x0333 }
            int r7 = r7.getRecipient()     // Catch:{ Exception -> 0x0333 }
            r0.putInt(r7)     // Catch:{ Exception -> 0x0333 }
        L_0x00e8:
            r13.write(r1)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x00ed:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x0014
            r7.disconnect()     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x0102:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x0014
            r7.eof_remote()     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x0117:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            byte[] r10 = r0.getString(r3, r4)     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x0130
            goto L_0x0014
        L_0x0130:
            r11 = r4[r6]     // Catch:{ Exception -> 0x0333 }
            if (r11 != 0) goto L_0x0136
            goto L_0x0014
        L_0x0136:
            r12 = r3[r6]     // Catch:{ Exception -> 0x0333 }
            r7.write_ext(r10, r12, r11)     // Catch:{ Exception -> 0x0333 }
            r10 = r4[r6]     // Catch:{ Exception -> 0x0333 }
            int r11 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r11 = r11 - r10
            r7.setLocalWindowSize(r11)     // Catch:{ Exception -> 0x0333 }
            int r10 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r11 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
            int r11 = r11 / 2
            if (r10 >= r11) goto L_0x0014
            r1.reset()     // Catch:{ Exception -> 0x0333 }
            r0.putByte((byte) r9)     // Catch:{ Exception -> 0x0333 }
            int r9 = r7.getRecipient()     // Catch:{ Exception -> 0x0333 }
            r0.putInt(r9)     // Catch:{ Exception -> 0x0333 }
            int r9 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
            int r10 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r9 = r9 - r10
            r0.putInt(r9)     // Catch:{ Exception -> 0x0333 }
            monitor-enter(r7)     // Catch:{ Exception -> 0x0333 }
            boolean r9 = r7.close     // Catch:{ all -> 0x0170 }
            if (r9 != 0) goto L_0x0168
            r13.write(r1)     // Catch:{ all -> 0x0170 }
        L_0x0168:
            monitor-exit(r7)     // Catch:{ all -> 0x0170 }
            int r9 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
        L_0x016b:
            r7.setLocalWindowSize(r9)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x0170:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0170 }
            throw r0     // Catch:{ Exception -> 0x0333 }
        L_0x0173:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getByte()     // Catch:{ Exception -> 0x0333 }
            r0.getByte()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            byte[] r10 = r0.getString(r3, r4)     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x018c
            goto L_0x0014
        L_0x018c:
            r11 = r4[r6]     // Catch:{ Exception -> 0x0333 }
            if (r11 != 0) goto L_0x0192
            goto L_0x0014
        L_0x0192:
            r12 = r3[r6]     // Catch:{ Exception -> 0x01cb }
            r7.write(r10, r12, r11)     // Catch:{ Exception -> 0x01cb }
            r10 = r4[r6]     // Catch:{ Exception -> 0x0333 }
            int r11 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r11 = r11 - r10
            r7.setLocalWindowSize(r11)     // Catch:{ Exception -> 0x0333 }
            int r10 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r11 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
            int r11 = r11 / 2
            if (r10 >= r11) goto L_0x0014
            r1.reset()     // Catch:{ Exception -> 0x0333 }
            r0.putByte((byte) r9)     // Catch:{ Exception -> 0x0333 }
            int r9 = r7.getRecipient()     // Catch:{ Exception -> 0x0333 }
            r0.putInt(r9)     // Catch:{ Exception -> 0x0333 }
            int r9 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
            int r10 = r7.lwsize     // Catch:{ Exception -> 0x0333 }
            int r9 = r9 - r10
            r0.putInt(r9)     // Catch:{ Exception -> 0x0333 }
            monitor-enter(r7)     // Catch:{ Exception -> 0x0333 }
            boolean r9 = r7.close     // Catch:{ all -> 0x01c8 }
            if (r9 != 0) goto L_0x01c4
            r13.write(r1)     // Catch:{ all -> 0x01c8 }
        L_0x01c4:
            monitor-exit(r7)     // Catch:{ all -> 0x01c8 }
            int r9 = r7.lwsize_max     // Catch:{ Exception -> 0x0333 }
            goto L_0x016b
        L_0x01c8:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x01c8 }
            throw r0     // Catch:{ Exception -> 0x0333 }
        L_0x01cb:
            r7.disconnect()     // Catch:{ Exception -> 0x0014 }
            goto L_0x0014
        L_0x01d0:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x01e2
            goto L_0x0014
        L_0x01e2:
            long r9 = r0.getUInt()     // Catch:{ Exception -> 0x0333 }
            r7.addRemoteWindowSize(r9)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x01eb:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x0014
            int r9 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r7.setExitStatus(r9)     // Catch:{ Exception -> 0x0333 }
            r7.close = r2     // Catch:{ Exception -> 0x0333 }
            r7.eof_remote = r2     // Catch:{ Exception -> 0x0333 }
            r7.setRecipient(r6)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x020b:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Channel r7 = com.jcraft.jsch.Channel.getChannel(r7, r13)     // Catch:{ Exception -> 0x0333 }
            int r9 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            long r10 = r0.getUInt()     // Catch:{ Exception -> 0x0333 }
            int r12 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x0014
            r7.setRemoteWindowSize(r10)     // Catch:{ Exception -> 0x0333 }
            r7.setRemotePacketSize(r12)     // Catch:{ Exception -> 0x0333 }
            r7.open_confirmation = r2     // Catch:{ Exception -> 0x0333 }
            r7.setRecipient(r9)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x0234:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            byte[] r7 = r0.getString()     // Catch:{ Exception -> 0x0333 }
            java.lang.String r7 = com.jcraft.jsch.Util.byte2str(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r9 = "forwarded-tcpip"
            boolean r9 = r9.equals(r7)     // Catch:{ Exception -> 0x0333 }
            if (r9 != 0) goto L_0x027e
            java.lang.String r9 = "x11"
            boolean r9 = r9.equals(r7)     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x0256
            boolean r9 = r13.x11_forwarding     // Catch:{ Exception -> 0x0333 }
            if (r9 != 0) goto L_0x027e
        L_0x0256:
            java.lang.String r9 = "auth-agent@openssh.com"
            boolean r9 = r9.equals(r7)     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x0262
            boolean r9 = r13.agent_forwarding     // Catch:{ Exception -> 0x0333 }
            if (r9 != 0) goto L_0x027e
        L_0x0262:
            r1.reset()     // Catch:{ Exception -> 0x0333 }
            r7 = 92
            r0.putByte((byte) r7)     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.putInt(r7)     // Catch:{ Exception -> 0x0333 }
            r0.putInt(r2)     // Catch:{ Exception -> 0x0333 }
            byte[] r7 = com.jcraft.jsch.Util.empty     // Catch:{ Exception -> 0x0333 }
            r0.putString(r7)     // Catch:{ Exception -> 0x0333 }
            r0.putString(r7)     // Catch:{ Exception -> 0x0333 }
            goto L_0x00e8
        L_0x027e:
            com.jcraft.jsch.Channel r9 = com.jcraft.jsch.Channel.getChannel(r7)     // Catch:{ Exception -> 0x0333 }
            r13.addChannel(r9)     // Catch:{ Exception -> 0x0333 }
            r9.getData(r0)     // Catch:{ Exception -> 0x0333 }
            r9.init()     // Catch:{ Exception -> 0x0333 }
            java.lang.Thread r10 = new java.lang.Thread     // Catch:{ Exception -> 0x0333 }
            r10.<init>(r9)     // Catch:{ Exception -> 0x0333 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0333 }
            r9.<init>()     // Catch:{ Exception -> 0x0333 }
            java.lang.String r11 = "Channel "
            r9.append(r11)     // Catch:{ Exception -> 0x0333 }
            r9.append(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r7 = " "
            r9.append(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r7 = r13.host     // Catch:{ Exception -> 0x0333 }
            r9.append(r7)     // Catch:{ Exception -> 0x0333 }
            java.lang.String r7 = r9.toString()     // Catch:{ Exception -> 0x0333 }
            r10.setName(r7)     // Catch:{ Exception -> 0x0333 }
            boolean r7 = r13.daemon_thread     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x02b5
            r10.setDaemon(r7)     // Catch:{ Exception -> 0x0333 }
        L_0x02b5:
            r10.start()     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x02ba:
            com.jcraft.jsch.Session$GlobalRequestReply r9 = r13.grr     // Catch:{ Exception -> 0x0333 }
            java.lang.Thread r9 = r9.getThread()     // Catch:{ Exception -> 0x0333 }
            if (r9 == 0) goto L_0x0014
            com.jcraft.jsch.Session$GlobalRequestReply r10 = r13.grr     // Catch:{ Exception -> 0x0333 }
            r11 = 81
            if (r7 != r11) goto L_0x02ca
            r12 = r2
            goto L_0x02cb
        L_0x02ca:
            r12 = r6
        L_0x02cb:
            r10.setReply(r12)     // Catch:{ Exception -> 0x0333 }
            if (r7 != r11) goto L_0x02e7
            com.jcraft.jsch.Session$GlobalRequestReply r7 = r13.grr     // Catch:{ Exception -> 0x0333 }
            int r7 = r7.getPort()     // Catch:{ Exception -> 0x0333 }
            if (r7 != 0) goto L_0x02e7
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            com.jcraft.jsch.Session$GlobalRequestReply r7 = r13.grr     // Catch:{ Exception -> 0x0333 }
            int r10 = r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r7.setPort(r10)     // Catch:{ Exception -> 0x0333 }
        L_0x02e7:
            r9.interrupt()     // Catch:{ Exception -> 0x0333 }
            goto L_0x0014
        L_0x02ec:
            r0.getInt()     // Catch:{ Exception -> 0x0333 }
            r0.getShort()     // Catch:{ Exception -> 0x0333 }
            r0.getString()     // Catch:{ Exception -> 0x0333 }
            int r7 = r0.getByte()     // Catch:{ Exception -> 0x0333 }
            if (r7 == 0) goto L_0x02fd
            r7 = r2
            goto L_0x02fe
        L_0x02fd:
            r7 = r6
        L_0x02fe:
            if (r7 == 0) goto L_0x0014
            r1.reset()     // Catch:{ Exception -> 0x0333 }
            r7 = 82
            r0.putByte((byte) r7)     // Catch:{ Exception -> 0x0333 }
            goto L_0x00e8
        L_0x030a:
            r13.send_newkeys()     // Catch:{ Exception -> 0x0333 }
            r13.receive_newkeys(r0, r8)     // Catch:{ Exception -> 0x0333 }
            goto L_0x0013
        L_0x0312:
            com.jcraft.jsch.KeyExchange r7 = r13.receive_kexinit(r0)     // Catch:{ Exception -> 0x0333 }
            r8 = r7
            goto L_0x0014
        L_0x0319:
            r9 = move-exception
            boolean r10 = r13.in_kex     // Catch:{ Exception -> 0x0333 }
            if (r10 != 0) goto L_0x0329
            int r10 = r13.serverAliveCountMax     // Catch:{ Exception -> 0x0333 }
            if (r7 >= r10) goto L_0x0329
            r13.sendKeepAliveMsg()     // Catch:{ Exception -> 0x0333 }
        L_0x0325:
            int r7 = r7 + 1
            goto L_0x0015
        L_0x0329:
            boolean r10 = r13.in_kex     // Catch:{ Exception -> 0x0333 }
            if (r10 == 0) goto L_0x0332
            int r10 = r13.serverAliveCountMax     // Catch:{ Exception -> 0x0333 }
            if (r7 >= r10) goto L_0x0332
            goto L_0x0325
        L_0x0332:
            throw r9     // Catch:{ Exception -> 0x0333 }
        L_0x0333:
            r0 = move-exception
            r13.in_kex = r6
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            boolean r1 = r1.isEnabled(r2)
            if (r1 == 0) goto L_0x035c
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Caught an exception, leaving main loop due to "
            r3.append(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r1.log(r2, r0)
        L_0x035c:
            r13.disconnect()     // Catch:{ Exception | NullPointerException -> 0x035f }
        L_0x035f:
            r13.isConnected = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.run():void");
    }

    public void sendIgnore() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet2 = new Packet(buffer);
        packet2.reset();
        buffer.putByte((byte) 2);
        write(packet2);
    }

    public void sendKeepAliveMsg() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet2 = new Packet(buffer);
        packet2.reset();
        buffer.putByte((byte) 80);
        buffer.putString(keepalivemsg);
        buffer.putByte((byte) 1);
        write(packet2);
    }

    public void setClientVersion(String str) {
        this.V_C = Util.str2byte(str);
    }

    public void setConfig(String str, String str2) {
        synchronized (this.lock) {
            if (this.config == null) {
                this.config = new Hashtable();
            }
            this.config.put(str, str2);
        }
    }

    public void setConfig(Hashtable hashtable) {
        synchronized (this.lock) {
            if (this.config == null) {
                this.config = new Hashtable();
            }
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                String str = (String) keys.nextElement();
                this.config.put(str, (String) hashtable.get(str));
            }
        }
    }

    public void setConfig(Properties properties) {
        setConfig((Hashtable) properties);
    }

    public void setDaemonThread(boolean z10) {
        this.daemon_thread = z10;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setHostKeyAlias(String str) {
        this.hostKeyAlias = str;
    }

    public void setHostKeyRepository(HostKeyRepository hostKeyRepository) {
        this.hostkeyRepository = hostKeyRepository;
    }

    public void setIdentityRepository(IdentityRepository identityRepository2) {
        this.identityRepository = identityRepository2;
    }

    public void setInputStream(InputStream inputStream) {
        this.f27605in = inputStream;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    public void setPassword(String str) {
        if (str != null) {
            this.password = Util.str2byte(str);
        }
    }

    public void setPassword(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.password = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public void setPort(int i10) {
        this.port = i10;
    }

    public int setPortForwardingL(int i10, String str, int i11) throws JSchException {
        return setPortForwardingL("127.0.0.1", i10, str, i11);
    }

    public int setPortForwardingL(String str) throws JSchException {
        Forwarding parseForwarding = parseForwarding(str);
        return setPortForwardingL(parseForwarding.bind_address, parseForwarding.port, parseForwarding.host, parseForwarding.hostport);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11) throws JSchException {
        return setPortForwardingL(str, i10, str2, i11, (ServerSocketFactory) null);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory) throws JSchException {
        return setPortForwardingL(str, i10, str2, i11, serverSocketFactory, 0);
    }

    public int setPortForwardingL(String str, int i10, String str2, int i11, ServerSocketFactory serverSocketFactory, int i12) throws JSchException {
        PortWatcher addPort = PortWatcher.addPort(this, str, i10, str2, i11, serverSocketFactory);
        addPort.setConnectTimeout(i12);
        Thread thread2 = new Thread(addPort);
        thread2.setName("PortWatcher Thread for " + str2);
        boolean z10 = this.daemon_thread;
        if (z10) {
            thread2.setDaemon(z10);
        }
        thread2.start();
        return addPort.lport;
    }

    public int setPortForwardingR(String str) throws JSchException {
        Forwarding parseForwarding = parseForwarding(str);
        int _setPortForwardingR = _setPortForwardingR(parseForwarding.bind_address, parseForwarding.port);
        ChannelForwardedTCPIP.addPort(this, parseForwarding.bind_address, parseForwarding.port, _setPortForwardingR, parseForwarding.host, parseForwarding.hostport, (SocketFactory) null);
        return _setPortForwardingR;
    }

    public void setPortForwardingR(int i10, String str) throws JSchException {
        setPortForwardingR((String) null, i10, str, (Object[]) null);
    }

    public void setPortForwardingR(int i10, String str, int i11) throws JSchException {
        setPortForwardingR((String) null, i10, str, i11, (SocketFactory) null);
    }

    public void setPortForwardingR(int i10, String str, int i11, SocketFactory socketFactory) throws JSchException {
        setPortForwardingR((String) null, i10, str, i11, socketFactory);
    }

    public void setPortForwardingR(int i10, String str, Object[] objArr) throws JSchException {
        setPortForwardingR((String) null, i10, str, objArr);
    }

    public void setPortForwardingR(String str, int i10, String str2, int i11) throws JSchException {
        setPortForwardingR(str, i10, str2, i11, (SocketFactory) null);
    }

    public void setPortForwardingR(String str, int i10, String str2, int i11, SocketFactory socketFactory) throws JSchException {
        ChannelForwardedTCPIP.addPort(this, str, i10, _setPortForwardingR(str, i10), str2, i11, socketFactory);
    }

    public void setPortForwardingR(String str, int i10, String str2, Object[] objArr) throws JSchException {
        ChannelForwardedTCPIP.addPort(this, str, i10, _setPortForwardingR(str, i10), str2, objArr);
    }

    public void setProxy(Proxy proxy2) {
        this.proxy = proxy2;
    }

    public void setServerAliveCountMax(int i10) {
        this.serverAliveCountMax = i10;
    }

    public void setServerAliveInterval(int i10) throws JSchException {
        setTimeout(i10);
        this.serverAliveInterval = i10;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socket_factory = socketFactory;
    }

    public void setTimeout(int i10) throws JSchException {
        Socket socket2 = this.socket;
        if (socket2 != null) {
            try {
                socket2.setSoTimeout(i10);
                this.timeout = i10;
            } catch (Exception e10) {
                throw new JSchException(e10.toString(), e10);
            }
        } else if (i10 >= 0) {
            this.timeout = i10;
        } else {
            throw new JSchException("invalid timeout value");
        }
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userinfo = userInfo;
    }

    /* access modifiers changed from: package-private */
    public void setUserName(String str) {
        this.username = str;
    }

    public void setX11Cookie(String str) {
        ChannelX11.setCookie(str);
    }

    public void setX11Host(String str) {
        ChannelX11.setHost(str);
    }

    public void setX11Port(int i10) {
        ChannelX11.setPort(i10);
    }

    public void write(Packet packet2) throws Exception {
        long timeout2 = (long) getTimeout();
        while (this.in_kex) {
            if (timeout2 <= 0 || System.currentTimeMillis() - this.kex_start_time <= timeout2 || this.in_prompt) {
                byte command = packet2.buffer.getCommand();
                if (command == 20 || command == 21 || command == 30 || command == 31 || command == 31 || command == 32 || command == 33 || command == 34 || command == 1) {
                    break;
                }
                try {
                    Thread.sleep(10);
                } catch (InterruptedException unused) {
                }
            } else {
                throw new JSchException("timeout in waiting for rekeying process.");
            }
        }
        _write(packet2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r15v10, types: [int] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0063, code lost:
        if (r14.close != false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0069, code lost:
        if (r14.isConnected() == false) goto L_0x00d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006b, code lost:
        monitor-enter(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0071, code lost:
        if (r14.rwsize <= 0) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0073, code lost:
        r9 = r14.rwsize;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0077, code lost:
        if (r9 <= r7) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0079, code lost:
        r9 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x007c, code lost:
        if (r9 == r7) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x007e, code lost:
        r15 = (int) r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0081, code lost:
        if (r12.c2scipher == null) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0083, code lost:
        r2 = r12.c2scipher_size;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0086, code lost:
        r2 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0088, code lost:
        r4 = r12.c2smac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x008a, code lost:
        if (r4 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x008c, code lost:
        r3 = r4.getBlockSize();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0090, code lost:
        r3 = r13.shift(r15, r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0095, code lost:
        r15 = r13.buffer.getCommand();
        r2 = r14.getRecipient();
        r14.rwsize -= r9;
        r11 = r3;
        r3 = r15;
        r15 = (int) (r7 - r9);
        r4 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ab, code lost:
        r2 = -1;
        r4 = 0;
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00ae, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00af, code lost:
        if (r5 == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00b1, code lost:
        _write(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00b4, code lost:
        if (r15 != 0) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00b6, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00b7, code lost:
        r13.unshift(r3, r2, r4, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ba, code lost:
        monitor-enter(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00bd, code lost:
        if (r12.in_kex == false) goto L_0x00c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00bf, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00c2, code lost:
        r4 = (long) r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00c7, code lost:
        if (r14.rwsize < r4) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00c9, code lost:
        r14.rwsize -= r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00ce, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00cf, code lost:
        _write(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00d2, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x00e0, code lost:
        throw new java.io.IOException("channel is broken");
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void write(com.jcraft.jsch.Packet r13, com.jcraft.jsch.Channel r14, int r15) throws java.lang.Exception {
        /*
            r12 = this;
            int r0 = r12.getTimeout()
            long r0 = (long) r0
        L_0x0005:
            boolean r2 = r12.in_kex
            r3 = 0
            if (r2 == 0) goto L_0x0029
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x0023
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r12.kex_start_time
            long r2 = r2 - r4
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x001b
            goto L_0x0023
        L_0x001b:
            com.jcraft.jsch.JSchException r13 = new com.jcraft.jsch.JSchException
            java.lang.String r14 = "timeout in waiting for rekeying process."
            r13.<init>(r14)
            throw r13
        L_0x0023:
            r2 = 10
            java.lang.Thread.sleep(r2)     // Catch:{ InterruptedException -> 0x0005 }
            goto L_0x0005
        L_0x0029:
            monitor-enter(r14)
            long r5 = r14.rwsize     // Catch:{ all -> 0x00e1 }
            long r7 = (long) r15
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r5 = 1
            if (r2 >= 0) goto L_0x004c
            int r2 = r14.notifyme     // Catch:{ InterruptedException -> 0x0049, all -> 0x0042 }
            int r2 = r2 + r5
            r14.notifyme = r2     // Catch:{ InterruptedException -> 0x0049, all -> 0x0042 }
            r9 = 100
            r14.wait(r9)     // Catch:{ InterruptedException -> 0x0049, all -> 0x0042 }
            int r2 = r14.notifyme     // Catch:{ all -> 0x00e1 }
        L_0x003e:
            int r2 = r2 - r5
            r14.notifyme = r2     // Catch:{ all -> 0x00e1 }
            goto L_0x004c
        L_0x0042:
            r13 = move-exception
            int r15 = r14.notifyme     // Catch:{ all -> 0x00e1 }
            int r15 = r15 - r5
            r14.notifyme = r15     // Catch:{ all -> 0x00e1 }
            throw r13     // Catch:{ all -> 0x00e1 }
        L_0x0049:
            int r2 = r14.notifyme     // Catch:{ all -> 0x00e1 }
            goto L_0x003e
        L_0x004c:
            boolean r2 = r12.in_kex     // Catch:{ all -> 0x00e1 }
            if (r2 == 0) goto L_0x0052
            monitor-exit(r14)     // Catch:{ all -> 0x00e1 }
            goto L_0x0005
        L_0x0052:
            long r9 = r14.rwsize     // Catch:{ all -> 0x00e1 }
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0060
            long r0 = r14.rwsize     // Catch:{ all -> 0x00e1 }
            long r0 = r0 - r7
            r14.rwsize = r0     // Catch:{ all -> 0x00e1 }
            monitor-exit(r14)     // Catch:{ all -> 0x00e1 }
            goto L_0x00cf
        L_0x0060:
            monitor-exit(r14)     // Catch:{ all -> 0x00e1 }
            boolean r2 = r14.close
            if (r2 != 0) goto L_0x00d9
            boolean r2 = r14.isConnected()
            if (r2 == 0) goto L_0x00d9
            monitor-enter(r14)
            long r9 = r14.rwsize     // Catch:{ all -> 0x00d6 }
            int r2 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            r3 = 0
            if (r2 <= 0) goto L_0x00ab
            long r9 = r14.rwsize     // Catch:{ all -> 0x00d6 }
            int r15 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r15 <= 0) goto L_0x007a
            r9 = r7
        L_0x007a:
            int r15 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r15 == 0) goto L_0x0095
            int r15 = (int) r9     // Catch:{ all -> 0x00d6 }
            com.jcraft.jsch.Cipher r2 = r12.c2scipher     // Catch:{ all -> 0x00d6 }
            if (r2 == 0) goto L_0x0086
            int r2 = r12.c2scipher_size     // Catch:{ all -> 0x00d6 }
            goto L_0x0088
        L_0x0086:
            r2 = 8
        L_0x0088:
            com.jcraft.jsch.MAC r4 = r12.c2smac     // Catch:{ all -> 0x00d6 }
            if (r4 == 0) goto L_0x0090
            int r3 = r4.getBlockSize()     // Catch:{ all -> 0x00d6 }
        L_0x0090:
            int r15 = r13.shift(r15, r2, r3)     // Catch:{ all -> 0x00d6 }
            r3 = r15
        L_0x0095:
            com.jcraft.jsch.Buffer r15 = r13.buffer     // Catch:{ all -> 0x00d6 }
            byte r15 = r15.getCommand()     // Catch:{ all -> 0x00d6 }
            int r2 = r14.getRecipient()     // Catch:{ all -> 0x00d6 }
            long r7 = r7 - r9
            int r4 = (int) r7     // Catch:{ all -> 0x00d6 }
            long r6 = r14.rwsize     // Catch:{ all -> 0x00d6 }
            long r6 = r6 - r9
            r14.rwsize = r6     // Catch:{ all -> 0x00d6 }
            r11 = r3
            r3 = r15
            r15 = r4
            r4 = r11
            goto L_0x00ae
        L_0x00ab:
            r2 = -1
            r4 = r3
            r5 = r4
        L_0x00ae:
            monitor-exit(r14)     // Catch:{ all -> 0x00d6 }
            if (r5 == 0) goto L_0x00ba
            r12._write(r13)
            if (r15 != 0) goto L_0x00b7
            return
        L_0x00b7:
            r13.unshift(r3, r2, r4, r15)
        L_0x00ba:
            monitor-enter(r14)
            boolean r2 = r12.in_kex     // Catch:{ all -> 0x00d3 }
            if (r2 == 0) goto L_0x00c2
        L_0x00bf:
            monitor-exit(r14)     // Catch:{ all -> 0x00d3 }
            goto L_0x0005
        L_0x00c2:
            long r2 = r14.rwsize     // Catch:{ all -> 0x00d3 }
            long r4 = (long) r15     // Catch:{ all -> 0x00d3 }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x00bf
            long r0 = r14.rwsize     // Catch:{ all -> 0x00d3 }
            long r0 = r0 - r4
            r14.rwsize = r0     // Catch:{ all -> 0x00d3 }
            monitor-exit(r14)     // Catch:{ all -> 0x00d3 }
        L_0x00cf:
            r12._write(r13)
            return
        L_0x00d3:
            r13 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x00d3 }
            throw r13
        L_0x00d6:
            r13 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x00d6 }
            throw r13
        L_0x00d9:
            java.io.IOException r13 = new java.io.IOException
            java.lang.String r14 = "channel is broken"
            r13.<init>(r14)
            throw r13
        L_0x00e1:
            r13 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x00e1 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.write(com.jcraft.jsch.Packet, com.jcraft.jsch.Channel, int):void");
    }
}
