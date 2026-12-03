package p000;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class su2 extends wu2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12117b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su2(Unsafe unsafe, int i) {
        super(unsafe);
        this.f12117b = i;
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: c */
    public final boolean mo7354c(Object obj, long j) {
        switch (this.f12117b) {
            case 0:
                return yu2.f15136e ? yu2.m8946b(obj, j) : yu2.m8947c(obj, j);
            default:
                return yu2.f15136e ? yu2.m8946b(obj, j) : yu2.m8947c(obj, j);
        }
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: d */
    public final double mo7355d(Object obj, long j) {
        switch (this.f12117b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m8351g(obj, j));
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: e */
    public final float mo7356e(Object obj, long j) {
        switch (this.f12117b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m8350f(obj, j));
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: j */
    public final void mo7357j(Object obj, long j, boolean z) {
        switch (this.f12117b) {
            case 0:
                if (!yu2.f15136e) {
                    yu2.m8949e(obj, j, z);
                } else {
                    yu2.m8948d(obj, j, z);
                }
                break;
            default:
                if (!yu2.f15136e) {
                    yu2.m8949e(obj, j, z);
                } else {
                    yu2.m8948d(obj, j, z);
                }
                break;
        }
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: k */
    public final void mo7358k(Object obj, long j, double d) {
        switch (this.f12117b) {
            case 0:
                m8355n(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                m8355n(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: l */
    public final void mo7359l(Object obj, long j, float f) {
        switch (this.f12117b) {
            case 0:
                m8354m(obj, j, Float.floatToIntBits(f));
                break;
            default:
                m8354m(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // p000.wu2
    /* JADX INFO: renamed from: q */
    public final boolean mo7360q() {
        switch (this.f12117b) {
        }
        return false;
    }
}
