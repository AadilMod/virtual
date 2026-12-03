package p000;

import android.content.Context;
import android.graphics.Color;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class ce0 {

    /* JADX INFO: renamed from: f */
    public static final int f1663f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f1664a;

    /* JADX INFO: renamed from: b */
    public final int f1665b;

    /* JADX INFO: renamed from: c */
    public final int f1666c;

    /* JADX INFO: renamed from: d */
    public final int f1667d;

    /* JADX INFO: renamed from: e */
    public final float f1668e;

    public ce0(Context context) {
        boolean zM6906q = r43.m6906q(context.getTheme(), R.attr.elevationOverlayEnabled, false);
        int iM8842j = ye3.m8842j(context, R.attr.elevationOverlayColor, 0);
        int iM8842j2 = ye3.m8842j(context, R.attr.elevationOverlayAccentColor, 0);
        int iM8842j3 = ye3.m8842j(context, R.attr.colorSurface, 0);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1664a = zM6906q;
        this.f1665b = iM8842j;
        this.f1666c = iM8842j2;
        this.f1667d = iM8842j3;
        this.f1668e = f;
    }

    /* JADX INFO: renamed from: a */
    public final int m1380a(int i, float f) {
        int i2;
        if (!this.f1664a || AbstractC0997ws.m8325d(i, 255) != this.f1667d) {
            return i;
        }
        float f2 = this.f1668e;
        float fMin = (f2 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iM8848q = ye3.m8848q(AbstractC0997ws.m8325d(i, 255), fMin, this.f1665b);
        if (fMin > 0.0f && (i2 = this.f1666c) != 0) {
            iM8848q = AbstractC0997ws.m8323b(AbstractC0997ws.m8325d(i2, f1663f), iM8848q);
        }
        return AbstractC0997ws.m8325d(iM8848q, iAlpha);
    }
}
