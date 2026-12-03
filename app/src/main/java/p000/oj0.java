package p000;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oj0 extends y42 {

    /* JADX INFO: renamed from: C */
    public static final int[] f9049C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D */
    public static final int[] f9050D = new int[0];

    /* JADX INFO: renamed from: A */
    public int f9051A;

    /* JADX INFO: renamed from: B */
    public final RunnableC0479j1 f9052B;

    /* JADX INFO: renamed from: a */
    public final int f9053a;

    /* JADX INFO: renamed from: b */
    public final int f9054b;

    /* JADX INFO: renamed from: c */
    public final StateListDrawable f9055c;

    /* JADX INFO: renamed from: d */
    public final Drawable f9056d;

    /* JADX INFO: renamed from: e */
    public final int f9057e;

    /* JADX INFO: renamed from: f */
    public final int f9058f;

    /* JADX INFO: renamed from: g */
    public final StateListDrawable f9059g;

    /* JADX INFO: renamed from: h */
    public final Drawable f9060h;

    /* JADX INFO: renamed from: i */
    public final int f9061i;

    /* JADX INFO: renamed from: j */
    public final int f9062j;

    /* JADX INFO: renamed from: k */
    public int f9063k;

    /* JADX INFO: renamed from: l */
    public int f9064l;

    /* JADX INFO: renamed from: m */
    public float f9065m;

    /* JADX INFO: renamed from: n */
    public int f9066n;

    /* JADX INFO: renamed from: o */
    public int f9067o;

    /* JADX INFO: renamed from: p */
    public float f9068p;

    /* JADX INFO: renamed from: s */
    public final RecyclerView f9071s;

    /* JADX INFO: renamed from: z */
    public final ValueAnimator f9078z;

    /* JADX INFO: renamed from: q */
    public int f9069q = 0;

    /* JADX INFO: renamed from: r */
    public int f9070r = 0;

    /* JADX INFO: renamed from: t */
    public boolean f9072t = false;

    /* JADX INFO: renamed from: u */
    public boolean f9073u = false;

    /* JADX INFO: renamed from: v */
    public int f9074v = 0;

    /* JADX INFO: renamed from: w */
    public int f9075w = 0;

    /* JADX INFO: renamed from: x */
    public final int[] f9076x = new int[2];

    /* JADX INFO: renamed from: y */
    public final int[] f9077y = new int[2];

    public oj0(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f9078z = valueAnimatorOfFloat;
        this.f9051A = 0;
        RunnableC0479j1 runnableC0479j1 = new RunnableC0479j1(this, 11);
        this.f9052B = runnableC0479j1;
        mj0 mj0Var = new mj0(this);
        this.f9055c = stateListDrawable;
        this.f9056d = drawable;
        this.f9059g = stateListDrawable2;
        this.f9060h = drawable2;
        this.f9057e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f9058f = Math.max(i, drawable.getIntrinsicWidth());
        this.f9061i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f9062j = Math.max(i, drawable2.getIntrinsicWidth());
        this.f9053a = i2;
        this.f9054b = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new nj0(this));
        valueAnimatorOfFloat.addUpdateListener(new C0314ej(this, 1));
        RecyclerView recyclerView2 = this.f9071s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f789u;
            b52 b52Var = recyclerView2.f785s;
            if (b52Var != null) {
                b52Var.mo475c("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m506L();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f9071s;
            recyclerView3.f791v.remove(this);
            if (recyclerView3.f793w == this) {
                recyclerView3.f793w = null;
            }
            ArrayList arrayList2 = this.f9071s.f778o0;
            if (arrayList2 != null) {
                arrayList2.remove(mj0Var);
            }
            this.f9071s.removeCallbacks(runnableC0479j1);
        }
        this.f9071s = recyclerView;
        ArrayList arrayList3 = recyclerView.f789u;
        b52 b52Var2 = recyclerView.f785s;
        if (b52Var2 != null) {
            b52Var2.mo475c("Cannot add item decoration during a scroll  or layout");
        }
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m506L();
        recyclerView.requestLayout();
        this.f9071s.f791v.add(this);
        this.f9071s.m525f(mj0Var);
    }

    /* JADX INFO: renamed from: d */
    public static int m5876d(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 != 0) {
            int i5 = i - i3;
            int i6 = (int) (((f2 - f) / i4) * i5);
            int i7 = i2 + i6;
            if (i7 < i5 && i7 >= 0) {
                return i6;
            }
        }
        return 0;
    }

    @Override // p000.y42
    /* JADX INFO: renamed from: a */
    public final void mo5877a(Canvas canvas, RecyclerView recyclerView) {
        int i = this.f9069q;
        RecyclerView recyclerView2 = this.f9071s;
        if (i != recyclerView2.getWidth() || this.f9070r != recyclerView2.getHeight()) {
            this.f9069q = recyclerView2.getWidth();
            this.f9070r = recyclerView2.getHeight();
            m5880e(0);
            return;
        }
        if (this.f9051A != 0) {
            if (this.f9072t) {
                int i2 = this.f9069q;
                int i3 = this.f9057e;
                int i4 = i2 - i3;
                int i5 = this.f9064l;
                int i6 = this.f9063k;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.f9055c;
                stateListDrawable.setBounds(0, 0, i3, i6);
                int i8 = this.f9058f;
                int i9 = this.f9070r;
                Drawable drawable = this.f9056d;
                drawable.setBounds(0, 0, i8, i9);
                WeakHashMap weakHashMap = fz2.f4305a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i3, i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i3, -i7);
                } else {
                    canvas.translate(i4, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i7);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i4, -i7);
                }
            }
            if (this.f9073u) {
                int i10 = this.f9070r;
                int i11 = this.f9061i;
                int i12 = i10 - i11;
                int i13 = this.f9067o;
                int i14 = this.f9066n;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable2 = this.f9059g;
                stateListDrawable2.setBounds(0, 0, i14, i11);
                int i16 = this.f9069q;
                int i17 = this.f9062j;
                Drawable drawable2 = this.f9060h;
                drawable2.setBounds(0, 0, i16, i17);
                canvas.translate(0.0f, i12);
                drawable2.draw(canvas);
                canvas.translate(i15, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i15, -i12);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5878b(float f, float f2) {
        if (f2 < this.f9070r - this.f9061i) {
            return false;
        }
        int i = this.f9067o;
        int i2 = this.f9066n;
        return f >= ((float) (i - (i2 / 2))) && f <= ((float) ((i2 / 2) + i));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5879c(float f, float f2) {
        WeakHashMap weakHashMap = fz2.f4305a;
        int layoutDirection = this.f9071s.getLayoutDirection();
        int i = this.f9057e;
        if (layoutDirection == 1) {
            if (f > i) {
                return false;
            }
        } else if (f < this.f9069q - i) {
            return false;
        }
        int i2 = this.f9064l;
        int i3 = this.f9063k / 2;
        return f2 >= ((float) (i2 - i3)) && f2 <= ((float) (i3 + i2));
    }

    /* JADX INFO: renamed from: e */
    public final void m5880e(int i) {
        RecyclerView recyclerView = this.f9071s;
        RunnableC0479j1 runnableC0479j1 = this.f9052B;
        StateListDrawable stateListDrawable = this.f9055c;
        if (i == 2 && this.f9074v != 2) {
            stateListDrawable.setState(f9049C);
            recyclerView.removeCallbacks(runnableC0479j1);
        }
        if (i == 0) {
            recyclerView.invalidate();
        } else {
            m5881f();
        }
        if (this.f9074v == 2 && i != 2) {
            stateListDrawable.setState(f9050D);
            recyclerView.removeCallbacks(runnableC0479j1);
            recyclerView.postDelayed(runnableC0479j1, 1200L);
        } else if (i == 1) {
            recyclerView.removeCallbacks(runnableC0479j1);
            recyclerView.postDelayed(runnableC0479j1, 1500L);
        }
        this.f9074v = i;
    }

    /* JADX INFO: renamed from: f */
    public final void m5881f() {
        int i = this.f9051A;
        ValueAnimator valueAnimator = this.f9078z;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f9051A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
