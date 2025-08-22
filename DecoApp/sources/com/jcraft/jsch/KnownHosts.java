package com.jcraft.jsch;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Vector;

public class KnownHosts implements HostKeyRepository {
    private static final String _known_hosts = "known_hosts";
    private static final byte[] cr = Util.str2byte("\n");
    private static final byte[] space = {32};
    private MAC hmacsha1 = null;
    private JSch jsch;
    private String known_hosts = null;
    private Vector pool = null;

    class HashedHostKey extends HostKey {
        private static final String HASH_DELIM = "|";
        private static final String HASH_MAGIC = "|1|";
        byte[] hash;
        private boolean hashed;
        byte[] salt;

        HashedHostKey(KnownHosts knownHosts, String str, int i10, byte[] bArr) throws JSchException {
            this("", str, i10, bArr, (String) null);
        }

        HashedHostKey(String str, String str2, int i10, byte[] bArr, String str3) throws JSchException {
            super(str, str2, i10, bArr, str3);
            this.hashed = false;
            this.salt = null;
            this.hash = null;
            if (this.host.startsWith(HASH_MAGIC) && this.host.substring(3).indexOf("|") > 0) {
                String substring = this.host.substring(3);
                String substring2 = substring.substring(0, substring.indexOf("|"));
                String substring3 = substring.substring(substring.indexOf("|") + 1);
                this.salt = Util.fromBase64(Util.str2byte(substring2), 0, substring2.length());
                byte[] fromBase64 = Util.fromBase64(Util.str2byte(substring3), 0, substring3.length());
                this.hash = fromBase64;
                if (this.salt.length == 20 && fromBase64.length == 20) {
                    this.hashed = true;
                    return;
                }
                this.salt = null;
                this.hash = null;
            }
        }

        HashedHostKey(KnownHosts knownHosts, String str, byte[] bArr) throws JSchException {
            this(knownHosts, str, 0, bArr);
        }

        /* access modifiers changed from: package-private */
        public void hash() {
            if (!this.hashed) {
                MAC access$000 = KnownHosts.this.getHMACSHA1();
                if (this.salt == null) {
                    Random random = Session.random;
                    synchronized (random) {
                        byte[] bArr = new byte[access$000.getBlockSize()];
                        this.salt = bArr;
                        random.fill(bArr, 0, bArr.length);
                    }
                }
                try {
                    synchronized (access$000) {
                        access$000.init(this.salt);
                        byte[] str2byte = Util.str2byte(this.host);
                        access$000.update(str2byte, 0, str2byte.length);
                        byte[] bArr2 = new byte[access$000.getBlockSize()];
                        this.hash = bArr2;
                        access$000.doFinal(bArr2, 0);
                    }
                } catch (Exception unused) {
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(HASH_MAGIC);
                byte[] bArr3 = this.salt;
                sb2.append(Util.byte2str(Util.toBase64(bArr3, 0, bArr3.length)));
                sb2.append("|");
                byte[] bArr4 = this.hash;
                sb2.append(Util.byte2str(Util.toBase64(bArr4, 0, bArr4.length)));
                this.host = sb2.toString();
                this.hashed = true;
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isHashed() {
            return this.hashed;
        }

        /* access modifiers changed from: package-private */
        public boolean isMatched(String str) {
            boolean array_equals;
            if (!this.hashed) {
                return super.isMatched(str);
            }
            MAC access$000 = KnownHosts.this.getHMACSHA1();
            try {
                synchronized (access$000) {
                    access$000.init(this.salt);
                    byte[] str2byte = Util.str2byte(str);
                    access$000.update(str2byte, 0, str2byte.length);
                    byte[] bArr = new byte[access$000.getBlockSize()];
                    access$000.doFinal(bArr, 0);
                    array_equals = Util.array_equals(this.hash, bArr);
                }
                return array_equals;
            } catch (Exception e10) {
                System.out.println(e10);
                return false;
            }
        }
    }

    KnownHosts(JSch jSch) {
        this.jsch = jSch;
        this.hmacsha1 = getHMACSHA1();
        this.pool = new Vector();
    }

    private void addInvalidLine(String str) throws JSchException {
        this.pool.addElement(new HostKey(str, 6, (byte[]) null));
    }

    private String deleteSubString(String str, String str2) {
        int length = str2.length();
        int length2 = str.length();
        int i10 = 0;
        while (i10 < length2) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                break;
            } else if (!str2.equals(str.substring(i10, indexOf))) {
                i10 = indexOf + 1;
            } else {
                return str.substring(0, i10) + str.substring(indexOf + 1);
            }
        }
        if (!str.endsWith(str2) || length2 - i10 != length) {
            return str;
        }
        return str.substring(0, length == length2 ? 0 : (length2 - length) - 1);
    }

    /* access modifiers changed from: private */
    public MAC getHMACSHA1() {
        if (this.hmacsha1 == null) {
            try {
                this.hmacsha1 = (MAC) Class.forName(JSch.getConfig("hmac-sha1")).newInstance();
            } catch (Exception e10) {
                PrintStream printStream = System.err;
                printStream.println("hmacsha1: " + e10);
            }
        }
        return this.hmacsha1;
    }

    public void add(HostKey hostKey, UserInfo userInfo) {
        boolean z10;
        int i10 = hostKey.type;
        String host = hostKey.getHost();
        synchronized (this.pool) {
            z10 = false;
            for (int i11 = 0; i11 < this.pool.size(); i11++) {
                boolean isMatched = ((HostKey) this.pool.elementAt(i11)).isMatched(host);
            }
        }
        this.pool.addElement(hostKey);
        String knownHostsRepositoryID = getKnownHostsRepositoryID();
        if (knownHostsRepositoryID != null) {
            File file = new File(Util.checkTilde(knownHostsRepositoryID));
            if (file.exists()) {
                z10 = true;
            } else if (userInfo != null) {
                boolean promptYesNo = userInfo.promptYesNo(knownHostsRepositoryID + " does not exist.\n" + "Are you sure you want to create it?");
                File parentFile = file.getParentFile();
                if (promptYesNo && parentFile != null && !parentFile.exists()) {
                    promptYesNo = userInfo.promptYesNo("The parent directory " + parentFile + " does not exist.\n" + "Are you sure you want to create it?");
                    if (promptYesNo) {
                        if (!parentFile.mkdirs()) {
                            userInfo.showMessage(parentFile + " has not been created.");
                            promptYesNo = false;
                        } else {
                            userInfo.showMessage(parentFile + " has been succesfully created.\nPlease check its access permission.");
                        }
                    }
                }
                if (parentFile != null) {
                    z10 = promptYesNo;
                }
            }
            if (z10) {
                try {
                    sync(knownHostsRepositoryID);
                } catch (Exception e10) {
                    System.err.println("sync known_hosts: " + e10);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003a, code lost:
        if (r5 != 1) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0042, code lost:
        if (r10.startsWith("[") == false) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004a, code lost:
        if (r10.indexOf("]:") <= 1) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005a, code lost:
        return check(r10.substring(1, r10.indexOf("]:")), r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005b, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int check(java.lang.String r10, byte[] r11) {
        /*
            r9 = this;
            r0 = 1
            if (r10 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.jcraft.jsch.HostKey r1 = new com.jcraft.jsch.HostKey     // Catch:{ JSchException -> 0x005f }
            r2 = 0
            r1.<init>(r10, r2, r11)     // Catch:{ JSchException -> 0x005f }
            java.util.Vector r3 = r9.pool
            monitor-enter(r3)
            r5 = r0
            r4 = r2
        L_0x000f:
            java.util.Vector r6 = r9.pool     // Catch:{ all -> 0x005c }
            int r6 = r6.size()     // Catch:{ all -> 0x005c }
            if (r4 >= r6) goto L_0x0039
            java.util.Vector r6 = r9.pool     // Catch:{ all -> 0x005c }
            java.lang.Object r6 = r6.elementAt(r4)     // Catch:{ all -> 0x005c }
            com.jcraft.jsch.HostKey r6 = (com.jcraft.jsch.HostKey) r6     // Catch:{ all -> 0x005c }
            boolean r7 = r6.isMatched(r10)     // Catch:{ all -> 0x005c }
            if (r7 == 0) goto L_0x0036
            int r7 = r6.type     // Catch:{ all -> 0x005c }
            int r8 = r1.type     // Catch:{ all -> 0x005c }
            if (r7 != r8) goto L_0x0036
            byte[] r5 = r6.key     // Catch:{ all -> 0x005c }
            boolean r5 = com.jcraft.jsch.Util.array_equals(r5, r11)     // Catch:{ all -> 0x005c }
            if (r5 == 0) goto L_0x0035
            monitor-exit(r3)     // Catch:{ all -> 0x005c }
            return r2
        L_0x0035:
            r5 = 2
        L_0x0036:
            int r4 = r4 + 1
            goto L_0x000f
        L_0x0039:
            monitor-exit(r3)     // Catch:{ all -> 0x005c }
            if (r5 != r0) goto L_0x005b
            java.lang.String r1 = "["
            boolean r1 = r10.startsWith(r1)
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = "]:"
            int r1 = r10.indexOf(r1)
            if (r1 <= r0) goto L_0x005b
            java.lang.String r1 = "]:"
            int r1 = r10.indexOf(r1)
            java.lang.String r10 = r10.substring(r0, r1)
            int r10 = r9.check(r10, r11)
            return r10
        L_0x005b:
            return r5
        L_0x005c:
            r10 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x005c }
            throw r10
        L_0x005f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KnownHosts.check(java.lang.String, byte[]):int");
    }

    /* access modifiers changed from: package-private */
    public HostKey createHashedHostKey(String str, byte[] bArr) throws JSchException {
        HashedHostKey hashedHostKey = new HashedHostKey(this, str, bArr);
        hashedHostKey.hash();
        return hashedHostKey;
    }

    /* access modifiers changed from: package-private */
    public void dump(OutputStream outputStream) throws IOException {
        try {
            synchronized (this.pool) {
                for (int i10 = 0; i10 < this.pool.size(); i10++) {
                    HostKey hostKey = (HostKey) this.pool.elementAt(i10);
                    String marker = hostKey.getMarker();
                    String host = hostKey.getHost();
                    String type = hostKey.getType();
                    String comment = hostKey.getComment();
                    if (type.equals(AntivirusInfoType.UNKNOWN)) {
                        outputStream.write(Util.str2byte(host));
                        outputStream.write(cr);
                    } else {
                        if (marker.length() != 0) {
                            outputStream.write(Util.str2byte(marker));
                            outputStream.write(space);
                        }
                        outputStream.write(Util.str2byte(host));
                        byte[] bArr = space;
                        outputStream.write(bArr);
                        outputStream.write(Util.str2byte(type));
                        outputStream.write(bArr);
                        outputStream.write(Util.str2byte(hostKey.getKey()));
                        if (comment != null) {
                            outputStream.write(bArr);
                            outputStream.write(Util.str2byte(comment));
                        }
                        outputStream.write(cr);
                    }
                }
            }
        } catch (Exception e10) {
            System.err.println(e10);
        }
    }

    public HostKey[] getHostKey() {
        return getHostKey((String) null, (String) null);
    }

    public HostKey[] getHostKey(String str, String str2) {
        HostKey[] hostKeyArr;
        synchronized (this.pool) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.pool.size(); i10++) {
                HostKey hostKey = (HostKey) this.pool.elementAt(i10);
                if (hostKey.type != 6) {
                    if (str == null || (hostKey.isMatched(str) && (str2 == null || hostKey.getType().equals(str2)))) {
                        arrayList.add(hostKey);
                    }
                }
            }
            int size = arrayList.size();
            hostKeyArr = new HostKey[size];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                hostKeyArr[i11] = (HostKey) arrayList.get(i11);
            }
            if (str != null && str.startsWith("[") && str.indexOf("]:") > 1) {
                HostKey[] hostKey2 = getHostKey(str.substring(1, str.indexOf("]:")), str2);
                if (hostKey2.length > 0) {
                    HostKey[] hostKeyArr2 = new HostKey[(hostKey2.length + size)];
                    System.arraycopy(hostKeyArr, 0, hostKeyArr2, 0, size);
                    System.arraycopy(hostKey2, 0, hostKeyArr2, size, hostKey2.length);
                    hostKeyArr = hostKeyArr2;
                }
            }
        }
        return hostKeyArr;
    }

    /* access modifiers changed from: package-private */
    public String getKnownHostsFile() {
        return this.known_hosts;
    }

    public String getKnownHostsRepositoryID() {
        return this.known_hosts;
    }

    public void remove(String str, String str2) {
        remove(str, str2, (byte[]) null);
    }

    public void remove(String str, String str2, byte[] bArr) {
        boolean z10;
        synchronized (this.pool) {
            z10 = false;
            for (int i10 = 0; i10 < this.pool.size(); i10++) {
                HostKey hostKey = (HostKey) this.pool.elementAt(i10);
                if (str == null || (hostKey.isMatched(str) && (str2 == null || (hostKey.getType().equals(str2) && (bArr == null || Util.array_equals(bArr, hostKey.key)))))) {
                    String host = hostKey.getHost();
                    if (!host.equals(str)) {
                        if (!(hostKey instanceof HashedHostKey) || !((HashedHostKey) hostKey).isHashed()) {
                            hostKey.host = deleteSubString(host, str);
                            z10 = true;
                        }
                    }
                    this.pool.removeElement(hostKey);
                    z10 = true;
                }
            }
        }
        if (z10) {
            try {
                sync();
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0125, code lost:
        r3 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00ae, code lost:
        r3 = r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setKnownHosts(java.io.InputStream r18) throws com.jcraft.jsch.JSchException {
        /*
            r17 = this;
            r8 = r17
            java.util.Vector r0 = r8.pool
            r0.removeAllElements()
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch:{ Exception -> 0x0199 }
        L_0x0010:
            r2 = 0
            r9 = r1
            r1 = r2
        L_0x0013:
            int r3 = r18.read()     // Catch:{ Exception -> 0x0199 }
            r4 = -1
            r5 = 10
            r6 = 13
            if (r3 != r4) goto L_0x0030
            if (r1 != 0) goto L_0x003d
            r18.close()     // Catch:{ IOException -> 0x0024 }
            return
        L_0x0024:
            r0 = move-exception
            r1 = r0
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r2 = r1.toString()
            r0.<init>(r2, r1)
            throw r0
        L_0x0030:
            if (r3 != r6) goto L_0x0033
            goto L_0x0013
        L_0x0033:
            if (r3 != r5) goto L_0x0036
            goto L_0x003d
        L_0x0036:
            int r7 = r9.length     // Catch:{ Exception -> 0x0199 }
            if (r7 > r1) goto L_0x018f
            r7 = 10240(0x2800, float:1.4349E-41)
            if (r1 <= r7) goto L_0x0185
        L_0x003d:
            r3 = r2
        L_0x003e:
            r7 = 9
            r10 = 32
            if (r3 >= r1) goto L_0x005b
            byte r11 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r11 == r10) goto L_0x0058
            if (r11 != r7) goto L_0x004b
            goto L_0x0058
        L_0x004b:
            r12 = 35
            if (r11 != r12) goto L_0x005b
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
        L_0x0053:
            r8.addInvalidLine(r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0182
        L_0x0058:
            int r3 = r3 + 1
            goto L_0x003e
        L_0x005b:
            if (r3 < r1) goto L_0x0062
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0053
        L_0x0062:
            r0.setLength(r2)     // Catch:{ Exception -> 0x0199 }
        L_0x0065:
            if (r3 >= r1) goto L_0x0077
            int r11 = r3 + 1
            byte r3 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r3 == r10) goto L_0x0076
            if (r3 != r7) goto L_0x0070
            goto L_0x0076
        L_0x0070:
            char r3 = (char) r3     // Catch:{ Exception -> 0x0199 }
            r0.append(r3)     // Catch:{ Exception -> 0x0199 }
            r3 = r11
            goto L_0x0065
        L_0x0076:
            r3 = r11
        L_0x0077:
            java.lang.String r11 = r0.toString()     // Catch:{ Exception -> 0x0199 }
            if (r3 >= r1) goto L_0x017c
            int r12 = r11.length()     // Catch:{ Exception -> 0x0199 }
            if (r12 != 0) goto L_0x0085
            goto L_0x017c
        L_0x0085:
            if (r3 >= r1) goto L_0x0090
            byte r12 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r12 == r10) goto L_0x008d
            if (r12 != r7) goto L_0x0090
        L_0x008d:
            int r3 = r3 + 1
            goto L_0x0085
        L_0x0090:
            java.lang.String r12 = ""
            char r13 = r11.charAt(r2)     // Catch:{ Exception -> 0x0199 }
            r14 = 64
            if (r13 != r14) goto L_0x00cc
            r0.setLength(r2)     // Catch:{ Exception -> 0x0199 }
        L_0x009d:
            if (r3 >= r1) goto L_0x00af
            int r12 = r3 + 1
            byte r3 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r3 == r10) goto L_0x00ae
            if (r3 != r7) goto L_0x00a8
            goto L_0x00ae
        L_0x00a8:
            char r3 = (char) r3     // Catch:{ Exception -> 0x0199 }
            r0.append(r3)     // Catch:{ Exception -> 0x0199 }
            r3 = r12
            goto L_0x009d
        L_0x00ae:
            r3 = r12
        L_0x00af:
            java.lang.String r12 = r0.toString()     // Catch:{ Exception -> 0x0199 }
            if (r3 >= r1) goto L_0x00c7
            int r13 = r12.length()     // Catch:{ Exception -> 0x0199 }
            if (r13 != 0) goto L_0x00bc
            goto L_0x00c7
        L_0x00bc:
            if (r3 >= r1) goto L_0x00d1
            byte r13 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r13 == r10) goto L_0x00c4
            if (r13 != r7) goto L_0x00d1
        L_0x00c4:
            int r3 = r3 + 1
            goto L_0x00bc
        L_0x00c7:
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0053
        L_0x00cc:
            r16 = r12
            r12 = r11
            r11 = r16
        L_0x00d1:
            r0.setLength(r2)     // Catch:{ Exception -> 0x0199 }
        L_0x00d4:
            if (r3 >= r1) goto L_0x00e6
            int r13 = r3 + 1
            byte r3 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r3 == r10) goto L_0x00e5
            if (r3 != r7) goto L_0x00df
            goto L_0x00e5
        L_0x00df:
            char r3 = (char) r3     // Catch:{ Exception -> 0x0199 }
            r0.append(r3)     // Catch:{ Exception -> 0x0199 }
            r3 = r13
            goto L_0x00d4
        L_0x00e5:
            r3 = r13
        L_0x00e6:
            java.lang.String r13 = r0.toString()     // Catch:{ Exception -> 0x0199 }
            int r14 = com.jcraft.jsch.HostKey.name2type(r13)     // Catch:{ Exception -> 0x0199 }
            r15 = 6
            if (r14 == r15) goto L_0x00f6
            int r4 = com.jcraft.jsch.HostKey.name2type(r13)     // Catch:{ Exception -> 0x0199 }
            goto L_0x00f7
        L_0x00f6:
            r3 = r1
        L_0x00f7:
            r13 = r4
            if (r3 < r1) goto L_0x0100
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0053
        L_0x0100:
            if (r3 >= r1) goto L_0x010b
            byte r4 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r4 == r10) goto L_0x0108
            if (r4 != r7) goto L_0x010b
        L_0x0108:
            int r3 = r3 + 1
            goto L_0x0100
        L_0x010b:
            r0.setLength(r2)     // Catch:{ Exception -> 0x0199 }
        L_0x010e:
            if (r3 >= r1) goto L_0x0126
            int r4 = r3 + 1
            byte r3 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r3 != r6) goto L_0x0117
            goto L_0x0123
        L_0x0117:
            if (r3 != r5) goto L_0x011a
            goto L_0x0125
        L_0x011a:
            if (r3 == r10) goto L_0x0125
            if (r3 != r7) goto L_0x011f
            goto L_0x0125
        L_0x011f:
            char r3 = (char) r3     // Catch:{ Exception -> 0x0199 }
            r0.append(r3)     // Catch:{ Exception -> 0x0199 }
        L_0x0123:
            r3 = r4
            goto L_0x010e
        L_0x0125:
            r3 = r4
        L_0x0126:
            java.lang.String r4 = r0.toString()     // Catch:{ Exception -> 0x0199 }
            int r14 = r4.length()     // Catch:{ Exception -> 0x0199 }
            if (r14 != 0) goto L_0x0136
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0053
        L_0x0136:
            if (r3 >= r1) goto L_0x0141
            byte r14 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r14 == r10) goto L_0x013e
            if (r14 != r7) goto L_0x0141
        L_0x013e:
            int r3 = r3 + 1
            goto L_0x0136
        L_0x0141:
            if (r3 >= r1) goto L_0x015d
            r0.setLength(r2)     // Catch:{ Exception -> 0x0199 }
        L_0x0146:
            if (r3 >= r1) goto L_0x0158
            int r7 = r3 + 1
            byte r3 = r9[r3]     // Catch:{ Exception -> 0x0199 }
            if (r3 != r6) goto L_0x014f
            goto L_0x0156
        L_0x014f:
            if (r3 != r5) goto L_0x0152
            goto L_0x0158
        L_0x0152:
            char r3 = (char) r3     // Catch:{ Exception -> 0x0199 }
            r0.append(r3)     // Catch:{ Exception -> 0x0199 }
        L_0x0156:
            r3 = r7
            goto L_0x0146
        L_0x0158:
            java.lang.String r1 = r0.toString()     // Catch:{ Exception -> 0x0199 }
            goto L_0x015e
        L_0x015d:
            r1 = 0
        L_0x015e:
            r7 = r1
            com.jcraft.jsch.KnownHosts$HashedHostKey r10 = new com.jcraft.jsch.KnownHosts$HashedHostKey     // Catch:{ Exception -> 0x0199 }
            byte[] r1 = com.jcraft.jsch.Util.str2byte(r4)     // Catch:{ Exception -> 0x0199 }
            int r3 = r4.length()     // Catch:{ Exception -> 0x0199 }
            byte[] r6 = com.jcraft.jsch.Util.fromBase64(r1, r2, r3)     // Catch:{ Exception -> 0x0199 }
            r1 = r10
            r2 = r17
            r3 = r11
            r4 = r12
            r5 = r13
            r1.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0199 }
            java.util.Vector r1 = r8.pool     // Catch:{ Exception -> 0x0199 }
            r1.addElement(r10)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0182
        L_0x017c:
            java.lang.String r1 = com.jcraft.jsch.Util.byte2str(r9, r2, r1)     // Catch:{ Exception -> 0x0199 }
            goto L_0x0053
        L_0x0182:
            r1 = r9
            goto L_0x0010
        L_0x0185:
            int r4 = r9.length     // Catch:{ Exception -> 0x0199 }
            int r4 = r4 * 2
            byte[] r4 = new byte[r4]     // Catch:{ Exception -> 0x0199 }
            int r5 = r9.length     // Catch:{ Exception -> 0x0199 }
            java.lang.System.arraycopy(r9, r2, r4, r2, r5)     // Catch:{ Exception -> 0x0199 }
            r9 = r4
        L_0x018f:
            int r4 = r1 + 1
            byte r3 = (byte) r3     // Catch:{ Exception -> 0x0199 }
            r9[r1] = r3     // Catch:{ Exception -> 0x0199 }
            r1 = r4
            goto L_0x0013
        L_0x0197:
            r0 = move-exception
            goto L_0x01ab
        L_0x0199:
            r0 = move-exception
            boolean r1 = r0 instanceof com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0197 }
            if (r1 != 0) goto L_0x01a8
            com.jcraft.jsch.JSchException r1 = new com.jcraft.jsch.JSchException     // Catch:{ all -> 0x0197 }
            java.lang.String r2 = r0.toString()     // Catch:{ all -> 0x0197 }
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0197 }
            throw r1     // Catch:{ all -> 0x0197 }
        L_0x01a8:
            com.jcraft.jsch.JSchException r0 = (com.jcraft.jsch.JSchException) r0     // Catch:{ all -> 0x0197 }
            throw r0     // Catch:{ all -> 0x0197 }
        L_0x01ab:
            r18.close()     // Catch:{ IOException -> 0x01af }
            throw r0
        L_0x01af:
            r0 = move-exception
            r1 = r0
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.String r2 = r1.toString()
            r0.<init>(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KnownHosts.setKnownHosts(java.io.InputStream):void");
    }

    /* access modifiers changed from: package-private */
    public void setKnownHosts(String str) throws JSchException {
        try {
            this.known_hosts = str;
            setKnownHosts((InputStream) new FileInputStream(Util.checkTilde(str)));
        } catch (FileNotFoundException unused) {
        }
    }

    /* access modifiers changed from: protected */
    public void sync() throws IOException {
        String str = this.known_hosts;
        if (str != null) {
            sync(str);
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void sync(String str) throws IOException {
        if (str != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(Util.checkTilde(str));
            dump(fileOutputStream);
            fileOutputStream.close();
        }
    }
}
