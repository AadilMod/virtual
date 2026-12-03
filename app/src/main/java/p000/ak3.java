package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ak3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final long f315a;

    public ak3(long j) {
        this.f315a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ek3 ek3Var = (ek3) obj;
        if (zza() != ek3Var.zza()) {
            return zza() - ek3Var.zza();
        }
        long jAbs = Math.abs(this.f315a);
        long jAbs2 = Math.abs(((ak3) ek3Var).f315a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ak3.class == obj.getClass() && this.f315a == ((ak3) obj).f315a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.f315a)});
    }

    public final String toString() {
        return Long.toString(this.f315a);
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d(this.f315a >= 0 ? (byte) 0 : (byte) 32);
    }
}
