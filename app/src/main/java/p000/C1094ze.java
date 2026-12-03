package p000;

import java.util.Set;

/* JADX INFO: renamed from: ze */
/* JADX INFO: loaded from: classes.dex */
public final class C1094ze {

    /* JADX INFO: renamed from: a */
    public final long f15412a;

    /* JADX INFO: renamed from: b */
    public final long f15413b;

    /* JADX INFO: renamed from: c */
    public final Set f15414c;

    public C1094ze(long j, long j2, Set set) {
        this.f15412a = j;
        this.f15413b = j2;
        this.f15414c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1094ze) {
            C1094ze c1094ze = (C1094ze) obj;
            if (this.f15412a == c1094ze.f15412a && this.f15413b == c1094ze.f15413b && this.f15414c.equals(c1094ze.f15414c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f15412a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f15413b;
        return this.f15414c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f15412a + ", maxAllowedDelay=" + this.f15413b + ", flags=" + this.f15414c + "}";
    }
}
