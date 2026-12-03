package p000;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class wu1 extends AbstractC0708p0 implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C0110cl[] f14097a;

    /* JADX INFO: renamed from: b */
    public final int[] f14098b;

    public wu1(C0110cl[] c0110clArr, int[] iArr) {
        this.f14097a = c0110clArr;
        this.f14098b = iArr;
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0110cl) {
            return super.contains((C0110cl) obj);
        }
        return false;
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        return this.f14097a.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.f14097a[i];
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0110cl) {
            return super.indexOf((C0110cl) obj);
        }
        return -1;
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0110cl) {
            return super.lastIndexOf((C0110cl) obj);
        }
        return -1;
    }
}
