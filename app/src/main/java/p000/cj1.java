package p000;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class cj1 {

    /* JADX INFO: renamed from: a */
    public final PathInterpolator f1715a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b */
    public final View f1716b;

    /* JADX INFO: renamed from: c */
    public final int f1717c;

    /* JADX INFO: renamed from: d */
    public final int f1718d;

    /* JADX INFO: renamed from: e */
    public final int f1719e;

    /* JADX INFO: renamed from: f */
    public C0604mf f1720f;

    public cj1(View view) {
        this.f1716b = view;
        Context context = view.getContext();
        this.f1717c = zx0.m9303v(context, R.attr.motionDurationMedium2, 300);
        this.f1718d = zx0.m9303v(context, R.attr.motionDurationShort3, 150);
        this.f1719e = zx0.m9303v(context, R.attr.motionDurationShort2, 100);
    }
}
