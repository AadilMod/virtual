package p000;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i03 {

    /* JADX INFO: renamed from: d */
    public static Integer f5322d;

    /* JADX INFO: renamed from: a */
    public final View f5323a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f5324b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ViewTreeObserverOnPreDrawListenerC0891tx f5325c;

    public i03(ImageView imageView) {
        this.f5323a = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final int m3933a(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        View view = this.f5323a;
        if (view.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        Context context = view.getContext();
        if (f5322d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            f40.m2929f(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f5322d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f5322d.intValue();
    }
}
