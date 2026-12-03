package p000;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class gu2 implements eo1 {

    /* JADX INFO: renamed from: b */
    public static final gu2 f4695b = new gu2(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4696a;

    public /* synthetic */ gu2(int i) {
        this.f4696a = i;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        switch (this.f4696a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        switch (this.f4696a) {
            case 0:
                return new do1(new xs1(obj), new C0426hk(obj, 1));
            case 1:
                File file = (File) obj;
                return new do1(new xs1(file), new C0426hk(file, 0));
            default:
                return null;
        }
    }
}
