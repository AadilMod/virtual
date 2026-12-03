package p000;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class tu2 extends xu2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12535b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu2(Unsafe unsafe, int i) {
        super(unsafe);
        this.f12535b = i;
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: c */
    public final boolean mo7595c(Object obj, long j) {
        switch (this.f12535b) {
            case 0:
                return zu2.f15747g ? zu2.m9261b(obj, j) : zu2.m9262c(obj, j);
            default:
                return zu2.f15747g ? zu2.m9261b(obj, j) : zu2.m9262c(obj, j);
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: d */
    public final double mo7596d(Object obj, long j) {
        switch (this.f12535b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(m8652g(obj, j));
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: e */
    public final float mo7597e(Object obj, long j) {
        switch (this.f12535b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(m8651f(obj, j));
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: j */
    public final void mo7598j(Object obj, long j, boolean z) {
        switch (this.f12535b) {
            case 0:
                if (!zu2.f15747g) {
                    zu2.m9271l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zu2.m9270k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!zu2.f15747g) {
                    zu2.m9271l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zu2.m9270k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: k */
    public final void mo7599k(Object obj, long j, byte b) {
        switch (this.f12535b) {
            case 0:
                if (!zu2.f15747g) {
                    zu2.m9271l(obj, j, b);
                } else {
                    zu2.m9270k(obj, j, b);
                }
                break;
            default:
                if (!zu2.f15747g) {
                    zu2.m9271l(obj, j, b);
                } else {
                    zu2.m9270k(obj, j, b);
                }
                break;
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: l */
    public final void mo7600l(Object obj, long j, double d) {
        switch (this.f12535b) {
            case 0:
                m8656o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                m8656o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: m */
    public final void mo7601m(Object obj, long j, float f) {
        switch (this.f12535b) {
            case 0:
                m8655n(obj, j, Float.floatToIntBits(f));
                break;
            default:
                m8655n(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // p000.xu2
    /* JADX INFO: renamed from: r */
    public final boolean mo7602r() {
        switch (this.f12535b) {
        }
        return false;
    }
}
