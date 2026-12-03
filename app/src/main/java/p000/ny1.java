package p000;

/* JADX INFO: loaded from: classes.dex */
public class ny1 implements my1 {

    /* JADX INFO: renamed from: a */
    public final Object[] f8733a;

    /* JADX INFO: renamed from: b */
    public int f8734b;

    public ny1(int i) {
        if (i > 0) {
            this.f8733a = new Object[i];
        } else {
            pt1.m6581o("The max pool size must be > 0");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5701a(C0979wa c0979wa) {
        int i = this.f8734b;
        Object[] objArr = this.f8733a;
        if (i < objArr.length) {
            objArr[i] = c0979wa;
            this.f8734b = i + 1;
        }
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: c */
    public boolean mo5507c(Object obj) {
        obj.getClass();
        int i = this.f8734b;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.f8733a;
            if (i2 >= i) {
                int i3 = this.f8734b;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.f8734b = i3 + 1;
                return true;
            }
            if (objArr[i2] == obj) {
                C0933v1.m7860g("Already in the pool!");
                return false;
            }
            i2++;
        }
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: f */
    public Object mo5508f() {
        int i = this.f8734b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f8733a;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.f8734b--;
        return obj;
    }

    public ny1() {
        this.f8733a = new Object[256];
    }
}
