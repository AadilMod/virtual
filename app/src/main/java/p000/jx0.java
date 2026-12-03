package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jx0 extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a */
    public final C1085z5 f6438a;

    /* JADX INFO: renamed from: b */
    public boolean f6439b;

    /* JADX INFO: renamed from: c */
    public boolean f6440c;

    /* JADX INFO: renamed from: d */
    public boolean f6441d;

    /* JADX INFO: renamed from: f */
    public int f6443f;

    /* JADX INFO: renamed from: n */
    public boolean f6445n;

    /* JADX INFO: renamed from: o */
    public Paint f6446o;

    /* JADX INFO: renamed from: p */
    public Rect f6447p;

    /* JADX INFO: renamed from: e */
    public boolean f6442e = true;

    /* JADX INFO: renamed from: m */
    public final int f6444m = -1;

    public jx0(C1085z5 c1085z5) {
        this.f6438a = c1085z5;
    }

    /* JADX INFO: renamed from: a */
    public final void m4611a() {
        f40.m2925d("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f6441d);
        px0 px0Var = (px0) this.f6438a.f15251b;
        if (px0Var.f10541a.f7300l.f11260c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f6439b) {
            return;
        }
        this.f6439b = true;
        ArrayList arrayList = px0Var.f10543c;
        if (px0Var.f10550j) {
            C0933v1.m7860g("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            C0933v1.m7860g("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !px0Var.f10546f) {
            px0Var.f10546f = true;
            px0Var.f10550j = false;
            px0Var.m6599a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f6441d) {
            return;
        }
        if (this.f6445n) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f6447p == null) {
                this.f6447p = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f6447p);
            this.f6445n = false;
        }
        px0 px0Var = (px0) this.f6438a.f15251b;
        nx0 nx0Var = px0Var.f10549i;
        Bitmap bitmap = nx0Var != null ? nx0Var.f8720m : px0Var.f10552l;
        if (this.f6447p == null) {
            this.f6447p = new Rect();
        }
        Rect rect = this.f6447p;
        if (this.f6446o == null) {
            this.f6446o = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f6446o);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f6438a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((px0) this.f6438a.f15251b).f10556p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((px0) this.f6438a.f15251b).f10555o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f6439b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6445n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f6446o == null) {
            this.f6446o = new Paint(2);
        }
        this.f6446o.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f6446o == null) {
            this.f6446o = new Paint(2);
        }
        this.f6446o.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        f40.m2925d("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f6441d);
        this.f6442e = z;
        if (!z) {
            this.f6439b = false;
            px0 px0Var = (px0) this.f6438a.f15251b;
            ArrayList arrayList = px0Var.f10543c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                px0Var.f10546f = false;
            }
        } else if (this.f6440c) {
            m4611a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f6440c = true;
        this.f6443f = 0;
        if (this.f6442e) {
            m4611a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f6440c = false;
        this.f6439b = false;
        px0 px0Var = (px0) this.f6438a.f15251b;
        ArrayList arrayList = px0Var.f10543c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            px0Var.f10546f = false;
        }
    }
}
