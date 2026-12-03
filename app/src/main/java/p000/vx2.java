package p000;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class vx2 extends wx2 {

    /* JADX INFO: renamed from: a */
    public final Matrix f13638a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f13639b;

    /* JADX INFO: renamed from: c */
    public float f13640c;

    /* JADX INFO: renamed from: d */
    public float f13641d;

    /* JADX INFO: renamed from: e */
    public float f13642e;

    /* JADX INFO: renamed from: f */
    public float f13643f;

    /* JADX INFO: renamed from: g */
    public float f13644g;

    /* JADX INFO: renamed from: h */
    public float f13645h;

    /* JADX INFO: renamed from: i */
    public float f13646i;

    /* JADX INFO: renamed from: j */
    public final Matrix f13647j;

    /* JADX INFO: renamed from: k */
    public String f13648k;

    public vx2(vx2 vx2Var, C0942va c0942va) {
        xx2 tx2Var;
        this.f13638a = new Matrix();
        this.f13639b = new ArrayList();
        this.f13640c = 0.0f;
        this.f13641d = 0.0f;
        this.f13642e = 0.0f;
        this.f13643f = 1.0f;
        this.f13644g = 1.0f;
        this.f13645h = 0.0f;
        this.f13646i = 0.0f;
        Matrix matrix = new Matrix();
        this.f13647j = matrix;
        this.f13648k = null;
        this.f13640c = vx2Var.f13640c;
        this.f13641d = vx2Var.f13641d;
        this.f13642e = vx2Var.f13642e;
        this.f13643f = vx2Var.f13643f;
        this.f13644g = vx2Var.f13644g;
        this.f13645h = vx2Var.f13645h;
        this.f13646i = vx2Var.f13646i;
        String str = vx2Var.f13648k;
        this.f13648k = str;
        if (str != null) {
            c0942va.put(str, this);
        }
        matrix.set(vx2Var.f13647j);
        ArrayList arrayList = vx2Var.f13639b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof vx2) {
                this.f13639b.add(new vx2((vx2) obj, c0942va));
            } else {
                if (obj instanceof ux2) {
                    ux2 ux2Var = (ux2) obj;
                    ux2 ux2Var2 = new ux2(ux2Var);
                    ux2Var2.f13031e = 0.0f;
                    ux2Var2.f13033g = 1.0f;
                    ux2Var2.f13034h = 1.0f;
                    ux2Var2.f13035i = 0.0f;
                    ux2Var2.f13036j = 1.0f;
                    ux2Var2.f13037k = 0.0f;
                    ux2Var2.f13038l = Paint.Cap.BUTT;
                    ux2Var2.f13039m = Paint.Join.MITER;
                    ux2Var2.f13040n = 4.0f;
                    ux2Var2.f13030d = ux2Var.f13030d;
                    ux2Var2.f13031e = ux2Var.f13031e;
                    ux2Var2.f13033g = ux2Var.f13033g;
                    ux2Var2.f13032f = ux2Var.f13032f;
                    ux2Var2.f14622c = ux2Var.f14622c;
                    ux2Var2.f13034h = ux2Var.f13034h;
                    ux2Var2.f13035i = ux2Var.f13035i;
                    ux2Var2.f13036j = ux2Var.f13036j;
                    ux2Var2.f13037k = ux2Var.f13037k;
                    ux2Var2.f13038l = ux2Var.f13038l;
                    ux2Var2.f13039m = ux2Var.f13039m;
                    ux2Var2.f13040n = ux2Var.f13040n;
                    tx2Var = ux2Var2;
                } else {
                    if (!(obj instanceof tx2)) {
                        C0933v1.m7860g("Unknown object in the tree!");
                        throw null;
                    }
                    tx2Var = new tx2((tx2) obj);
                }
                this.f13639b.add(tx2Var);
                Object obj2 = tx2Var.f14621b;
                if (obj2 != null) {
                    c0942va.put(obj2, tx2Var);
                }
            }
        }
    }

    @Override // p000.wx2
    /* JADX INFO: renamed from: a */
    public final boolean mo7848a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13639b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((wx2) arrayList.get(i)).mo7848a()) {
                return true;
            }
            i++;
        }
    }

    @Override // p000.wx2
    /* JADX INFO: renamed from: b */
    public final boolean mo7849b(int[] iArr) {
        int i = 0;
        boolean zMo7849b = false;
        while (true) {
            ArrayList arrayList = this.f13639b;
            if (i >= arrayList.size()) {
                return zMo7849b;
            }
            zMo7849b |= ((wx2) arrayList.get(i)).mo7849b(iArr);
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8084c() {
        Matrix matrix = this.f13647j;
        matrix.reset();
        matrix.postTranslate(-this.f13641d, -this.f13642e);
        matrix.postScale(this.f13643f, this.f13644g);
        matrix.postRotate(this.f13640c, 0.0f, 0.0f);
        matrix.postTranslate(this.f13645h + this.f13641d, this.f13646i + this.f13642e);
    }

    public String getGroupName() {
        return this.f13648k;
    }

    public Matrix getLocalMatrix() {
        return this.f13647j;
    }

    public float getPivotX() {
        return this.f13641d;
    }

    public float getPivotY() {
        return this.f13642e;
    }

    public float getRotation() {
        return this.f13640c;
    }

    public float getScaleX() {
        return this.f13643f;
    }

    public float getScaleY() {
        return this.f13644g;
    }

    public float getTranslateX() {
        return this.f13645h;
    }

    public float getTranslateY() {
        return this.f13646i;
    }

    public void setPivotX(float f) {
        if (f != this.f13641d) {
            this.f13641d = f;
            m8084c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f13642e) {
            this.f13642e = f;
            m8084c();
        }
    }

    public void setRotation(float f) {
        if (f != this.f13640c) {
            this.f13640c = f;
            m8084c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f13643f) {
            this.f13643f = f;
            m8084c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f13644g) {
            this.f13644g = f;
            m8084c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f13645h) {
            this.f13645h = f;
            m8084c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f13646i) {
            this.f13646i = f;
            m8084c();
        }
    }

    public vx2() {
        this.f13638a = new Matrix();
        this.f13639b = new ArrayList();
        this.f13640c = 0.0f;
        this.f13641d = 0.0f;
        this.f13642e = 0.0f;
        this.f13643f = 1.0f;
        this.f13644g = 1.0f;
        this.f13645h = 0.0f;
        this.f13646i = 0.0f;
        this.f13647j = new Matrix();
        this.f13648k = null;
    }
}
