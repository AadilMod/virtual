package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.aadil.virtual.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: ji */
/* JADX INFO: loaded from: classes.dex */
public final class C0496ji implements dp2 {

    /* JADX INFO: renamed from: a */
    public final ImageView f6188a;

    /* JADX INFO: renamed from: b */
    public final i03 f6189b;

    /* JADX INFO: renamed from: c */
    public Animatable f6190c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f6191d;

    public C0496ji(ImageView imageView, int i) {
        this.f6191d = i;
        f40.m2929f(imageView, "Argument must not be null");
        this.f6188a = imageView;
        this.f6189b = new i03(imageView);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: a */
    public final r72 mo2341a() {
        Object tag = this.f6188a.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof r72) {
                return (r72) tag;
            }
            pt1.m6581o("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: b */
    public final void mo1112b(Drawable drawable) {
        m4483l(null);
        this.f6190c = null;
        this.f6188a.setImageDrawable(drawable);
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        Animatable animatable = this.f6190c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: d */
    public final void mo2342d(lh2 lh2Var) {
        this.f6189b.f5324b.remove(lh2Var);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: e */
    public final void mo2343e(lh2 lh2Var) throws Throwable {
        i03 i03Var = this.f6189b;
        ArrayList arrayList = i03Var.f5324b;
        View view = i03Var.f5323a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iM3933a = i03Var.m3933a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iM3933a2 = i03Var.m3933a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iM3933a > 0 || iM3933a == Integer.MIN_VALUE) && (iM3933a2 > 0 || iM3933a2 == Integer.MIN_VALUE)) {
            lh2Var.m5054k(iM3933a, iM3933a2);
            return;
        }
        if (!arrayList.contains(lh2Var)) {
            arrayList.add(lh2Var);
        }
        if (i03Var.f5325c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC0891tx viewTreeObserverOnPreDrawListenerC0891tx = new ViewTreeObserverOnPreDrawListenerC0891tx(i03Var);
            i03Var.f5325c = viewTreeObserverOnPreDrawListenerC0891tx;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0891tx);
        }
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: f */
    public final void mo2344f(r72 r72Var) {
        this.f6188a.setTag(R.id.glide_custom_view_target_tag, r72Var);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: g */
    public final void mo2345g(Drawable drawable) {
        m4483l(null);
        this.f6190c = null;
        this.f6188a.setImageDrawable(drawable);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: h */
    public final void mo1113h(Drawable drawable) {
        i03 i03Var = this.f6189b;
        ViewTreeObserver viewTreeObserver = i03Var.f5323a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(i03Var.f5325c);
        }
        i03Var.f5325c = null;
        i03Var.f5324b.clear();
        Animatable animatable = this.f6190c;
        if (animatable != null) {
            animatable.stop();
        }
        m4483l(null);
        this.f6190c = null;
        this.f6188a.setImageDrawable(drawable);
    }

    @Override // p000.dp2
    /* JADX INFO: renamed from: i */
    public final void mo1114i(Object obj) {
        m4483l(obj);
        if (!(obj instanceof Animatable)) {
            this.f6190c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f6190c = animatable;
        animatable.start();
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: j */
    public final void mo3036j() {
        Animatable animatable = this.f6190c;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4483l(Object obj) {
        switch (this.f6191d) {
            case 0:
                this.f6188a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f6188a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    public final String toString() {
        return "Target for: " + this.f6188a;
    }

    @Override // p000.fc1
    /* JADX INFO: renamed from: k */
    public final void mo3037k() {
    }
}
