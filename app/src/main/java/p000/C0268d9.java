package p000;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: d9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0268d9 extends C0304e9 {
    @Override // p000.C0304e9
    /* JADX INFO: renamed from: a */
    public void mo2201a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // p000.C0304e9
    /* JADX INFO: renamed from: b */
    public boolean mo2202b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
