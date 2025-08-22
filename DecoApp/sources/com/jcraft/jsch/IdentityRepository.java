package com.jcraft.jsch;

import java.util.Vector;

public interface IdentityRepository {
    public static final int NOTRUNNING = 1;
    public static final int RUNNING = 2;
    public static final int UNAVAILABLE = 0;

    public static class Wrapper implements IdentityRepository {
        private Vector cache;
        private IdentityRepository ir;
        private boolean keep_in_cache;

        Wrapper(IdentityRepository identityRepository) {
            this(identityRepository, false);
        }

        Wrapper(IdentityRepository identityRepository, boolean z10) {
            this.cache = new Vector();
            this.ir = identityRepository;
            this.keep_in_cache = z10;
        }

        /* access modifiers changed from: package-private */
        public void add(Identity identity) {
            if (this.keep_in_cache || identity.isEncrypted() || !(identity instanceof IdentityFile)) {
                this.cache.addElement(identity);
                return;
            }
            try {
                this.ir.add(((IdentityFile) identity).getKeyPair().forSSHAgent());
            } catch (JSchException unused) {
            }
        }

        public boolean add(byte[] bArr) {
            return this.ir.add(bArr);
        }

        /* access modifiers changed from: package-private */
        public void check() {
            if (this.cache.size() > 0) {
                Object[] array = this.cache.toArray();
                for (Object obj : array) {
                    Identity identity = (Identity) obj;
                    this.cache.removeElement(identity);
                    add(identity);
                }
            }
        }

        public Vector getIdentities() {
            Vector vector = new Vector();
            for (int i10 = 0; i10 < this.cache.size(); i10++) {
                vector.add((Identity) this.cache.elementAt(i10));
            }
            Vector identities = this.ir.getIdentities();
            for (int i11 = 0; i11 < identities.size(); i11++) {
                vector.add(identities.elementAt(i11));
            }
            return vector;
        }

        public String getName() {
            return this.ir.getName();
        }

        public int getStatus() {
            return this.ir.getStatus();
        }

        public boolean remove(byte[] bArr) {
            return this.ir.remove(bArr);
        }

        public void removeAll() {
            this.cache.removeAllElements();
            this.ir.removeAll();
        }
    }

    boolean add(byte[] bArr);

    Vector getIdentities();

    String getName();

    int getStatus();

    boolean remove(byte[] bArr);

    void removeAll();
}
