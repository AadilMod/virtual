package p000;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class a61 {

    /* JADX INFO: renamed from: e */
    public static final a61 f75e = new a61(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f76a;

    /* JADX INFO: renamed from: b */
    public final int f77b;

    /* JADX INFO: renamed from: c */
    public final int f78c;

    /* JADX INFO: renamed from: d */
    public final int f79d;

    public a61(int i, int i2, int i3, int i4) {
        this.f76a = i;
        this.f77b = i2;
        this.f78c = i3;
        this.f79d = i4;
    }

    /* JADX INFO: renamed from: a */
    public static a61 m94a(a61 a61Var, a61 a61Var2) {
        return m96c(Math.max(a61Var.f76a, a61Var2.f76a), Math.max(a61Var.f77b, a61Var2.f77b), Math.max(a61Var.f78c, a61Var2.f78c), Math.max(a61Var.f79d, a61Var2.f79d));
    }

    /* JADX INFO: renamed from: b */
    public static a61 m95b(a61 a61Var, a61 a61Var2) {
        return m96c(Math.min(a61Var.f76a, a61Var2.f76a), Math.min(a61Var.f77b, a61Var2.f77b), Math.min(a61Var.f78c, a61Var2.f78c), Math.min(a61Var.f79d, a61Var2.f79d));
    }

    /* JADX INFO: renamed from: c */
    public static a61 m96c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f75e : new a61(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: d */
    public static a61 m97d(Insets insets) {
        return m96c(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: e */
    public final Insets m98e() {
        return AbstractC0978w9.m8200d(this.f76a, this.f77b, this.f78c, this.f79d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a61.class != obj.getClass()) {
            return false;
        }
        a61 a61Var = (a61) obj;
        return this.f79d == a61Var.f79d && this.f76a == a61Var.f76a && this.f78c == a61Var.f78c && this.f77b == a61Var.f77b;
    }

    public final int hashCode() {
        return (((((this.f76a * 31) + this.f77b) * 31) + this.f78c) * 31) + this.f79d;
    }

    public final String toString() {
        return "Insets{left=" + this.f76a + ", top=" + this.f77b + ", right=" + this.f78c + ", bottom=" + this.f79d + '}';
    }
}
