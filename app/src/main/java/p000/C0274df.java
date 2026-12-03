package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: df */
/* JADX INFO: loaded from: classes.dex */
public final class C0274df extends g91 {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2974q = AtomicReferenceFieldUpdater.newUpdater(C0274df.class, Object.class, "_disposer$volatile");

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ long f2975r = AbstractC0310ef.f3478a.objectFieldOffset(C0274df.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: n */
    public final C0464im f2976n;

    /* JADX INFO: renamed from: o */
    public ta0 f2977o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0384gf f2978p;

    public C0274df(C0384gf c0384gf, C0464im c0464im) {
        this.f2978p = c0384gf;
        this.f2976n = c0464im;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: q */
    public final boolean mo2239q() {
        return false;
    }

    @Override // p000.g91
    /* JADX INFO: renamed from: r */
    public final void mo2240r(Throwable th) throws ea0 {
        C0464im c0464im = this.f2976n;
        if (th != null) {
            ji3 ji3VarM4161F = c0464im.m4161F(new C0924ut(th, false), null);
            if (ji3VarM4161F != null) {
                c0464im.mo3424e(ji3VarM4161F);
                C0347ff c0347ffM2241s = m2241s();
                if (c0347ffM2241s != null) {
                    c0347ffM2241s.m3054b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0384gf.f4460b;
        C0384gf c0384gf = this.f2978p;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0384gf) == 0) {
            d60[] d60VarArr = c0384gf.f4461a;
            ArrayList arrayList = new ArrayList(d60VarArr.length);
            for (d60 d60Var : d60VarArr) {
                arrayList.add(d60Var.getCompleted());
            }
            c0464im.resumeWith(arrayList);
        }
    }

    /* JADX INFO: renamed from: s */
    public final C0347ff m2241s() {
        f2974q.getClass();
        return (C0347ff) AbstractC0310ef.f3478a.getObjectVolatile(this, f2975r);
    }

    /* JADX INFO: renamed from: t */
    public final void m2242t(C0347ff c0347ff) {
        f2974q.getClass();
        AbstractC0310ef.f3478a.putObjectVolatile(this, f2975r, c0347ff);
    }
}
