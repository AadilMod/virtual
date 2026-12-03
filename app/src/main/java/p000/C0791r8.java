package p000;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: r8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0791r8 extends ye3 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f11396i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11397j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ WeakReference f11398k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1051y8 f11399l;

    public C0791r8(C1051y8 c1051y8, int i, int i2, WeakReference weakReference) {
        this.f11399l = c1051y8;
        this.f11396i = i;
        this.f11397j = i2;
        this.f11398k = weakReference;
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: t */
    public final void mo6919t(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.f11396i) != -1) {
            typeface = AbstractC0940v8.m7921a(typeface, i, (this.f11397j & 2) != 0);
        }
        C1051y8 c1051y8 = this.f11399l;
        if (c1051y8.f14784n) {
            c1051y8.f14782l = typeface;
            TextView textView = (TextView) this.f11398k.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = c1051y8.f14780j;
                if (zIsAttachedToWindow) {
                    textView.post(new RunnableC0828s8(textView, typeface, i2));
                } else {
                    C1051y8.m8741d(textView, typeface, i2);
                }
            }
        }
    }

    @Override // p000.ye3
    /* JADX INFO: renamed from: s */
    public final void mo6918s(int i) {
    }
}
