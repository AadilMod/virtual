package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: sn */
/* JADX INFO: loaded from: classes.dex */
public final class C0843sn extends ee2 {

    /* JADX INFO: renamed from: g */
    public final C0914uj f12059g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AtomicReferenceArray f12060h;

    public C0843sn(long j, C0843sn c0843sn, C0914uj c0914uj, int i) {
        super(j, c0843sn, i);
        this.f12059g = c0914uj;
        this.f12060h = new AtomicReferenceArray(AbstractC0988wj.f13928b * 2);
    }

    @Override // p000.ee2
    /* JADX INFO: renamed from: l */
    public final int mo2690l() {
        return AbstractC0988wj.f13928b;
    }

    @Override // p000.ee2
    /* JADX INFO: renamed from: m */
    public final void mo2691m(int i, InterfaceC1113zx interfaceC1113zx) {
        C0914uj c0914uj;
        int i2 = AbstractC0988wj.f13928b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.f12060h.get(i * 2);
        while (true) {
            Object objM7322q = m7322q(i);
            boolean z2 = objM7322q instanceof b13;
            c0914uj = this.f12059g;
            if (z2 || (objM7322q instanceof c13)) {
                if (m7321p(i, objM7322q, z ? AbstractC0988wj.f13936j : AbstractC0988wj.f13937k)) {
                    m7324s(i, null);
                    m7323r(i, !z);
                    if (z) {
                        c0914uj.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objM7322q == AbstractC0988wj.f13936j || objM7322q == AbstractC0988wj.f13937k) {
                    break;
                }
                if (objM7322q != AbstractC0988wj.f13933g && objM7322q != AbstractC0988wj.f13932f) {
                    if (objM7322q == AbstractC0988wj.f13935i || objM7322q == AbstractC0988wj.f13930d || objM7322q == AbstractC0988wj.f13938l) {
                        return;
                    }
                    p41.m6405d(objM7322q, "unexpected state: ");
                    return;
                }
            }
        }
        m7324s(i, null);
        if (z) {
            c0914uj.getClass();
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7321p(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.f12060h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final Object m7322q(int i) {
        return this.f12060h.get((i * 2) + 1);
    }

    /* JADX INFO: renamed from: r */
    public final void m7323r(int i, boolean z) {
        if (z) {
            C0914uj c0914uj = this.f12059g;
            c0914uj.getClass();
            c0914uj.m7742J((this.f3473e * ((long) AbstractC0988wj.f13928b)) + ((long) i));
        }
        m2692n();
    }

    /* JADX INFO: renamed from: s */
    public final void m7324s(int i, Object obj) {
        this.f12060h.set(i * 2, obj);
    }

    /* JADX INFO: renamed from: t */
    public final void m7325t(int i, Object obj) {
        this.f12060h.set((i * 2) + 1, obj);
    }
}
