package p000;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class ne3 extends oe3 {
    @Override // p000.oe3
    /* JADX INFO: renamed from: N */
    public final double mo5327N(Object obj, long j) {
        return Double.longBitsToDouble(((Unsafe) this.f8967a).getLong(obj, j));
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: P */
    public final float mo5328P(Object obj, long j) {
        return Float.intBitsToFloat(((Unsafe) this.f8967a).getInt(obj, j));
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: Q */
    public final void mo5329Q(Object obj, long j, boolean z) {
        if (pe3.f10299e) {
            pe3.m6461f(obj, j, z);
        } else {
            pe3.m6462g(obj, j, z);
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: S */
    public final void mo5330S(Object obj, long j, double d) {
        ((Unsafe) this.f8967a).putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: T */
    public final void mo5331T(Object obj, long j, float f) {
        ((Unsafe) this.f8967a).putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: V */
    public final boolean mo5332V(Object obj, long j) {
        return pe3.f10299e ? pe3.m6466k(obj, j) : pe3.m6467l(obj, j);
    }
}
