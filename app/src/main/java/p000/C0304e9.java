package p000;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;

/* JADX INFO: renamed from: e9 */
/* JADX INFO: loaded from: classes.dex */
public class C0304e9 {
    /* JADX INFO: renamed from: a */
    public void mo2201a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection((TextDirectionHeuristic) C0341f9.m3001e(textView, TextDirectionHeuristics.FIRSTSTRONG_LTR, "getTextDirectionHeuristic"));
    }

    /* JADX INFO: renamed from: b */
    public boolean mo2202b(TextView textView) {
        return ((Boolean) C0341f9.m3001e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
