package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class lh1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7244a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ nh1 f7245b;

    public /* synthetic */ lh1(nh1 nh1Var, int i) {
        this.f7244a = i;
        this.f7245b = nh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        switch (this.f7244a) {
            case 0:
                nh1 nh1Var = this.f7245b;
                qh1 qh1Var = nh1Var.f8480d;
                AtomicReference atomicReference = nh1Var.f8477a;
                if (qh1Var.f10931C == null) {
                    if (atomicReference.get() == qh1.f10926j0) {
                        atomicReference.set(null);
                    }
                    nh1Var.f8480d.f10934F.m4053b0(qh1.f10923g0);
                    return;
                }
                return;
            case 1:
                if (this.f7245b.f8477a.get() == qh1.f10926j0) {
                    this.f7245b.f8477a.set(null);
                }
                LinkedHashSet linkedHashSet = this.f7245b.f8480d.f10931C;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((mh1) it.next()).mo3387a("Channel is forcefully shutdown", null);
                    }
                }
                if2 if2Var = this.f7245b.f8480d.f10934F;
                ak2 ak2Var = qh1.f10922f0;
                if2Var.m4053b0(ak2Var);
                synchronized (if2Var.f5506b) {
                    arrayList = new ArrayList((HashSet) if2Var.f5507c);
                    break;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((InterfaceC0469ir) obj).mo3070g(ak2Var);
                }
                ((qh1) if2Var.f5509e).f10933E.mo1057a(ak2Var);
                return;
            default:
                this.f7245b.f8480d.m6769p();
                return;
        }
    }
}
