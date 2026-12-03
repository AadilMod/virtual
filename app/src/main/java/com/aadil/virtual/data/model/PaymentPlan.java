package com.aadil.virtual.data.model;

import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class PaymentPlan {
    private int months;
    private String name;
    private int order;
    private double price;

    public /* synthetic */ PaymentPlan(String str, double d, int i, int i2, int i3, q40 q40Var) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0.0d : d, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PaymentPlan copy$default(PaymentPlan paymentPlan, String str, double d, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paymentPlan.name;
        }
        if ((i3 & 2) != 0) {
            d = paymentPlan.price;
        }
        if ((i3 & 4) != 0) {
            i = paymentPlan.months;
        }
        if ((i3 & 8) != 0) {
            i2 = paymentPlan.order;
        }
        return paymentPlan.copy(str, d, i, i2);
    }

    public final String component1() {
        return this.name;
    }

    public final double component2() {
        return this.price;
    }

    public final int component3() {
        return this.months;
    }

    public final int component4() {
        return this.order;
    }

    public final PaymentPlan copy(String str, double d, int i, int i2) {
        str.getClass();
        return new PaymentPlan(str, d, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentPlan)) {
            return false;
        }
        PaymentPlan paymentPlan = (PaymentPlan) obj;
        return mb1.m5298b(this.name, paymentPlan.name) && Double.compare(this.price, paymentPlan.price) == 0 && this.months == paymentPlan.months && this.order == paymentPlan.order;
    }

    public final int getMonths() {
        return this.months;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final double getPrice() {
        return this.price;
    }

    public int hashCode() {
        return Integer.hashCode(this.order) + ((Integer.hashCode(this.months) + ((Double.hashCode(this.price) + (this.name.hashCode() * 31)) * 31)) * 31);
    }

    public final void setMonths(int i) {
        this.months = i;
    }

    public final void setName(String str) {
        str.getClass();
        this.name = str;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setPrice(double d) {
        this.price = d;
    }

    public String toString() {
        return "PaymentPlan(name=" + this.name + ", price=" + this.price + ", months=" + this.months + ", order=" + this.order + ")";
    }

    public PaymentPlan(String str, double d, int i, int i2) {
        str.getClass();
        this.name = str;
        this.price = d;
        this.months = i;
        this.order = i2;
    }

    public PaymentPlan() {
        this(null, 0.0d, 0, 0, 15, null);
    }
}
