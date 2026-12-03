package p000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: a6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0007a6 extends sx2 implements Animatable {

    /* JADX INFO: renamed from: c */
    public final Context f68c;

    /* JADX INFO: renamed from: d */
    public C0056b3 f69d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList f70e = null;

    /* JADX INFO: renamed from: f */
    public final C1011x5 f71f = new C1011x5(this);

    /* JADX INFO: renamed from: b */
    public final C1048y5 f67b = new C1048y5();

    public C0007a6(Context context) {
        this.f68c = context;
    }

    @Override // p000.sx2, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C1048y5 c1048y5 = this.f67b;
        c1048y5.f14730a.draw(canvas);
        if (c1048y5.f14731b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getAlpha() : this.f67b.f14730a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f67b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getColorFilter() : this.f67b.f14730a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f12157a != null) {
            return new C1085z5(this.f12157a.getConstantState(), 0);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f67b.f14730a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f67b.f14730a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.getOpacity() : this.f67b.f14730a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C1048y5 c1048y5;
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c1048y5 = this.f67b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM8598p = xk1.m8598p(resources, theme, attributeSet, AbstractC0694on.f9865e);
                    int resourceId = typedArrayM8598p.getResourceId(0, 0);
                    if (resourceId != 0) {
                        by2 by2Var = new by2();
                        ThreadLocal threadLocal = z82.f15309a;
                        by2Var.f12157a = resources.getDrawable(resourceId, theme);
                        new ay2(by2Var.f12157a.getConstantState());
                        by2Var.f1496f = false;
                        by2Var.setCallback(this.f71f);
                        by2 by2Var2 = c1048y5.f14730a;
                        if (by2Var2 != null) {
                            by2Var2.setCallback(null);
                        }
                        c1048y5.f14730a = by2Var;
                    }
                    typedArrayM8598p.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC0694on.f9866f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f68c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            C0933v1.m7860g("Context can't be null when inflating animators");
                            return;
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(c1048y5.f14730a.f1492b.f15769b.f15168o.get(string));
                        if (c1048y5.f14732c == null) {
                            c1048y5.f14732c = new ArrayList();
                            c1048y5.f14733d = new C0942va(0);
                        }
                        c1048y5.f14732c.add(animatorLoadAnimator);
                        c1048y5.f14733d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c1048y5.f14731b == null) {
            c1048y5.f14731b = new AnimatorSet();
        }
        c1048y5.f14731b.playTogether(c1048y5.f14732c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.isAutoMirrored() : this.f67b.f14730a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f12157a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f67b.f14731b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.isStateful() : this.f67b.f14730a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f67b.f14730a.setBounds(rect);
        }
    }

    @Override // p000.sx2, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.setLevel(i) : this.f67b.f14730a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f12157a;
        return drawable != null ? drawable.setState(iArr) : this.f67b.f14730a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f67b.f14730a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f67b.f14730a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f67b.f14730a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            this.f67b.f14730a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f67b.f14730a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f67b.f14730a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f67b.f14730a.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C1048y5 c1048y5 = this.f67b;
        if (c1048y5.f14731b.isStarted()) {
            return;
        }
        c1048y5.f14731b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f12157a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f67b.f14731b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
