package p000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class v50 extends AbstractC0746q1 {

    /* JADX INFO: renamed from: c */
    public final boolean f13163c;

    /* JADX INFO: renamed from: d */
    public boolean f13164d;

    /* JADX INFO: renamed from: e */
    public te0 f13165e;

    public v50(ui2 ui2Var, C0537km c0537km, boolean z) {
        super(ui2Var, c0537km);
        this.f13163c = z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6 A[Catch: RuntimeException -> 0x00ec, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00ec, blocks: (B:78:0x00e0, B:80:0x00e6), top: B:91:0x00e0 }] */
    /* JADX INFO: renamed from: x */
    public final te0 m7905x(Context context) {
        int i;
        te0 te0Var;
        Animator animatorLoadAnimator;
        int iM9280B;
        if (this.f13164d) {
            return this.f13165e;
        }
        ui2 ui2Var = (ui2) this.f10621a;
        hs0 hs0Var = ui2Var.f12814c;
        boolean z = ui2Var.f12812a == 2;
        fs0 fs0Var = hs0Var.f5171Q;
        int i2 = fs0Var == null ? 0 : fs0Var.f4195f;
        if (this.f13163c) {
            if (z) {
                if (fs0Var == null) {
                    i = 0;
                } else {
                    i = fs0Var.f4193d;
                }
            } else if (fs0Var == null) {
                i = 0;
            } else {
                i = fs0Var.f4194e;
            }
        } else if (z) {
            if (fs0Var == null) {
                i = 0;
            } else {
                i = fs0Var.f4191b;
            }
        } else if (fs0Var == null) {
            i = 0;
        } else {
            i = fs0Var.f4192c;
        }
        hs0Var.m3843T(0, 0, 0, 0);
        ViewGroup viewGroup = hs0Var.f5167M;
        te0 te0Var2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            hs0Var.f5167M.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = hs0Var.f5167M;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            if (i == 0 && i2 != 0) {
                if (i2 == 4097) {
                    iM9280B = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                } else if (i2 == 8194) {
                    iM9280B = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                } else if (i2 == 8197) {
                    iM9280B = z ? zx0.m9280B(context, android.R.attr.activityCloseEnterAnimation) : zx0.m9280B(context, android.R.attr.activityCloseExitAnimation);
                } else if (i2 == 4099) {
                    iM9280B = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                } else if (i2 != 4100) {
                    iM9280B = -1;
                } else {
                    iM9280B = z ? zx0.m9280B(context, android.R.attr.activityOpenEnterAnimation) : zx0.m9280B(context, android.R.attr.activityOpenExitAnimation);
                }
                i = iM9280B;
            }
            if (i != 0) {
                boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                int i3 = 6;
                if (zEquals) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                        if (animationLoadAnimation != null) {
                            te0Var = new te0(animationLoadAnimation, i3);
                            te0Var2 = te0Var;
                        }
                    } catch (Resources.NotFoundException e) {
                        throw e;
                    } catch (RuntimeException unused) {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                            if (animatorLoadAnimator != null) {
                                te0Var = new te0(animatorLoadAnimator);
                                te0Var2 = te0Var;
                            }
                        } catch (RuntimeException e2) {
                            if (zEquals) {
                                throw e2;
                            }
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation2 != null) {
                                te0Var2 = new te0(animationLoadAnimation2, i3);
                            }
                        }
                    }
                } else {
                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                    if (animatorLoadAnimator != null) {
                        te0Var = new te0(animatorLoadAnimator);
                        te0Var2 = te0Var;
                    }
                }
            }
        }
        this.f13165e = te0Var2;
        this.f13164d = true;
        return te0Var2;
    }
}
