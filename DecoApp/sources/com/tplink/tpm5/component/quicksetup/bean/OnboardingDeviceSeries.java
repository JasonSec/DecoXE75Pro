package com.tplink.tpm5.component.quicksetup.bean;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import xd.b;

public enum OnboardingDeviceSeries {
    BE("BE", 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_be_series;
        }
    },
    M("M", r0.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_ms_series;
        }
    },
    S(ExifInterface.LATITUDE_SOUTH, r1.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_s_series;
        }
    },
    X("X", r4.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_x_series;
        }
    },
    E(ExifInterface.LONGITUDE_EAST, r5.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_e_series;
        }
    },
    P("P", r6.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_p_series;
        }
    },
    Voice("Voice", r8.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_voice_series;
        }
    },
    W(ExifInterface.LONGITUDE_WEST, r10.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_w_series;
        }
    },
    AC("AC", r12.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_ac_series;
        }
    },
    H("H", r14.sort + 1) {
        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_h_series;
        }
    };
    
    private final String series;
    private final int sort;

    private OnboardingDeviceSeries(String str, int i10) {
        this.series = str;
        this.sort = i10;
    }

    public static OnboardingDeviceSeries fromSeries(String str) {
        if (b.i(str)) {
            return null;
        }
        for (OnboardingDeviceSeries onboardingDeviceSeries : values()) {
            if (str.equals(onboardingDeviceSeries.getSeries())) {
                return onboardingDeviceSeries;
            }
        }
        return null;
    }

    public static OnboardingDeviceSeries fromSeriesOrDefault(String str) {
        OnboardingDeviceSeries fromSeries = fromSeries(str);
        return fromSeries == null ? X : fromSeries;
    }

    public static List<OnboardingDeviceSeries> getOnboardingDeviceSeries(String str) {
        Comparator comparator;
        List<OnboardingDeviceSeries> asList = Arrays.asList(values());
        if (RegionCode.US.getRegionCode().equals(str)) {
            new k
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0016: CONSTRUCTOR  (r2v4 ? I:com.tplink.tpm5.component.quicksetup.bean.k) =  call: com.tplink.tpm5.component.quicksetup.bean.k.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries.getOnboardingDeviceSeries(java.lang.String):java.util.List<com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries>, dex: classes6.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v4 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries[] r0 = values()
                java.util.List r0 = java.util.Arrays.asList(r0)
                com.tplink.tpm5.component.account.login.bean.RegionCode r1 = com.tplink.tpm5.component.account.login.bean.RegionCode.US
                java.lang.String r1 = r1.getRegionCode()
                boolean r2 = r1.equals(r2)
                if (r2 == 0) goto L_0x001a
                com.tplink.tpm5.component.quicksetup.bean.k r2 = new com.tplink.tpm5.component.quicksetup.bean.k
                r2.<init>()
                goto L_0x001f
            L_0x001a:
                com.tplink.tpm5.component.quicksetup.bean.l r2 = new com.tplink.tpm5.component.quicksetup.bean.l
                r2.<init>()
            L_0x001f:
                java.util.Collections.sort(r0, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceSeries.getOnboardingDeviceSeries(java.lang.String):java.util.List");
        }

        public String getSeries() {
            return this.series;
        }

        public int getSeriesDisplayTextResource() {
            return R.string.quick_setup_category_x_series;
        }

        public int getSort() {
            return this.sort;
        }

        public int getSpecialSort() {
            return this.sort;
        }
    }
