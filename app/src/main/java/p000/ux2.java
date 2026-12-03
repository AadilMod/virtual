package p000;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class ux2 extends xx2 {

    /* JADX INFO: renamed from: d */
    public d10 f13030d;

    /* JADX INFO: renamed from: e */
    public float f13031e;

    /* JADX INFO: renamed from: f */
    public d10 f13032f;

    /* JADX INFO: renamed from: g */
    public float f13033g;

    /* JADX INFO: renamed from: h */
    public float f13034h;

    /* JADX INFO: renamed from: i */
    public float f13035i;

    /* JADX INFO: renamed from: j */
    public float f13036j;

    /* JADX INFO: renamed from: k */
    public float f13037k;

    /* JADX INFO: renamed from: l */
    public Paint.Cap f13038l;

    /* JADX INFO: renamed from: m */
    public Paint.Join f13039m;

    /* JADX INFO: renamed from: n */
    public float f13040n;

    @Override // p000.wx2
    /* JADX INFO: renamed from: a */
    public final boolean mo7848a() {
        return this.f13032f.m2147d() || this.f13030d.m2147d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // p000.wx2
    /* JADX INFO: renamed from: b */
    public final boolean mo7849b(int[] iArr) {
        boolean z;
        d10 d10Var = this.f13032f;
        boolean z2 = true;
        if (d10Var.m2147d()) {
            ColorStateList colorStateList = (ColorStateList) d10Var.f2811d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != d10Var.f2809b) {
                d10Var.f2809b = colorForState;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        d10 d10Var2 = this.f13030d;
        if (d10Var2.m2147d()) {
            ColorStateList colorStateList2 = (ColorStateList) d10Var2.f2811d;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != d10Var2.f2809b) {
                d10Var2.f2809b = colorForState2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return z | z2;
    }

    public float getFillAlpha() {
        return this.f13034h;
    }

    public int getFillColor() {
        return this.f13032f.f2809b;
    }

    public float getStrokeAlpha() {
        return this.f13033g;
    }

    public int getStrokeColor() {
        return this.f13030d.f2809b;
    }

    public float getStrokeWidth() {
        return this.f13031e;
    }

    public float getTrimPathEnd() {
        return this.f13036j;
    }

    public float getTrimPathOffset() {
        return this.f13037k;
    }

    public float getTrimPathStart() {
        return this.f13035i;
    }

    public void setFillAlpha(float f) {
        this.f13034h = f;
    }

    public void setFillColor(int i) {
        this.f13032f.f2809b = i;
    }

    public void setStrokeAlpha(float f) {
        this.f13033g = f;
    }

    public void setStrokeColor(int i) {
        this.f13030d.f2809b = i;
    }

    public void setStrokeWidth(float f) {
        this.f13031e = f;
    }

    public void setTrimPathEnd(float f) {
        this.f13036j = f;
    }

    public void setTrimPathOffset(float f) {
        this.f13037k = f;
    }

    public void setTrimPathStart(float f) {
        this.f13035i = f;
    }
}
