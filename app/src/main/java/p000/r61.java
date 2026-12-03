package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class r61 implements Iterable, ga1 {

    /* JADX INFO: renamed from: a */
    public final int f11380a;

    /* JADX INFO: renamed from: b */
    public final int f11381b;

    /* JADX INFO: renamed from: c */
    public final int f11382c;

    public r61(int i, int i2, int i3) {
        if (i3 == 0) {
            pt1.m6581o("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            pt1.m6581o("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f11380a = i;
        this.f11381b = v41.m7893m(i, i2, i3);
        this.f11382c = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r61)) {
            return false;
        }
        if (isEmpty() && ((r61) obj).isEmpty()) {
            return true;
        }
        r61 r61Var = (r61) obj;
        return this.f11380a == r61Var.f11380a && this.f11381b == r61Var.f11381b && this.f11382c == r61Var.f11382c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f11380a * 31) + this.f11381b) * 31) + this.f11382c;
    }

    public boolean isEmpty() {
        int i = this.f11381b;
        int i2 = this.f11382c;
        int i3 = this.f11380a;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s61(this.f11380a, this.f11381b, this.f11382c);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f11381b;
        int i2 = this.f11382c;
        int i3 = this.f11380a;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
