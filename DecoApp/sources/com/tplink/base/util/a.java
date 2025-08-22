package com.tplink.base.util;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f45311d = 128;

    /* renamed from: a  reason: collision with root package name */
    private b f45312a = new b();

    /* renamed from: b  reason: collision with root package name */
    private List<String> f45313b;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, List<Integer>> f45314c;

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        String f45315a;

        /* renamed from: b  reason: collision with root package name */
        b[] f45316b;

        /* renamed from: c  reason: collision with root package name */
        b f45317c;

        private b() {
            this.f45316b = new b[128];
        }

        public boolean a() {
            return this.f45315a != null;
        }
    }

    public a(List<String> list) {
        this.f45313b = list;
        a();
        b();
    }

    private void a() {
        for (String next : this.f45313b) {
            b bVar = this.f45312a;
            for (int i10 = 0; i10 < next.length(); i10++) {
                char charAt = next.charAt(i10);
                b[] bVarArr = bVar.f45316b;
                if (bVarArr[charAt] == null) {
                    bVarArr[charAt] = new b();
                }
                bVar = bVar.f45316b[charAt];
            }
            bVar.f45315a = next;
        }
    }

    private void b() {
        b bVar;
        b bVar2;
        LinkedList linkedList = new LinkedList();
        for (b bVar3 : this.f45312a.f45316b) {
            if (bVar3 != null) {
                bVar3.f45317c = this.f45312a;
                linkedList.addLast(bVar3);
            }
        }
        while (!linkedList.isEmpty()) {
            b bVar4 = (b) linkedList.removeFirst();
            int i10 = 0;
            while (true) {
                b[] bVarArr = bVar4.f45316b;
                if (i10 < bVarArr.length) {
                    b bVar5 = bVarArr[i10];
                    if (bVar5 != null) {
                        linkedList.addLast(bVar5);
                        b bVar6 = bVar4.f45317c;
                        while (true) {
                            if (bVar6 == null) {
                                bVar = bVar4.f45316b[i10];
                                bVar2 = this.f45312a;
                                break;
                            }
                            bVar2 = bVar6.f45316b[i10];
                            if (bVar2 != null) {
                                bVar = bVar4.f45316b[i10];
                                break;
                            }
                            bVar6 = bVar6.f45317c;
                        }
                        bVar.f45317c = bVar2;
                    }
                    i10++;
                }
            }
        }
    }

    public HashMap<String, List<Integer>> c(String str) {
        this.f45314c = new HashMap<>();
        for (String put : this.f45313b) {
            this.f45314c.put(put, new LinkedList());
        }
        b bVar = this.f45312a;
        int i10 = 0;
        while (i10 < str.length()) {
            b bVar2 = bVar.f45316b[str.charAt(i10)];
            if (bVar2 != null) {
                if (bVar2.a()) {
                    this.f45314c.get(bVar2.f45315a).add(Integer.valueOf((i10 - bVar2.f45315a.length()) + 1));
                }
                b bVar3 = bVar2.f45317c;
                if (bVar3 != null && bVar3.a()) {
                    this.f45314c.get(bVar2.f45317c.f45315a).add(Integer.valueOf((i10 - bVar2.f45317c.f45315a.length()) + 1));
                }
                i10++;
                bVar = bVar2;
            } else {
                bVar = bVar.f45317c;
                if (bVar == null) {
                    bVar = this.f45312a;
                    i10++;
                }
            }
        }
        return this.f45314c;
    }
}
