package com.tplink.tpm5.component.quicksetup.view.common.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import gk.bb;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshTemplateErrorPageFragment extends MeshOnboardingBaseFragment<bb, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {
    /* access modifiers changed from: private */
    public b A;
    /* access modifiers changed from: private */
    public CharSequence B;
    /* access modifiers changed from: private */
    public b C;
    /* access modifiers changed from: private */
    public CharSequence D;
    /* access modifiers changed from: private */
    public CharSequence E;
    /* access modifiers changed from: private */
    public CharSequence F;
    /* access modifiers changed from: private */
    public CharSequence G;
    /* access modifiers changed from: private */
    public CharSequence H;
    /* access modifiers changed from: private */
    public CharSequence I;
    /* access modifiers changed from: private */
    public CharSequence J;
    /* access modifiers changed from: private */
    public CharSequence K;
    /* access modifiers changed from: private */
    public CharSequence L;
    /* access modifiers changed from: private */
    public CharSequence M;
    /* access modifiers changed from: private */
    public CharSequence P;
    /* access modifiers changed from: private */
    public CharSequence Q;
    /* access modifiers changed from: private */
    @DrawableRes
    public int S;
    private c V1;
    /* access modifiers changed from: private */
    public CharSequence W;
    /* access modifiers changed from: private */
    public b X;
    /* access modifiers changed from: private */
    public CharSequence Y;
    /* access modifiers changed from: private */
    public boolean Z = true;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public b f77880b1;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public CharSequence f77881i1;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f77882r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f77883s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public b f77884t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public CharSequence f77885u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public CharSequence f77886v;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public b f77887v1;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public CharSequence f77888w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public CharSequence f77889x;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public final List<String> f77890x1 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f77891y;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public final List<String> f77892y1 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public CharSequence f77893z;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final MeshTemplateErrorPageFragment f77894a = new MeshTemplateErrorPageFragment();

        public a A(String str) {
            String unused = this.f77894a.f77882r = str;
            return this;
        }

        public a B(boolean z10, b bVar) {
            boolean unused = this.f77894a.f77883s = z10;
            b unused2 = this.f77894a.f77884t = bVar;
            return this;
        }

        public a C(CharSequence charSequence, b bVar) {
            CharSequence unused = this.f77894a.Y = charSequence;
            b unused2 = this.f77894a.f77880b1 = bVar;
            return this;
        }

        public MeshTemplateErrorPageFragment a() {
            return this.f77894a;
        }

        public a b(String str, String str2) {
            this.f77894a.f77890x1.add(str);
            this.f77894a.f77892y1.add(str2);
            return this;
        }

        public a c(String str, b bVar) {
            CharSequence unused = this.f77894a.f77881i1 = str;
            b unused2 = this.f77894a.f77887v1 = bVar;
            return this;
        }

        public a d(int i10) {
            int unused = this.f77894a.S = i10;
            return this;
        }

        public a e(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77886v = charSequence;
            return this;
        }

        public a f(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77888w = charSequence;
            return this;
        }

        public a g(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77889x = charSequence;
            return this;
        }

        public a h(CharSequence charSequence) {
            CharSequence unused = this.f77894a.P = charSequence;
            return this;
        }

        public a i(CharSequence charSequence) {
            CharSequence unused = this.f77894a.Q = charSequence;
            return this;
        }

        public a j(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77891y = charSequence;
            return this;
        }

        public a k(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77893z = charSequence;
            return this;
        }

        public a l(CharSequence charSequence, b bVar) {
            CharSequence unused = this.f77894a.f77893z = charSequence;
            b unused2 = this.f77894a.A = bVar;
            return this;
        }

        public a m(CharSequence charSequence, b bVar) {
            CharSequence unused = this.f77894a.B = charSequence;
            b unused2 = this.f77894a.C = bVar;
            return this;
        }

        public a n(CharSequence charSequence) {
            CharSequence unused = this.f77894a.D = charSequence;
            return this;
        }

        public a o(CharSequence charSequence) {
            CharSequence unused = this.f77894a.E = charSequence;
            return this;
        }

        public a p(CharSequence charSequence) {
            CharSequence unused = this.f77894a.F = charSequence;
            return this;
        }

        public a q(CharSequence charSequence) {
            CharSequence unused = this.f77894a.G = charSequence;
            return this;
        }

        public a r(CharSequence charSequence) {
            CharSequence unused = this.f77894a.H = charSequence;
            return this;
        }

        public a s(CharSequence charSequence) {
            CharSequence unused = this.f77894a.I = charSequence;
            return this;
        }

        public a t(CharSequence charSequence) {
            CharSequence unused = this.f77894a.J = charSequence;
            return this;
        }

        public a u(CharSequence charSequence) {
            CharSequence unused = this.f77894a.K = charSequence;
            return this;
        }

        public a v(CharSequence charSequence) {
            CharSequence unused = this.f77894a.L = charSequence;
            return this;
        }

        public a w(CharSequence charSequence) {
            CharSequence unused = this.f77894a.M = charSequence;
            return this;
        }

        public a x(CharSequence charSequence) {
            CharSequence unused = this.f77894a.f77885u = charSequence;
            return this;
        }

        public a y(boolean z10) {
            boolean unused = this.f77894a.Z = z10;
            return this;
        }

        public a z(CharSequence charSequence, b bVar) {
            CharSequence unused = this.f77894a.W = charSequence;
            b unused2 = this.f77894a.X = bVar;
            return this;
        }
    }

    public interface b {
        void a(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        b bVar;
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$initErrorTip1AppendLink$1", new Object[]{view})) && (bVar = this.C) != null) {
            bVar.a(this, view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        b bVar;
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$initErrorTip1AppendText$0", new Object[]{view})) && (bVar = this.A) != null) {
            bVar.a(this, view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        b bVar;
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$initPrimaryButton$2", new Object[]{view})) && (bVar = this.X) != null) {
            bVar.a(this, view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        b bVar;
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$initTextButton$3", new Object[]{view})) && (bVar = this.f77880b1) != null) {
            bVar.a(this, view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(b bVar, View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$updatePrimaryButton$5", new Object[]{view})) && bVar != null) {
            bVar.a(this, view);
        }
    }

    private void r2() {
        g.g(((bb) this.f28066b).C).t();
        if (this.A != null) {
            g.g(((bb) this.f21616j).f80731q).g();
        }
        if (this.C != null) {
            g.g(((bb) this.f21616j).f80732r).g();
        }
        if (((bb) this.f21616j).f80725k.getVisibility() == 0) {
            g.g(((bb) this.f21616j).f80725k).g();
        }
        T t10 = this.f28066b;
        g.x(((bb) t10).F.f22378b, ((bb) t10).C);
    }

    private void s2() {
        Object obj;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.f77890x1.isEmpty() || this.f77892y1.isEmpty() || this.f77890x1.size() != this.f77892y1.size()) {
            ((bb) this.f21616j).f80725k.setVisibility(8);
        } else {
            ((bb) this.f21616j).f80725k.setVisibility(0);
            int size = this.f77890x1.size();
            if (size == 1) {
                ((bb) this.f21616j).f80716b.setVisibility(8);
                ((bb) this.f21616j).f80717c.setVisibility(8);
                ((bb) this.f21616j).f80718d.setVisibility(8);
                ((bb) this.f21616j).f80719e.setVisibility(8);
                ((bb) this.f21616j).f80720f.setVisibility(0);
                ((bb) this.f21616j).f80720f.setTitleText(this.f77890x1.get(0));
                tPTwoLineItemView = ((bb) this.f21616j).f80720f;
                obj = this.f77892y1.get(0);
            } else if (size == 2) {
                ((bb) this.f21616j).f80716b.setVisibility(8);
                ((bb) this.f21616j).f80717c.setVisibility(8);
                ((bb) this.f21616j).f80718d.setVisibility(8);
                ((bb) this.f21616j).f80719e.setVisibility(0);
                ((bb) this.f21616j).f80720f.setVisibility(0);
                ((bb) this.f21616j).f80719e.setTitleText(this.f77890x1.get(0));
                ((bb) this.f21616j).f80719e.setContentText(this.f77892y1.get(0));
                ((bb) this.f21616j).f80720f.setTitleText(this.f77890x1.get(1));
                tPTwoLineItemView = ((bb) this.f21616j).f80720f;
                obj = this.f77892y1.get(1);
            } else if (size == 3) {
                ((bb) this.f21616j).f80716b.setVisibility(8);
                ((bb) this.f21616j).f80717c.setVisibility(8);
                ((bb) this.f21616j).f80718d.setVisibility(0);
                ((bb) this.f21616j).f80719e.setVisibility(0);
                ((bb) this.f21616j).f80720f.setVisibility(0);
                ((bb) this.f21616j).f80718d.setTitleText(this.f77890x1.get(0));
                ((bb) this.f21616j).f80718d.setContentText(this.f77892y1.get(0));
                ((bb) this.f21616j).f80719e.setTitleText(this.f77890x1.get(1));
                ((bb) this.f21616j).f80719e.setContentText(this.f77892y1.get(1));
                ((bb) this.f21616j).f80720f.setTitleText(this.f77890x1.get(2));
                tPTwoLineItemView = ((bb) this.f21616j).f80720f;
                obj = this.f77892y1.get(2);
            } else if (size != 4) {
                ((bb) this.f21616j).f80716b.setVisibility(0);
                ((bb) this.f21616j).f80717c.setVisibility(0);
                ((bb) this.f21616j).f80718d.setVisibility(0);
                ((bb) this.f21616j).f80719e.setVisibility(0);
                ((bb) this.f21616j).f80720f.setVisibility(0);
                ((bb) this.f21616j).f80716b.setTitleText(this.f77890x1.get(0));
                ((bb) this.f21616j).f80716b.setContentText(this.f77892y1.get(0));
                ((bb) this.f21616j).f80717c.setTitleText(this.f77890x1.get(1));
                ((bb) this.f21616j).f80717c.setContentText(this.f77892y1.get(1));
                ((bb) this.f21616j).f80718d.setTitleText(this.f77890x1.get(2));
                ((bb) this.f21616j).f80718d.setContentText(this.f77892y1.get(2));
                ((bb) this.f21616j).f80719e.setTitleText(this.f77890x1.get(3));
                ((bb) this.f21616j).f80719e.setContentText(this.f77892y1.get(3));
                ((bb) this.f21616j).f80720f.setTitleText(this.f77890x1.get(4));
                tPTwoLineItemView = ((bb) this.f21616j).f80720f;
                obj = this.f77892y1.get(4);
            } else {
                ((bb) this.f21616j).f80716b.setVisibility(8);
                ((bb) this.f21616j).f80717c.setVisibility(0);
                ((bb) this.f21616j).f80718d.setVisibility(0);
                ((bb) this.f21616j).f80719e.setVisibility(0);
                ((bb) this.f21616j).f80720f.setVisibility(0);
                ((bb) this.f21616j).f80717c.setTitleText(this.f77890x1.get(0));
                ((bb) this.f21616j).f80717c.setContentText(this.f77892y1.get(0));
                ((bb) this.f21616j).f80718d.setTitleText(this.f77890x1.get(1));
                ((bb) this.f21616j).f80718d.setContentText(this.f77892y1.get(1));
                ((bb) this.f21616j).f80719e.setTitleText(this.f77890x1.get(2));
                ((bb) this.f21616j).f80719e.setContentText(this.f77892y1.get(2));
                ((bb) this.f21616j).f80720f.setTitleText(this.f77890x1.get(3));
                tPTwoLineItemView = ((bb) this.f21616j).f80720f;
                obj = this.f77892y1.get(3);
            }
            tPTwoLineItemView.setContentText((String) obj);
        }
        if (this.f77881i1 != null) {
            ((bb) this.f21616j).f80720f.K(true);
            ((bb) this.f21616j).f80721g.setText(this.f77881i1);
            ((bb) this.f21616j).f80721g.setVisibility(0);
        } else {
            ((bb) this.f21616j).f80720f.K(false);
            ((bb) this.f21616j).f80721g.setVisibility(8);
        }
        ((bb) this.f21616j).f80725k.setOnClickListener(new x(this));
    }

    private void t2() {
        int i10;
        ImageView imageView;
        int i11 = this.S;
        if (i11 == 0) {
            imageView = ((bb) this.f21616j).f80724j;
            i10 = 8;
        } else {
            ((bb) this.f21616j).f80724j.setImageResource(i11);
            imageView = ((bb) this.f21616j).f80724j;
            i10 = 0;
        }
        imageView.setVisibility(i10);
    }

    private void u2(TextView textView, CharSequence charSequence) {
        if (charSequence == null) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(charSequence);
        textView.setVisibility(0);
        textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
    }

    private void v2() {
        CharSequence charSequence = this.B;
        if (charSequence == null) {
            ((bb) this.f21616j).f80732r.setVisibility(8);
            return;
        }
        ((bb) this.f21616j).f80732r.setText(charSequence);
        ((bb) this.f21616j).f80732r.setVisibility(0);
        ((bb) this.f21616j).f80732r.setOnClickListener(new a0(this));
    }

    private void w2() {
        u2(((bb) this.f21616j).f80731q, this.f77893z);
        ((bb) this.f21616j).f80731q.setOnClickListener(new w(this));
    }

    private void x2() {
        CharSequence charSequence = this.W;
        if (charSequence == null) {
            ((bb) this.f21616j).D.setVisibility(8);
            return;
        }
        ((bb) this.f21616j).D.setText(charSequence);
        ((bb) this.f21616j).D.setVisibility(0);
        ((bb) this.f21616j).D.setOnClickListener(new b0(this));
    }

    private void y2() {
        CharSequence charSequence = this.Y;
        if (charSequence == null) {
            ((bb) this.f21616j).E.setVisibility(8);
            return;
        }
        ((bb) this.f21616j).E.setText(charSequence);
        ((bb) this.f21616j).E.setVisibility(0);
        ((bb) this.f21616j).E.setOnClickListener(new y(this));
        ((bb) this.f21616j).E.setActionAsLink(this.Z);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        b bVar;
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/base/MeshTemplateErrorPageFragment", "lambda$initCardView$4", new Object[]{view})) && (bVar = this.f77887v1) != null) {
            bVar.a(this, view);
        }
    }

    public void F2(CharSequence charSequence, b bVar) {
        ((bb) this.f21616j).D.setText(charSequence);
        ((bb) this.f21616j).D.setOnClickListener(new z(this, bVar));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        String str = this.f77882r;
        return str == null ? super.L0() : str;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f77883s) {
            menuInflater.inflate(R.menu.menu_rescan, menu);
            MenuItem findItem = menu.findItem(R.id.rescan);
            findItem.setTitle(R.string.common_skip);
            p0.p(findItem, getString(R.string.common_skip));
        }
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        b bVar;
        if (menuItem.getItemId() == 16908332) {
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.s();
            }
            return true;
        } else if (menuItem.getItemId() != R.id.rescan || !this.f77883s || (bVar = this.f77884t) == null) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            bVar.a(this, (View) null);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q2 */
    public bb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((bb) this.f21616j).F.f22378b);
        ((bb) this.f21616j).F.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((bb) this.f21616j).F.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        u2(((bb) this.f21616j).C, this.f77885u);
        u2(((bb) this.f21616j).f80727m, this.f77886v);
        u2(((bb) this.f21616j).f80728n, this.f77888w);
        u2(((bb) this.f21616j).f80729o, this.f77889x);
        u2(((bb) this.f21616j).f80730p, this.f77891y);
        w2();
        v2();
        u2(((bb) this.f21616j).f80733s, this.D);
        u2(((bb) this.f21616j).f80734t, this.E);
        u2(((bb) this.f21616j).f80735u, this.F);
        u2(((bb) this.f21616j).f80736v, this.G);
        u2(((bb) this.f21616j).f80737w, this.H);
        u2(((bb) this.f21616j).f80738x, this.I);
        u2(((bb) this.f21616j).f80739y, this.J);
        u2(((bb) this.f21616j).f80740z, this.K);
        u2(((bb) this.f21616j).A, this.L);
        u2(((bb) this.f21616j).B, this.M);
        u2(((bb) this.f21616j).f80722h, this.P);
        u2(((bb) this.f21616j).f80723i, this.Q);
        t2();
        x2();
        y2();
        s2();
        r2();
        this.f77875o.U3(this.f77882r);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
