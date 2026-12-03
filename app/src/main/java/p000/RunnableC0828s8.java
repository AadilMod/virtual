package p000;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: s8 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0828s8 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11859a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f11860b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f11861c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f11862d;

    public RunnableC0828s8(TextView textView, Typeface typeface, int i) {
        this.f11861c = textView;
        this.f11862d = typeface;
        this.f11860b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11859a;
        int i2 = this.f11860b;
        View view = this.f11861c;
        Object obj = this.f11862d;
        switch (i) {
            case 0:
                C1051y8.m8741d((TextView) view, (Typeface) obj, i2);
                break;
            default:
                ((BottomSheetBehavior) obj).m1554N(view, i2, false);
                break;
        }
    }

    public RunnableC0828s8(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.f11862d = bottomSheetBehavior;
        this.f11861c = view;
        this.f11860b = i;
    }
}
