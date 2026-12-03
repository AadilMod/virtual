package p000;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: renamed from: y5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1048y5 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public by2 f14730a;

    /* JADX INFO: renamed from: b */
    public AnimatorSet f14731b;

    /* JADX INFO: renamed from: c */
    public ArrayList f14732c;

    /* JADX INFO: renamed from: d */
    public C0942va f14733d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
