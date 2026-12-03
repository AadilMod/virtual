package p000;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: z6 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1086z6 implements InterfaceC0049ax {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextView f15266b;

    public /* synthetic */ C1086z6(TextView textView, int i) {
        this.f15265a = i;
        this.f15266b = textView;
    }

    @Override // p000.InterfaceC0049ax
    public final void accept(Object obj) {
        int i = this.f15265a;
        TextView textView = this.f15266b;
        switch (i) {
            case 0:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
            case 1:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
            default:
                super/*android.widget.TextView*/.setTypeface((Typeface) obj);
                break;
        }
    }
}
