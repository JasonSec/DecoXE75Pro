package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import org.bouncycastle.asn1.y;
import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.g;

public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;
    private List<XMSSNode> authenticationPath;
    private int index;

    /* renamed from: k  reason: collision with root package name */
    private int f101927k;
    private Map<Integer, XMSSNode> keep;
    private transient int maxIndex;
    private Map<Integer, LinkedList<XMSSNode>> retain;
    private XMSSNode root;
    private Stack<XMSSNode> stack;
    private final List<BDSTreeHash> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient h wotsPlus;

    BDS(BDS bds) {
        this.wotsPlus = new h(bds.wotsPlus.e());
        this.treeHeight = bds.treeHeight;
        this.f101927k = bds.f101927k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash a10 : bds.treeHashInstances) {
            this.treeHashInstances.add(a10.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
    }

    private BDS(BDS bds, int i10, y yVar) {
        this.wotsPlus = new h(new j(yVar));
        this.treeHeight = bds.treeHeight;
        this.f101927k = bds.f101927k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash a10 : bds.treeHashInstances) {
            this.treeHashInstances.add(a10.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = i10;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, y yVar) {
        this.wotsPlus = new h(new j(yVar));
        this.treeHeight = bds.treeHeight;
        this.f101927k = bds.f101927k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash a10 : bds.treeHashInstances) {
            this.treeHashInstances.add(a10.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, byte[] bArr, byte[] bArr2, g gVar) {
        this.wotsPlus = new h(bds.wotsPlus.e());
        this.treeHeight = bds.treeHeight;
        this.f101927k = bds.f101927k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash a10 : bds.treeHashInstances) {
            this.treeHashInstances.add(a10.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = false;
        nextAuthenticationPath(bArr, bArr2, gVar);
    }

    BDS(d0 d0Var, int i10, int i11) {
        this(d0Var.i(), d0Var.b(), d0Var.c(), i11);
        this.maxIndex = i10;
        this.index = i11;
        this.used = true;
    }

    BDS(d0 d0Var, byte[] bArr, byte[] bArr2, g gVar) {
        this(d0Var.i(), d0Var.b(), d0Var.c(), (1 << d0Var.b()) - 1);
        initialize(bArr, bArr2, gVar);
    }

    BDS(d0 d0Var, byte[] bArr, byte[] bArr2, g gVar, int i10) {
        this(d0Var.i(), d0Var.b(), d0Var.c(), (1 << d0Var.b()) - 1);
        initialize(bArr, bArr2, gVar);
        while (this.index < i10) {
            nextAuthenticationPath(bArr, bArr2, gVar);
            this.used = false;
        }
    }

    private BDS(h hVar, int i10, int i11, int i12) {
        this.wotsPlus = hVar;
        this.treeHeight = i10;
        this.maxIndex = i12;
        this.f101927k = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i13 = i10 - i11;
            if (i13 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.treeHashInstances.add(new BDSTreeHash(i14));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash next : this.treeHashInstances) {
            if (!next.g() && next.h()) {
                if (bDSTreeHash == null || next.b() < bDSTreeHash.b() || (next.b() == bDSTreeHash.b() && next.d() < bDSTreeHash.d())) {
                    bDSTreeHash = next;
                }
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, g gVar) {
        if (gVar != null) {
            f fVar = (f) ((f.b) ((f.b) new f.b().h(gVar.b())).i(gVar.c())).e();
            d dVar = (d) ((d.b) ((d.b) new d.b().h(gVar.b())).i(gVar.c())).e();
            for (int i10 = 0; i10 < (1 << this.treeHeight); i10++) {
                gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(i10).n(gVar.f()).o(gVar.g()).g(gVar.a())).e();
                h hVar = this.wotsPlus;
                hVar.l(hVar.k(bArr2, gVar), bArr);
                l g10 = this.wotsPlus.g(gVar);
                fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().h(fVar.b())).i(fVar.c())).n(i10).o(fVar.g()).p(fVar.h()).g(fVar.a())).e();
                XMSSNode a10 = b0.a(this.wotsPlus, g10, fVar);
                dVar = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar.b())).i(dVar.c())).n(i10).g(dVar.a())).e();
                while (!this.stack.isEmpty() && this.stack.peek().getHeight() == a10.getHeight()) {
                    int height = i10 / (1 << a10.getHeight());
                    if (height == 1) {
                        this.authenticationPath.add(a10);
                    }
                    if (height == 3 && a10.getHeight() < this.treeHeight - this.f101927k) {
                        this.treeHashInstances.get(a10.getHeight()).i(a10);
                    }
                    if (height >= 3 && (height & 1) == 1 && a10.getHeight() >= this.treeHeight - this.f101927k && a10.getHeight() <= this.treeHeight - 2) {
                        if (this.retain.get(Integer.valueOf(a10.getHeight())) == null) {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(a10);
                            this.retain.put(Integer.valueOf(a10.getHeight()), linkedList);
                        } else {
                            this.retain.get(Integer.valueOf(a10.getHeight())).add(a10);
                        }
                    }
                    d dVar2 = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar.b())).i(dVar.c())).m(dVar.g()).n((dVar.h() - 1) / 2).g(dVar.a())).e();
                    XMSSNode b10 = b0.b(this.wotsPlus, this.stack.pop(), a10, dVar2);
                    XMSSNode xMSSNode = new XMSSNode(b10.getHeight() + 1, b10.getValue());
                    dVar = (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar2.b())).i(dVar2.c())).m(dVar2.g() + 1).n(dVar2.h()).g(dVar2.a())).e();
                    a10 = xMSSNode;
                }
                this.stack.push(a10);
            }
            this.root = this.stack.pop();
            return;
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, g gVar) {
        Object obj;
        List<XMSSNode> list;
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        } else if (!this.used) {
            int i10 = this.index;
            if (i10 <= this.maxIndex - 1) {
                int c10 = k0.c(i10, this.treeHeight);
                if (((this.index >> (c10 + 1)) & 1) == 0 && c10 < this.treeHeight - 1) {
                    this.keep.put(Integer.valueOf(c10), this.authenticationPath.get(c10));
                }
                f fVar = (f) ((f.b) ((f.b) new f.b().h(gVar.b())).i(gVar.c())).e();
                d dVar = (d) ((d.b) ((d.b) new d.b().h(gVar.b())).i(gVar.c())).e();
                if (c10 == 0) {
                    gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().h(gVar.b())).i(gVar.c())).p(this.index).n(gVar.f()).o(gVar.g()).g(gVar.a())).e();
                    h hVar = this.wotsPlus;
                    hVar.l(hVar.k(bArr2, gVar), bArr);
                    this.authenticationPath.set(0, b0.a(this.wotsPlus, this.wotsPlus.g(gVar), (f) ((f.b) ((f.b) ((f.b) new f.b().h(fVar.b())).i(fVar.c())).n(this.index).o(fVar.g()).p(fVar.h()).g(fVar.a())).e()));
                } else {
                    int i11 = c10 - 1;
                    h hVar2 = this.wotsPlus;
                    hVar2.l(hVar2.k(bArr2, gVar), bArr);
                    XMSSNode b10 = b0.b(this.wotsPlus, this.authenticationPath.get(i11), this.keep.get(Integer.valueOf(i11)), (d) ((d.b) ((d.b) ((d.b) new d.b().h(dVar.b())).i(dVar.c())).m(i11).n(this.index >> c10).g(dVar.a())).e());
                    this.authenticationPath.set(c10, new XMSSNode(b10.getHeight() + 1, b10.getValue()));
                    this.keep.remove(Integer.valueOf(i11));
                    for (int i12 = 0; i12 < c10; i12++) {
                        if (i12 < this.treeHeight - this.f101927k) {
                            list = this.authenticationPath;
                            obj = this.treeHashInstances.get(i12).e();
                        } else {
                            list = this.authenticationPath;
                            obj = this.retain.get(Integer.valueOf(i12)).removeFirst();
                        }
                        list.set(i12, obj);
                    }
                    int min = Math.min(c10, this.treeHeight - this.f101927k);
                    for (int i13 = 0; i13 < min; i13++) {
                        int i14 = this.index + 1 + ((1 << i13) * 3);
                        if (i14 < (1 << this.treeHeight)) {
                            this.treeHashInstances.get(i13).f(i14);
                        }
                    }
                }
                for (int i15 = 0; i15 < ((this.treeHeight - this.f101927k) >> 1); i15++) {
                    BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
                    if (bDSTreeHashInstanceForUpdate != null) {
                        bDSTreeHashInstanceForUpdate.j(this.stack, this.wotsPlus, bArr, bArr2, gVar);
                    }
                }
                this.index++;
                return;
            }
            throw new IllegalStateException("index out of bounds");
        } else {
            throw new IllegalStateException("index already used");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.treeHeight) - 1;
        int i10 = this.maxIndex;
        if (i10 > (1 << this.treeHeight) - 1 || this.index > i10 + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        } else if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        } else if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        } else if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        } else if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        } else if (!k0.n(this.treeHeight, (long) this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.maxIndex);
    }

    /* access modifiers changed from: protected */
    public List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        for (XMSSNode add : this.authenticationPath) {
            arrayList.add(add);
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public int getIndex() {
        return this.index;
    }

    public int getMaxIndex() {
        return this.maxIndex;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, g gVar) {
        return new BDS(this, bArr, bArr2, gVar);
    }

    /* access modifiers changed from: protected */
    public XMSSNode getRoot() {
        return this.root;
    }

    /* access modifiers changed from: protected */
    public int getTreeHeight() {
        return this.treeHeight;
    }

    /* access modifiers changed from: package-private */
    public boolean isUsed() {
        return this.used;
    }

    /* access modifiers changed from: package-private */
    public void markUsed() {
        this.used = true;
    }

    public BDS withMaxIndex(int i10, y yVar) {
        return new BDS(this, i10, yVar);
    }

    public BDS withWOTSDigest(y yVar) {
        return new BDS(this, yVar);
    }
}
