package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;

class BDSTreeHash implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    private boolean finished = false;
    private int height;
    private final int initialHeight;
    private boolean initialized = false;
    private int nextIndex;
    private XMSSNode tailNode;

    BDSTreeHash(int i10) {
        this.initialHeight = i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.initialHeight);
        bDSTreeHash.tailNode = this.tailNode;
        bDSTreeHash.height = this.height;
        bDSTreeHash.nextIndex = this.nextIndex;
        bDSTreeHash.initialized = this.initialized;
        bDSTreeHash.finished = this.finished;
        return bDSTreeHash;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        if (!this.initialized || this.finished) {
            return Integer.MAX_VALUE;
        }
        return this.height;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.nextIndex;
    }

    public XMSSNode e() {
        return this.tailNode;
    }

    /* access modifiers changed from: package-private */
    public void f(int i10) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i10;
        this.initialized = true;
        this.finished = false;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return this.finished;
    }

    /* access modifiers changed from: package-private */
    public boolean h() {
        return this.initialized;
    }

    /* access modifiers changed from: package-private */
    public void i(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height2 = xMSSNode.getHeight();
        this.height = height2;
        if (height2 == this.initialHeight) {
            this.finished = true;
        }
    }

    /* JADX WARNING: type inference failed for: r7v17, types: [org.bouncycastle.pqc.crypto.xmss.o] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(java.util.Stack<org.bouncycastle.pqc.crypto.xmss.XMSSNode> r5, org.bouncycastle.pqc.crypto.xmss.h r6, byte[] r7, byte[] r8, org.bouncycastle.pqc.crypto.xmss.g r9) {
        /*
            r4 = this;
            if (r9 == 0) goto L_0x021e
            boolean r0 = r4.finished
            if (r0 != 0) goto L_0x0216
            boolean r0 = r4.initialized
            if (r0 == 0) goto L_0x0216
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = new org.bouncycastle.pqc.crypto.xmss.g$b
            r0.<init>()
            int r1 = r9.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r0 = r0.h(r1)
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = (org.bouncycastle.pqc.crypto.xmss.g.b) r0
            long r1 = r9.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r0 = r0.i(r1)
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = (org.bouncycastle.pqc.crypto.xmss.g.b) r0
            int r1 = r4.nextIndex
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = r0.p(r1)
            int r1 = r9.f()
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = r0.n(r1)
            int r1 = r9.g()
            org.bouncycastle.pqc.crypto.xmss.g$b r0 = r0.o(r1)
            int r9 = r9.a()
            org.bouncycastle.pqc.crypto.xmss.o$a r9 = r0.g(r9)
            org.bouncycastle.pqc.crypto.xmss.g$b r9 = (org.bouncycastle.pqc.crypto.xmss.g.b) r9
            org.bouncycastle.pqc.crypto.xmss.o r9 = r9.e()
            org.bouncycastle.pqc.crypto.xmss.g r9 = (org.bouncycastle.pqc.crypto.xmss.g) r9
            org.bouncycastle.pqc.crypto.xmss.f$b r0 = new org.bouncycastle.pqc.crypto.xmss.f$b
            r0.<init>()
            int r1 = r9.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r0 = r0.h(r1)
            org.bouncycastle.pqc.crypto.xmss.f$b r0 = (org.bouncycastle.pqc.crypto.xmss.f.b) r0
            long r1 = r9.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r0 = r0.i(r1)
            org.bouncycastle.pqc.crypto.xmss.f$b r0 = (org.bouncycastle.pqc.crypto.xmss.f.b) r0
            int r1 = r4.nextIndex
            org.bouncycastle.pqc.crypto.xmss.f$b r0 = r0.n(r1)
            org.bouncycastle.pqc.crypto.xmss.o r0 = r0.e()
            org.bouncycastle.pqc.crypto.xmss.f r0 = (org.bouncycastle.pqc.crypto.xmss.f) r0
            org.bouncycastle.pqc.crypto.xmss.d$b r1 = new org.bouncycastle.pqc.crypto.xmss.d$b
            r1.<init>()
            int r2 = r9.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r1 = r1.h(r2)
            org.bouncycastle.pqc.crypto.xmss.d$b r1 = (org.bouncycastle.pqc.crypto.xmss.d.b) r1
            long r2 = r9.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r1 = r1.i(r2)
            org.bouncycastle.pqc.crypto.xmss.d$b r1 = (org.bouncycastle.pqc.crypto.xmss.d.b) r1
            int r2 = r4.nextIndex
            org.bouncycastle.pqc.crypto.xmss.d$b r1 = r1.n(r2)
            org.bouncycastle.pqc.crypto.xmss.o r1 = r1.e()
            org.bouncycastle.pqc.crypto.xmss.d r1 = (org.bouncycastle.pqc.crypto.xmss.d) r1
            byte[] r8 = r6.k(r8, r9)
            r6.l(r8, r7)
            org.bouncycastle.pqc.crypto.xmss.l r7 = r6.g(r9)
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r7 = org.bouncycastle.pqc.crypto.xmss.b0.a(r6, r7, r0)
        L_0x00a2:
            boolean r8 = r5.isEmpty()
            r9 = 1
            if (r8 != 0) goto L_0x0159
            java.lang.Object r8 = r5.peek()
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r8 = (org.bouncycastle.pqc.crypto.xmss.XMSSNode) r8
            int r8 = r8.getHeight()
            int r0 = r7.getHeight()
            if (r8 != r0) goto L_0x0159
            java.lang.Object r8 = r5.peek()
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r8 = (org.bouncycastle.pqc.crypto.xmss.XMSSNode) r8
            int r8 = r8.getHeight()
            int r0 = r4.initialHeight
            if (r8 == r0) goto L_0x0159
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = new org.bouncycastle.pqc.crypto.xmss.d$b
            r8.<init>()
            int r0 = r1.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r8 = r8.h(r0)
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = (org.bouncycastle.pqc.crypto.xmss.d.b) r8
            long r2 = r1.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r8 = r8.i(r2)
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = (org.bouncycastle.pqc.crypto.xmss.d.b) r8
            int r0 = r1.g()
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = r8.m(r0)
            int r0 = r1.h()
            int r0 = r0 - r9
            int r0 = r0 / 2
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = r8.n(r0)
            int r0 = r1.a()
            org.bouncycastle.pqc.crypto.xmss.o$a r8 = r8.g(r0)
            org.bouncycastle.pqc.crypto.xmss.d$b r8 = (org.bouncycastle.pqc.crypto.xmss.d.b) r8
            org.bouncycastle.pqc.crypto.xmss.o r8 = r8.e()
            org.bouncycastle.pqc.crypto.xmss.d r8 = (org.bouncycastle.pqc.crypto.xmss.d) r8
            java.lang.Object r0 = r5.pop()
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r0 = (org.bouncycastle.pqc.crypto.xmss.XMSSNode) r0
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r7 = org.bouncycastle.pqc.crypto.xmss.b0.b(r6, r0, r7, r8)
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r0 = new org.bouncycastle.pqc.crypto.xmss.XMSSNode
            int r1 = r7.getHeight()
            int r1 = r1 + r9
            byte[] r7 = r7.getValue()
            r0.<init>(r1, r7)
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = new org.bouncycastle.pqc.crypto.xmss.d$b
            r7.<init>()
            int r1 = r8.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r7 = r7.h(r1)
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = (org.bouncycastle.pqc.crypto.xmss.d.b) r7
            long r1 = r8.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r7 = r7.i(r1)
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = (org.bouncycastle.pqc.crypto.xmss.d.b) r7
            int r1 = r8.g()
            int r1 = r1 + r9
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = r7.m(r1)
            int r9 = r8.h()
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = r7.n(r9)
            int r8 = r8.a()
            org.bouncycastle.pqc.crypto.xmss.o$a r7 = r7.g(r8)
            org.bouncycastle.pqc.crypto.xmss.d$b r7 = (org.bouncycastle.pqc.crypto.xmss.d.b) r7
            org.bouncycastle.pqc.crypto.xmss.o r7 = r7.e()
            r1 = r7
            org.bouncycastle.pqc.crypto.xmss.d r1 = (org.bouncycastle.pqc.crypto.xmss.d) r1
            r7 = r0
            goto L_0x00a2
        L_0x0159:
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r8 = r4.tailNode
            if (r8 != 0) goto L_0x0161
            r4.tailNode = r7
            goto L_0x01fd
        L_0x0161:
            int r8 = r8.getHeight()
            int r0 = r7.getHeight()
            if (r8 != r0) goto L_0x01fa
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = new org.bouncycastle.pqc.crypto.xmss.d$b
            r5.<init>()
            int r8 = r1.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r5 = r5.h(r8)
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = (org.bouncycastle.pqc.crypto.xmss.d.b) r5
            long r2 = r1.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r5 = r5.i(r2)
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = (org.bouncycastle.pqc.crypto.xmss.d.b) r5
            int r8 = r1.g()
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = r5.m(r8)
            int r8 = r1.h()
            int r8 = r8 - r9
            int r8 = r8 / 2
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = r5.n(r8)
            int r8 = r1.a()
            org.bouncycastle.pqc.crypto.xmss.o$a r5 = r5.g(r8)
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = (org.bouncycastle.pqc.crypto.xmss.d.b) r5
            org.bouncycastle.pqc.crypto.xmss.o r5 = r5.e()
            org.bouncycastle.pqc.crypto.xmss.d r5 = (org.bouncycastle.pqc.crypto.xmss.d) r5
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r8 = r4.tailNode
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r6 = org.bouncycastle.pqc.crypto.xmss.b0.b(r6, r8, r7, r5)
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r7 = new org.bouncycastle.pqc.crypto.xmss.XMSSNode
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r8 = r4.tailNode
            int r8 = r8.getHeight()
            int r8 = r8 + r9
            byte[] r6 = r6.getValue()
            r7.<init>(r8, r6)
            r4.tailNode = r7
            org.bouncycastle.pqc.crypto.xmss.d$b r6 = new org.bouncycastle.pqc.crypto.xmss.d$b
            r6.<init>()
            int r8 = r5.b()
            org.bouncycastle.pqc.crypto.xmss.o$a r6 = r6.h(r8)
            org.bouncycastle.pqc.crypto.xmss.d$b r6 = (org.bouncycastle.pqc.crypto.xmss.d.b) r6
            long r0 = r5.c()
            org.bouncycastle.pqc.crypto.xmss.o$a r6 = r6.i(r0)
            org.bouncycastle.pqc.crypto.xmss.d$b r6 = (org.bouncycastle.pqc.crypto.xmss.d.b) r6
            int r8 = r5.g()
            int r8 = r8 + r9
            org.bouncycastle.pqc.crypto.xmss.d$b r6 = r6.m(r8)
            int r8 = r5.h()
            org.bouncycastle.pqc.crypto.xmss.d$b r6 = r6.n(r8)
            int r5 = r5.a()
            org.bouncycastle.pqc.crypto.xmss.o$a r5 = r6.g(r5)
            org.bouncycastle.pqc.crypto.xmss.d$b r5 = (org.bouncycastle.pqc.crypto.xmss.d.b) r5
            org.bouncycastle.pqc.crypto.xmss.o r5 = r5.e()
            org.bouncycastle.pqc.crypto.xmss.d r5 = (org.bouncycastle.pqc.crypto.xmss.d) r5
            goto L_0x01fd
        L_0x01fa:
            r5.push(r7)
        L_0x01fd:
            org.bouncycastle.pqc.crypto.xmss.XMSSNode r5 = r4.tailNode
            int r5 = r5.getHeight()
            int r6 = r4.initialHeight
            if (r5 != r6) goto L_0x020a
            r4.finished = r9
            goto L_0x0215
        L_0x020a:
            int r5 = r7.getHeight()
            r4.height = r5
            int r5 = r4.nextIndex
            int r5 = r5 + r9
            r4.nextIndex = r5
        L_0x0215:
            return
        L_0x0216:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "finished or not initialized"
            r5.<init>(r6)
            throw r5
        L_0x021e:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "otsHashAddress == null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.xmss.BDSTreeHash.j(java.util.Stack, org.bouncycastle.pqc.crypto.xmss.h, byte[], byte[], org.bouncycastle.pqc.crypto.xmss.g):void");
    }
}
