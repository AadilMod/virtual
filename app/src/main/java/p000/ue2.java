package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ue2 implements Iterable, ga1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ f70 f12761a;

    public ue2(f70 f70Var) {
        this.f12761a = f70Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e70(this.f12761a);
    }
}
