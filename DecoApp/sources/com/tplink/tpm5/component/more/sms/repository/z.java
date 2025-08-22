package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class z {

    /* renamed from: a  reason: collision with root package name */
    private String f65028a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f65029b = "";

    /* renamed from: c  reason: collision with root package name */
    private boolean f65030c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f65031d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, SmsV2NumBean> f65032e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private Map<String, a> f65033f = new HashMap();

    public class a {

        /* renamed from: a  reason: collision with root package name */
        private int f65034a;

        /* renamed from: b  reason: collision with root package name */
        private int f65035b;

        /* renamed from: c  reason: collision with root package name */
        private String f65036c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f65037d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f65038e;

        /* renamed from: f  reason: collision with root package name */
        private Map<Integer, SmsV2Bean> f65039f;

        public a() {
            this.f65034a = -1;
            this.f65035b = -1;
            this.f65039f = new HashMap();
        }

        public a(String str) {
            this.f65034a = -1;
            this.f65035b = -1;
            this.f65036c = str;
            this.f65039f = new HashMap();
        }

        public void b(List<SmsV2Bean> list, int i10) {
            if (!list.isEmpty()) {
                boolean z10 = false;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    this.f65039f.put(Integer.valueOf(list.get(i11).getId()), list.get(i11));
                }
                if (this.f65039f.size() < i10) {
                    z10 = true;
                }
                this.f65037d = z10;
                w();
            }
        }

        public void c() {
            this.f65034a = -1;
            this.f65036c = null;
            this.f65037d = false;
            this.f65038e = false;
            this.f65039f.clear();
        }

        public void d(Integer num) {
            this.f65039f.remove(num);
            w();
        }

        public void e(List<Integer> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                this.f65039f.remove(list.get(i10));
            }
            w();
        }

        public int f() {
            return this.f65035b;
        }

        public String g() {
            return this.f65036c;
        }

        public List<SmsV2Bean> h() {
            ArrayList arrayList = new ArrayList(this.f65039f.values());
            Collections.sort(arrayList, new y());
            return arrayList;
        }

        public Map<Integer, SmsV2Bean> i() {
            return this.f65039f;
        }

        public int j() {
            return this.f65034a;
        }

        public boolean k() {
            return this.f65037d || this.f65038e;
        }

        public boolean l() {
            return this.f65037d;
        }

        public boolean m() {
            return this.f65038e;
        }

        public void o(int i10) {
            this.f65035b = i10;
        }

        public void p(boolean z10) {
            this.f65037d = z10;
        }

        public void q(String str) {
            this.f65036c = str;
        }

        public void r(Map<Integer, SmsV2Bean> map) {
            this.f65039f = map;
        }

        public void s(int i10) {
            this.f65034a = i10;
        }

        public void t(boolean z10) {
            this.f65038e = z10;
        }

        public void u(SmsV2Bean smsV2Bean) {
            this.f65039f.put(Integer.valueOf(smsV2Bean.getId()), smsV2Bean);
            w();
        }

        public void v(List<SmsV2Bean> list, int i10) {
            if (!list.isEmpty()) {
                boolean z10 = true;
                SmsV2Bean smsV2Bean = this.f65039f.get(Integer.valueOf(list.get(list.size() - 1).getId()));
                this.f65038e = !this.f65039f.isEmpty() && (Objects.isNull(smsV2Bean) || smsV2Bean.getId() != list.get(list.size() - 1).getId());
                for (int i11 = 0; i11 < list.size(); i11++) {
                    this.f65039f.put(Integer.valueOf(list.get(i11).getId()), list.get(i11));
                }
                if (this.f65039f.size() >= i10) {
                    z10 = false;
                }
                this.f65037d = z10;
                w();
            }
        }

        public void w() {
            if (!this.f65039f.isEmpty()) {
                List<SmsV2Bean> h10 = h();
                this.f65034a = h10.get(0).getId();
                this.f65035b = h10.get(h10.size() - 1).getId();
            }
        }
    }

    private void D() {
        if (!this.f65032e.isEmpty()) {
            List<SmsV2NumBean> k10 = k();
            this.f65028a = k10.get(0).getPhoneNum();
            this.f65029b = k10.get(k10.size() - 1).getPhoneNum();
        }
    }

    public void A(Integer num, Boolean bool) {
        String str;
        List<SmsV2NumBean> k10 = k();
        int i10 = 0;
        while (true) {
            if (i10 >= k10.size()) {
                str = "";
                break;
            } else if (k10.get(i10).getMsgInfo().getId() == num.intValue()) {
                str = k10.get(i10).getPhoneNum();
                break;
            } else {
                i10++;
            }
        }
        a aVar = this.f65033f.get(str);
        if (Objects.nonNull(aVar) && Objects.nonNull(aVar.i())) {
            SmsV2Bean smsV2Bean = aVar.i().get(num);
            SmsV2NumBean smsV2NumBean = this.f65032e.get(str);
            if (smsV2Bean != null && smsV2NumBean != null) {
                SmsV2Bean smsV2Bean2 = new SmsV2Bean(smsV2Bean.getId(), smsV2Bean.getContent(), smsV2Bean.getBox(), smsV2Bean.getTime(), smsV2Bean.isUnread(), bool);
                aVar.u(smsV2Bean2);
                B(new SmsV2NumBean(smsV2NumBean.getPhoneNum(), smsV2Bean2, smsV2NumBean.isHasUnreadMsg()));
            }
        }
    }

    public void B(SmsV2NumBean smsV2NumBean) {
        this.f65032e.put(smsV2NumBean.getPhoneNum(), smsV2NumBean);
        D();
    }

    public void C(List<SmsV2NumBean> list, int i10) {
        if (!list.isEmpty()) {
            boolean z10 = true;
            SmsV2NumBean smsV2NumBean = this.f65032e.get(list.get(list.size() - 1).getPhoneNum());
            this.f65031d = !this.f65032e.isEmpty() && (Objects.isNull(smsV2NumBean) || smsV2NumBean.getMsgInfo().getId() != list.get(list.size() - 1).getMsgInfo().getId());
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f65032e.put(list.get(i11).getPhoneNum(), list.get(i11));
            }
            if (this.f65032e.size() >= i10) {
                z10 = false;
            }
            this.f65030c = z10;
            D();
        }
    }

    public void b(SmsV2NumBean smsV2NumBean) {
        SmsV2NumBean smsV2NumBean2 = this.f65032e.get(smsV2NumBean.getPhoneNum());
        if (Objects.nonNull(smsV2NumBean2)) {
            smsV2NumBean.setHasUnreadMsg(smsV2NumBean2.isHasUnreadMsg());
        }
        B(smsV2NumBean);
        a aVar = this.f65033f.get(smsV2NumBean.getPhoneNum());
        if (Objects.nonNull(aVar)) {
            aVar.u(smsV2NumBean.getMsgInfo());
            return;
        }
        a aVar2 = new a(smsV2NumBean.getPhoneNum());
        aVar2.u(smsV2NumBean.getMsgInfo());
        this.f65033f.put(smsV2NumBean.getPhoneNum(), aVar2);
    }

    public void c(List<SmsV2NumBean> list, int i10) {
        if (!list.isEmpty()) {
            boolean z10 = false;
            for (int i11 = 0; i11 < list.size(); i11++) {
                this.f65032e.put(list.get(i11).getPhoneNum(), list.get(i11));
            }
            if (this.f65032e.size() < i10) {
                z10 = true;
            }
            this.f65030c = z10;
            D();
        }
    }

    public void d(String str) {
        this.f65032e.remove(str);
        this.f65033f.remove(str);
        D();
    }

    public void e(String str, List<Integer> list) {
        a i10 = i(str);
        i10.e(list);
        SmsV2Bean smsV2Bean = i10.i().get(Integer.valueOf(i10.j()));
        if (Objects.nonNull(smsV2Bean)) {
            SmsV2NumBean smsV2NumBean = this.f65032e.get(str);
            B(new SmsV2NumBean(str, smsV2Bean, smsV2NumBean != null && smsV2NumBean.isHasUnreadMsg()));
            return;
        }
        this.f65032e.remove(str);
    }

    public void f(List<String> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f65032e.remove(list.get(i10));
            this.f65033f.remove(list.get(i10));
        }
        D();
    }

    public int g() {
        SmsV2NumBean smsV2NumBean = this.f65032e.get(this.f65029b);
        if (Objects.isNull(smsV2NumBean) || Objects.isNull(smsV2NumBean.getMsgInfo())) {
            return -1;
        }
        return smsV2NumBean.getMsgInfo().getId();
    }

    public String h() {
        return this.f65029b;
    }

    public a i(String str) {
        if (!Objects.isNull(this.f65033f.get(str))) {
            return this.f65033f.get(str);
        }
        a aVar = new a(str);
        this.f65033f.put(str, aVar);
        return aVar;
    }

    public Map<String, a> j() {
        return this.f65033f;
    }

    public List<SmsV2NumBean> k() {
        ArrayList arrayList = new ArrayList(this.f65032e.values());
        Collections.sort(arrayList, new x());
        return arrayList;
    }

    public Map<String, SmsV2NumBean> l() {
        return this.f65032e;
    }

    public int m() {
        SmsV2NumBean smsV2NumBean = this.f65032e.get(this.f65028a);
        if (Objects.isNull(smsV2NumBean) || Objects.isNull(smsV2NumBean.getMsgInfo())) {
            return -1;
        }
        return smsV2NumBean.getMsgInfo().getId();
    }

    public String n() {
        return this.f65028a;
    }

    public boolean o() {
        return this.f65030c || this.f65031d;
    }

    public boolean p() {
        return this.f65030c;
    }

    public boolean q() {
        return this.f65031d;
    }

    public void s(List<String> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            SmsV2NumBean smsV2NumBean = this.f65032e.get(list.get(i10));
            if (smsV2NumBean != null) {
                smsV2NumBean.setHasUnreadMsg(false);
            }
        }
    }

    public void t(a aVar) {
        this.f65033f.put(aVar.g(), aVar);
    }

    public void u(String str) {
        this.f65029b = str;
    }

    public void v(boolean z10) {
        this.f65030c = z10;
    }

    public void w(Map<String, a> map) {
        this.f65033f = map;
    }

    public void x(Map<String, SmsV2NumBean> map) {
        this.f65032e = map;
    }

    public void y(String str) {
        this.f65028a = str;
    }

    public void z(boolean z10) {
        this.f65031d = z10;
    }
}
