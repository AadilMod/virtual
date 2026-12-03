package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: yk */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1063yk extends AbstractC0074bl {
    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: A */
    public final int mo1080A() {
        return 0;
    }

    @Override // p000.AbstractC0074bl
    /* JADX INFO: renamed from: C */
    public final boolean mo1082C() {
        return true;
    }

    /* JADX INFO: renamed from: J */
    public abstract boolean mo7766J(AbstractC0074bl abstractC0074bl, int i, int i2);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0803rk(this);
    }
}
