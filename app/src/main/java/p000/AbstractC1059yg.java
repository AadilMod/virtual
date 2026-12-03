package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: yg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1059yg {

    /* JADX INFO: renamed from: a */
    public int f14947a;

    /* JADX INFO: renamed from: b */
    public int f14948b;

    /* JADX INFO: renamed from: c */
    public float f14949c;

    /* JADX INFO: renamed from: d */
    public boolean f14950d;

    /* JADX INFO: renamed from: e */
    public int[] f14951e;

    /* JADX INFO: renamed from: f */
    public int f14952f;

    /* JADX INFO: renamed from: g */
    public int f14953g;

    /* JADX INFO: renamed from: h */
    public int f14954h;

    /* JADX INFO: renamed from: i */
    public int f14955i;

    /* JADX INFO: renamed from: j */
    public int f14956j;

    /* JADX INFO: renamed from: k */
    public int f14957k;

    /* JADX INFO: renamed from: l */
    public int f14958l;

    /* JADX INFO: renamed from: m */
    public int f14959m;

    /* JADX INFO: renamed from: n */
    public float f14960n;

    /* JADX INFO: renamed from: o */
    public float f14961o;

    /* JADX INFO: renamed from: p */
    public float f14962p;

    public AbstractC1059yg(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f14951e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        dy0.m2451b(context, attributeSet, i, i2);
        int[] iArr = j32.f5962b;
        dy0.m2452c(context, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.f14947a = ho3.m3804h(context, typedArrayObtainStyledAttributes, 10, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null) {
            int i3 = typedValuePeekValue.type;
            if (i3 == 5) {
                this.f14948b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayObtainStyledAttributes.getResources().getDisplayMetrics()), this.f14947a / 2);
                this.f14950d = false;
            } else if (i3 == 6) {
                this.f14949c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f14950d = true;
            }
        }
        this.f14953g = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f14954h = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f14955i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        int iAbs = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0));
        this.f14956j = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(16, iAbs));
        this.f14957k = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(17, iAbs));
        this.f14958l = Math.abs(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0));
        this.f14959m = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        this.f14960n = typedArrayObtainStyledAttributes.getFloat(2, 1.0f);
        this.f14961o = typedArrayObtainStyledAttributes.getFloat(13, 0.1f);
        this.f14962p = typedArrayObtainStyledAttributes.getFloat(12, 0.9f);
        if (!typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f14951e = new int[]{ye3.m8842j(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(3).type != 1) {
            this.f14951e = new int[]{typedArrayObtainStyledAttributes.getColor(3, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(3, -1));
            this.f14951e = intArray;
            if (intArray.length == 0) {
                pt1.m6581o("indicatorColors cannot be empty when indicatorColor is not used.");
                throw null;
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.f14952f = typedArrayObtainStyledAttributes.getColor(8, -1);
        } else {
            this.f14952f = this.f14951e[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f14952f = ye3.m8835c(this.f14952f, (int) (f * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final int m8854a() {
        return this.f14950d ? (int) (this.f14947a * this.f14949c) : this.f14948b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8855b(boolean z) {
        if (this.f14958l <= 0) {
            return false;
        }
        if (z || this.f14957k <= 0) {
            return z && this.f14956j > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo1376c() {
        return this.f14950d && this.f14949c == 0.5f;
    }

    /* JADX INFO: renamed from: d */
    public void mo1377d() {
        if (this.f14955i >= 0) {
            return;
        }
        pt1.m6581o("indicatorTrackGapSize must be >= 0.");
    }
}
