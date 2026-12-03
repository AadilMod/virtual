package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xj3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final boolean f14463a;

    public xj3(boolean z) {
        this.f14463a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ek3 ek3Var = (ek3) obj;
        int iZza = ek3Var.zza();
        int iM2748d = ek3.m2748d((byte) -32);
        if (iM2748d != iZza) {
            return iM2748d - ek3Var.zza();
        }
        return (true != this.f14463a ? 20 : 21) - (true != ((xj3) ek3Var).f14463a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xj3.class == obj.getClass() && this.f14463a == ((xj3) obj).f14463a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ek3.m2748d((byte) -32)), Boolean.valueOf(this.f14463a)});
    }

    public final String toString() {
        return Boolean.toString(this.f14463a);
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d((byte) -32);
    }
}
