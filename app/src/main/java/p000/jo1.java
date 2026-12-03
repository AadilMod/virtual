package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.KeyEvent;
import android.view.Window;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jo1 implements TextView.OnEditorActionListener {
    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        d33 d33Var;
        textView.clearFocus();
        WeakHashMap weakHashMap = fz2.f4305a;
        if (Build.VERSION.SDK_INT < 30) {
            Context context = textView.getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        Window window = ((Activity) context).getWindow();
                        if (window != null) {
                            d33Var = new d33(window, textView);
                            break;
                        }
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                d33Var = null;
                break;
            }
        }
        d33Var = cz2.m2110c(textView);
        if (d33Var == null) {
            return true;
        }
        d33Var.f2843a.mo890r();
        return true;
    }
}
