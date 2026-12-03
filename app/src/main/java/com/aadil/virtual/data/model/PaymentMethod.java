package com.aadil.virtual.data.model;

import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class PaymentMethod {
    private String color;
    private String detail;
    private String icon;
    private String message;
    private int minMonths;
    private String name;
    private int order;

    public /* synthetic */ PaymentMethod(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, q40 q40Var) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "payments" : str2, (i3 & 4) != 0 ? "#1558D6" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PaymentMethod copy$default(PaymentMethod paymentMethod, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paymentMethod.name;
        }
        if ((i3 & 2) != 0) {
            str2 = paymentMethod.icon;
        }
        if ((i3 & 4) != 0) {
            str3 = paymentMethod.color;
        }
        if ((i3 & 8) != 0) {
            str4 = paymentMethod.detail;
        }
        if ((i3 & 16) != 0) {
            str5 = paymentMethod.message;
        }
        if ((i3 & 32) != 0) {
            i = paymentMethod.minMonths;
        }
        if ((i3 & 64) != 0) {
            i2 = paymentMethod.order;
        }
        int i4 = i;
        int i5 = i2;
        String str6 = str5;
        String str7 = str3;
        return paymentMethod.copy(str, str2, str7, str4, str6, i4, i5);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.icon;
    }

    public final String component3() {
        return this.color;
    }

    public final String component4() {
        return this.detail;
    }

    public final String component5() {
        return this.message;
    }

    public final int component6() {
        return this.minMonths;
    }

    public final int component7() {
        return this.order;
    }

    public final PaymentMethod copy(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new PaymentMethod(str, str2, str3, str4, str5, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentMethod)) {
            return false;
        }
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        return mb1.m5298b(this.name, paymentMethod.name) && mb1.m5298b(this.icon, paymentMethod.icon) && mb1.m5298b(this.color, paymentMethod.color) && mb1.m5298b(this.detail, paymentMethod.detail) && mb1.m5298b(this.message, paymentMethod.message) && this.minMonths == paymentMethod.minMonths && this.order == paymentMethod.order;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getMinMonths() {
        return this.minMonths;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public int hashCode() {
        return Integer.hashCode(this.order) + ((Integer.hashCode(this.minMonths) + li2.m5063d(li2.m5063d(li2.m5063d(li2.m5063d(this.name.hashCode() * 31, 31, this.icon), 31, this.color), 31, this.detail), 31, this.message)) * 31);
    }

    public final void setColor(String str) {
        str.getClass();
        this.color = str;
    }

    public final void setDetail(String str) {
        str.getClass();
        this.detail = str;
    }

    public final void setIcon(String str) {
        str.getClass();
        this.icon = str;
    }

    public final void setMessage(String str) {
        str.getClass();
        this.message = str;
    }

    public final void setMinMonths(int i) {
        this.minMonths = i;
    }

    public final void setName(String str) {
        str.getClass();
        this.name = str;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.icon;
        String str3 = this.color;
        String str4 = this.detail;
        String str5 = this.message;
        int i = this.minMonths;
        int i2 = this.order;
        StringBuilder sbM5074o = li2.m5074o("PaymentMethod(name=", str, ", icon=", str2, ", color=");
        sbM5074o.append(str3);
        sbM5074o.append(", detail=");
        sbM5074o.append(str4);
        sbM5074o.append(", message=");
        sbM5074o.append(str5);
        sbM5074o.append(", minMonths=");
        sbM5074o.append(i);
        sbM5074o.append(", order=");
        return li2.m5070k(sbM5074o, i2, ")");
    }

    public PaymentMethod(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.name = str;
        this.icon = str2;
        this.color = str3;
        this.detail = str4;
        this.message = str5;
        this.minMonths = i;
        this.order = i2;
    }

    public PaymentMethod() {
        this(null, null, null, null, null, 0, 0, 127, null);
    }
}
