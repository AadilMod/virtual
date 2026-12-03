package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class df0 extends AtomicReference implements InterfaceC0700ot, ra0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2979a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df0(Object obj) {
        super(obj);
        this.f2979a = 1;
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: a */
    public void mo1327a() {
        lazySet(ua0.f12714a);
    }

    @Override // p000.InterfaceC0700ot
    /* JADX INFO: renamed from: b */
    public void mo1328b(ra0 ra0Var) {
        ua0.m7668s(this, ra0Var);
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        Object andSet;
        switch (this.f2979a) {
            case 0:
                ua0.m7665a(this);
                break;
            case 1:
                if (get() != null && (andSet = getAndSet(null)) != null) {
                    ((Runnable) andSet).run();
                    break;
                }
                break;
            default:
                ua0.m7665a(this);
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m2243d() {
        switch (this.f2979a) {
            case 1:
                return get() == null;
            default:
                return ua0.m7666d((ra0) get());
        }
    }

    @Override // p000.InterfaceC0700ot
    public void onError(Throwable th) {
        lazySet(ua0.f12714a);
        AbstractC0694on.m6246n(new ou1(th));
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.f2979a) {
            case 1:
                return "RunnableDisposable(disposed=" + m2243d() + ", " + get() + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ df0(int i) {
        this.f2979a = i;
    }
}
