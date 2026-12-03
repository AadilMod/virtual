package p000;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r22 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11336a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f11337b;

    /* JADX INFO: renamed from: c */
    public Iterable f11338c;

    public r22(AbstractC0074bl abstractC0074bl) {
        if (!(abstractC0074bl instanceof ma2)) {
            this.f11337b = null;
            this.f11338c = (AbstractC1063yk) abstractC0074bl;
            return;
        }
        ma2 ma2Var = (ma2) abstractC0074bl;
        ArrayDeque arrayDeque = new ArrayDeque(ma2Var.f7686n);
        this.f11337b = arrayDeque;
        arrayDeque.push(ma2Var);
        AbstractC0074bl abstractC0074bl2 = ma2Var.f7683e;
        while (abstractC0074bl2 instanceof ma2) {
            ma2 ma2Var2 = (ma2) abstractC0074bl2;
            ((ArrayDeque) this.f11337b).push(ma2Var2);
            abstractC0074bl2 = ma2Var2.f7683e;
        }
        this.f11338c = (AbstractC1063yk) abstractC0074bl2;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1063yk m6891a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f11337b;
        AbstractC1063yk abstractC1063yk = (AbstractC1063yk) this.f11338c;
        AbstractC1063yk abstractC1063yk2 = null;
        if (abstractC1063yk == null) {
            p41.m6411k();
            return null;
        }
        while (arrayDeque != null && !arrayDeque.isEmpty()) {
            AbstractC0074bl abstractC0074bl = ((ma2) arrayDeque.pop()).f7684f;
            while (abstractC0074bl instanceof ma2) {
                ma2 ma2Var = (ma2) abstractC0074bl;
                arrayDeque.push(ma2Var);
                abstractC0074bl = ma2Var.f7683e;
            }
            AbstractC1063yk abstractC1063yk3 = (AbstractC1063yk) abstractC0074bl;
            if (!abstractC1063yk3.isEmpty()) {
                abstractC1063yk2 = abstractC1063yk3;
                break;
            }
        }
        this.f11338c = abstractC1063yk2;
        return abstractC1063yk;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f11336a) {
            case 0:
                return ((Iterator) ((C0078bp) this.f11337b).f1368b).hasNext();
            default:
                return ((AbstractC1063yk) this.f11338c) != null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11336a) {
            case 0:
                s22 s22Var = (s22) this.f11338c;
                kp1 kp1Var = (kp1) ((C0078bp) this.f11337b).next();
                FirebaseFirestore firebaseFirestore = s22Var.f11785c;
                g03 g03Var = s22Var.f11784b;
                boolean z = g03Var.f4319e;
                d41 d41Var = g03Var.f4320f;
                return new k22(firebaseFirestore, kp1Var.f6890a, kp1Var, z, d41Var.f2849a.mo907a(kp1Var.f6890a));
            default:
                return m6891a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f11336a) {
            case 0:
                throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
            default:
                throw new UnsupportedOperationException();
        }
    }

    public r22(s22 s22Var, C0078bp c0078bp) {
        this.f11338c = s22Var;
        this.f11337b = c0078bp;
    }
}
