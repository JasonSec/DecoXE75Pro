package com.github.mikephil.charting.formatter;

import java.text.DecimalFormat;

public class i extends l {

    /* renamed from: a  reason: collision with root package name */
    private String[] f20630a;

    /* renamed from: b  reason: collision with root package name */
    private int f20631b;

    /* renamed from: c  reason: collision with root package name */
    private DecimalFormat f20632c;

    /* renamed from: d  reason: collision with root package name */
    private String f20633d;

    public i() {
        this.f20630a = new String[]{"", "k", "m", "b", "t"};
        this.f20631b = 5;
        this.f20633d = "";
        this.f20632c = new DecimalFormat("###E00");
    }

    public i(String str) {
        this();
        this.f20633d = str;
    }

    private String m(double d10) {
        String format = this.f20632c.format(d10);
        int numericValue = Character.getNumericValue(format.charAt(format.length() - 1));
        String replaceAll = format.replaceAll("E[0-9][0-9]", this.f20630a[Integer.valueOf(Character.getNumericValue(format.charAt(format.length() - 2)) + "" + numericValue).intValue() / 3]);
        while (true) {
            if (replaceAll.length() <= this.f20631b && !replaceAll.matches("[0-9]+\\.[a-z]")) {
                return replaceAll;
            }
            replaceAll = replaceAll.substring(0, replaceAll.length() - 2) + replaceAll.substring(replaceAll.length() - 1);
        }
    }

    public String h(float f10) {
        return m((double) f10) + this.f20633d;
    }

    public int l() {
        return 0;
    }

    public void n(String str) {
        this.f20633d = str;
    }

    public void o(int i10) {
        this.f20631b = i10;
    }

    public void p(String[] strArr) {
        this.f20630a = strArr;
    }
}
