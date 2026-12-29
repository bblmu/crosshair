package com.lokeii.crosshair;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;

public class CrosshairService extends Service {
    private CrosshairView view;
    private WindowManager wm;

    @Override public int onStartCommand(Intent i, int flags, int startId) {
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        view = new CrosshairView(this);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START;

        wm.addView(view, lp);
        return START_STICKY;
    }

    @Override public void onDestroy() {
        if (view != null && wm != null) wm.removeView(view);
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent i) { return null; }
} 
