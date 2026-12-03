package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class zx2 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public int f15768a;

    /* JADX INFO: renamed from: b */
    public yx2 f15769b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f15770c;

    /* JADX INFO: renamed from: d */
    public PorterDuff.Mode f15771d;

    /* JADX INFO: renamed from: e */
    public boolean f15772e;

    /* JADX INFO: renamed from: f */
    public Bitmap f15773f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f15774g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f15775h;

    /* JADX INFO: renamed from: i */
    public int f15776i;

    /* JADX INFO: renamed from: j */
    public boolean f15777j;

    /* JADX INFO: renamed from: k */
    public boolean f15778k;

    /* JADX INFO: renamed from: l */
    public Paint f15779l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f15768a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new by2(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new by2(this);
    }
}
