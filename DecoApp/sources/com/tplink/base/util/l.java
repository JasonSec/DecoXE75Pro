package com.tplink.base.util;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.c;
import bb.d;
import sb.c;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private static c f45345a;

    public static androidx.appcompat.app.c e(Context context, int i10, String str, boolean z10) {
        c.a aVar = new c.a(context);
        aVar.K(context.getString(i10)).n(str).B(d.p.base_updateNow, (DialogInterface.OnClickListener) null).d(false);
        if (!z10) {
            aVar.r(d.p.base_cancel, new h());
        }
        return aVar.a();
    }

    public static androidx.appcompat.app.c f(Context context, int i10, View view) {
        c.a aVar = new c.a(context);
        aVar.K(context.getString(i10));
        aVar.M(view);
        aVar.d(false);
        aVar.B(d.p.base_ok, (DialogInterface.OnClickListener) null);
        aVar.r(d.p.base_cancel, (DialogInterface.OnClickListener) null);
        return aVar.a();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j(androidx.appcompat.app.c cVar, View view) {
        if (f45345a == null) {
            f45345a = new sb.c();
        }
        if (!f45345a.b(sb.d.b("com/tplink/base/util/DialogUtil", "lambda$showManualDismissConfirmDialog$1", new Object[]{view}))) {
            cVar.dismiss();
        }
    }

    public static androidx.appcompat.app.c k(Context context, String str, String str2, boolean z10, String str3, String str4, int i10, int i11, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
        if (onClickListener2 == null) {
            new j
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: CONSTRUCTOR  (r11v2 ? I:com.tplink.base.util.j) =  call: com.tplink.base.util.j.<init>():void type: CONSTRUCTOR in method: com.tplink.base.util.l.k(android.content.Context, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, int, int, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnDismissListener):androidx.appcompat.app.c, dex: classes4.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v2 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                if (r11 != 0) goto L_0x0007
                com.tplink.base.util.j r11 = new com.tplink.base.util.j
                r11.<init>()
            L_0x0007:
                boolean r0 = android.text.TextUtils.isEmpty(r6)
                if (r0 == 0) goto L_0x0013
                int r6 = bb.d.p.base_ok
                java.lang.String r6 = r2.getString(r6)
            L_0x0013:
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                if (r0 == 0) goto L_0x001f
                int r7 = bb.d.p.base_cancel
                java.lang.String r7 = r2.getString(r7)
            L_0x001f:
                r0 = -1
                if (r8 != r0) goto L_0x002c
                android.content.res.Resources r8 = r2.getResources()
                int r1 = bb.d.f.base_1994FF
                int r8 = r8.getColor(r1)
            L_0x002c:
                if (r9 != r0) goto L_0x0030
                r9 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            L_0x0030:
                androidx.appcompat.app.c$a r1 = new androidx.appcompat.app.c$a
                r1.<init>(r2)
                androidx.appcompat.app.c$a r2 = r1.n(r4)
                androidx.appcompat.app.c$a r2 = r2.d(r5)
                androidx.appcompat.app.c$a r2 = r2.C(r6, r10)
                androidx.appcompat.app.c$a r2 = r2.s(r7, r11)
                boolean r4 = android.text.TextUtils.isEmpty(r3)
                if (r4 != 0) goto L_0x004e
                r2.K(r3)
            L_0x004e:
                androidx.appcompat.app.c r2 = r2.a()
                r2.show()
                android.widget.Button r3 = r2.l(r0)
                r3.setTextColor(r8)
                r3 = -2
                android.widget.Button r3 = r2.l(r3)
                r3.setTextColor(r9)
                r2.setOnDismissListener(r12)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.l.k(android.content.Context, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, int, int, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnDismissListener):androidx.appcompat.app.c");
        }

        public static androidx.appcompat.app.c l(Context context, String str, String str2, @NonNull View view, boolean z10, String str3, String str4, int i10, int i11, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
            if (onClickListener2 == null) {
                new i
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: CONSTRUCTOR  (r12v2 ? I:com.tplink.base.util.i) =  call: com.tplink.base.util.i.<init>():void type: CONSTRUCTOR in method: com.tplink.base.util.l.l(android.content.Context, java.lang.String, java.lang.String, android.view.View, boolean, java.lang.String, java.lang.String, int, int, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnDismissListener):androidx.appcompat.app.c, dex: classes4.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v2 ?
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                    	... 34 more
                    */
                /*
                    if (r12 != 0) goto L_0x0007
                    com.tplink.base.util.i r12 = new com.tplink.base.util.i
                    r12.<init>()
                L_0x0007:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 == 0) goto L_0x0013
                    int r7 = bb.d.p.base_ok
                    java.lang.String r7 = r2.getString(r7)
                L_0x0013:
                    boolean r0 = android.text.TextUtils.isEmpty(r8)
                    if (r0 == 0) goto L_0x001f
                    int r8 = bb.d.p.base_cancel
                    java.lang.String r8 = r2.getString(r8)
                L_0x001f:
                    r0 = -1
                    if (r9 != r0) goto L_0x002c
                    android.content.res.Resources r9 = r2.getResources()
                    int r1 = bb.d.f.base_1994FF
                    int r9 = r9.getColor(r1)
                L_0x002c:
                    if (r10 != r0) goto L_0x0030
                    r10 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                L_0x0030:
                    androidx.appcompat.app.c$a r1 = new androidx.appcompat.app.c$a
                    r1.<init>(r2)
                    androidx.appcompat.app.c$a r2 = r1.n(r4)
                    androidx.appcompat.app.c$a r2 = r2.d(r6)
                    androidx.appcompat.app.c$a r2 = r2.C(r7, r11)
                    androidx.appcompat.app.c$a r2 = r2.s(r8, r12)
                    androidx.appcompat.app.c$a r2 = r2.M(r5)
                    boolean r4 = android.text.TextUtils.isEmpty(r3)
                    if (r4 != 0) goto L_0x0052
                    r2.K(r3)
                L_0x0052:
                    androidx.appcompat.app.c r2 = r2.a()
                    r2.show()
                    android.widget.Button r3 = r2.l(r0)
                    r3.setTextColor(r9)
                    r3 = -2
                    android.widget.Button r3 = r2.l(r3)
                    r3.setTextColor(r10)
                    r2.setOnDismissListener(r13)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.l.l(android.content.Context, java.lang.String, java.lang.String, android.view.View, boolean, java.lang.String, java.lang.String, int, int, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnClickListener, android.content.DialogInterface$OnDismissListener):androidx.appcompat.app.c");
            }

            public static androidx.appcompat.app.c m(Context context, String str, String str2, boolean z10, String str3, int i10, DialogInterface.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = context.getString(d.p.base_ok);
                }
                if (i10 == -1) {
                    i10 = context.getResources().getColor(d.f.base_1994FF);
                }
                c.a C = new c.a(context).n(str2).d(z10).C(str3, onClickListener);
                if (!TextUtils.isEmpty(str)) {
                    C.K(str);
                }
                androidx.appcompat.app.c a10 = C.a();
                a10.show();
                a10.l(-1).setTextColor(i10);
                a10.setOnDismissListener(onDismissListener);
                return a10;
            }

            public static androidx.appcompat.app.c n(Context context, String str, String str2, boolean z10, String str3, String str4, int i10, int i11, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = context.getString(d.p.base_ok);
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = context.getString(d.p.base_cancel);
                }
                if (i10 == -1) {
                    i10 = context.getResources().getColor(d.f.base_1994FF);
                }
                if (i11 == -1) {
                    i11 = -16777216;
                }
                c.a s10 = new c.a(context).n(str2).d(z10).C(str3, (DialogInterface.OnClickListener) null).s(str4, (DialogInterface.OnClickListener) null);
                if (!TextUtils.isEmpty(str)) {
                    s10.K(str);
                }
                androidx.appcompat.app.c a10 = s10.a();
                a10.show();
                a10.l(-1).setTextColor(i10);
                a10.l(-1).setOnClickListener(onClickListener);
                a10.l(-2).setTextColor(i11);
                if (onClickListener2 == null) {
                    onClickListener2 = new k(a10);
                }
                a10.l(-2).setOnClickListener(onClickListener2);
                a10.setOnDismissListener(onDismissListener);
                return a10;
            }
        }
