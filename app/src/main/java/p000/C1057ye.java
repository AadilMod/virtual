package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: ye */
/* JADX INFO: loaded from: classes.dex */
public final class C1057ye {

    /* JADX INFO: renamed from: a */
    public final vh1 f14915a;

    /* JADX INFO: renamed from: b */
    public final HashMap f14916b;

    public C1057ye(vh1 vh1Var, HashMap map) {
        this.f14915a = vh1Var;
        this.f14916b = map;
    }

    /* JADX INFO: renamed from: a */
    public final long m8821a(nz1 nz1Var, long j, int i, boolean z) {
        long jM7995k = j - this.f14915a.m7995k();
        C1094ze c1094ze = (C1094ze) this.f14916b.get(nz1Var);
        long j2 = z ? 1L : c1094ze.f15412a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jM7995k), c1094ze.f15413b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1057ye)) {
            return false;
        }
        C1057ye c1057ye = (C1057ye) obj;
        return this.f14915a.equals(c1057ye.f14915a) && this.f14916b.equals(c1057ye.f14916b);
    }

    public final int hashCode() {
        return this.f14916b.hashCode() ^ ((this.f14915a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f14915a + ", values=" + this.f14916b + "}";
    }
}
