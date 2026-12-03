package p000;

/* JADX INFO: loaded from: classes.dex */
public final class u62 extends a41 {

    /* JADX INFO: renamed from: n */
    public static final Object[] f12674n;

    /* JADX INFO: renamed from: o */
    public static final u62 f12675o;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f12676c;

    /* JADX INFO: renamed from: d */
    public final transient int f12677d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f12678e;

    /* JADX INFO: renamed from: f */
    public final transient int f12679f;

    /* JADX INFO: renamed from: m */
    public final transient int f12680m;

    static {
        Object[] objArr = new Object[0];
        f12674n = objArr;
        f12675o = new u62(0, 0, 0, objArr, objArr);
    }

    public u62(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f12676c = objArr;
        this.f12677d = i;
        this.f12678e = objArr2;
        this.f12679f = i2;
        this.f12680m = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f12678e;
            if (objArr.length != 0) {
                int iM5154J = lt2.m5154J(obj.hashCode());
                while (true) {
                    int i = iM5154J & this.f12679f;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM5154J = i + 1;
                }
            }
        }
        return false;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: d */
    public final int mo5808d(Object[] objArr) {
        Object[] objArr2 = this.f12676c;
        int i = this.f12680m;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.a41, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f12677d;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: q */
    public final Object[] mo5809q() {
        return this.f12676c;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: s */
    public final int mo5810s() {
        return this.f12680m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12680m;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: t */
    public final int mo5811t() {
        return 0;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return false;
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: y */
    public final y31 mo58y() {
        return y31.m8728v(this.f12680m, this.f12676c);
    }

    @Override // p000.a41
    /* JADX INFO: renamed from: z */
    public final AbstractC0878tk iterator() {
        return mo57a().listIterator(0);
    }
}
