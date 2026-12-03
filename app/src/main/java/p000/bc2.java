package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class bc2 extends cc2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public ac2 f1243a;

    /* JADX INFO: renamed from: b */
    public boolean f1244b = true;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ dc2 f1245c;

    public bc2(dc2 dc2Var) {
        this.f1245c = dc2Var;
    }

    @Override // p000.cc2
    /* JADX INFO: renamed from: a */
    public final void mo1014a(ac2 ac2Var) {
        ac2 ac2Var2 = this.f1243a;
        if (ac2Var == ac2Var2) {
            ac2 ac2Var3 = ac2Var2.f179d;
            this.f1243a = ac2Var3;
            this.f1244b = ac2Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1244b) {
            return this.f1245c.f2919a != null;
        }
        ac2 ac2Var = this.f1243a;
        return (ac2Var == null || ac2Var.f178c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f1244b) {
            this.f1244b = false;
            this.f1243a = this.f1245c.f2919a;
        } else {
            ac2 ac2Var = this.f1243a;
            this.f1243a = ac2Var != null ? ac2Var.f178c : null;
        }
        return this.f1243a;
    }
}
