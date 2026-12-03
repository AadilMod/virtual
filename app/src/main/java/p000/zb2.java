package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zb2 extends cc2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public ac2 f15368a;

    /* JADX INFO: renamed from: b */
    public ac2 f15369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f15370c;

    public zb2(ac2 ac2Var, ac2 ac2Var2, int i) {
        this.f15370c = i;
        this.f15368a = ac2Var2;
        this.f15369b = ac2Var;
    }

    @Override // p000.cc2
    /* JADX INFO: renamed from: a */
    public final void mo1014a(ac2 ac2Var) {
        ac2 ac2Var2;
        ac2 ac2VarM9111b = null;
        if (this.f15368a == ac2Var && ac2Var == this.f15369b) {
            this.f15369b = null;
            this.f15368a = null;
        }
        ac2 ac2Var3 = this.f15368a;
        if (ac2Var3 == ac2Var) {
            switch (this.f15370c) {
                case 0:
                    ac2Var2 = ac2Var3.f179d;
                    break;
                default:
                    ac2Var2 = ac2Var3.f178c;
                    break;
            }
            this.f15368a = ac2Var2;
        }
        ac2 ac2Var4 = this.f15369b;
        if (ac2Var4 == ac2Var) {
            ac2 ac2Var5 = this.f15368a;
            if (ac2Var4 != ac2Var5 && ac2Var5 != null) {
                ac2VarM9111b = m9111b(ac2Var4);
            }
            this.f15369b = ac2VarM9111b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ac2 m9111b(ac2 ac2Var) {
        switch (this.f15370c) {
            case 0:
                return ac2Var.f178c;
            default:
                return ac2Var.f179d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15369b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ac2 ac2Var = this.f15369b;
        ac2 ac2Var2 = this.f15368a;
        this.f15369b = (ac2Var == ac2Var2 || ac2Var2 == null) ? null : m9111b(ac2Var);
        return ac2Var;
    }
}
