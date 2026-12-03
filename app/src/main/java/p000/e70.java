package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e70 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public int f3362a = -1;

    /* JADX INFO: renamed from: b */
    public int f3363b;

    /* JADX INFO: renamed from: c */
    public int f3364c;

    /* JADX INFO: renamed from: d */
    public t61 f3365d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ f70 f3366e;

    public e70(f70 f70Var) {
        this.f3366e = f70Var;
        int iM3355d = gf2.m3355d(0, ((CharSequence) f70Var.f3811b).length());
        this.f3363b = iM3355d;
        this.f3364c = iM3355d;
    }

    /* JADX INFO: renamed from: b */
    public final void m2605b() {
        f70 f70Var = this.f3366e;
        CharSequence charSequence = (CharSequence) f70Var.f3811b;
        int i = this.f3364c;
        if (i < 0) {
            this.f3362a = 0;
            this.f3365d = null;
            return;
        }
        if (i > charSequence.length()) {
            int i2 = this.f3363b;
            charSequence.getClass();
            this.f3365d = new t61(i2, charSequence.length() - 1, 1);
            this.f3364c = -1;
        } else {
            wv1 wv1Var = (wv1) ((ju0) f70Var.f3812c).invoke(charSequence, Integer.valueOf(this.f3364c));
            if (wv1Var == null) {
                int i3 = this.f3363b;
                charSequence.getClass();
                this.f3365d = new t61(i3, charSequence.length() - 1, 1);
                this.f3364c = -1;
            } else {
                int iIntValue = ((Number) wv1Var.f14111a).intValue();
                int iIntValue2 = ((Number) wv1Var.f14112b).intValue();
                this.f3365d = gf2.m3340G(this.f3363b, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.f3363b = i4;
                this.f3364c = i4 + (iIntValue2 == 0 ? 1 : 0);
            }
        }
        this.f3362a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3362a == -1) {
            m2605b();
        }
        return this.f3362a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3362a == -1) {
            m2605b();
        }
        if (this.f3362a == 0) {
            p41.m6411k();
            return null;
        }
        t61 t61Var = this.f3365d;
        t61Var.getClass();
        this.f3365d = null;
        this.f3362a = -1;
        return t61Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
