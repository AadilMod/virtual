package p000;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.material.focus.FocusRingDrawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class br0 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public Drawable.ConstantState f1390a;

    /* JADX INFO: renamed from: b */
    public int f1391b;

    /* JADX INFO: renamed from: c */
    public boolean f1392c;

    /* JADX INFO: renamed from: d */
    public int f1393d;

    /* JADX INFO: renamed from: e */
    public boolean f1394e;

    /* JADX INFO: renamed from: f */
    public int f1395f;

    /* JADX INFO: renamed from: g */
    public int f1396g;

    /* JADX INFO: renamed from: h */
    public int f1397h;

    /* JADX INFO: renamed from: i */
    public int f1398i;

    /* JADX INFO: renamed from: j */
    public float f1399j;

    /* JADX INFO: renamed from: k */
    public int f1400k;

    /* JADX INFO: renamed from: l */
    public float f1401l;

    /* JADX INFO: renamed from: m */
    public int f1402m;

    /* JADX INFO: renamed from: n */
    public float f1403n;

    /* JADX INFO: renamed from: o */
    public int f1404o;

    /* JADX INFO: renamed from: p */
    public float f1405p;

    /* JADX INFO: renamed from: q */
    public int f1406q;

    /* JADX INFO: renamed from: r */
    public float f1407r;

    /* JADX INFO: renamed from: s */
    public int f1408s;

    /* JADX INFO: renamed from: t */
    public rf2 f1409t;

    /* JADX INFO: renamed from: u */
    public int f1410u;

    /* JADX INFO: renamed from: v */
    public int f1411v;

    /* JADX INFO: renamed from: w */
    public final Rect f1412w;

    /* JADX INFO: renamed from: x */
    public int[] f1413x;

    public br0(br0 br0Var) {
        this.f1391b = 0;
        this.f1392c = false;
        this.f1393d = Integer.MIN_VALUE;
        this.f1394e = false;
        this.f1395f = Integer.MIN_VALUE;
        this.f1396g = Integer.MIN_VALUE;
        this.f1397h = Integer.MIN_VALUE;
        this.f1398i = Integer.MIN_VALUE;
        this.f1399j = Float.NaN;
        this.f1400k = Integer.MIN_VALUE;
        this.f1401l = Float.NaN;
        this.f1402m = Integer.MIN_VALUE;
        this.f1403n = Float.NaN;
        this.f1404o = Integer.MIN_VALUE;
        this.f1405p = Float.NaN;
        this.f1406q = Integer.MIN_VALUE;
        this.f1407r = Float.NaN;
        this.f1408s = Integer.MIN_VALUE;
        this.f1409t = null;
        this.f1410u = Integer.MIN_VALUE;
        this.f1411v = Integer.MIN_VALUE;
        this.f1412w = null;
        this.f1413x = FocusRingDrawable.f2107w;
        if (br0Var != null) {
            this.f1390a = br0Var.f1390a;
            this.f1391b = br0Var.f1391b;
            this.f1392c = br0Var.f1392c;
            this.f1393d = br0Var.f1393d;
            this.f1394e = br0Var.f1394e;
            this.f1395f = br0Var.f1395f;
            this.f1396g = br0Var.f1396g;
            this.f1397h = br0Var.f1397h;
            this.f1398i = br0Var.f1398i;
            this.f1399j = br0Var.f1399j;
            this.f1400k = br0Var.f1400k;
            this.f1401l = br0Var.f1401l;
            this.f1402m = br0Var.f1402m;
            this.f1403n = br0Var.f1403n;
            this.f1404o = br0Var.f1404o;
            this.f1405p = br0Var.f1405p;
            this.f1406q = br0Var.f1406q;
            this.f1407r = br0Var.f1407r;
            this.f1408s = br0Var.f1408s;
            this.f1410u = br0Var.f1410u;
            this.f1411v = br0Var.f1411v;
            rf2 rf2Var = br0Var.f1409t;
            if (rf2Var instanceof sf2) {
                this.f1409t = ((sf2) rf2Var).m7276i().m8534d();
            } else if (rf2Var instanceof tj2) {
                tj2 tj2Var = (tj2) rf2Var;
                pp3 pp3Var = new pp3();
                int i = tj2Var.f12416a;
                pp3Var.f10438b = i;
                pp3Var.f10439c = tj2Var.f12417b;
                int[][] iArr = tj2Var.f12418c;
                int[][] iArr2 = new int[iArr.length][];
                pp3Var.f10440d = iArr2;
                sf2[] sf2VarArr = tj2Var.f12419d;
                pp3Var.f10441e = new sf2[sf2VarArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                System.arraycopy(sf2VarArr, 0, (sf2[]) pp3Var.f10441e, 0, pp3Var.f10438b);
                this.f1409t = pp3Var.f10438b != 0 ? new tj2(pp3Var) : null;
            } else {
                this.f1409t = rf2Var;
            }
            if (br0Var.f1412w != null) {
                this.f1412w = new Rect(br0Var.f1412w);
            }
            int[] iArr3 = br0Var.f1413x;
            this.f1413x = Arrays.copyOf(iArr3, iArr3.length);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        Drawable.ConstantState constantState = this.f1390a;
        return this.f1391b | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new FocusRingDrawable(this, (Resources) null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new FocusRingDrawable(this, resources);
    }
}
