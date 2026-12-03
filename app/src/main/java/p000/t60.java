package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t60 implements InterfaceC0542kr {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0542kr f12261a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f12262b;

    /* JADX INFO: renamed from: c */
    public List f12263c = new ArrayList();

    public t60(InterfaceC0542kr interfaceC0542kr) {
        this.f12261a = interfaceC0542kr;
    }

    /* JADX INFO: renamed from: a */
    public final void m7422a(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f12262b) {
                    runnable.run();
                } else {
                    this.f12263c.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: d */
    public final void mo2832d() {
        if (this.f12262b) {
            this.f12261a.mo2832d();
        } else {
            m7422a(new RunnableC0479j1(this, 8));
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: e */
    public final void mo2833e(fn1 fn1Var) {
        m7422a(new RunnableC0592m3(19, this, fn1Var));
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: j */
    public final void mo2837j(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        m7422a(new RunnableC0707p(this, ak2Var, enumC0505jr, fn1Var, 3));
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: k */
    public final void mo2838k(ja2 ja2Var) {
        if (this.f12262b) {
            this.f12261a.mo2838k(ja2Var);
        } else {
            m7422a(new RunnableC0592m3(18, this, ja2Var));
        }
    }
}
