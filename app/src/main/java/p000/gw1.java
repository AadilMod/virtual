package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class gw1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4711a = 0;

    /* JADX INFO: renamed from: b */
    public int f4712b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Iterable f4713c;

    public gw1(l32 l32Var) {
        this.f4713c = l32Var;
        this.f4712b = l32Var.f7052b - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4711a) {
            case 0:
                return this.f4712b < ((iw1) this.f4713c).f5846c;
            default:
                return this.f4712b >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4711a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException("No more elements.");
                }
                C1067yo[] c1067yoArr = ((iw1) this.f4713c).f5844a;
                int i = this.f4712b;
                C1067yo c1067yo = c1067yoArr[i];
                this.f4712b = i + 1;
                return c1067yo;
            default:
                int i2 = this.f4712b;
                sg1 sg1Var = new sg1(7);
                Math.pow(2.0d, i2);
                this.f4712b--;
                return sg1Var;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4711a) {
            case 0:
                throw new UnsupportedOperationException("Can't remove component from immutable Path!");
            default:
                return;
        }
    }

    public gw1(iw1 iw1Var) {
        this.f4713c = iw1Var;
        this.f4712b = iw1Var.f5845b;
    }

    /* JADX INFO: renamed from: a */
    private final void m3529a() {
    }
}
