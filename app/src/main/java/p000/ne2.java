package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class ne2 extends ee2 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AtomicReferenceArray f8412g;

    public ne2(long j, ne2 ne2Var, int i) {
        super(j, ne2Var, i);
        this.f8412g = new AtomicReferenceArray(me2.f7747f);
    }

    @Override // p000.ee2
    /* JADX INFO: renamed from: l */
    public final int mo2690l() {
        return me2.f7747f;
    }

    @Override // p000.ee2
    /* JADX INFO: renamed from: m */
    public final void mo2691m(int i, InterfaceC1113zx interfaceC1113zx) {
        this.f8412g.set(i, me2.f7746e);
        m2692n();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f3473e + ", hashCode=" + hashCode() + ']';
    }
}
