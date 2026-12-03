package p000;

/* JADX INFO: renamed from: rk */
/* JADX INFO: loaded from: classes.dex */
public final class C0803rk extends AbstractC0878tk {

    /* JADX INFO: renamed from: b */
    public int f11575b;

    /* JADX INFO: renamed from: c */
    public final int f11576c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0074bl f11577d;

    public C0803rk(AbstractC0074bl abstractC0074bl) {
        super(0);
        this.f11577d = abstractC0074bl;
        this.f11575b = 0;
        this.f11576c = abstractC0074bl.size();
    }

    @Override // p000.AbstractC0878tk
    /* JADX INFO: renamed from: a */
    public final byte mo5002a() {
        int i = this.f11575b;
        if (i < this.f11576c) {
            this.f11575b = i + 1;
            return this.f11577d.mo1081B(i);
        }
        p41.m6411k();
        return (byte) 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11575b < this.f11576c;
    }
}
