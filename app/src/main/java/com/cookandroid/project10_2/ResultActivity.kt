package com.cookandroid.project10_2

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView

class ResultActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)
        title = "투표 결과"

        val intent = intent
        val voteResult = intent.getIntArrayExtra("VoteCount")
        val imageName = intent.getStringArrayExtra("ImageName")

        val tv = arrayOfNulls<TextView>(imageName!!.size)
        val rbar = arrayOfNulls<RatingBar>(imageName.size)

        val tvID = arrayOf(R.id.tv1, R.id.tv2, R.id.tv3, R.id.tv4, R.id.tv5, R.id.tv6, R.id.tv7, R.id.tv8, R.id.tv9)
        val rbarID = arrayOf(R.id.rbar1, R.id.rbar2, R.id.rbar3, R.id.rbar4, R.id.rbar5, R.id.rbar6, R.id.rbar7, R.id.rbar8, R.id.rbar9)

        // 1등 그림
        val imageField = arrayOf(
            R.drawable.pic1, R.drawable.pic2, R.drawable.pic3,
            R.drawable.pic4, R.drawable.pic5, R.drawable.pic6,
            R.drawable.pic7, R.drawable.pic8, R.drawable.pic9
        )

        for (i in voteResult!!.indices) {
            tv[i] = findViewById(tvID[i])
            rbar[i] = findViewById(rbarID[i])
            tv[i]!!.text = imageName[i]
            rbar[i]!!.rating = voteResult[i].toFloat()
        }

        // 1등 찾기
        var maxIndex = 0
        for(i in voteResult.indices) {
            if (voteResult[i] > voteResult[maxIndex]) {
                maxIndex = i
            }
        }

        // 1등 화면에 표시
        val tvTop = findViewById<TextView>(R.id.tvTop)
        val ivTop = findViewById<ImageView>(R.id.ivTop)

        tvTop.text = imageName[maxIndex]
        tvTop.setTextColor(Color.BLUE)
        tvTop.setTypeface(null, Typeface.BOLD)
        ivTop.setImageResource(imageField[maxIndex])

        // 돌아가기 버튼
        val btnReturn = findViewById<Button>(R.id.btnReturn)
        btnReturn.setOnClickListener {
            finish()
        }
    }
}