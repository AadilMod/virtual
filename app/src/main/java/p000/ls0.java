package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class ls0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f7426a;

    /* JADX INFO: renamed from: b */
    public final View f7427b;

    /* JADX INFO: renamed from: c */
    public boolean f7428c;

    /* JADX INFO: renamed from: d */
    public boolean f7429d;

    /* JADX INFO: renamed from: e */
    public boolean f7430e;

    public ls0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f7430e = true;
        this.f7426a = viewGroup;
        this.f7427b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f7430e = true;
        if (this.f7428c) {
            return !this.f7429d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f7428c = true;
            qu1.m6855a(this.f7426a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f7428c;
        ViewGroup viewGroup = this.f7426a;
        if (z || !this.f7430e) {
            viewGroup.endViewTransition(this.f7427b);
            this.f7429d = true;
        } else {
            this.f7430e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.f7430e = true;
        if (this.f7428c) {
            return !this.f7429d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f7428c = true;
            qu1.m6855a(this.f7426a, this);
        }
        return true;
    }
}
