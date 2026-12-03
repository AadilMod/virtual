package p000;

/* JADX INFO: loaded from: classes.dex */
public final class fw0 implements gm1 {

    /* JADX INFO: renamed from: b */
    public static final fw0 f4239b = new fw0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4240a;

    public /* synthetic */ fw0(int i) {
        this.f4240a = i;
    }

    @Override // p000.gm1
    /* JADX INFO: renamed from: a */
    public final f42 mo1396a(Class cls) {
        switch (this.f4240a) {
            case 0:
                if (!lw0.class.isAssignableFrom(cls)) {
                    pt1.m6581o("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (f42) lw0.m5189d(cls.asSubclass(lw0.class)).mo2870c(3);
                } catch (Exception e) {
                    C0933v1.m7863j("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p000.gm1
    /* JADX INFO: renamed from: b */
    public final boolean mo1397b(Class cls) {
        switch (this.f4240a) {
            case 0:
                return lw0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
