package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class fg1 implements Iterable, ga1 {

    /* JADX INFO: renamed from: a */
    public final long f3940a;

    /* JADX INFO: renamed from: b */
    public final long f3941b;

    /* JADX INFO: renamed from: c */
    public final long f3942c;

    public fg1(long j, long j2, long j3) {
        if (j3 == 0) {
            pt1.m6581o("Step must be non-zero.");
            throw null;
        }
        if (j3 == Long.MIN_VALUE) {
            pt1.m6581o("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f3940a = j;
        if (j3 > 0) {
            if (j < j2) {
                long j4 = j2 % j3;
                long j5 = j % j3;
                long j6 = ((j4 < 0 ? j4 + j3 : j4) - (j5 < 0 ? j5 + j3 : j5)) % j3;
                j2 -= j6 < 0 ? j6 + j3 : j6;
            }
        } else {
            if (j3 >= 0) {
                pt1.m6581o("Step is zero.");
                throw null;
            }
            if (j > j2) {
                long j7 = -j3;
                long j8 = j % j7;
                long j9 = j2 % j7;
                long j10 = ((j8 < 0 ? j8 + j7 : j8) - (j9 < 0 ? j9 + j7 : j9)) % j7;
                j2 += j10 < 0 ? j10 + j7 : j10;
            }
        }
        this.f3941b = j2;
        this.f3942c = j3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof fg1)) {
            return false;
        }
        if (isEmpty() && ((fg1) obj).isEmpty()) {
            return true;
        }
        fg1 fg1Var = (fg1) obj;
        return this.f3940a == fg1Var.f3940a && this.f3941b == fg1Var.f3941b && this.f3942c == fg1Var.f3942c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.f3942c) + ((Long.hashCode(this.f3941b) + (Long.hashCode(this.f3940a) * 31)) * 31);
    }

    public boolean isEmpty() {
        long j = this.f3942c;
        long j2 = this.f3941b;
        long j3 = this.f3940a;
        if (j > 0) {
            return j3 > j2;
        }
        return j3 < j2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gg1(this.f3940a, this.f3941b, this.f3942c);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.f3942c;
        long j2 = this.f3941b;
        long j3 = this.f3940a;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append("..");
            sb.append(j2);
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append(" downTo ");
            sb.append(j2);
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
