package p000;

import java.io.File;

/* JADX INFO: renamed from: fk */
/* JADX INFO: loaded from: classes.dex */
public final class C0352fk implements eo1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4011a;

    /* JADX INFO: renamed from: b */
    public final Object f4012b;

    public /* synthetic */ C0352fk(Object obj, int i) {
        this.f4011a = i;
        this.f4012b = obj;
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: a */
    public final boolean mo2180a(Object obj) {
        switch (this.f4011a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // p000.eo1
    /* JADX INFO: renamed from: b */
    public final do1 mo2181b(Object obj, int i, int i2, xu1 xu1Var) {
        int i3 = this.f4011a;
        Object obj2 = this.f4012b;
        switch (i3) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new do1(new xs1(bArr), new yk1(1, bArr, (InterfaceC0315ek) obj2));
            case 1:
                return new do1(new xs1(obj), new yk1(obj.toString(), (ae0) obj2));
            default:
                File file = (File) obj;
                return new do1(new xs1(file), new dl0(file, (el0) obj2, 0));
        }
    }
}
