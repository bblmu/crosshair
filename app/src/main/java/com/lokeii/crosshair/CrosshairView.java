package com.lokeii.crosshair;

import android.content.Context;
import android.graphics.*;
import android.view.View;

public class CrosshairView extends View {
    public int   color     = 0xFF00FF00;
    public float length    = 20f;
    public float thickness = 8f;
    public float gap       = 3f;
    public float dotRadius = 2f;

    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

    public CrosshairView(Context ctx) { super(ctx); }

    @Override protected void onDraw(Canvas c) {
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        p.setColor(color);
        p.setStyle(Paint.Style.FILL);
        c.drawCircle(cx, cy, dotRadius, p);

        p.setStrokeWidth(thickness);
        p.setStyle(Paint.Style.STROKE);
        c.drawLine(cx, cy - gap, cx, cy - gap - length, p);
        c.drawLine(cx, cy + gap, cx, cy + gap + length, p);
        c.drawLine(cx - gap, cy, cx - gap - length, cy, p);
        c.drawLine(cx + gap, cy, cx + gap + length, cy, p);
    }
} 
