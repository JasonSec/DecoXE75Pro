package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.i3;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class InternetBackupHotspotInfoActivity extends BaseActivity<i3> {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f63245b1 = "EXTRA_HOTSPOT_ID";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f63246i1 = "EXTRA_HOTSPOT_INFO";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f63247v1 = "EXTRA_HOTSPOT_LIST";
    private MenuItem Q;
    private String S = "";
    private HotspotBean W;
    private List<HotspotBean> X;
    private k0 Y;
    private c Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity = InternetBackupHotspotInfoActivity.this;
            internetBackupHotspotInfoActivity.Z2(!TextUtils.isEmpty(((i3) internetBackupHotspotInfoActivity.J).f82556f.getText()) && InternetBackupHotspotInfoActivity.this.O1());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            InternetBackupHotspotInfoActivity internetBackupHotspotInfoActivity = InternetBackupHotspotInfoActivity.this;
            internetBackupHotspotInfoActivity.Z2(!TextUtils.isEmpty(((i3) internetBackupHotspotInfoActivity.J).f82556f.getText()) && InternetBackupHotspotInfoActivity.this.O1());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean H2() {
        String text = ((i3) this.J).f82556f.getText();
        for (HotspotBean next : this.X) {
            if (!next.getId().equals(this.W.getId()) && next.getSsid().equals(text)) {
                return true;
            }
        }
        return false;
    }

    private void I2() {
        l2(R.string.internet_backup_hotspot_info);
        ((i3) this.J).f82556f.setText(this.W.getSsid());
        ((i3) this.J).f82555e.setText(this.W.getPassword());
        ((i3) this.J).f82556f.addTextChangedListener(new a());
        ((i3) this.J).f82555e.addTextChangedListener(new b());
        ((i3) this.J).f82557g.setOnClickListener(new n1(this));
        ((i3) this.J).f82552b.setOnClickListener(new o1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupHotspotInfoActivity", "lambda$initView$0", new Object[]{view}))) {
            MenuItem menuItem = this.Q;
            if (menuItem == null || !menuItem.isEnabled()) {
                c3();
            } else {
                f3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        boolean z10 = true;
        if (!this.Z.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupHotspotInfoActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.X.size() != 1) {
                z10 = false;
            }
            b3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(List list, DialogInterface dialogInterface, int i10) {
        this.Y.a1(list);
        this.Y.f1(new InternetBackupBean(Boolean.FALSE));
        dialogInterface.dismiss();
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(List list, DialogInterface dialogInterface, int i10) {
        this.Y.a1(list);
        dialogInterface.dismiss();
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(List list, DialogInterface dialogInterface, int i10) {
        this.Y.a1(list);
        dialogInterface.dismiss();
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(boolean z10, DialogInterface dialogInterface, int i10) {
        this.Y.V0(new HotspotBean(this.W.getId(), ((i3) this.J).f82556f.getText(), ((i3) this.J).f82555e.getText()));
        dialogInterface.dismiss();
        if (!z10) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(boolean z10, DialogInterface dialogInterface, int i10) {
        this.Y.V0(new HotspotBean(this.W.getId(), ((i3) this.J).f82556f.getText(), ((i3) this.J).f82555e.getText()));
        dialogInterface.dismiss();
        if (!z10) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(DialogInterface dialogInterface, int i10) {
        if (this.S.equals(this.W.getId())) {
            d3(true);
        } else if (H2()) {
            e3(true);
        } else {
            this.Y.V0(new HotspotBean(this.W.getId(), ((i3) this.J).f82556f.getText(), ((i3) this.J).f82555e.getText()));
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(Boolean bool) {
        if (bool == null) {
            a3(true);
            return;
        }
        a3(false);
        if (Boolean.TRUE.equals(bool)) {
            this.W.setSsid(((i3) this.J).f82556f.getText());
            this.W.setPassword(((i3) this.J).f82555e.getText());
            Z2(false);
            c3();
            return;
        }
        nk.b.D(getString(R.string.common_save_failed), ((i3) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((i3) this.J).f82555e.setText(this.W.getPassword());
            Z2(false);
        }
    }

    /* access modifiers changed from: private */
    public void Z2(boolean z10) {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void a3(boolean z10) {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            if (z10) {
                menuItem.setActionView(R.layout.tpds_menu_action_view_toolbar_loading);
            } else {
                menuItem.setActionView((View) null);
            }
        }
        ((i3) this.J).f82556f.setEnabled(!z10);
        ((i3) this.J).f82555e.setEnabled(!z10);
        ((i3) this.J).f82557g.setEnabled(!z10);
        ((i3) this.J).f82552b.setEnabled(!z10);
    }

    private void b3(boolean z10) {
        x2.b w02;
        DialogInterface.OnClickListener onClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.W.getId());
        if (z10) {
            w02 = new x2.b(this, 2132017853).J(R.string.internet_backup_delete_this_hotspot).m(R.string.internet_backup_delete_last_hotspot).B(R.string.common_delete, new k1(this, arrayList));
            new r1
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0037: CONSTRUCTOR  (r0v4 ? I:com.tplink.tpm5.component.more.internetbackup.view.r1) =  call: com.tplink.tpm5.component.more.internetbackup.view.r1.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.more.internetbackup.view.InternetBackupHotspotInfoActivity.b3(boolean):void, dex: classes5.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v4 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                this = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean r1 = r6.W
                java.lang.String r1 = r1.getId()
                r0.add(r1)
                r1 = 2131954305(0x7f130a81, float:1.9545105E38)
                r2 = 2132017853(0x7f1402bd, float:1.9673996E38)
                r3 = 2131953038(0x7f13058e, float:1.9542536E38)
                r4 = 2131953073(0x7f1305b1, float:1.9542607E38)
                if (r7 == 0) goto L_0x0042
                x2.b r7 = new x2.b
                r7.<init>(r6, r2)
                x2.b r7 = r7.J(r1)
                r1 = 2131954304(0x7f130a80, float:1.9545103E38)
                x2.b r7 = r7.m(r1)
                com.tplink.tpm5.component.more.internetbackup.view.k1 r1 = new com.tplink.tpm5.component.more.internetbackup.view.k1
                r1.<init>(r6, r0)
                x2.b r7 = r7.B(r4, r1)
                com.tplink.tpm5.component.more.internetbackup.view.r1 r0 = new com.tplink.tpm5.component.more.internetbackup.view.r1
                r0.<init>()
            L_0x003a:
                x2.b r7 = r7.r(r3, r0)
                r7.O()
                goto L_0x0083
            L_0x0042:
                java.lang.String r7 = r6.S
                com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean r5 = r6.W
                java.lang.String r5 = r5.getId()
                boolean r7 = r7.equals(r5)
                if (r7 == 0) goto L_0x006b
                x2.b r7 = new x2.b
                r7.<init>(r6, r2)
                r1 = 2131954303(0x7f130a7f, float:1.9545101E38)
                x2.b r7 = r7.m(r1)
                com.tplink.tpm5.component.more.internetbackup.view.s1 r1 = new com.tplink.tpm5.component.more.internetbackup.view.s1
                r1.<init>(r6, r0)
                x2.b r7 = r7.B(r4, r1)
                com.tplink.tpm5.component.more.internetbackup.view.t1 r0 = new com.tplink.tpm5.component.more.internetbackup.view.t1
                r0.<init>()
                goto L_0x003a
            L_0x006b:
                x2.b r7 = new x2.b
                r7.<init>(r6)
                x2.b r7 = r7.m(r1)
                com.tplink.tpm5.component.more.internetbackup.view.u1 r1 = new com.tplink.tpm5.component.more.internetbackup.view.u1
                r1.<init>(r6, r0)
                x2.b r7 = r7.B(r4, r1)
                com.tplink.tpm5.component.more.internetbackup.view.v1 r0 = new com.tplink.tpm5.component.more.internetbackup.view.v1
                r0.<init>()
                goto L_0x003a
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.internetbackup.view.InternetBackupHotspotInfoActivity.b3(boolean):void");
        }

        private void c3() {
            this.Y.e1(this.W);
            HotspotInternetTestFragment.W3(true, false).show(B0(), HotspotInternetTestFragment.class.getSimpleName());
        }

        private void d3(boolean z10) {
            new x2.b(this).m(R.string.internet_backup_modify_current_hotspot).B(R.string.common_save, new w1(this, z10)).r(R.string.common_cancel, new x1()).O();
        }

        private void e3(boolean z10) {
            String text = ((i3) this.J).f82556f.getText();
            new x2.b(this).K(getString(R.string.internet_backup_replace_hotspot_title, new Object[]{text})).m(R.string.internet_backup_replace_hotspot_message).B(R.string.internet_backup_save_and_replace, new y1(this, z10)).r(R.string.common_cancel, new z1()).O();
        }

        private void f3() {
            new x2.b(this).m(R.string.internet_backup_save_setting_before_test).B(R.string.internet_backup_save_and_test, new l1(this)).r(R.string.common_cancel, new m1()).O();
        }

        private void g3() {
            this.Y.d0().j(this, new p1(this));
            this.Y.e0().j(this, new q1(this));
        }

        /* access modifiers changed from: protected */
        @Nullable
        /* renamed from: G2 */
        public i3 t1(@Nullable Bundle bundle) {
            return i3.c(getLayoutInflater());
        }

        /* access modifiers changed from: protected */
        public boolean O1() {
            return !this.W.getSsid().equals(((i3) this.J).f82556f.getText()) || !(this.W.getPassword() == null ? "" : this.W.getPassword()).equals(((i3) this.J).f82555e.getText());
        }

        /* access modifiers changed from: protected */
        public void e2(@Nullable Bundle bundle) {
            this.Y = (k0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k0.class);
            if (getIntent() != null) {
                this.S = getIntent().getStringExtra(f63245b1);
                this.W = (HotspotBean) getIntent().getSerializableExtra(f63246i1);
                this.X = (List) getIntent().getSerializableExtra(f63247v1);
            }
            if (this.W == null || this.X == null) {
                finish();
                return;
            }
            if (this.S == null) {
                this.S = "";
            }
            I2();
            g3();
        }

        public boolean onCreateOptionsMenu(Menu menu) {
            getMenuInflater().inflate(R.menu.mp_menu_save, menu);
            this.Q = menu.findItem(R.id.common_save);
            Z2(O1());
            return super.onCreateOptionsMenu(menu);
        }

        public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
            if (menuItem.getItemId() != R.id.common_save) {
                return super.onOptionsItemSelected(menuItem);
            }
            if (this.S.equals(this.W.getId())) {
                d3(false);
                return true;
            } else if (H2()) {
                e3(false);
                return true;
            } else {
                this.Y.V0(new HotspotBean(this.W.getId(), ((i3) this.J).f82556f.getText(), ((i3) this.J).f82555e.getText()));
                finish();
                return true;
            }
        }
    }
