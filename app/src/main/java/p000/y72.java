package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y72 implements InterfaceC1111zv {

    /* JADX INFO: renamed from: a */
    public final ph2 f14769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z72 f14770b;

    public y72(z72 z72Var, ph2 ph2Var) {
        this.f14770b = z72Var;
        this.f14769a = ph2Var;
    }

    @Override // p000.InterfaceC1111zv
    /* JADX INFO: renamed from: a */
    public final void mo5875a(boolean z) {
        if (z) {
            synchronized (this.f14770b) {
                ph2 ph2Var = this.f14769a;
                ArrayList arrayListM4269t = iw2.m4269t((Set) ph2Var.f10336c);
                int size = arrayListM4269t.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListM4269t.get(i);
                    i++;
                    r72 r72Var = (r72) obj;
                    if (!r72Var.mo5053j() && !r72Var.mo5051h()) {
                        r72Var.clear();
                        if (ph2Var.f10335b) {
                            ((HashSet) ph2Var.f10337d).add(r72Var);
                        } else {
                            r72Var.mo5052i();
                        }
                    }
                }
            }
        }
    }
}
