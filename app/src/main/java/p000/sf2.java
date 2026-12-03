package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class sf2 implements rf2 {

    /* JADX INFO: renamed from: a */
    public zx0 f11945a = new ta2();

    /* JADX INFO: renamed from: b */
    public zx0 f11946b = new ta2();

    /* JADX INFO: renamed from: c */
    public zx0 f11947c = new ta2();

    /* JADX INFO: renamed from: d */
    public zx0 f11948d = new ta2();

    /* JADX INFO: renamed from: e */
    public InterfaceC1002wx f11949e = new C0625n(0.0f);

    /* JADX INFO: renamed from: f */
    public InterfaceC1002wx f11950f = new C0625n(0.0f);

    /* JADX INFO: renamed from: g */
    public InterfaceC1002wx f11951g = new C0625n(0.0f);

    /* JADX INFO: renamed from: h */
    public InterfaceC1002wx f11952h = new C0625n(0.0f);

    /* JADX INFO: renamed from: i */
    public ae0 f11953i;

    /* JADX INFO: renamed from: j */
    public ae0 f11954j;

    /* JADX INFO: renamed from: k */
    public ae0 f11955k;

    /* JADX INFO: renamed from: l */
    public ae0 f11956l;

    public sf2() {
        int i = 0;
        this.f11953i = new ae0(i);
        this.f11954j = new ae0(i);
        this.f11955k = new ae0(i);
        this.f11956l = new ae0(i);
    }

    /* JADX INFO: renamed from: e */
    public static C1019xd m7272e(Context context, AttributeSet attributeSet, int i, int i2) {
        C0625n c0625n = new C0625n(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j32.f5977q, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
        }
        return m7273f(contextThemeWrapper.obtainStyledAttributes(j32.f5984x), c0625n);
    }

    /* JADX INFO: renamed from: f */
    public static C1019xd m7273f(TypedArray typedArray, C0625n c0625n) {
        try {
            int i = typedArray.getInt(0, 0);
            int i2 = typedArray.getInt(3, i);
            int i3 = typedArray.getInt(4, i);
            int i4 = typedArray.getInt(2, i);
            int i5 = typedArray.getInt(1, i);
            InterfaceC1002wx interfaceC1002wxM7274g = m7274g(typedArray, 5, c0625n);
            InterfaceC1002wx interfaceC1002wxM7274g2 = m7274g(typedArray, 8, interfaceC1002wxM7274g);
            InterfaceC1002wx interfaceC1002wxM7274g3 = m7274g(typedArray, 9, interfaceC1002wxM7274g);
            InterfaceC1002wx interfaceC1002wxM7274g4 = m7274g(typedArray, 7, interfaceC1002wxM7274g);
            InterfaceC1002wx interfaceC1002wxM7274g5 = m7274g(typedArray, 6, interfaceC1002wxM7274g);
            C1019xd c1019xd = new C1019xd();
            c1019xd.f14349b = iw2.m4259i(i2);
            c1019xd.f14353f = interfaceC1002wxM7274g2;
            c1019xd.f14350c = iw2.m4259i(i3);
            c1019xd.f14354g = interfaceC1002wxM7274g3;
            c1019xd.f14351d = iw2.m4259i(i4);
            c1019xd.f14355h = interfaceC1002wxM7274g4;
            c1019xd.f14352e = iw2.m4259i(i5);
            c1019xd.f14356i = interfaceC1002wxM7274g5;
            return c1019xd;
        } finally {
            typedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC1002wx m7274g(TypedArray typedArray, int i, InterfaceC1002wx interfaceC1002wx) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new C0625n(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new v62(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC1002wx;
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: a */
    public final sf2 mo6986a(float f) {
        C1019xd c1019xdM7276i = m7276i();
        c1019xdM7276i.f14353f = new C0625n(f);
        c1019xdM7276i.f14354g = new C0625n(f);
        c1019xdM7276i.f14355h = new C0625n(f);
        c1019xdM7276i.f14356i = new C0625n(f);
        return c1019xdM7276i.m8534d();
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: d */
    public final boolean mo6989d() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7275h(RectF rectF) {
        boolean z = this.f11956l.getClass().equals(ae0.class) && this.f11954j.getClass().equals(ae0.class) && this.f11953i.getClass().equals(ae0.class) && this.f11955k.getClass().equals(ae0.class);
        float fMo4631a = this.f11949e.mo4631a(rectF);
        return z && ((this.f11950f.mo4631a(rectF) > fMo4631a ? 1 : (this.f11950f.mo4631a(rectF) == fMo4631a ? 0 : -1)) == 0 && (this.f11952h.mo4631a(rectF) > fMo4631a ? 1 : (this.f11952h.mo4631a(rectF) == fMo4631a ? 0 : -1)) == 0 && (this.f11951g.mo4631a(rectF) > fMo4631a ? 1 : (this.f11951g.mo4631a(rectF) == fMo4631a ? 0 : -1)) == 0) && (this.f11946b instanceof ta2) && (this.f11945a instanceof ta2) && (this.f11947c instanceof ta2) && (this.f11948d instanceof ta2);
    }

    /* JADX INFO: renamed from: i */
    public final C1019xd m7276i() {
        C1019xd c1019xd = new C1019xd();
        c1019xd.f14349b = this.f11945a;
        c1019xd.f14350c = this.f11946b;
        c1019xd.f14351d = this.f11947c;
        c1019xd.f14352e = this.f11948d;
        c1019xd.f14353f = this.f11949e;
        c1019xd.f14354g = this.f11950f;
        c1019xd.f14355h = this.f11951g;
        c1019xd.f14356i = this.f11952h;
        c1019xd.f14348a = this.f11953i;
        c1019xd.f14357j = this.f11954j;
        c1019xd.f14358k = this.f11955k;
        c1019xd.f14359l = this.f11956l;
        return c1019xd;
    }

    public final String toString() {
        return "[" + this.f11949e + ", " + this.f11950f + ", " + this.f11951g + ", " + this.f11952h + "]";
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: c */
    public final sf2 mo6988c() {
        return this;
    }

    @Override // p000.rf2
    /* JADX INFO: renamed from: b */
    public final sf2 mo6987b(int[] iArr) {
        return this;
    }
}
