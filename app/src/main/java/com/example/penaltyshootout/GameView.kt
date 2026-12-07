package com.example.penaltyshootout

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.view.View

class GameView : View {
    private var paint : Paint
    private var background : Bitmap
    private var backgroundRect : Rect

    constructor(context: Context, width : Int, height : Int) : super(context) {
        paint = Paint()
        background = BitmapFactory.decodeResource(resources, BACKGROUND)
        backgroundRect = Rect(0, 0, width, height)
    }

    override fun onDraw(canvas : Canvas){
        super.onDraw(canvas)
        canvas.drawBitmap(background, null, backgroundRect, paint)
    }

    companion object {
        var BACKGROUND = R.drawable.background1
    }
}