package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s20 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f11775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t20 f11776b;

    public s20(t20 t20Var, Iterator it) {
        this.f11776b = t20Var;
        this.f11775a = it;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0078bp(this, 2);
    }
}
