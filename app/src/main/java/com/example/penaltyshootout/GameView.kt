package com.example.penaltyshootout

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.MotionEvent
import android.view.View
import android.graphics.Bitmap
import android.graphics.BitmapFactory

class GameView : View {
    private val game: Game
    private val paint: Paint = Paint()

    private val background: Bitmap =
        BitmapFactory.decodeResource(resources, R.drawable.background1)

    private val backgroundRect: RectF = RectF()

    private val goal: RectF = RectF()
    private val nextButton: RectF = RectF()

    constructor(game: Game) : super(game) {
        this.game = game
        paint.isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        goal.set(
            width * 0.067f,
            height * 0.55f,
            width * 0.933f,
            height * 0.69f
        )

        nextButton.set(
            width * 0.20f,
            height * 0.81f,
            width * 0.80f,
            height * 0.92f
        )

        //check
        backgroundRect.set(0f, 0f, width.toFloat(), height.toFloat())
        paint.color = Color.WHITE
        canvas.drawBitmap(background, null, backgroundRect, paint)

        paint.style = Paint.Style.FILL
        paint.color = Color.WHITE
        paint.textAlign = Paint.Align.CENTER
        paint.textSize = width * 0.065f

        canvas.drawText(
            "Penalty Shootout",
            width / 2f,
            height * 0.09f,
            paint
        )

        paint.textSize = width * 0.043f

        canvas.drawText(
            game.getPlayerName() + " - Goals: " + game.getGoals(),
            width / 2f,
            height * 0.16f,
            paint
        )

        canvas.drawText(
            "Shot " + game.getShotNumber() + " / 5",
            width / 2f,
            height * 0.22f,
            paint
        )


        var keeperX: Float = goal.left +
                goal.width() * (game.getKeeperSection() + 0.5f) / 3f
        var keeperY: Float = goal.centerY()
        var keeperSize: Float = goal.height() * 0.11f

        paint.color = Color.rgb(255, 205, 150)
        canvas.drawCircle(
            keeperX,
            keeperY - keeperSize,
            keeperSize,
            paint
        )

        paint.color = Color.YELLOW
        canvas.drawRect(
            keeperX - keeperSize,
            keeperY,
            keeperX + keeperSize,
            keeperY + keeperSize * 2f,
            paint
        )

        paint.strokeWidth = keeperSize * 0.5f
        canvas.drawLine(
            keeperX - keeperSize * 2f,
            keeperY + keeperSize * 0.5f,
            keeperX + keeperSize * 2f,
            keeperY + keeperSize * 0.5f,
            paint
        )

        var ballX: Float = width / 2f
        var ballY: Float = height * 0.74f

        if (game.isWaitingForNext()) {
            ballX = goal.left + game.getTargetX() * goal.width()
            ballY = goal.top + game.getTargetY() * goal.height()
        }

        paint.color = Color.WHITE
        canvas.drawCircle(ballX, ballY, width * 0.028f, paint)

        paint.color = Color.BLACK
        canvas.drawCircle(ballX, ballY, width * 0.010f, paint)

        paint.color = game.getJerseyColor()
        canvas.drawRoundRect(
            width * 0.05f,
            height * 0.64f,
            width * 0.95f,
            height * 0.70f,
            12f,
            12f,
            paint
        )

        paint.color = Color.WHITE
        paint.textSize = width * 0.043f
        canvas.drawText(
            game.getMessage(),
            width / 2f,
            height * 0.68f,
            paint
        )

        if (game.isWaitingForNext()) {
            paint.color = Color.rgb(25, 40, 65)
            canvas.drawRoundRect(nextButton, 18f, 18f, paint)

            var label: String = "Next shot"
            if (game.isRoundFinished()) {
                label = "See results"
            }

            paint.color = Color.WHITE

            var textY: Float = nextButton.centerY() -
                    (paint.ascent() + paint.descent()) / 2f

            canvas.drawText(
                label,
                nextButton.centerX(),
                textY,
                paint
            )
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_UP) {
            performClick()

            if (game.isWaitingForNext()) {
                if (nextButton.contains(event.x, event.y)) {
                    game.nextShot()
                }
            } else {
                var x: Float = (event.x - goal.left) / goal.width()
                var y: Float = (event.y - goal.top) / goal.height()
                game.shoot(x, y)
            }
        }

        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }
}