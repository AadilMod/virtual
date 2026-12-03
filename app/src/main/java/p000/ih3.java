package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ih3 extends qg3 {

    /* JADX INFO: renamed from: q */
    public static final Object[] f5568q;

    /* JADX INFO: renamed from: r */
    public static final ih3 f5569r;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f5570f;

    /* JADX INFO: renamed from: m */
    public final transient int f5571m;

    /* JADX INFO: renamed from: n */
    public final transient Object[] f5572n;

    /* JADX INFO: renamed from: o */
    public final transient int f5573o;

    /* JADX INFO: renamed from: p */
    public final transient int f5574p;

    static {
        Object[] objArr = new Object[0];
        f5568q = objArr;
        f5569r = new ih3(0, 0, 0, objArr, objArr);
    }

    public ih3(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(1);
        this.f5570f = objArr;
        this.f5571m = i;
        this.f5572n = objArr2;
        this.f5573o = i2;
        this.f5574p = i3;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: a */
    public final int mo3390a(Object[] objArr) {
        Object[] objArr2 = this.f5570f;
        int i = this.f5574p;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f5572n;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i = iRotateLeft & this.f5573o;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i + 1;
        }
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: d */
    public final int mo3391d() {
        return this.f5574p;
    }

    @Override // p000.qg3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f5571m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo4789x().listIterator(0);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f5574p;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: u */
    public final AbstractC0878tk mo4104u() {
        return mo4789x().listIterator(0);
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: v */
    public final Object[] mo3392v() {
        return this.f5570f;
    }

    @Override // p000.qg3
    /* JADX INFO: renamed from: y */
    public final lg3 mo4105y() {
        return lg3.m5042z(this.f5574p, this.f5570f);
    }
}
