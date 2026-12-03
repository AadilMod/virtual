package p000;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d40 implements Comparable {

    /* JADX INFO: renamed from: d */
    public static final vg3 f2844d = new vg3(15);

    /* JADX INFO: renamed from: e */
    public static final long f2845e = -3153600000000000000L;

    /* JADX INFO: renamed from: a */
    public final vg3 f2846a;

    /* JADX INFO: renamed from: b */
    public final long f2847b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f2848c;

    public d40(long j) {
        vg3 vg3Var = f2844d;
        long jNanoTime = System.nanoTime();
        this.f2846a = vg3Var;
        long jMin = Math.min(3153600000000000000L, Math.max(f2845e, j));
        this.f2847b = jNanoTime + jMin;
        this.f2848c = jMin <= 0;
    }

    /* JADX INFO: renamed from: a */
    public final long m2182a() {
        this.f2846a.getClass();
        long jNanoTime = System.nanoTime();
        if (!this.f2848c && this.f2847b - jNanoTime <= 0) {
            this.f2848c = true;
        }
        return this.f2847b - jNanoTime;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d40 d40Var = (d40) obj;
        vg3 vg3Var = d40Var.f2846a;
        vg3 vg3Var2 = this.f2846a;
        if (vg3Var2 == vg3Var) {
            return Long.compare(this.f2847b, d40Var.f2847b);
        }
        StringBuilder sb = new StringBuilder("Tickers (");
        sb.append(vg3Var2);
        vg3 vg3Var3 = d40Var.f2846a;
        sb.append(" and ");
        sb.append(vg3Var3);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d40)) {
            return false;
        }
        d40 d40Var = (d40) obj;
        vg3 vg3Var = d40Var.f2846a;
        vg3 vg3Var2 = this.f2846a;
        if (vg3Var2 != null ? vg3Var2 == vg3Var : vg3Var == null) {
            return this.f2847b == d40Var.f2847b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2846a, Long.valueOf(this.f2847b));
    }

    public final String toString() {
        long jM2182a = m2182a();
        long jAbs = Math.abs(jM2182a) / 1000000000;
        long jAbs2 = Math.abs(jM2182a) % 1000000000;
        StringBuilder sb = new StringBuilder();
        if (jM2182a < 0) {
            sb.append('-');
        }
        sb.append(jAbs);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        vg3 vg3Var = f2844d;
        vg3 vg3Var2 = this.f2846a;
        if (vg3Var2 != vg3Var) {
            sb.append(" (ticker=" + vg3Var2 + ")");
        }
        return sb.toString();
    }
}
