package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bs0 extends AbstractC0263d4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f1422a;

    public bs0(AtomicReference atomicReference) {
        this.f1422a = atomicReference;
    }

    @Override // p000.AbstractC0263d4
    /* JADX INFO: renamed from: a */
    public final void mo1190a(Object obj) {
        AbstractC0263d4 abstractC0263d4 = (AbstractC0263d4) this.f1422a.get();
        if (abstractC0263d4 != null) {
            abstractC0263d4.mo1190a(obj);
        } else {
            C0933v1.m7860g("Operation cannot be started before fragment is in created state");
        }
    }
}
